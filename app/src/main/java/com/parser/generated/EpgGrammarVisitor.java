// Generated from EpgGrammar.g4 by ANTLR 4.13.1
package com.parser.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link EpgGrammarParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface EpgGrammarVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#epgFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEpgFile(EpgGrammarParser.EpgFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#vertices}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertices(EpgGrammarParser.VerticesContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#outgoingEdgesFromVertex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutgoingEdgesFromVertex(EpgGrammarParser.OutgoingEdgesFromVertexContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#priority}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPriority(EpgGrammarParser.PriorityContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#vertex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVertex(EpgGrammarParser.VertexContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#ownerType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOwnerType(EpgGrammarParser.OwnerTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#edge}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEdge(EpgGrammarParser.EdgeContext ctx);
	/**
	 * Visit a parse tree produced by {@link EpgGrammarParser#nextVertex}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNextVertex(EpgGrammarParser.NextVertexContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PositiveInt}
	 * labeled alternative in {@link EpgGrammarParser#weight}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositiveInt(EpgGrammarParser.PositiveIntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NegativeInt}
	 * labeled alternative in {@link EpgGrammarParser#weight}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNegativeInt(EpgGrammarParser.NegativeIntContext ctx);
}