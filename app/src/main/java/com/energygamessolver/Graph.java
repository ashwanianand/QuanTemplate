/*
 * This file is a part of the energy-games-solver project
 *
 * Created by Ashwani Anand
 */

package com.energygamessolver;

import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 * @see GameGraph
 * This class is used to represent a game graph
 * The vertices are represented by integers, max of which is numVertices.
 * Then the out-neighbors and in-neighbors of each vertex are stored in a HashMap,
 * where the key is the vertex and the value is a set of pairs of 
 * the neighbor and the weight of the edge.
 * <p>
 * If numVertices is k, the vertices in the graph are 0, 1, 2, ..., k.
 * Empty graphs are allowed, and numVertices is set to -1 in that case.
 */
public abstract class Graph {
    protected int numVertices; // number of vertices in the graph
    protected HashMap<Integer, HashMap<Integer, Integer>> outNeighbors; // out neighbors of each vertex,
                                                                                // with the weight of the edge
    protected HashMap<Integer, HashMap<Integer, Integer>> inNeighbors; // in neighbors of each vertex
                                                                                // with the weight of the edge

    /**
     * Constructor for the Graph class
     * Creates an empty graph with 0 vertices.
     */
    protected Graph() {
        this.numVertices = -1;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
    }


    /**
     * Constructor for the Graph class
     * @param numVertices
     *          the number of vertices in the graph
     * Creates an edge free graph with **numVertices + 1** many vertices.
     * Vertex enumeration starts from 0.
     */
    protected Graph(int numVertices) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        this.numVertices = numVertices;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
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
    protected Graph(int numVertices, ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        this.numVertices = numVertices;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
        for (Triplet<Integer, Integer, Integer> edge : edges) {
            addEdge(edge.getValue0(), edge.getValue1(), edge.getValue2());
        }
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
    public void addEdge(int u, int v, int w) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
            
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (!outNeighbors.containsKey(u)) {
                outNeighbors.put(u, new HashMap<>(Map.of(v, w)));
            } else {
                HashMap<Integer, Integer> neighbors = outNeighbors.get(u);
                neighbors.put(v,w);
                outNeighbors.put(u, neighbors);
            }

            if (!inNeighbors.containsKey(v)) {
                inNeighbors.put(v, new HashMap<>(Map.of(u, w)));
            } else {
                HashMap<Integer, Integer> neighbors = inNeighbors.get(v);
                neighbors.put(u,w);
                inNeighbors.put(v, neighbors);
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
    public int getWeight(int u, int v) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (!outNeighbors.containsKey(u)) {
                throw new IllegalArgumentException("Vertex u has no out neighbors");
            } else {
                HashMap<Integer, Integer> neighbors = outNeighbors.get(u);
                if (neighbors.containsKey(v)) {
                    return neighbors.get(v);
                } else {
                    throw new IllegalArgumentException("Vertex u has no edge to v");
                }
            }
        }
    }

    /**
     * Empty finalizer to prevent finalizer attacks on the constructor as they might throw exceptions
     * and may lead to partial construction of the object. This partial construction may lead to undefined behavior,
     * if it is finalized by a subclass.
     * <br><br>
     * TODO: May remove it later.
     */
    @Override
    protected final void finalize() throws Throwable {
        // No finalization required
    }
}
