/**
 * EnergyGameTranslator
 * <p>
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 28/08/2024.
 */

package com.energygamessolver.translator;

import com.energygamessolver.EnergyGameGraph;
import com.energygamessolver.Player;
import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarLexer;
import com.parser.generated.MpgGrammarParser;
import com.utils.GraphsUtils;
import com.utils.LoggerUtils;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Logger;

public class EnergyGameTranslator extends MpgGrammarBaseVisitor<EnergyGameGraph> {

    private HashMap<Integer, Player> ownership = new HashMap<>();
    private ArrayList<Triplet<Integer, Integer, Integer>> edges = new ArrayList<>();

    private int numVertices = 0;

    private static final Logger logger = Logger.getLogger(EnergyGameTranslator.class.getName());

    public EnergyGameGraph translateEnergyGame(CharStream input) {
        MpgGrammarLexer lexer = new MpgGrammarLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        MpgGrammarParser parser = new MpgGrammarParser(tokens);
        return visitMpgFile(parser.mpgFile());
    }

    @Override
    public EnergyGameGraph visitMpgFile(MpgGrammarParser.MpgFileContext ctx) {

        if (ctx.getChildCount() - 1 == 0) {
            logger.severe("The input file is empty.");
            return (new EnergyGameGraph(0, ownership));
        }
        try {
            MpgGrammarParser.VerticesContext vertices = (MpgGrammarParser.VerticesContext) ctx.getChild(0);
            numVertices = Integer.parseInt(vertices.INT().getText());

        } catch (Exception ParseException) {
            logger.severe("Error in parsing total number of vertices at line "
                    + LoggerUtils.getErrorPosition(ctx));
            return null;
        }

        for (int i = 1; i < ctx.getChildCount() - 1; i++) {
            try {
                MpgGrammarParser.EdgesContext edgesCtx = (MpgGrammarParser.EdgesContext) ctx.getChild(i);
                Triplet<Integer, Player, ArrayList<Pair<Integer, Integer>>> edge = new EdgesTranslator(numVertices)
                        .visitEdges(edgesCtx);
                ownership.put(edge.getValue0(), edge.getValue1());
                for (Pair<Integer, Integer> edgePair : edge.getValue2()) {
                    edges.add(new Triplet<>(edge.getValue0(), edgePair.getValue0(), edgePair.getValue1()));
                }
            } catch (Exception ParseException) {
                logger.severe("Error in parsing outgoing edges at line " + LoggerUtils.getErrorPosition(ctx));
                return null;
            }
        }

        Pair<Boolean, Integer> isTotal = GraphsUtils.isMapTotal(numVertices, ownership);
        if (isTotal.getValue0()) {
            return new EnergyGameGraph(numVertices, ownership, edges);
        } else {
            logger.severe("The ownership map is not total. Ensure that all vertices have an owner. " +
                    "Ownership information missing for vertex " + isTotal.getValue1());
            return null;
        }

    }
}
