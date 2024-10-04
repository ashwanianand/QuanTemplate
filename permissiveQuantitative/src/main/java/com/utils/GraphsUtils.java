package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.games.MultiEnergyGameGraph;
import com.energygamessolver.games.ParityGameGraph;
import com.energygamessolver.games.graphs.EdgeLabelledGameGraph;
import com.energygamessolver.games.graphs.MultiLabel;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import org.javatuples.Pair;

import java.util.*;

public final class GraphsUtils {

    public static <VER> Pair<Boolean, VER> isMapTotal(HashSet<VER> vertices, HashMap<VER, Player> ownership) {
        for (VER vertex : vertices) {
            if (!ownership.containsKey(vertex)) {
                return new Pair<>(false, vertex);
            }
        }
        return new Pair<>(true, null);
    }

    public static HashSet<Integer> getHashSetFromNumVertex(int numVertex) {
        HashSet<Integer> vertices = new HashSet<>();
        for (int i = 0; i <= numVertex; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    public static <VER> HashSet<VER> complementOfSet(HashSet<VER> vertices, HashSet<VER> winningRegion) {
        return setMinusSet(vertices, winningRegion);
    }

    public static <VER> HashSet<VER> setMinusSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.removeAll(setB);
        return set;
    }

    public static <VER> HashSet<VER> setUnionSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.addAll(setB);
        return set;
    }

    public static <VER> HashSet<VER> setIntersectionSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.retainAll(setB);
        return set;
    }


    public static EnergyGameGraph getEnergyGameGraphFromMultiEnergyGameGraph(
            MultiEnergyGameGraph multiEnergyGameGraph,
            int index) {

        return new EnergyGameGraph(multiEnergyGameGraph.getVertices(),
                projectEdgeMapToIndex(multiEnergyGameGraph.getOutgoingEdges(), index),
                projectEdgeMapToIndex(multiEnergyGameGraph.getIncomingEdges(), index),
                multiEnergyGameGraph.getOwnership());
    }


    public static EnergyGameGraph getEnergyGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new EnergyGameGraph(multiGameGraph.getVertices(),
                projectEdgeMapToIndex(multiGameGraph.getOutgoingEdges(), index),
                projectEdgeMapToIndex(multiGameGraph.getIncomingEdges(), index),
                multiGameGraph.getOwnership());
    }

    public static ParityGameGraph getParityGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new ParityGameGraph(multiGameGraph.getVertices(),
                projectVertexMapToIndex(multiGameGraph.getVertexLabels(), index),
                getNeighboursMap(multiGameGraph.getOutgoingEdges()),
                getNeighboursMap(multiGameGraph.getIncomingEdges()),
                multiGameGraph.getOwnership());
    }

    public static EnergyParityGameGraph getEnergyParityGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new EnergyParityGameGraph(multiGameGraph.getVertices(),
                projectVertexMapToIndex(multiGameGraph.getVertexLabels(), index),
                projectEdgeMapToIndex(multiGameGraph.getOutgoingEdges(), index),
                projectEdgeMapToIndex(multiGameGraph.getIncomingEdges(), index),
                multiGameGraph.getOwnership());
    }

    private static HashMap<Integer, HashMap<Integer, Integer>> projectEdgeMapToIndex(
            HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> map,
            int index) {
        HashMap<Integer, HashMap<Integer, Integer>> newMap = new HashMap<>();
        for (Integer key : map.keySet()) {
            HashMap<Integer, MultiLabel<Integer>> innerMap = map.get(key);
            HashMap<Integer, Integer> newInnerMap = new HashMap<>();
            for (Integer innerKey : innerMap.keySet()) {
                newInnerMap.put(innerKey, innerMap.get(innerKey).getLabel(index));
            }
            newMap.put(key, newInnerMap);
        }
        return newMap;
    }

    private static HashMap<Integer, Integer> projectVertexMapToIndex(
            HashMap<Integer, MultiLabel<Integer>> map,
            int index) {
        HashMap<Integer, Integer> newMap = new HashMap<>();
        for (Integer key : map.keySet()) {
            newMap.put(key, map.get(key).getLabel(index));
        }
        return newMap;
    }

    private static HashMap<Integer, HashSet<Integer>> getNeighboursMap(
            HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> map) {
        HashMap<Integer, HashSet<Integer>> newMap = new HashMap<>();
        for (Integer key : map.keySet()) {
            HashMap<Integer, MultiLabel<Integer>> innerMap = map.get(key);
            HashSet<Integer> newInnerMap = new HashSet<>(innerMap.keySet());
            newMap.put(key, newInnerMap);
        }
        return newMap;
    }

    public static ArrayList<Integer> getUniqueValues(HashMap<Integer, Integer> map) {
        ArrayList<Integer> values = new ArrayList<>();
        for (Integer value : map.values()) {
            if (!values.contains(value)) {
                values.add(value);
            }
        }
        values.sort(Integer::compareTo);
        return values;
    }

    public static HashMap<Integer, Integer> getOptimizedParityValues(ArrayList<Integer> parityValues) {
        HashMap<Integer, Integer> optimizedValues = new HashMap<>();
        Integer reducedParity = 0;
        boolean wasLastEven = true;
        for (Integer priority : parityValues) {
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

            optimizedValues.put(priority, reducedParity);
        }
        return optimizedValues;
    }



}
