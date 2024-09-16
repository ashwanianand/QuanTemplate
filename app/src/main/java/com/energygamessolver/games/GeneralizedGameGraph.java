/*
 * This file is part of the Energy Games Solver.
 *
 * Created by Ashwani Anand
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.utils.GraphsUtils.isMapTotal;


/**
 * This class extends the Graph class and adds a HashMap to store the energy of each vertex.
 * It also adds methods to get the energy of a vertex and modify the energy of a vertex.
 * <p>
 * If numVertices is k, the vertices in the graph are 0, 1, 2, ..., k.
 * Empty graphs are allowed, and numVertices is set to -1 in that case.
 * @see Graph
 */
public class GeneralizedGameGraph extends GeneralizedGraph {
    private final HashMap<Integer, Player> ownership;
    private Integer numEnergy;
    private Integer numParity;



    /**
     * Constructor for the EnergyGameGraph class
     * Creates an empty graph with 0 vertices.
     */
    public GeneralizedGameGraph() {
        super();
        ownership = new HashMap<>();
        numEnergy = 0;
        numParity = 0;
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
    public GeneralizedGameGraph(Integer numVertices, HashMap<Integer, Player> ownership) {
        super(numVertices);
        numEnergy = 0;
        numParity = 0;
        Pair<Boolean, Integer> isTotal = isMapTotal(numVertices, ownership);
        if (!isTotal.getValue0() && numVertices != 0) {
            throw new IllegalArgumentException("Ownership map is not total. Ensure that all vertices have an owner. " +
                    "Ownership information missing for vertex " + isTotal.getValue1());
        } else {
            this.ownership = new HashMap<>(ownership);
        }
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
    public GeneralizedGameGraph(Integer numVertices,
                                HashMap<Integer, Player> ownership,
                                Integer numEnergy,
                                Integer numParity,
                                ArrayList<Triplet<Integer, Integer, MultiLabel>> edges) {
        super(numVertices, edges);
        this.numEnergy = numEnergy;
        this.numParity = numParity;
        Pair<Boolean, Integer> isTotal = isMapTotal(numVertices, ownership);
        if (!isTotal.getValue0()) {
            throw new IllegalArgumentException("Ownership map is not total. Ensure that all vertices have an owner. " +
                    "Ownership information missing for vertex " + isTotal.getValue1());
        } else {
            this.ownership = new HashMap<>(ownership);
        }
    }

    /**
     * Returns the vertices owned by a player.
     * @param player
     *         the player
     * @return an ArrayList of vertices owned by the player
     */
    public ArrayList<Integer> getVerticesOwnedByPlayer(Player player) {
        ArrayList<Integer> verticesOwnedByPlayer = new ArrayList<>();
        ownership.forEach((vertex, owner) -> {
            if (owner.equals(player)) {
                verticesOwnedByPlayer.add(vertex);
            }
        });
        return verticesOwnedByPlayer;
    }

    /**
     * Returns the owner of a vertex.
     * @param v
     *         a vertex in the graph
     * @return the owner of the vertex
     * <br><br>
     * Throws an IllegalArgumentException if the vertex is out of bounds.
     */
    public Player getOwner(Integer v) {
        if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            return ownership.get(v);
        }
    }

    public void addVertex(Player p) {
        super.addVertex();
        ownership.put(numVertices, p);
    }

    public void addEnergy() {
        numEnergy++;
        //TODO: finish this
    }

    public void addParity() {
        numParity++;
        //TODO: finish this
    }

    /**
     * This method returns the energy of an edge.
     * @param u
     *        the source vertex
     * @param v
     *        the target vertex
     * @return the energy of the edge
     */
    public MultiLabel getLabels(Integer u, Integer v) {
        return super.getLabels(u, v);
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
    public void modifyLabel(Integer u, Integer v, MultiLabel e) {
        addEdge(u, v, e);
    }

    public EnergyGameGraph getEnergyGameGraph(int index) {
        ArrayList<Triplet<Integer, Integer, Integer>> edges = new ArrayList<>();
        for (Map.Entry<Integer, HashMap<Integer, MultiLabel>> entry : outNeighbors.entrySet()) {
            for (Map.Entry<Integer, MultiLabel> edge : entry.getValue().entrySet()) {
                edges.add(new Triplet<>(entry.getKey(), edge.getKey(), edge.getValue().getLabel(index)));
            }
        }
        return new EnergyGameGraph(numVertices, ownership, edges);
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
                HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(i);
                for (Map.Entry<Integer, MultiLabel> entry : neighbors.entrySet()) {
                    // if it is the last entry, do not add a comma and space
                    sb.append(entry.getKey()).append(":").append(entry.getValue()).append(", ");
                }
                // TODO: May remove the last comma and space later
                sb.append(";\n");
            }
        }
        return sb.toString();
    }
}
