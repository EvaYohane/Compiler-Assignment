package assignment;

import assignment.Compiler.pdlLexer;
import assignment.Compiler.pdlListener;
import assignment.Compiler.pdlParser;
import org.antlr.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.antlr.v4.runtime.tree.TerminalNode;
import java.io.IOException;
public class Main {
    public static void main(String[] args){
        try {
            ANTLRInputStream input = new ANTLRInputStream(System.in);
            pdlLexer lexer = new pdlLexer((CharStream) input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            pdlParser parser = new pdlParser(tokens);
            ParseTree tree = parser.program(); // start at the root node
            ParseTreeWalker walker = new ParseTreeWalker();
        } catch(IOException ioe)
        {
            System.out.println("Unable to access input stream");
        }
    }
}

