/*
 * Parity
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/19/24.
 */

package com.energygamessolver.templates;

import lombok.Getter;

@Getter
public class Parity<VER> {

    private Unsafe<VER> unsafe;
    private CoLive<VER> coLive;
    private LiveGroup<VER> liveGroup;

    public Parity() {
        unsafe = new Unsafe<>();
        coLive = new CoLive<>();
        liveGroup = new LiveGroup<>();
    }

    public Parity(Unsafe<VER> unsafe, CoLive<VER> coLive, LiveGroup<VER> liveGroup) {
        this.unsafe = unsafe;
        this.coLive = coLive;
        this.liveGroup = liveGroup;
    }

    public Parity(Parity<VER> parity) {
        this.unsafe = new Unsafe<>(parity.getUnsafe().getUnsafeOutgoingEdges());
        this.coLive = new CoLive<>(parity.getCoLive().getCoLiveOutgoingEdges());
        this.liveGroup = new LiveGroup<>(parity.getLiveGroup());
    }

    public void addUnsafeEdge(VER source, VER destination) {
        unsafe.addEdge(source, destination);
    }

    public void addCoLiveEdge(VER source, VER destination) {
        coLive.addEdge(source, destination);
    }

    public void addGroupLive(Group<VER> group) {
        liveGroup.addGroup(group);
    }

    public void addEdgeToGroup(int groupIndex, VER source, VER destination) {
        liveGroup.addEdgeToGroup(groupIndex, source, destination);
    }

    public void addEdgeToGroup(Group<VER> group, VER source, VER destination) {
        liveGroup.addEdgeToGroup(group, source, destination);
    }

    public void removeGroup(int index) {
        liveGroup.removeGroup(index);
    }

    public void removeGroup(Group<VER> group) {
        liveGroup.removeGroup(group);
    }

    public void removeUnsafeEdge(VER source, VER destination) {
        unsafe.removeEdge(source, destination);
    }

    public void removeCoLiveEdge(VER source, VER destination) {
        coLive.removeEdge(source, destination);
    }

}
