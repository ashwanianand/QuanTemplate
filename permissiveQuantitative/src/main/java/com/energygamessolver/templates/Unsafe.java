/*
 * Unsafe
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
public class Unsafe<VER> {
    private final HashMap<VER, HashSet<VER>> unsafeOutgoingEdges;

    public Unsafe() {
        unsafeOutgoingEdges = new HashMap<>();
    }

    public Unsafe(HashMap<VER, HashSet<VER>> unsafeOutgoingEdges) {
        this.unsafeOutgoingEdges = unsafeOutgoingEdges;
    }

    public Unsafe(ArrayList<Pair<VER, VER>> edgesList) {
        unsafeOutgoingEdges = new HashMap<>();
        for (Pair<VER, VER> edge : edgesList) {
            addEdge(edge.getValue0(), edge.getValue1());
        }
    }

    public void addEdge(VER source, VER destination) {
        if (!unsafeOutgoingEdges.containsKey(source)) {
            unsafeOutgoingEdges.put(source, new HashSet<>());
        }
        unsafeOutgoingEdges.get(source).add(destination);
    }

    public HashSet<VER> getOutgoingEdges(VER vertex) {
        return unsafeOutgoingEdges.get(vertex);
    }

    public void removeEdge(VER source, VER destination) {
        if (unsafeOutgoingEdges.containsKey(source)) {
            unsafeOutgoingEdges.get(source).remove(destination);
        }
    }

    public boolean isEmpty() {
        return unsafeOutgoingEdges.keySet().isEmpty();
    }

    public boolean contains(VER source, VER destination) {
        return unsafeOutgoingEdges.containsKey(source) && unsafeOutgoingEdges.get(source).contains(destination);
    }

    public void addAll(Unsafe<VER> unsafe) {
        for (VER source : unsafe.getUnsafeOutgoingEdges().keySet()) {
            for (VER destination : unsafe.getUnsafeOutgoingEdges().get(source)) {
                addEdge(source, destination);
            }
        }
    }


}
