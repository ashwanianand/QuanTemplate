/*
 * PermissiveProgressMeasure
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class PermissiveProgressMeasure {
    // For each vertex, we store the progress measure for each of its out-neighbors
    private final HashMap<Integer, HashMap<Integer, Integer>> progressMeasure;

    @Getter @Setter
    private Integer INFINITY = Integer.MAX_VALUE;

    public PermissiveProgressMeasure(Integer numVertices,
                                     HashMap<Integer, HashSet<Integer>> outNeighbors) {
        this.progressMeasure = new HashMap<>();
        initializeProgressMeasures(numVertices, outNeighbors);
    }

    public PermissiveProgressMeasure(Integer numVertices,
                                     HashMap<Integer, HashSet<Integer>> outNeighbors,
                                     Integer INFINITY) {
        this.progressMeasure = new HashMap<>();
        this.INFINITY = INFINITY;
        initializeProgressMeasures(numVertices, outNeighbors);
    }

    public void initializeProgressMeasures (Integer numVertices) {
        for (int i = 0; i <= numVertices; i++) {
            progressMeasure.put(i, new HashMap<>());
        }
    }

    public void initializeProgressMeasures (Integer numVertices,
                                            HashMap<Integer, HashSet<Integer>> outNeighbors) {
        for (int i = 0; i <= numVertices; i++) {
            HashMap<Integer, Integer> valueForEdges = new HashMap<>();
            for (Integer outNeighbor : outNeighbors.get(i)) {
                valueForEdges.put(outNeighbor, 0);
            }
            progressMeasure.put(i, valueForEdges);
        }
    }

    public void updateProgressMeasure(Integer vertex,
                                      Integer outNeighbor,
                                      Integer value) {
        progressMeasure.get(vertex).put(outNeighbor, value);
    }

    public Integer getValueForEdge(Integer sourceVertex,
                                   Integer targetVertex) {
        return progressMeasure.get(sourceVertex).get(targetVertex);
    }

    public HashMap<Integer, Integer> getValueForVertex(Integer vertex) {
        return progressMeasure.get(vertex);
    }

    public String toString() {
        StringBuilder progressMeasureString = new StringBuilder();
        for (Map.Entry<Integer, HashMap<Integer, Integer>> progressMeasureAtVertex : progressMeasure.entrySet()) {
            progressMeasureString.append("Vertex ").append(progressMeasureAtVertex.getKey()).append(": ").append(progressMeasureAtVertex.getValue()).append("\n");
        }

        return progressMeasureString.toString();
    }

}
