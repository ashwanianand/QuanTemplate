/*
 * EnergyGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/18/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.EdgeLabelledGameGraph;
import lombok.Builder;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Represents an energy game graph where edges are labeled with integer energy values.
 * <p>
 * An energy game is a two-player game played on a graph where edges have integer weights
 * representing energy changes. The objective is typically to maintain a non-negative energy
 * level throughout a play. This class extends {@link EdgeLabelledGameGraph} with Integer
 * vertices and Integer edge labels (energies).
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 * @see EdgeLabelledGameGraph
 */
public class EnergyGameGraph extends EdgeLabelledGameGraph<Integer, Integer> {
    /**
     * Creates an empty energy game graph with no vertices or edges.
     */
    public EnergyGameGraph() {
        super();
    }

    /**
     * Creates a deep copy of the given energy game graph.
     * 
     * @param graph the energy game graph to copy
     */
    public EnergyGameGraph(EnergyGameGraph graph) {
        super(graph);
    }

    /**
     * Creates an energy game graph with the specified vertices and ownership mapping.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param ownership mapping from vertices to their owning players
     */
    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Player> ownership) {
        super(vertices, ownership);
    }

    /**
     * Creates an energy game graph with the specified vertices, edges, and ownership.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param outgoingEdges mapping from each vertex to its outgoing edges with energy labels
     * @param incomingEdges mapping from each vertex to its incoming edges with energy labels
     * @param ownership mapping from vertices to their owning players
     */
    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, HashMap<Integer, Integer>> outgoingEdges,
                           HashMap<Integer, HashMap<Integer, Integer>> incomingEdges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, outgoingEdges, incomingEdges, ownership);
    }

    /**
     * Creates an energy game graph using a list of edges specified as triplets.
     * This constructor is designed to work with the Lombok builder pattern.
     * 
     * @param vertices the set of vertex identifiers in the graph
     * @param ownership mapping from vertices to their owning players
     * @param edges list of edges as triplets (source, target, energy)
     */
    @Builder(builderMethodName = "builderWithEdgesList")
    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Player> ownership,
                           ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(vertices, ownership, edges);
    }

    /**
     * Gets the energy value associated with the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @return the integer energy value of the edge
     */
    public Integer getEnergy(Integer source, Integer target) {
        return super.getEdgeLabel(source, target);
    }

    /**
     * Sets the energy value for the edge from source to target.
     * 
     * @param source the source vertex of the edge
     * @param target the target vertex of the edge
     * @param energy the integer energy value to assign to the edge
     */
    public void setEnergy(Integer source, Integer target, Integer energy) {
        super.setEdgeLabel(source, target, energy);
    }

    /**
     * Finds the maximum energy value among all edges in the graph.
     * 
     * @return the maximum energy value, or null if the graph has no edges
     */
    public Integer getMaximumEnergy() {
        Integer max = null;
        for (Integer vertex : vertices) {
            for (Integer target : outgoingEdges.get(vertex).keySet()) {
                Integer label = getEdgeLabel(vertex, target);
                if (max == null || label.compareTo(max) > 0) {
                    max = label;
                }
            }
        }
        return max;
    }

    /**
     * Finds the maximum absolute energy value among all edges in the graph.
     * This considers the magnitude of energy values regardless of sign.
     * 
     * @return the maximum absolute energy value across all edges
     */
    public Integer getMaximumAbsoluteEnergy() {
        int maxAbsoluteEnergy = 0;
        for (Integer vertex : vertices) {
            for (Integer target : outgoingEdges.get(vertex).keySet()) {
                int absEnergy = Math.abs(getEnergy(vertex, target));
                if (absEnergy > maxAbsoluteEnergy) {
                    maxAbsoluteEnergy = absEnergy;
                }
            }
        }
        return maxAbsoluteEnergy;
    }
}
