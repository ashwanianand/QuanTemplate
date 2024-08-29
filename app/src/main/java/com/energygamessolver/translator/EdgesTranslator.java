package com.energygamessolver.translator;

import com.energygamessolver.Player;
import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarParser;
import com.utils.LoggerUtils;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.logging.Logger;

public class EdgesTranslator
        extends MpgGrammarBaseVisitor<Triplet<Integer, Player, ArrayList<Pair<Integer, Integer>>>> {

    private ArrayList<Pair<Integer, Integer>> edges = new ArrayList<>();

    private static final Logger logger = Logger.getLogger(EdgesTranslator.class.getName());

    private final Integer totalVertices;

    public EdgesTranslator(Integer totalVertices) {
        this.totalVertices = totalVertices;
    }

    @Override
    public Triplet<Integer, Player, ArrayList<Pair<Integer, Integer>>> visitEdges(MpgGrammarParser.EdgesContext ctx) {
        Integer source;
        Player owner;

        try {
            source = new VertexTranslator().visitVertex(ctx.vertex());
            if (source < 0 || source > totalVertices) {
                logger.severe("Source vertex is out of range at line " + LoggerUtils.getErrorPosition(ctx));
                return new Triplet<>(-1, null, null);
            }
        } catch (Exception ParseException) {
            logger.severe("Error in parsing the source vertex at line " + LoggerUtils.getErrorPosition(ctx));
            return new Triplet<>(-1, null, null);
        }

        try {
            owner = new OwnerTranslator().visitOwnerType(ctx.ownerType());
        } catch (Exception ParseException) {
            logger.severe("Error in parsing the owner at line " + LoggerUtils.getErrorPosition(ctx));
            return new Triplet<>(-1, null, null);
        }

        ctx.outgoingEdges.forEach(edge -> {
            try {
                Pair<Integer, Integer> edgePairs = new EdgeTranslator().visitEdge(edge);
                if (edgePairs.getValue0() < 0 || edgePairs.getValue0() > totalVertices) {
                    logger.severe("Target vertex is out of range at line " + LoggerUtils.getErrorPosition(edge));
                }
                edges.add(new Pair<>(edgePairs.getValue0(), edgePairs.getValue1()));
            } catch (Exception ParseException) {
                logger.severe("Error in parsing the outgoing edge at line " + LoggerUtils.getErrorPosition(edge));
            }
        });

        return new Triplet<>(source, owner, edges);
    }
}
