package com.energygamessolver.translator;

import com.parser.generated.MpgGrammarBaseVisitor;
import com.parser.generated.MpgGrammarParser;
import com.utils.LoggerUtils;

import java.util.logging.Logger;

public class WeightTranslator extends MpgGrammarBaseVisitor<Integer> {

    private static final Logger logger = Logger.getLogger(WeightTranslator.class.getName());

    @Override
    public Integer visitPositiveInt(MpgGrammarParser.PositiveIntContext ctx) {
        try {
            String weight = ctx.getChild(0).getText();
            return Integer.parseInt(weight);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing weight at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }

    @Override
    public Integer visitNegativeInt(MpgGrammarParser.NegativeIntContext ctx) {
        try {
            String negWeight = ctx.getChild(1).getText();
            return Integer.parseInt(negWeight) * -1;
        } catch (Exception ParseException) {
            logger.severe("Error in parsing weight at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
