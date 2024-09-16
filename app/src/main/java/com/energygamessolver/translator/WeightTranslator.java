/*
 * GeneralizedGameTranslator
 * <p>
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 28/08/2024.
 */

package com.energygamessolver.translator;

import com.parser.generated.EpgGrammarBaseVisitor;
import com.parser.generated.EpgGrammarParser;
import com.utils.LoggerUtils;

import java.util.logging.Logger;

/**
 * This class is used to translate the weight of the edge.
 * The antlr parser reads a weight which may be positive (labelled as positiveInt) or negative(labelled as negtiveInt).
 * This class returns the weight of the edge.
 */
public class WeightTranslator extends EpgGrammarBaseVisitor<Integer> {

    private static final Logger logger = Logger.getLogger(WeightTranslator.class.getName());

    /**
     * This method is used to visit the positive weight of the edge.
     * @param ctx The context of the positive weight of the edge.
     * @return The positive weight of the edge.
     */
    @Override
    public Integer visitPositiveInt(EpgGrammarParser.PositiveIntContext ctx) {
        try {
            String weight = ctx.getChild(0).getText();
            return Integer.parseInt(weight);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing weight at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }

    /**
     * This method is used to visit the negative weight of the edge.
     * @param ctx The context of the negative weight of the edge.
     * @return The negative weight of the edge.
     * The weight is multiplied by -1 to make it negative.
     */
    @Override
    public Integer visitNegativeInt(EpgGrammarParser.NegativeIntContext ctx) {
        try {
            String negWeight = ctx.getChild(1).getText();
            return Integer.parseInt(negWeight) * -1;
        } catch (Exception ParseException) {
            logger.severe("Error in parsing weight at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
