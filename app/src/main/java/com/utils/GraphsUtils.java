package com.utils;

import org.javatuples.Pair;

import java.util.HashMap;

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
     * @param <K> Will be the type of the keys in the map
     * @param <V> Will be the type of the values in the map
     */
    public static <K, V> Pair<Boolean, Integer> isMapTotal(int numVertices, HashMap<K,V> ownership) {
        for (int i = 0; i <= numVertices; i++) {
            if (!ownership.containsKey(i)) {
                return new Pair<>(false, i);
            }
        }
        return new Pair<>(true, -1);
    }
}
