/*
 * GameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;
import lombok.Data;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

@Data
public abstract class GameGraph<VER, VLABEL, ELABEL> {
    public HashSet<VER> vertices;
    public HashMap<VER, VLABEL> vertexLabels;
    public HashMap<VER, HashMap<VER, ELABEL>> outgoingEdges;
    public HashMap<VER, HashMap<VER, ELABEL>> incomingEdges;
    public HashMap<VER, Player> ownership;

    public GameGraph() {
        this.vertices = new HashSet<>();
        this.vertexLabels = new HashMap<>();
        this.outgoingEdges = new HashMap<>();
        this.incomingEdges = new HashMap<>();
        this.ownership = new HashMap<>();
    }

    public GameGraph(HashSet<VER> vertices,
                     HashMap<VER, VLABEL> vertexLabels,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.outgoingEdges = new HashMap<>();
        this.incomingEdges = new HashMap<>();
        this.ownership = new HashMap<>(ownership);
    }

    public GameGraph(HashSet<VER> vertices,
                     HashMap<VER, VLABEL> vertexLabels,
                     HashMap<VER, HashMap<VER, ELABEL>> outgoingEdges,
                     HashMap<VER, HashMap<VER, ELABEL>> incomingEdges,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.outgoingEdges = new HashMap<>(outgoingEdges);
        this.incomingEdges = new HashMap<>(incomingEdges);
        this.ownership = new HashMap<>(ownership);
    }

    public GameGraph(HashSet<VER> vertices,
                     HashMap<VER, VLABEL> vertexLabels,
                     ArrayList<Triplet<VER, VER, ELABEL>> edges,
                     HashMap<VER, Player> ownership) {
        this.vertices = new HashSet<>(vertices);
        this.vertexLabels = new HashMap<>(vertexLabels);
        this.ownership = new HashMap<>(ownership);
        this.outgoingEdges = new HashMap<>();
        this.incomingEdges = new HashMap<>();
        for (VER vertex : vertices) {
            this.outgoingEdges.put(vertex, new HashMap<>());
            this.incomingEdges.put(vertex, new HashMap<>());
        }
        for (Triplet<VER, VER, ELABEL> edge : edges) {
            VER source = edge.getValue0();
            VER target = edge.getValue1();
            ELABEL label = edge.getValue2();
            if (!this.vertices.contains(source) || !this.vertices.contains(target)) {
                throw new IllegalArgumentException("Vertices " + source + " or " + target + " are not valid vertices.");
            }
            if (!this.outgoingEdges.containsKey(source)) {
                this.outgoingEdges.put(source, new HashMap<>());
            }
            if (!this.incomingEdges.containsKey(target)) {
                this.incomingEdges.put(target, new HashMap<>());
            }
            this.outgoingEdges.get(source).put(target, label);
            this.incomingEdges.get(target).put(source, label);
        }
    }

    public GameGraph(GameGraph<VER, VLABEL, ELABEL> graph) {
        this.vertices = new HashSet<>(graph.vertices);
        this.vertexLabels = new HashMap<>(graph.vertexLabels);
        this.outgoingEdges = new HashMap<>(graph.outgoingEdges);
        this.incomingEdges = new HashMap<>(graph.incomingEdges);
        this.ownership = new HashMap<>(graph.ownership);
    }

    public void addVertex(VER vertex,
                          VLABEL label,
                          Player owner) {
        vertices.add(vertex);
        vertexLabels.put(vertex, label);
        ownership.put(vertex, owner);
        outgoingEdges.put(vertex, new HashMap<>());
        incomingEdges.put(vertex, new HashMap<>());
    }

    public void addEdge(VER source,
                        VER target,
                        ELABEL label) {
        outgoingEdges.get(source).put(target, label);
        incomingEdges.get(target).put(source, label);
    }

    public void removeVertex(VER vertex) {
        vertices.remove(vertex);
        vertexLabels.remove(vertex);
        ownership.remove(vertex);
        outgoingEdges.remove(vertex);
        incomingEdges.remove(vertex);
        for (VER v : vertices) {
            outgoingEdges.get(v).remove(vertex);
            incomingEdges.get(v).remove(vertex);
        }
    }

    public void removeEdge(VER source,
                           VER target) {
        outgoingEdges.get(source).remove(target);
        incomingEdges.get(target).remove(source);
    }

    public HashMap<VER, ELABEL> getOutNeighbors(VER vertex) {
        if (vertices.contains(vertex)) {
            return outgoingEdges.get(vertex);
        } else {
            throw new IllegalArgumentException("Vertex " + vertex + " is not a valid vertex.");
        }
    }

    public HashMap<VER, ELABEL> getInNeighbors(VER vertex) {
        if (vertices.contains(vertex)) {
            return incomingEdges.get(vertex);
        } else {
            throw new IllegalArgumentException("Vertex " + vertex + " is not a valid vertex.");
        }
    }

    public VLABEL getVertexLabel(VER vertex) {
        if (vertices.contains(vertex)) {
            return vertexLabels.get(vertex);
        } else {
            throw new IllegalArgumentException("Vertex " + vertex + " is not a valid vertex.");
        }
    }

    public void setVertexLabel(VER vertex, VLABEL label) {
        if (vertices.contains(vertex)) {
            vertexLabels.put(vertex, label);
        } else {
            throw new IllegalArgumentException("Vertex " + vertex + " is not a valid vertex.");
        }
    }

    public void setEdgeLabel(VER source, VER target, ELABEL label) {
        if (vertices.contains(source) && vertices.contains(target)) {
            outgoingEdges.get(source).put(target, label);
            incomingEdges.get(target).put(source, label);
        } else {
            throw new IllegalArgumentException("Vertices " + source + " or " + target + " are not valid vertices.");
        }
    }

    public ELABEL getEdgeLabel(VER source, VER target) {
        if (vertices.contains(source) && vertices.contains(target)) {
            return outgoingEdges.get(source).get(target);
        } else {
            throw new IllegalArgumentException("Vertices " + source + " or " + target + " are not valid vertices.");
        }
    }

    public Player getOwner(VER vertex) {
        if (vertices.contains(vertex)) {
            return ownership.get(vertex);
        } else {
            throw new IllegalArgumentException("Vertex " + vertex + " is not a valid vertex.");
        }
    }

    public HashSet<VER> getVerticesOwnedBy(Player player) {
        HashSet<VER> verticesOwnedByPlayer = new HashSet<>();
        for (VER vertex : vertices) {
            if (ownership.get(vertex) == player) {
                verticesOwnedByPlayer.add(vertex);
            }
        }
        return verticesOwnedByPlayer;
    }





}
