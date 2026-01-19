/*
 * MultiEnergyGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/21/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.EdgeLabelledGameGraph;
import com.energygamessolver.games.graphs.MultiLabel;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * Represents a multi-dimensional energy game graph where edges have multiple energy values.
 * <p>
 * This is an extension of the energy game where each edge is labeled with a vector of
 * integer energy values rather than a single value. This allows modeling problems with
 * multiple resource constraints that must be satisfied simultaneously. The dimension of
 * the energy vectors is determined by the edge labels.
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 * @see EnergyGameGraph
 * @see EdgeLabelledGameGraph
 * @see MultiLabel
 */
public class MultiEnergyGameGraph extends EdgeLabelledGameGraph<Integer, MultiLabel<Integer>> {
    /**
     * Creates an empty multi-energy game graph with no vertices or edges.
     */
    public MultiEnergyGameGraph() {
        super();
    }

    /**
     * Creates a deep copy of the given multi-energy game graph.
     * 
     * @param graph the multi-energy game graph to copy
     */
    public MultiEnergyGameGraph(MultiEnergyGameGraph graph) {
        super(graph);
    }

    /**
     * Creates a multi-energy game graph with the specified vertices and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param ownership mapping from vertices to their owning players
     */
    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, Player> ownership) {
        super(vertices, ownership);
    }

    /**
     * Creates a multi-energy game graph with the specified vertices, edges, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param outgoingEdges mapping from each vertex to its outgoing edges with multi-dimensional energy labels
     * @param incomingEdges mapping from each vertex to its incoming edges with multi-dimensional energy labels
     * @param ownership mapping from vertices to their owning players
     */
    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> outgoingEdges,
                                HashMap<Integer, HashMap<Integer, MultiLabel<Integer>>> incomingEdges,
                                HashMap<Integer, Player> ownership) {
        super(vertices, outgoingEdges, incomingEdges, ownership);
    }

    /**
     * Creates a multi-energy game graph using a list of edges specified as triplets.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param ownership mapping from vertices to their owning players
     * @param edges list of edges as triplets (source, target, multi-energy)
     */
    public MultiEnergyGameGraph(HashSet<Integer> vertices,
                                HashMap<Integer, Player> ownership,
                                ArrayList<Triplet<Integer, Integer, MultiLabel<Integer>>> edges) {
        super(vertices, ownership, edges);
    }

    /**
     * Gets the energy value at a specific index/dimension for the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @param index the dimension index (0-based) of the energy vector to retrieve
     * @return the integer energy value at the specified index
     */
    public Integer getEnergyAtIndex(Integer source, Integer target, Integer index) {
        return super.getEdgeLabel(source, target).getLabel(index);
    }

    /**
     * Sets the energy value at a specific index/dimension for the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @param energy the integer energy value to set
     * @param index the dimension index (0-based) of the energy vector to modify
     */
    public void setEnergyAtIndex(Integer source, Integer target, Integer energy, Integer index) {
        outgoingEdges.get(source).get(target).setLabel(index, energy);
        incomingEdges.get(target).get(source).setLabel(index, energy);
    }


    /**
     * Finds the maximum absolute energy value at a specific dimension across all edges.
     * This considers the magnitude of energy values regardless of sign for the given dimension.
     * 
     * @param index the dimension index (0-based) to examine
     * @return the maximum absolute energy value at the specified dimension
     */
    public Integer getMaximumAbsoluteEnergyAtIndex(Integer index) {
        int maxAbsoluteEnergy = 0;
        for (Integer vertex : getVertices()) {
            for (Integer outgoingVertex : getOutNeighbors(vertex).keySet()) {
                int energy = getEnergyAtIndex(vertex, outgoingVertex, index);
                if (Math.abs(energy) > maxAbsoluteEnergy) {
                    maxAbsoluteEnergy = Math.abs(energy);
                }
            }
        }
        return maxAbsoluteEnergy;
    }

    /**
     * Gets the dimension of the energy vectors (number of energy components per edge).
     * 
     * @return the number of dimensions in the multi-energy labels, or 0 if no edges exist
     */
    public Integer getDimension() {
        int dimension = 0;
        for (Map.Entry<Integer, HashMap<Integer, MultiLabel<Integer>>> outgoingEntry : outgoingEdges.entrySet()) {
            for (Map.Entry<Integer, MultiLabel<Integer>> edgeEntry : outgoingEntry.getValue().entrySet()) {
                dimension = edgeEntry.getValue().getDimension();
                return dimension;
            }
        }
        return dimension;
    }

}
