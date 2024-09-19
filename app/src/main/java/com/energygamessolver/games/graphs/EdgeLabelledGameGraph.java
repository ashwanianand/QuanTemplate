/*
 * EdgeLabelledGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import com.energygamessolver.Player;
import lombok.extern.java.Log;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

@Log
public class EdgeLabelledGameGraph<VER, ELABEL extends Comparable<ELABEL>> extends GameGraph<VER, Void, ELABEL> {

    public EdgeLabelledGameGraph() {
        super();
    }

    public EdgeLabelledGameGraph(EdgeLabelledGameGraph<VER, ELABEL> graph) {
        super(graph);
    }

    public EdgeLabelledGameGraph(HashSet<VER> vertices,
                                   HashMap<VER, Player> ownership) {
        super(vertices, new HashMap<>(), ownership);
    }

    public EdgeLabelledGameGraph(HashSet<VER> vertices,
                                   HashMap<VER, HashMap<VER, ELABEL>> outgoingEdges,
                                   HashMap<VER, HashMap<VER, ELABEL>> incomingEdges,
                                   HashMap<VER, Player> ownership) {
        super(vertices, new HashMap<>(), outgoingEdges, incomingEdges, ownership);
    }

    public EdgeLabelledGameGraph(HashSet<VER> vertices,
                                 HashMap<VER, Player> ownership,
                                 ArrayList<Triplet<VER, VER, ELABEL>> edges) {
        super(vertices, new HashMap<>(), edges, ownership);
    }



    public void addVertex(VER vertex, Player owner) {
        addVertex(vertex, null, owner);
    }

    public Void getVertexLabel(VER vertex) {
        log.warning("Vertex labels are not supported in this graph");
        return null;
    }

    public ELABEL getEdgeLabel(VER source, VER target) {
        return outgoingEdges.get(source).get(target);
    }

    public void setEdgeLabel(VER source, VER target, ELABEL label) {
        outgoingEdges.get(source).put(target, label);
        incomingEdges.get(target).put(source, label);
    }

    public ELABEL getMaximumEdgeLabel() {
        ELABEL max = null;
        for (VER vertex : vertices) {
            for (VER target : outgoingEdges.get(vertex).keySet()) {
                ELABEL label = getEdgeLabel(vertex, target);
                if (max == null || label.compareTo(max) > 0) {
                    max = label;
                }
            }
        }
        return max;
    }


}
