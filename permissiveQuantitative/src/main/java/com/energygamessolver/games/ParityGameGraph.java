/*
 * ParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.VertexLabelledGameGraph;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import static com.utils.GraphsUtils.getOptimizedParityValues;
import static com.utils.GraphsUtils.getUniqueValues;

/**
 * Represents a parity game graph where vertices are labeled with integer priority values.
 * <p>
 * A parity game is a two-player game played on a directed graph where each vertex has
 * an integer priority. The winning condition is determined by the parity (even or odd)
 * of the maximum priority seen infinitely often in a play. This class extends
 * {@link VertexLabelledGameGraph} with Integer vertices and Integer vertex labels (priorities).
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 * @see VertexLabelledGameGraph
 */
public class ParityGameGraph extends VertexLabelledGameGraph<Integer, Integer> {
    /**
     * Creates an empty parity game graph with no vertices or edges.
     */
    public ParityGameGraph() {
        super();
    }

    /**
     * Creates a deep copy of the given parity game graph.
     * 
     * @param graph the parity game graph to copy
     */
    public ParityGameGraph(ParityGameGraph graph) {
        super(graph);
    }

    /**
     * Creates a parity game graph with the specified vertices, priorities, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param vertexLabels mapping from vertices to their priority values
     * @param ownership mapping from vertices to their owning players
     */
    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, ownership);
    }

    /**
     * Creates a parity game graph with the specified vertices, priorities, edges, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param vertexLabels mapping from vertices to their priority values
     * @param outgoingEdges mapping from each vertex to its set of outgoing neighbors
     * @param incomingEdges mapping from each vertex to its set of incoming neighbors
     * @param ownership mapping from vertices to their owning players
     */
    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           HashMap<Integer, HashSet<Integer>> outgoingEdges,
                           HashMap<Integer, HashSet<Integer>> incomingEdges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, outgoingEdges, incomingEdges, ownership);
    }

    /**
     * Creates a parity game graph using a list of edges specified as pairs.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param vertexLabels mapping from vertices to their priority values
     * @param edges list of edges as pairs (source, target)
     * @param ownership mapping from vertices to their owning players
     */
    public ParityGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Integer> vertexLabels,
                           ArrayList<Pair<Integer, Integer>> edges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, vertexLabels, edges, ownership);
    }

    /**
     * Gets the priority value of the specified vertex.
     * 
     * @param vertex the vertex whose priority to retrieve
     * @return the integer priority value of the vertex
     */
    public Integer getPriority(Integer vertex) {
        return super.getVertexLabel(vertex);
    }

    /**
     * Sets the priority value for the specified vertex.
     * 
     * @param vertex the vertex whose priority to set
     * @param priority the integer priority value to assign
     */
    public void setPriority(Integer vertex, Integer priority) {
        super.setVertexLabel(vertex, priority);
    }

    /**
     * Finds the maximum priority value among all vertices in the graph.
     * 
     * @return the maximum priority value
     */
    public Integer getMaximumPriority() {
        return super.getMaximumVertexLabel();
    }

    /**
     * Reduces the priority values to a minimal equivalent form while preserving parity.
     * This optimization reduces the number of distinct priorities by compressing them
     * to consecutive integers while maintaining the same even/odd pattern.
     * Useful for improving solver performance on large games.
     */
    public void reduceParity() {
        HashMap<Integer, Integer> priorities = this.getVertexLabels();
        ArrayList<Integer> parityValues = getUniqueValues(priorities);
        HashMap<Integer, Integer> optimizedValues = getOptimizedParityValues(parityValues);
        priorities.replaceAll((v, w) -> optimizedValues.get(priorities.get(v)));
    }

}
