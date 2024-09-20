/*
 * LiveGroup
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
public class LiveGroup<VER> {


    private final ArrayList<Group<VER>> liveGroups;

    public LiveGroup() {
        liveGroups = new ArrayList<>();
    }

    public LiveGroup(Group<VER> group) {
        liveGroups = new ArrayList<>();
        liveGroups.add(group);
    }

    public LiveGroup(LiveGroup<VER> liveGroup) {
        liveGroups = new ArrayList<>();
        for (Group<VER> group : liveGroup.getLiveGroups()) {
            addGroup(group);
        }
    }
//
//    public LiveGroup(ArrayList<ArrayList<Pair<VER, VER>>> edgesList) {
//        liveGroups = new ArrayList<>();
//        for (ArrayList<Pair<VER, VER>> edges : edgesList) {
//            addGroup(edges);
//        }
//    }

    public LiveGroup(ArrayList<HashMap<VER, HashSet<VER>>> edgesList) {
        liveGroups = new ArrayList<>();
        for (HashMap<VER, HashSet<VER>> edges : edgesList) {
            addGroup(edges);
        }
    }

    public void addGroup(ArrayList<Pair<VER, VER>> edgesList) {
        Group<VER> group = new Group<>(edgesList);
        liveGroups.add(group);
    }

    public void addGroup(HashMap<VER, HashSet<VER>> edges) {
        Group<VER> group = new Group<>(edges);
        liveGroups.add(group);
    }

    public void addGroup(Group<VER> group) {
        liveGroups.add(group);
    }

    public void removeGroup(Group<VER> group) {
        liveGroups.remove(group);
    }

    public void removeGroup(int index) {
        liveGroups.remove(index);
    }

    public void addEdgeToGroup(int groupIndex, VER source, VER destination) {
        liveGroups.get(groupIndex).addEdge(source, destination);
    }

    public void addEdgeToGroup(Group<VER> group, VER source, VER destination) {
        if (liveGroups.contains(group)) {
            group.addEdge(source, destination);
        }
    }

}
