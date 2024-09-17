/*
 * This file is a part of the energy-games-solver project
 *
 * Created by Ashwani Anand
 */

package com.energygamessolver.games;

import lombok.Getter;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


/**
 * @see GameGraph
 * This class is used to represent a directed and weighted graph.
 * The vertices are represented by integers, max of which is numVertices.
 * Then the out-neighbors and in-neighbors of each vertex are stored in a HashMap,
 * where the key is the vertex and the value is a set of pairs of
 * the neighbor and the weight of the edge.
 * <p>
 * If numVertices is k, the vertices in the graph are 0, 1, 2, ..., k.
 * Empty graphs are allowed, and numVertices is set to -1 in that case.
 */

public abstract class GeneralizedGraph {
    @Getter
    protected Integer numVertices; // number of vertices in the graph
    private Integer numEnergy;
    private Integer numParity;
    protected final HashMap<Integer, HashMap<Integer, MultiLabel>> outNeighbors; // out neighbors of each vertex,
                                                                                // with the weight of the edge
    protected final HashMap<Integer, HashMap<Integer, MultiLabel>> inNeighbors; // in neighbors of each vertex
                                                                                // with the weight of the edge
    protected HashSet<Integer> removedVertices;

    /**
     * Constructor for the Graph class
     * Creates an empty graph with 0 vertices.
     */
    protected GeneralizedGraph() {
        this.numVertices = -1;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
        this.removedVertices = new HashSet<>();
        numEnergy = 0;
        numParity = 0;
    }

    protected GeneralizedGraph(GeneralizedGraph generalizedGraph) {
        this.numVertices = generalizedGraph.numVertices;
        this.numEnergy = generalizedGraph.numEnergy;
        this.numParity = generalizedGraph.numParity;
        this.outNeighbors = new HashMap<>(generalizedGraph.outNeighbors);
        this.inNeighbors = new HashMap<>(generalizedGraph.inNeighbors);
        this.removedVertices = new HashSet<>(generalizedGraph.removedVertices);
    }


    /**
     * Constructor for the Graph class
     * @param numVertices
     *          the number of vertices in the graph
     * Creates an edge free graph with **numVertices + 1** many vertices.
     * Vertex enumeration starts from 0.
     */
    protected GeneralizedGraph(Integer numVertices) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        numEnergy = 0;
        numParity = 0;
        this.numVertices = numVertices;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
        this.removedVertices = new HashSet<>();
    }

    /**
     * Constructor for the Graph class
     * @param numVertices
     *          the number of vertices in the graph
     * @param edges
     *          a list of edges in the graph in the form of a triplet (source, target, weight)
     * Creates a graph with **numVertices + 1** many vertices and the edges given in the list.
     * Vertex enumeration starts from 0.
     */
    protected GeneralizedGraph(Integer numVertices,
                               Integer numEnergy,
                               Integer numParity,
                               ArrayList<Triplet<Integer, Integer, MultiLabel>> edges) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        this.numVertices = numVertices;
        this.numEnergy = numEnergy;
        this.numParity = numParity;
        this.removedVertices = new HashSet<>();
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
        // Ensure that the outNeighbors and inNeighbors are initialized for all vertices
        for (int i = 0; i <= numVertices; i++) {
            outNeighbors.put(i, new HashMap<>());
            inNeighbors.put(i, new HashMap<>());
        }
        for (Triplet<Integer, Integer, MultiLabel> edge : edges) {
            addEdge(edge.getValue0(), edge.getValue1(), edge.getValue2());
        }
    }

    /**
     * Adds a vertex to the graph
     */
    public void addVertex() {
        numVertices++;
        outNeighbors.put(numVertices, new HashMap<>());
        inNeighbors.put(numVertices, new HashMap<>());
    }

    /**
     * Adds an edge to the graph
     * @param u
     *          the source vertex
     * @param v
     *          the destination vertex
     * @param w
     *          the weight of the edge
     * <br><br>
     * Throws an IllegalArgumentException if the source or destination vertex is out of bounds.
     */
    public void addEdge(Integer u, Integer v, MultiLabel w) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
            
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (w.size() != numEnergy + numParity) {
                throw new IllegalArgumentException("The label is not of the correct size");
            }

            if (!outNeighbors.containsKey(u)) {
                outNeighbors.put(u, new HashMap<>(Map.of(v, w)));
            } else {
                HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(u);
                neighbors.put(v, w);
                outNeighbors.put(u, neighbors);
            }

            if (!inNeighbors.containsKey(v)) {
                inNeighbors.put(v, new HashMap<>(Map.of(u, w)));
            } else {
                HashMap<Integer, MultiLabel> neighbors = inNeighbors.get(v);
                neighbors.put(u,w);
                inNeighbors.put(v, neighbors);
            }
        }
    }

    public void deleteEdge(Integer u, Integer v) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (outNeighbors.containsKey(u)) {
                HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(u);
                if (neighbors.containsKey(v)) {
                    neighbors.remove(v);
                    outNeighbors.put(u, neighbors);
                }
            }
            if (inNeighbors.containsKey(v)) {
                HashMap<Integer, MultiLabel> neighbors = inNeighbors.get(v);
                if (neighbors.containsKey(u)) {
                    neighbors.remove(u);
                    inNeighbors.put(v, neighbors);
                }
            }
        }
    }

    public void deleteVertex(Integer u) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else {
            removedVertices.add(u);
            if (outNeighbors.containsKey(u)) {
                for (Map.Entry<Integer, MultiLabel> entry : outNeighbors.get(u).entrySet()) {
                    Integer v = entry.getKey();
                    HashMap<Integer, MultiLabel> neighbors = inNeighbors.get(v);
                    neighbors.remove(u);
                    inNeighbors.put(v, neighbors);
                }
                outNeighbors.remove(u);
            }
            if (inNeighbors.containsKey(u)) {
                for (Map.Entry<Integer, MultiLabel> entry : inNeighbors.get(u).entrySet()) {
                    Integer v = entry.getKey();
                    HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(v);
                    neighbors.remove(u);
                    outNeighbors.put(v, neighbors);
                }
                inNeighbors.remove(u);
            }
        }
    }


    /**
     * Returns the out neighbors of a vertex
     * @param u
     *      the source vertex
     * @return a HashMap with the out neighbors of the vertex
     */
    public HashMap<Integer, MultiLabel> getOutNeighbors(Integer u) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else {
            if (outNeighbors.containsKey(u)) {
                return outNeighbors.get(u);
            } else {
                throw new IllegalArgumentException("Vertex u has no out neighbors");
            }
        }
    }

    /**
     * Returns the in neighbors of a vertex
     * @param u
     *      the target vertex
     * @return a HashMap with the in neighbors of the vertex
     */
    public HashMap<Integer, MultiLabel> getInNeighbors(Integer u) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else {
            if (inNeighbors.containsKey(u)) {
                return inNeighbors.get(u);
            } else {
                throw new IllegalArgumentException("Vertex u has no in neighbors");
            }
        }
    }

    /**
     * Returns a weight of the edge between two vertices
     * @param u
     *        the source vertex
     * @param v
     *       the destination vertex
     * @return the weight of the edge
     * <br><br>
     * Throws an IllegalArgumentException if the source or destination vertex is out of bounds.
     * Throws an IllegalArgumentException if the source vertex has no out neighbors.
     * Throws an IllegalArgumentException if the source vertex has no edge to the destination vertex.
     */
    public MultiLabel getLabels(Integer u, Integer v) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (!outNeighbors.containsKey(u)) {
                throw new IllegalArgumentException("Vertex u has no out neighbors");
            } else {
                HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(u);
                if (neighbors.containsKey(v)) {
                    return neighbors.get(v);
                } else {
                    throw new IllegalArgumentException("Vertex u has no edge to v");
                }
            }
        }
    }

    public void addEnergy() {
        numEnergy++;
        //TODO: finish this to add another energy coordinate to the labels
    }

    public void addParity() {
        numParity++;
        //TODO: finish this
    }

    /**
     * toString method to print the graph
     * @return a string representation of the graph
     * The string representation is in the form of:
     * u -> v (w) v (w) ...
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= numVertices; i++) {
            if (outNeighbors.containsKey(i)) {
                sb.append(i).append(" -> ");
                sb.append(edgesFromVertex(i));
            }
        }
        return sb.toString();
    }

    public StringBuilder edgesFromVertex(Integer i) {
        StringBuilder sb = new StringBuilder();
        HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(i);
        for (Map.Entry<Integer, MultiLabel> entry : neighbors.entrySet()) {
            sb.append(entry.getKey()).append(":").append(entry.getValue()).append(", ");
        }
        // TODO: May remove the last comma and space later
        sb.append(";\n");
        return sb;
    }

    public Integer getMaxLabel(int i) {
        int max = 0;
        for (int j = 0; j <= numVertices; j++) {
            if (outNeighbors.containsKey(j)) {
                HashMap<Integer, MultiLabel> neighbors = outNeighbors.get(j);
                for (Map.Entry<Integer, MultiLabel> entry : neighbors.entrySet()) {
                    if (entry.getValue().getLabel(i) > max) {
                        max = entry.getValue().getLabel(i);
                    }
                }
            }
        }
        return max;
    }
}
