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


public class ParityTemplateFinder {
     ParityGameGraph gameGraph;
     Unsafe<Integer> unsafe;
     CoLive<Integer> colive;
     LiveGroup<Integer> liveGroup;

    public ParityTemplateFinder(ParityGameGraph gameGraph) {
        this.gameGraph = gameGraph;
        this.unsafe = new Unsafe<>();
        this.colive = new CoLive<>();
        this.liveGroup = new LiveGroup<>();
    }

}
