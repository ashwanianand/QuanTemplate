/*
 * ParityTemplateFinder
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/20/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.games.ParityGameGraph;
import com.energygamessolver.templates.CoLive;
import com.energygamessolver.templates.LiveGroup;
import com.energygamessolver.templates.Unsafe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ParityTemplateFinder {
     ParityGameGraph gameGraph;
     Unsafe<Integer> unsafe;
     CoLive<Integer> colive;
     LiveGroup<Integer> liveGroup;

    // Load the shared C++ library
    static {
        System.loadLibrary("templateJNI"); // Name of the compiled C++ shared library
    }

    // Native method to call the C++ function
    public native void findStrategyTemplate(
            HashMap<Integer, HashSet<Integer>> unsafeEdges,
            HashMap<Integer, HashSet<Integer>> coliveEdgeSet,
            ArrayList<HashMap<Integer, HashSet<Integer>>> liveGroupSet);

    public ParityTemplateFinder(ParityGameGraph gameGraph) {
        this.gameGraph = gameGraph;
        this.unsafe = new Unsafe<>();
        this.colive = new CoLive<>();
        this.liveGroup = new LiveGroup<>();
    }

    public void findStrategyTemplate() {
        HashMap<Integer, HashSet<Integer>> unsafeEdges = unsafe.getUnsafeOutgoingEdges();
        HashMap<Integer, HashSet<Integer>> coliveEdgeSet = colive.getCoLiveOutgoingEdges();
        ArrayList<HashMap<Integer, HashSet<Integer>>> liveGroupSet = new ArrayList<>();
        findStrategyTemplate(unsafeEdges, coliveEdgeSet, liveGroupSet);
        liveGroup = new LiveGroup<>(liveGroupSet);
    }
}
