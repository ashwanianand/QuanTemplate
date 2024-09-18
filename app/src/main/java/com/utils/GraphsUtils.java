package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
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



    public EnergyGameGraph getEnergyGameGraphFromMultiLabelledGameGraph(
            MultiLabelledGameGraph<Integer, Integer> multiGameGraph,
            int index) {

        return new EnergyGameGraph(multiGameGraph.getVertices(),
                projectMapToIndex(multiGameGraph.getOutgoingEdges(), index),
                projectMapToIndex(multiGameGraph.getIncomingEdges(), index),
                multiGameGraph.getOwnership());
    }

    private HashMap<Integer, HashMap<Integer, Integer>> projectMapToIndex(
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

}
