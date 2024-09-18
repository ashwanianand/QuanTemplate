/*
 * PriorityTranslator
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/18/24.
 */

package com.energygamessolver.translator;

import com.parser.generated.EpgGrammarBaseVisitor;
import com.parser.generated.EpgGrammarParser;
import com.utils.LoggerUtils;
import lombok.extern.java.Log;

@Log
public class PriorityTranslator extends EpgGrammarBaseVisitor<Integer> {

    @Override
    public Integer visitPriority(EpgGrammarParser.PriorityContext ctx) {
        try {
            String priority = ctx.getChild(0).getText();
            if (Integer.parseInt(priority) < 0) {
                log.severe("Priority cannot be negative at line " + LoggerUtils.getErrorPosition(ctx));
                return null;
            } else {
                return Integer.parseInt(priority);
            }
        } catch (Exception ParseException) {
            log.severe("Error in parsing priority at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
