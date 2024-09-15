/*
 * This file is part of the Energy Games Solver.
 *
 * Created by Ashwani Anand
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 * This class extends the Graph class and adds a HashMap to store the energy of each vertex.
 * It also adds methods to get the energy of a vertex and modify the energy of a vertex.
 * <p>
 * If numVertices is k, the vertices in the graph are 0, 1, 2, ..., k.
 * Empty graphs are allowed, and numVertices is set to -1 in that case.
 * @see Graph
 */
public class EnergyGameGraph extends GameGraph {


    /**
     * Constructor for the EnergyGameGraph class
     * Creates an empty graph with 0 vertices.
     */
    public EnergyGameGraph() {
        super();
    }


    /**
     * Constructor for the EnergyGameGraph class
     * @param numVertices
     *          the number of vertices in the graph
     * @param ownership
     *          a HashMap with the owner of each vertex
     * Creates an edge free graph with **numVertices + 1** many vertices.
     * Vertex enumeration starts from 0.
     * Returns an IllegalArgumentException if the energy map is not total.
     */
    public EnergyGameGraph(Integer numVertices, HashMap<Integer, Player> ownership) {
        super(numVertices, ownership);
    }

    /**
     * Constructor for the EnergyGameGraph class
     * @param numVertices
     *          the number of vertices in the graph
     * @param ownership
     *          a HashMap with the owner of each vertex
     * @param edges
     *        a list of edges in the graph in the form of a triplet (source, target, weight)
     * Creates a graph with **numVertices + 1** many vertices, and edges given in the list.
     * Vertex enumeration starts from 0.
     * Returns an IllegalArgumentException if the energy map is not total.
     */
    public EnergyGameGraph(Integer numVertices,
                           HashMap<Integer, Player> ownership,
                           ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(numVertices, ownership, edges);
    }

    /**
     * This method returns the energy of an edge.
     * @param u
     *        the source vertex
     * @param v
     *        the target vertex
     * @return the energy of the edge
     */
    public int getEnergy(Integer u, Integer v) {
        return getWeight(u, v);
    }

    /**
     * This method returns the maximum absolute energy in the graph.
     * @return the maximum energy in the graph, denoted by W.
     */
    public int getMaxEnergy() {
        return super.getMaxWeight();
    }

    /**
     * Modifies the energy of an edge.
     * @param u
     *        a vertex in the graph
     * @param v
     *         a vertex in the graph
     * @param e
     *         the new energy of the vertex
     * <br><br>
     * Throws an IllegalArgumentException if the vertex is out of bounds.
     */
    public void modifyEnergy(Integer u, Integer v, Integer e) {
        addEdge(u, v, e);
    }

    /**
     * Returns the graph as a string.
     * @return A string in the .mpg format
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= numVertices; i++) {
            if (outNeighbors.containsKey(i)) {
                sb.append(i).append(" ").append(getOwner(i)).append(" ");
                HashMap<Integer, Integer> neighbors = outNeighbors.get(i);
                for (Map.Entry<Integer, Integer> entry : neighbors.entrySet()) {
                    sb.append(entry.getKey()).append(":").append(entry.getValue()).append(", ");
                }
                // TODO: May remove the last comma and space later
                sb.append(";\n");
            }
        }
        return sb.toString();
    }
}
