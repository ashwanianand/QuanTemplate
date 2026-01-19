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

public class PermissiveProgressMeasure<VER> {
    // For each vertex, we store the progress measure for each of its out-neighbors
    private final HashMap<VER, HashMap<VER, Integer>> progressMeasure;

    @Getter @Setter
    private Integer INFINITY = Integer.MAX_VALUE;

    public PermissiveProgressMeasure(HashSet<VER> vertices,
                                     HashMap<VER, HashSet<VER>> outNeighbors) {
        this.progressMeasure = new HashMap<>();
        initializeProgressMeasures(vertices, outNeighbors);
    }

    public PermissiveProgressMeasure(HashSet<VER> vertices,
                                     HashMap<VER, HashSet<VER>> outNeighbors,
                                     Integer INFINITY) {
        this.progressMeasure = new HashMap<>();
        this.INFINITY = INFINITY;
        initializeProgressMeasures(vertices, outNeighbors);
    }

    public void initializeProgressMeasures (HashSet<VER> vertices) {
        for (VER vertex: vertices) {
            progressMeasure.put(vertex, new HashMap<>());
        }
    }

    public void initializeProgressMeasures (HashSet<VER> vertices,
                                            HashMap<VER, HashSet<VER>> outNeighbors) {
        for (VER vertex: vertices) {
            HashMap<VER, Integer> valueForEdges = new HashMap<>();
            for (VER outNeighbor : outNeighbors.get(vertex)) {
                valueForEdges.put(outNeighbor, 0);
            }
            progressMeasure.put(vertex, valueForEdges);
        }
    }

    public void updateProgressMeasure(VER vertex,
                                      VER outNeighbor,
                                      Integer value) {
        progressMeasure.get(vertex).put(outNeighbor, value);
    }

    public Integer getValueForEdge(VER sourceVertex,
                                   VER targetVertex) {
        return progressMeasure.get(sourceVertex).get(targetVertex);
    }

    public HashMap<VER, Integer> getValuesForVertex(VER vertex) {
        return progressMeasure.get(vertex);
    }

    public String toString() {
        StringBuilder progressMeasureString = new StringBuilder();
        for (Map.Entry<VER, HashMap<VER, Integer>> progressMeasureAtVertex : progressMeasure.entrySet()) {
            progressMeasureString.append("Vertex ").append(progressMeasureAtVertex.getKey()).append(": ").append(progressMeasureAtVertex.getValue()).append("\n");
        }

        return progressMeasureString.toString();
    }

}
