// Generated from MpgGrammar.g4 by ANTLR 4.13.1
package com.parser.generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class MpgGrammarParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, WS=7, NEWLINE=8, INT=9;
	public static final int
		RULE_mpgFile = 0, RULE_vertices = 1, RULE_edges = 2, RULE_vertex = 3, 
		RULE_ownerType = 4, RULE_edge = 5, RULE_nextVertex = 6, RULE_weight = 7;
	private static String[] makeRuleNames() {
		return new String[] {
			"mpgFile", "vertices", "edges", "vertex", "ownerType", "edge", "nextVertex", 
			"weight"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "','", "'MIN'", "'MAX'", "':'", "'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, "WS", "NEWLINE", "INT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "MpgGrammar.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public MpgGrammarParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MpgFileContext extends ParserRuleContext {
		public VerticesContext totalVertices;
		public EdgesContext edges;
		public List<EdgesContext> edgesList = new ArrayList<EdgesContext>();
		public TerminalNode EOF() { return getToken(MpgGrammarParser.EOF, 0); }
		public VerticesContext vertices() {
			return getRuleContext(VerticesContext.class,0);
		}
		public List<EdgesContext> edges() {
			return getRuleContexts(EdgesContext.class);
		}
		public EdgesContext edges(int i) {
			return getRuleContext(EdgesContext.class,i);
		}
		public MpgFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mpgFile; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitMpgFile(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MpgFileContext mpgFile() throws RecognitionException {
		MpgFileContext _localctx = new MpgFileContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_mpgFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(16);
			((MpgFileContext)_localctx).totalVertices = vertices();
			setState(20);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==INT) {
				{
				{
				setState(17);
				((MpgFileContext)_localctx).edges = edges();
				((MpgFileContext)_localctx).edgesList.add(((MpgFileContext)_localctx).edges);
				}
				}
				setState(22);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(23);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VerticesContext extends ParserRuleContext {
		public Token totalVerticesNumber;
		public TerminalNode INT() { return getToken(MpgGrammarParser.INT, 0); }
		public VerticesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertices; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitVertices(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VerticesContext vertices() throws RecognitionException {
		VerticesContext _localctx = new VerticesContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_vertices);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			((VerticesContext)_localctx).totalVerticesNumber = match(INT);
			setState(26);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EdgesContext extends ParserRuleContext {
		public VertexContext source;
		public OwnerTypeContext owner;
		public EdgeContext edge;
		public List<EdgeContext> outgoingEdges = new ArrayList<EdgeContext>();
		public VertexContext vertex() {
			return getRuleContext(VertexContext.class,0);
		}
		public OwnerTypeContext ownerType() {
			return getRuleContext(OwnerTypeContext.class,0);
		}
		public List<EdgeContext> edge() {
			return getRuleContexts(EdgeContext.class);
		}
		public EdgeContext edge(int i) {
			return getRuleContext(EdgeContext.class,i);
		}
		public EdgesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edges; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitEdges(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EdgesContext edges() throws RecognitionException {
		EdgesContext _localctx = new EdgesContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_edges);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			((EdgesContext)_localctx).source = vertex();
			setState(29);
			((EdgesContext)_localctx).owner = ownerType();
			setState(38);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==INT) {
				{
				setState(30);
				((EdgesContext)_localctx).edge = edge();
				((EdgesContext)_localctx).outgoingEdges.add(((EdgesContext)_localctx).edge);
				setState(35);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__1) {
					{
					{
					setState(31);
					match(T__1);
					setState(32);
					((EdgesContext)_localctx).edge = edge();
					((EdgesContext)_localctx).outgoingEdges.add(((EdgesContext)_localctx).edge);
					}
					}
					setState(37);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(40);
			match(T__0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VertexContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(MpgGrammarParser.INT, 0); }
		public VertexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vertex; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitVertex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VertexContext vertex() throws RecognitionException {
		VertexContext _localctx = new VertexContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_vertex);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OwnerTypeContext extends ParserRuleContext {
		public OwnerTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ownerType; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitOwnerType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OwnerTypeContext ownerType() throws RecognitionException {
		OwnerTypeContext _localctx = new OwnerTypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_ownerType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			_la = _input.LA(1);
			if ( !(_la==T__2 || _la==T__3) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EdgeContext extends ParserRuleContext {
		public NextVertexContext target;
		public WeightContext edgeWeight;
		public NextVertexContext nextVertex() {
			return getRuleContext(NextVertexContext.class,0);
		}
		public WeightContext weight() {
			return getRuleContext(WeightContext.class,0);
		}
		public EdgeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_edge; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitEdge(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EdgeContext edge() throws RecognitionException {
		EdgeContext _localctx = new EdgeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_edge);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			((EdgeContext)_localctx).target = nextVertex();
			setState(47);
			match(T__4);
			setState(48);
			((EdgeContext)_localctx).edgeWeight = weight();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NextVertexContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(MpgGrammarParser.INT, 0); }
		public NextVertexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_nextVertex; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitNextVertex(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NextVertexContext nextVertex() throws RecognitionException {
		NextVertexContext _localctx = new NextVertexContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_nextVertex);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WeightContext extends ParserRuleContext {
		public WeightContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_weight; }
	 
		public WeightContext() { }
		public void copyFrom(WeightContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PositiveIntContext extends WeightContext {
		public TerminalNode INT() { return getToken(MpgGrammarParser.INT, 0); }
		public PositiveIntContext(WeightContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitPositiveInt(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NegativeIntContext extends WeightContext {
		public TerminalNode INT() { return getToken(MpgGrammarParser.INT, 0); }
		public NegativeIntContext(WeightContext ctx) { copyFrom(ctx); }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof MpgGrammarVisitor ) return ((MpgGrammarVisitor<? extends T>)visitor).visitNegativeInt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WeightContext weight() throws RecognitionException {
		WeightContext _localctx = new WeightContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_weight);
		try {
			setState(55);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				_localctx = new PositiveIntContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(52);
				match(INT);
				}
				break;
			case T__5:
				_localctx = new NegativeIntContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(53);
				match(T__5);
				setState(54);
				match(INT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\t:\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0001"+
		"\u0000\u0001\u0000\u0005\u0000\u0013\b\u0000\n\u0000\f\u0000\u0016\t\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002\"\b\u0002"+
		"\n\u0002\f\u0002%\t\u0002\u0003\u0002\'\b\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u00078\b\u0007\u0001\u0007\u0000\u0000\b\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0000\u0001\u0001\u0000\u0003\u00045\u0000\u0010"+
		"\u0001\u0000\u0000\u0000\u0002\u0019\u0001\u0000\u0000\u0000\u0004\u001c"+
		"\u0001\u0000\u0000\u0000\u0006*\u0001\u0000\u0000\u0000\b,\u0001\u0000"+
		"\u0000\u0000\n.\u0001\u0000\u0000\u0000\f2\u0001\u0000\u0000\u0000\u000e"+
		"7\u0001\u0000\u0000\u0000\u0010\u0014\u0003\u0002\u0001\u0000\u0011\u0013"+
		"\u0003\u0004\u0002\u0000\u0012\u0011\u0001\u0000\u0000\u0000\u0013\u0016"+
		"\u0001\u0000\u0000\u0000\u0014\u0012\u0001\u0000\u0000\u0000\u0014\u0015"+
		"\u0001\u0000\u0000\u0000\u0015\u0017\u0001\u0000\u0000\u0000\u0016\u0014"+
		"\u0001\u0000\u0000\u0000\u0017\u0018\u0005\u0000\u0000\u0001\u0018\u0001"+
		"\u0001\u0000\u0000\u0000\u0019\u001a\u0005\t\u0000\u0000\u001a\u001b\u0005"+
		"\u0001\u0000\u0000\u001b\u0003\u0001\u0000\u0000\u0000\u001c\u001d\u0003"+
		"\u0006\u0003\u0000\u001d&\u0003\b\u0004\u0000\u001e#\u0003\n\u0005\u0000"+
		"\u001f \u0005\u0002\u0000\u0000 \"\u0003\n\u0005\u0000!\u001f\u0001\u0000"+
		"\u0000\u0000\"%\u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000#$\u0001"+
		"\u0000\u0000\u0000$\'\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000"+
		"&\u001e\u0001\u0000\u0000\u0000&\'\u0001\u0000\u0000\u0000\'(\u0001\u0000"+
		"\u0000\u0000()\u0005\u0001\u0000\u0000)\u0005\u0001\u0000\u0000\u0000"+
		"*+\u0005\t\u0000\u0000+\u0007\u0001\u0000\u0000\u0000,-\u0007\u0000\u0000"+
		"\u0000-\t\u0001\u0000\u0000\u0000./\u0003\f\u0006\u0000/0\u0005\u0005"+
		"\u0000\u000001\u0003\u000e\u0007\u00001\u000b\u0001\u0000\u0000\u0000"+
		"23\u0005\t\u0000\u00003\r\u0001\u0000\u0000\u000048\u0005\t\u0000\u0000"+
		"56\u0005\u0006\u0000\u000068\u0005\t\u0000\u000074\u0001\u0000\u0000\u0000"+
		"75\u0001\u0000\u0000\u00008\u000f\u0001\u0000\u0000\u0000\u0004\u0014"+
		"#&7";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}