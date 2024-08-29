grammar MpgGrammar;

mpgFile: totalVertices=vertices edgesList+=edges* EOF;

vertices: totalVerticesNumber=INT';';

edges: source=vertex owner=ownerType (outgoingEdges+=edge (',' outgoingEdges+=edge)*)? ';';

vertex: INT;

ownerType: 'MIN' | 'MAX';

edge: target=nextVertex ':' edgeWeight=weight;

nextVertex: INT;

weight: INT         # PositiveInt
      | '-'INT      # NegativeInt
      ;


WS      : [ \t\r\n]+ -> skip;

NEWLINE : [\r\n]+ -> skip;

INT     : [0-9]+ ;