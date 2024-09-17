package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.*;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class GraphsUtils {

    /**
     * This method checks if a map is total
     * @param numVertices
     *                  the number of vertices in the graph
     * @param ownership
     *                 a HashMap that maps each vertex to some element in a codomain
     * @return a pair of boolean and an integer
     *       the boolean is true if the map is total, false otherwise.
     *       the integer is the first vertex that is not in the map if the map is not total, -1 otherwise.
     * @param <V> Will be the type of the values in the map
     */
    public static <V> Pair<Boolean, Integer> isMapTotal(int numVertices, HashMap<Integer,V> ownership) {
        for (int i = 0; i <= numVertices; i++) {
            if (!ownership.containsKey(i)) {
                return new Pair<>(false, i);
            }
        }
        return new Pair<>(true, -1);
    }

    public static ArrayList<Integer> getDistinctParityValues(ParityGameGraph parityGameGraph) {
        ArrayList<Integer> distinctParityValues = new ArrayList<>();
        for (int i = 0; i <= parityGameGraph.getNumVertices(); i++) {
            for (Map.Entry<Integer, Integer> entry : parityGameGraph.getOutNeighbors(i).entrySet()) {
                Integer priority = entry.getValue();
                if (!distinctParityValues.contains(priority)) {
                    distinctParityValues.add(priority);
                }
            }
        }
        distinctParityValues.sort(Integer::compareTo);
        return distinctParityValues;
    }

    public static ArrayList<Integer> getDistinctParityValues(EnergyParityGameGraph energyParityGameGraph) {
        ArrayList<Integer> distinctParityValues = new ArrayList<>();
        for (int i = 0; i <= energyParityGameGraph.getNumVertices(); i++) {
            for (Map.Entry<Integer, MultiLabel> entry : energyParityGameGraph.getOutNeighbors(i).entrySet()) {
                Integer priority = entry.getValue().getLabel(1);
                if (!distinctParityValues.contains(priority)) {
                    distinctParityValues.add(priority);
                }
            }
        }
        distinctParityValues.sort(Integer::compareTo);
        return distinctParityValues;
    }


    public static HashMap<Integer, Integer> getNewPriorityMap(ArrayList<Integer> distinctParityValues) {
        Integer reducedParity = 0;
        boolean wasLastEven = true;
        HashMap<Integer, Integer> newPriorityMap = new HashMap<>();
        for (Integer priority : distinctParityValues) {
            if (priority % 2 == 0) {
                if (!wasLastEven) {
                    reducedParity++;
                    wasLastEven = true;
                }
            } else {
                if (wasLastEven) {
                    reducedParity++;
                    wasLastEven = false;
                }

            }

            newPriorityMap.put(priority, reducedParity);
        }
        return newPriorityMap;
    }

    public static void subgraph(Graph graph, ArrayList<Integer> vertices) {
        for (int i = 0; i <= graph.getNumVertices(); i++) {
            if (!vertices.contains(i)) {
                graph.deleteVertex(i);
            }
        }
    }

    public static void subgraph(GeneralizedGraph graph, ArrayList<Integer> vertices) {
        for (int i = 0; i <= graph.getNumVertices(); i++) {
            if (!vertices.contains(i)) {
                graph.deleteVertex(i);
            }
        }
    }


    public static ArrayList<Integer> predecessor(GameGraph graph, ArrayList<Integer> vertices, Player player) {
        ArrayList<Integer> predecessor = new ArrayList<>();
        for (int i = 0; i <= graph.getNumVertices(); i++) {
            if (graph.getOwner(i) == player && oneEdgeGoesToSet(graph, i, vertices)) {
                if (oneEdgeGoesToSet(graph, i, vertices)) {
                    predecessor.add(i);
                }
            } else {
                if (everyEdgeGoesToSet(graph, i, vertices)) {
                    predecessor.add(i);
                }
            }
        }
        return predecessor;
    }

    public static ArrayList<Integer> predecessor(GeneralizedGameGraph graph, ArrayList<Integer> vertices, Player player) {
        ArrayList<Integer> predecessor = new ArrayList<>();
        for (int i = 0; i <= graph.getNumVertices(); i++) {
            if (graph.getOwner(i) == player && oneEdgeGoesToSet(graph, i, vertices)) {
                if (oneEdgeGoesToSet(graph, i, vertices)) {
                    predecessor.add(i);
                }
            } else {
                if (everyEdgeGoesToSet(graph, i, vertices)) {
                    predecessor.add(i);
                }
            }
        }
        return predecessor;
    }

    public static Boolean everyEdgeGoesToSet(GameGraph graph, Integer vertex, ArrayList<Integer> vertices) {
        for (Map.Entry<Integer, Integer> entry : graph.getOutNeighbors(vertex).entrySet()) {
            if (!vertices.contains(entry.getKey())) {
                return false;
            }
        }
        return true;
    }

    public static Boolean everyEdgeGoesToSet(GeneralizedGameGraph graph, Integer vertex, ArrayList<Integer> vertices) {
        for (Map.Entry<Integer, MultiLabel> entry : graph.getOutNeighbors(vertex).entrySet()) {
            if (!vertices.contains(entry.getKey())) {
                return false;
            }
        }
        return true;
    }

    public static Boolean oneEdgeGoesToSet(GameGraph graph, Integer vertex, ArrayList<Integer> vertices) {
        for (Map.Entry<Integer, Integer> entry : graph.getOutNeighbors(vertex).entrySet()) {
            if (vertices.contains(entry.getKey())) {
                return true;
            }
        }
        return false;
    }

    public static Boolean oneEdgeGoesToSet(GeneralizedGameGraph graph, Integer vertex, ArrayList<Integer> vertices) {
        for (Map.Entry<Integer, MultiLabel> entry : graph.getOutNeighbors(vertex).entrySet()) {
            if (vertices.contains(entry.getKey())) {
                return true;
            }
        }
        return false;
    }


    public static ArrayList<Integer> attractor(GameGraph graph, ArrayList<Integer> vertices, Player player) {
        ArrayList<Integer> attractor = new ArrayList<>(vertices);
        boolean changed = true;
        while (changed) {
            changed = false;
            ArrayList<Integer> predecessor = predecessor(graph, attractor, player);
            for (Integer i : predecessor) {
                if (!attractor.contains(i)) {
                    attractor.add(i);
                    changed = true;
                }
            }
        }
        return attractor;
    }

    public static ArrayList<Integer> attractor(GeneralizedGameGraph graph, ArrayList<Integer> vertices, Player player) {
        ArrayList<Integer> attractor = new ArrayList<>(vertices);
        boolean changed = true;
        while (changed) {
            changed = false;
            ArrayList<Integer> predecessor = predecessor(graph, attractor, player);
            for (Integer i : predecessor) {
                if (!attractor.contains(i)) {
                    attractor.add(i);
                    changed = true;
                }
            }
        }
        return attractor;
    }

    public static ArrayList<Integer> allVerticesUntil(Integer numVertices) {
        ArrayList<Integer> vertices = new ArrayList<>();
        for (int i = 0; i <= numVertices; i++) {
            vertices.add(i);
        }
        return vertices;
    }

}
