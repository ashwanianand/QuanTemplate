/*
 * GeneralizedGameTranslator
 * <p>
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 28/08/2024.
 */

package com.energygamessolver.translator;

import com.energygamessolver.Player;
import com.parser.generated.EpgGrammarBaseVisitor;
import com.parser.generated.EpgGrammarParser;
import com.utils.LoggerUtils;

import java.util.logging.Logger;

public class OwnerTranslator extends EpgGrammarBaseVisitor<Player> {
    private static final Logger logger = Logger.getLogger(OwnerTranslator.class.getName());

    @Override
    public Player visitOwnerType(EpgGrammarParser.OwnerTypeContext ctx) {
        try {
            String owner = ctx.getChild(0).getText();
            if (!owner.equals("MAX") && !owner.equals("MIN")) {
                logger.severe("Illegal owner type at line " + LoggerUtils.getErrorPosition(ctx));
                return null;
            }
            return Player.valueOf(owner);
        } catch (Exception ParseException) {
            logger.severe("Error in parsing owner at line " + LoggerUtils.getErrorPosition(ctx));
            return null;
        }
    }
}
