/*
 * CoLive
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.templates;
import lombok.Getter;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

@Getter
public class CoLive<VER> {
    private final HashMap<VER, HashSet<VER>> coLiveOutgoingEdges;

    public CoLive() {
        coLiveOutgoingEdges = new HashMap<>();
    }

    public CoLive(HashMap<VER, HashSet<VER>> coLiveOutgoingEdges) {
        this.coLiveOutgoingEdges = coLiveOutgoingEdges;
    }

    public CoLive(ArrayList<Pair<VER, VER>> edgesList) {
        coLiveOutgoingEdges = new HashMap<>();
        for (Pair<VER, VER> edge : edgesList) {
            addEdge(edge.getValue0(), edge.getValue1());
        }
    }

    public void addEdge(VER source, VER destination) {
        if (!coLiveOutgoingEdges.containsKey(source)) {
            coLiveOutgoingEdges.put(source, new HashSet<>());
        }
        coLiveOutgoingEdges.get(source).add(destination);
    }

    public HashSet<VER> getOutgoingEdges(VER vertex) {
        return coLiveOutgoingEdges.get(vertex);
    }

    public void removeEdge(VER source, VER destination) {
        if (coLiveOutgoingEdges.containsKey(source)) {
            coLiveOutgoingEdges.get(source).remove(destination);
        }
    }

    public boolean isEmpty() {
        return coLiveOutgoingEdges.keySet().isEmpty();
    }

    public boolean contains(VER source, VER destination) {
        return coLiveOutgoingEdges.containsKey(source) && coLiveOutgoingEdges.get(source).contains(destination);
    }

    public void addAll(CoLive<VER> coLive) {
        for (VER source : coLive.coLiveOutgoingEdges.keySet()) {
            for (VER destination : coLive.coLiveOutgoingEdges.get(source)) {
                addEdge(source, destination);
            }
        }
    }

}
