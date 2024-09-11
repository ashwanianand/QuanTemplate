/*
 * Strategy
 * 
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/5/24.
 */
 
package com.energygamessolver;

import lombok.Getter;
import org.javatuples.Pair;

import java.util.ArrayList;


/**
 * Strategy
 * <p>
 * This is an abstract class that represents a strategy in a game graph.
 * <p>
 * The class has the following attributes:
 * - numVertices: an Integer representing the number of vertices in the game graph
 * - player: a Player object representing the player for which the strategy is defined
 * - verticesOwnedByPlayer: an ArrayList of Integers representing the vertices owned by the player
 */

@Getter
public abstract class Strategy {
    protected Integer numVertices;
    protected Player player;
    protected ArrayList<Integer> verticesOwnedByPlayer = new ArrayList<>();

    /**
     * Constructor for the Strategy class.
     * @param numVertices an Integer representing the number of vertices in the game graph
     * @param player a Player object representing the player for which the strategy is defined
     * @param verticesOwnedByPlayer an ArrayList of Integers representing the vertices owned by the player
     */
    public Strategy(Integer numVertices, Player player, ArrayList<Integer> verticesOwnedByPlayer) {
        this.numVertices = numVertices;
        this.player = player;
        this.verticesOwnedByPlayer.addAll(verticesOwnedByPlayer);
    }

    /**
     * Abstract method to check if the strategy defines an outgoing edge for every vertex
     */
    public abstract Pair<Boolean, ArrayList<Integer>> isStrategyWellDefined();

}
