/*
 * EnergyParityGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.MultiLabel;
import com.energygamessolver.games.graphs.OneDimensionalLabelledGameGraph;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

import static com.utils.GraphsUtils.getOptimizedParityValues;
import static com.utils.GraphsUtils.getUniqueValues;

/**
 * Represents a combined energy-parity game graph.
 * <p>
 * This game combines the features of both energy games and parity games:
 * <ul>
 *   <li>Vertices are labeled with integer priority values (for parity condition)</li>
 *   <li>Edges are labeled with integer energy values (for energy condition)</li>
 * </ul>
 * The winning condition typically requires both maintaining non-negative energy and
 * satisfying the parity condition. This class extends {@link OneDimensionalLabelledGameGraph}
 * with Integer vertices and Integer labels for both vertices and edges.
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 * @see OneDimensionalLabelledGameGraph
 * @see EnergyGameGraph
 * @see ParityGameGraph
 */
public class EnergyParityGameGraph extends OneDimensionalLabelledGameGraph<Integer, Integer> {

    /**
     * Creates an empty energy-parity game graph with no vertices or edges.
     */
    public EnergyParityGameGraph() {
        super();
    }

    /**
     * Creates a deep copy of the given energy-parity game graph.
     * 
     * @param graph the energy-parity game graph to copy
     */
    public EnergyParityGameGraph(EnergyParityGameGraph graph) {
        super(graph);
    }

    /**
     * Creates an energy-parity game graph with the specified vertices, priorities, edges, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param parity mapping from vertices to their priority values
     * @param outgoingEdges mapping from each vertex to its outgoing edges with energy labels
     * @param incomingEdges mapping from each vertex to its incoming edges with energy labels
     * @param ownership mapping from vertices to their owning players
     */
    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, HashMap<Integer, Integer>> outgoingEdges,
                                 HashMap<Integer, HashMap<Integer, Integer>> incomingEdges,
                                 HashMap<Integer, Player> ownership) {
        super(vertices, parity, outgoingEdges, incomingEdges, ownership);
    }

    /**
     * Creates an energy-parity game graph with the specified vertices, priorities, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param parity mapping from vertices to their priority values
     * @param ownership mapping from vertices to their owning players
     */
    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, Player> ownership) {
        super(vertices, parity, ownership);
    }

    /**
     * Creates an energy-parity game graph using a list of edges specified as triplets.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param parity mapping from vertices to their priority values
     * @param ownership mapping from vertices to their owning players
     * @param edges list of edges as triplets (source, target, energy)
     */
    public EnergyParityGameGraph(HashSet<Integer> vertices,
                                 HashMap<Integer, Integer> parity,
                                 HashMap<Integer, Player> ownership,
                                 ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(vertices, parity, edges, ownership);
    }

    /**
     * Adds a new vertex to the graph with the specified priority and owner.
     * 
     * @param vertex the vertex identifier to add
     * @param parity the priority value for the vertex
     * @param owner the player who owns this vertex
     */
    public void addVertex(Integer vertex, Integer parity, Player owner) {
        super.addVertex(vertex, new MultiLabel<>(parity), owner);
    }

    /**
     * Adds a new edge to the graph with the specified energy value.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @param energy the integer energy value for the edge
     */
    public void addEdge(Integer source, Integer target, Integer energy) {
        super.addEdge(source, target, new MultiLabel<>(energy));
    }

    /**
     * Gets the priority value of the specified vertex.
     * 
     * @param vertex the vertex whose priority to retrieve
     * @return the integer priority value of the vertex
     */
    public Integer getParity(Integer vertex) {
        return super.getVertexLabel(vertex).getLabel(0);
    }

    /**
     * Sets the priority value for the specified vertex.
     * 
     * @param vertex the vertex whose priority to set
     * @param parity the integer priority value to assign
     */
    public void setParity(Integer vertex, Integer parity) {
        super.setVertexLabel(vertex, new MultiLabel<>(parity));
    }

    /**
     * Finds the maximum priority value among all vertices in the graph.
     * 
     * @return the maximum priority value
     */
    public Integer getMaximumParity() {
        return super.getMaximumVertexLabel();
    }

    /**
     * Gets the energy value associated with the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @return the integer energy value of the edge
     */
    public Integer getEnergy(Integer source, Integer target) {
        return super.getEdgeLabel(source, target).getLabel();
    }

    /**
     * Sets the energy value for the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @param energy the integer energy value to assign to the edge
     */
    public void setEnergy(Integer source, Integer target, Integer energy) {
        super.setEdgeLabel(source, target, new MultiLabel<>(energy));
    }

    /**
     * Finds the maximum energy value among all edges in the graph.
     * 
     * @return the maximum energy value
     */
    public Integer getMaximumEnergy() {
        return super.getMaximumEdgeLabel();
    }

    /**
     * Gets all vertices that have the specified priority value.
     * 
     * @param priority the priority value to search for
     * @return set of all vertices with the given priority
     */
    public HashSet<Integer> getVerticesWithPriority(Integer priority) {
        HashSet<Integer> verticesWithPriority = new HashSet<>();
        for (Integer vertex : getVertices()) {
            if (Objects.equals(getParity(vertex), priority)) {
                verticesWithPriority.add(vertex);
            }
        }
        return verticesWithPriority;
    }

    /**
     * Reduces the priority values to a minimal equivalent form while preserving parity.
     * This optimization reduces the number of distinct priorities by compressing them
     * to consecutive integers while maintaining the same even/odd pattern.
     */
    public void reduceParity() {
        HashMap<Integer, MultiLabel<Integer>> prioritiesMultiLabel = this.getVertexLabels();
        HashMap<Integer, Integer> priorities = new HashMap<>();
        for (Integer vertex : prioritiesMultiLabel.keySet()) {
            priorities.put(vertex, prioritiesMultiLabel.get(vertex).getLabel(0));
        }
        ArrayList<Integer> parityValues = getUniqueValues(priorities);
        HashMap<Integer, Integer> optimizedValues = getOptimizedParityValues(parityValues);
        priorities.replaceAll((v, w) -> optimizedValues.get(priorities.get(v)));
    }

    /**
     * Gets the set of all outgoing neighbors for the specified vertex.
     * 
     * @param vertex the vertex whose outgoing neighbors to retrieve
     * @return set of vertices that are direct successors of the given vertex
     */
    public HashSet<Integer> getOutNeighborsSet(Integer vertex) {
        return new HashSet<>(super.getOutNeighbors(vertex).keySet());
    }

    /**
     * Gets the set of all incoming neighbors for the specified vertex.
     * 
     * @param vertex the vertex whose incoming neighbors to retrieve
     * @return set of vertices that are direct predecessors of the given vertex
     */
    public HashSet<Integer> getInNeighborsSet(Integer vertex) {
        return new HashSet<>(super.getInNeighbors(vertex).keySet());
    }

}
