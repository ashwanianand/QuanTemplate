package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.games.ParityGameGraph;
import com.energygamessolver.games.graphs.MultiLabel;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import org.javatuples.Pair;

import java.util.HashMap;
import java.util.HashSet;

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



}
