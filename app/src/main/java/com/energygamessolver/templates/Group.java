/*
 * Group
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
public class Group<VER> {
    private final HashMap<VER, HashSet<VER>> groupOutgoingEdges;

    public Group() {
        groupOutgoingEdges = new HashMap<>();
    }

    public Group(HashMap<VER, HashSet<VER>> groupOutgoingEdges) {
        this.groupOutgoingEdges = groupOutgoingEdges;
    }

    public Group(ArrayList<Pair<VER, VER>> edgesList) {
        groupOutgoingEdges = new HashMap<>();
        for (Pair<VER, VER> edge : edgesList) {
            addEdge(edge.getValue0(), edge.getValue1());
        }
    }

    public void addEdge(VER source, VER destination) {
        if (!groupOutgoingEdges.containsKey(source)) {
            groupOutgoingEdges.put(source, new HashSet<>());
        }
        groupOutgoingEdges.get(source).add(destination);
    }

    public HashSet<VER> getOutgoingEdges(VER vertex) {
        return groupOutgoingEdges.get(vertex);
    }
}
