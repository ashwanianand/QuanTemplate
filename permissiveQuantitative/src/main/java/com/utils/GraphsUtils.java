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

/**
 * Utility class providing graph manipulation and conversion operations for game graphs.
 * <p>
 * This class offers a comprehensive set of static methods for:
 * <ul>
 *   <li>Set operations (union, intersection, complement, difference)</li>
 *   <li>Graph validation and verification</li>
 *   <li>Graph projection and conversion between different game types</li>
 *   <li>Parity optimization and reduction</li>
 *   <li>Random graph generation and modification</li>
 * </ul>
 * All methods are static and the class cannot be instantiated.
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 */
public final class GraphsUtils {

    /**
     * Checks if the ownership mapping is total (defined for all vertices).
     * 
     * @param <VER> the type of vertex identifiers
     * @param vertices the set of all vertices in the graph
     * @param ownership the ownership mapping to validate
     * @return a pair where the first element is true if mapping is total, false otherwise;
     *         the second element is the first vertex without an owner, or null if all vertices have owners
     */
    public static <VER> Pair<Boolean, VER> isMapTotal(HashSet<VER> vertices, HashMap<VER, Player> ownership) {
        for (VER vertex : vertices) {
            if (!ownership.containsKey(vertex)) {
                return new Pair<>(false, vertex);
            }
        }
        return new Pair<>(true, null);
    }

    /**
     * Creates a set of consecutive integers from 0 to numVertex (inclusive).
     * 
     * @param numVertex the maximum vertex number (inclusive)
     * @return a HashSet containing integers from 0 to numVertex
     */
    public static HashSet<Integer> getHashSetFromNumVertex(int numVertex) {
        HashSet<Integer> vertices = new HashSet<>();
        for (int i = 0; i <= numVertex; i++) {
            vertices.add(i);
        }
        return vertices;
    }

    /**
     * Computes the complement of a set with respect to a universe of vertices.
     * 
     * @param <VER> the type of vertex identifiers
     * @param vertices the universal set of all vertices
     * @param winningRegion the set to complement
     * @return vertices \ winningRegion (elements in vertices but not in winningRegion)
     */
    public static <VER> HashSet<VER> complementOfSet(HashSet<VER> vertices, HashSet<VER> winningRegion) {
        return setMinusSet(vertices, winningRegion);
    }

    /**
     * Computes the set difference (setA - setB).
     * 
     * @param <VER> the type of elements in the sets
     * @param setA the set to subtract from
     * @param setB the set to subtract
     * @return a new set containing elements in setA but not in setB
     */
    public static <VER> HashSet<VER> setMinusSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.removeAll(setB);
        return set;
    }

    /**
     * Computes the union of two sets.
     * 
     * @param <VER> the type of elements in the sets
     * @param setA the first set
     * @param setB the second set
     * @return a new set containing all elements from both setA and setB
     */
    public static <VER> HashSet<VER> setUnionSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.addAll(setB);
        return set;
    }

    /**
     * Computes the intersection of two sets.
     * 
     * @param <VER> the type of elements in the sets
     * @param setA the first set
     * @param setB the second set
     * @return a new set containing only elements present in both setA and setB
     */
    public static <VER> HashSet<VER> setIntersectionSet(HashSet<VER> setA, HashSet<VER> setB) {
        HashSet<VER> set = new HashSet<>(setA);
        set.retainAll(setB);
        return set;
    }


    /**
     * Projects a multi-dimensional energy game to a single-dimensional energy game.
     * Extracts one dimension from the multi-energy labels to create a standard energy game.
     * 
     * @param multiEnergyGameGraph the multi-dimensional energy game graph
     * @param index the dimension index to project (0-based)
     * @return a single-dimensional energy game graph with energy values from the specified index
     */
    public static EnergyGameGraph getEnergyGameGraphFromMultiEnergyGameGraph(
            MultiEnergyGameGraph multiEnergyGameGraph,
            int index) {

        return new EnergyGameGraph(multiEnergyGameGraph.getVertices(),
                projectEdgeMapToIndex(multiEnergyGameGraph.getOutgoingEdges(), index),
                projectEdgeMapToIndex(multiEnergyGameGraph.getIncomingEdges(), index),
                multiEnergyGameGraph.getOwnership());
    }


    /**
     * Projects a multi-labeled game to a single-dimensional energy game.
     * 
     * @param multiGameGraph the multi-labeled game graph
     * @param index the dimension index to project for edge labels (0-based)
     * @return an energy game graph with edge labels from the specified index
     */
    public static EnergyGameGraph getEnergyGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new EnergyGameGraph(multiGameGraph.getVertices(),
                projectEdgeMapToIndex(multiGameGraph.getOutgoingEdges(), index),
                projectEdgeMapToIndex(multiGameGraph.getIncomingEdges(), index),
                multiGameGraph.getOwnership());
    }

    /**
     * Projects a multi-labeled game to a parity game.
     * 
     * @param multiGameGraph the multi-labeled game graph
     * @param index the dimension index to project for vertex labels (0-based)
     * @return a parity game graph with priorities from the specified index
     */
    public static ParityGameGraph getParityGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new ParityGameGraph(multiGameGraph.getVertices(),
                projectVertexMapToIndex(multiGameGraph.getVertexLabels(), index),
                getNeighboursMap(multiGameGraph.getOutgoingEdges()),
                getNeighboursMap(multiGameGraph.getIncomingEdges()),
                multiGameGraph.getOwnership());
    }

    /**
     * Projects a multi-labeled game to an energy-parity game.
     * 
     * @param multiGameGraph the multi-labeled game graph
     * @param index the dimension index to project (0-based)
     * @return an energy-parity game graph with vertex and edge labels from the specified index
     */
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

    /**
     * Extracts unique values from a map and returns them in sorted order.
     * 
     * @param map the map whose values to extract
     * @return a sorted list of unique values from the map
     */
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

    /**
     * Optimizes parity values by compressing them to minimal consecutive integers.
     * Preserves the parity (even/odd) pattern while reducing the range of values.
     * For example, [0, 5, 7, 8] might be compressed to [0, 1, 1, 2].
     * 
     * @param parityValues the sorted list of unique parity values to optimize
     * @return a mapping from original values to optimized values
     */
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

    /**
     * Converts an energy game to an energy-parity game by randomly assigning priorities.
     * 
     * @param energyGameGraph the energy game to convert
     * @param percentage the percentage of vertices that should have priority 0 (vs priority 1)
     * @return an energy-parity game with randomly assigned priorities
     */
    public static EnergyParityGameGraph getEnergyParityGameFromEnergyGame(EnergyGameGraph energyGameGraph, Integer percentage) {
        HashMap<Integer, Integer> parity = new HashMap<>();
        Random random = new Random();
        for (Integer vertex : energyGameGraph.getVertices()) {
            if (random.nextInt(100) < percentage) {
                parity.put(vertex, 0);
            } else {
                parity.put(vertex, 1);
            }
        }

        return new EnergyParityGameGraph(energyGameGraph.getVertices(),
                parity,
                energyGameGraph.getOutgoingEdges(),
                energyGameGraph.getIncomingEdges(),
                energyGameGraph.getOwnership());
    }


    /**
     * Modifies the Co-Buchi objective size by changing priorities.
     * Randomly reassigns priorities between 0 and 1 for vertices with certain priorities.
     * 
     * @param energyParityGameGraph the game graph to modify
     * @param increase if true, modifies vertices with priority 0; if false, modifies vertices with priority 1
     * @return a new game graph with modified priorities
     */
    public static EnergyParityGameGraph changeCoBuechiSize(EnergyParityGameGraph energyParityGameGraph, boolean increase) {
        EnergyParityGameGraph newEnergyParityGameGraph = new EnergyParityGameGraph(energyParityGameGraph);
        HashSet<Integer> verticesToModify = new HashSet<>();
        if (increase) {
            verticesToModify = newEnergyParityGameGraph.getVerticesWithPriority(0);
        } else {
            verticesToModify = newEnergyParityGameGraph.getVerticesWithPriority(1);
        }
        Random random = new Random();
        for (Integer vertex : verticesToModify) {
            if (random.nextInt(100) < 50) {
                newEnergyParityGameGraph.setParity(vertex, 0);
            } else {
                newEnergyParityGameGraph.setParity(vertex, 1);
            }
        }
        return newEnergyParityGameGraph;
    }

    /**
     * Increases the Co-Buchi objective size by probabilistically changing priorities from 0 to 1.
     * 
     * @param energyParityGameGraph the game graph to modify
     * @param probability the probability (0.0 to 1.0) that each vertex with priority 0 changes to priority 1
     * @return the set of vertices that were modified
     */
    public static HashSet<Integer> increaseCoBuechiSize(EnergyParityGameGraph energyParityGameGraph, Float probability) {
        HashSet<Integer> verticesToModify = new HashSet<>();
        Random random = new Random();
        Float randomFloat;
        for (Integer vertex : energyParityGameGraph.getVerticesWithPriority(0)) {
            randomFloat = random.nextFloat();
            if (randomFloat < probability) {
                energyParityGameGraph.setParity(vertex, 1);
                verticesToModify.add(vertex);
            }
        }
        return verticesToModify;
    }



}
