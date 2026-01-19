/*
 * ProgressMeasure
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
import java.util.Objects;

/**
 * ProgressMeasure
 * <p>
 * This class represents the progress measure for a vertex in a game graph.
 * A progress measure is a map from vertices to natural numbers, i.e.
 * each vertex is assigned a natural number which we call the value of the vertex.
 * </p>
 * <p>
 * The class has the following attributes:
 * - progressMeasures: a HashMap of Integers representing the progress measures for each vertex
 * - INFINITY: an Integer representing the value of infinity for the computation
 */

public class ProgressMeasure<VER> {

    // The progressMeasures HashMap stores the progress measures for each vertex
    private final HashMap<VER, Integer> progressMeasures;

    // INFINITY is set to the maximum value of Integer by default
    // Lombok annotations to generate getters and setters for INFINITY
    @Setter @Getter
    private Integer INFINITY = Integer.MAX_VALUE;

    /**
     * Constructor for the ProgressMeasure class
     */
    public ProgressMeasure() {
        this.progressMeasures = new HashMap<>();
    }

    /**
     * Constructor for the ProgressMeasure class that take the number of vertices in the game graph
     * and initializes the progress measures for each vertex to 0.
     * @param vertices
     *          the HashSet of vertices in the graph
     * Creates a progress measure with 0 as the value for each vertex.
     */
    public ProgressMeasure(HashSet<VER> vertices) {
        this.progressMeasures = new HashMap<>();
        initializeProgressMeasures(vertices);
    }

    /**
     * Constructor for the ProgressMeasure class that take the number of vertices in the game graph
     * and the value of infinity for the computation.
     * The value of INFINITY usually depends on the input game graph.
     * @param vertices
     *      *          the HashSet of vertices in the graph
     * @param infinity
     *          the value of infinity for the computation
     * Creates a progress measure with 0 as the value for each vertex.
     */
    public ProgressMeasure(HashSet<VER> vertices, Integer infinity) {
        this.progressMeasures = new HashMap<>();
        this.INFINITY = infinity;
        initializeProgressMeasures(vertices);
    }

    /**
     * Method to initialize the progress measures for each vertex to 0.
     * @param vertices
     *          the HashSet of vertices in the graph
     */
    public void initializeProgressMeasures(HashSet<VER> vertices) {
        for (VER vertex: vertices) {
            progressMeasures.put(vertex, 0);
        }
    }

    /**
     * Method to update the progress measure for a given vertex.
     * The new value is the minimum of INFINITY and the new value given as input.
     * This is to ensure that the computation stops when the value exceeds INFINITY,
     * which is a finite value.
     * @param vertex
     *          the vertex for which the progress measure is to be updated
     * @param newValue
     *          the new value for the progress measure
     */
    public void updateProgressMeasure(VER vertex, Integer newValue) {
        progressMeasures.put(vertex, Math.min(INFINITY, newValue));
    }

    /**
     * Method to get the value of the progress measure for a given vertex.
     * @param vertex
     *          the vertex for which the progress measure is to be retrieved
     * @return the value of the progress measure for the given vertex
     */
    public Integer getValueForVertex(VER vertex) {
        return progressMeasures.get(vertex);
    }

    /**
     * Method to represent the progress measure as a string.
     * @return a string representation of the progress measure
     */
    public String toString() {
        StringBuilder progressMeasuresString = new StringBuilder();
        for (Map.Entry<VER, Integer> progressMeasureAtVertex : progressMeasures.entrySet()) {
            progressMeasuresString.append(progressMeasureAtVertex.getKey()).append(" : ");
            if (Objects.equals(progressMeasureAtVertex.getValue(), INFINITY)) {
                progressMeasuresString.append("Infinity");
            } else {
                progressMeasuresString.append(progressMeasureAtVertex.getValue());
            }
            progressMeasuresString.append("\n");
        }
        return progressMeasuresString.toString();
    }

    public boolean isSameAs(ProgressMeasure<VER> other) {
        for (Map.Entry<VER, Integer> progressMeasureAtVertex : progressMeasures.entrySet()) {
            if (!Objects.equals(progressMeasureAtVertex.getValue(), other.getValueForVertex(progressMeasureAtVertex.getKey()))) {
                return false;
            }
        }
        return true;
    }
}
