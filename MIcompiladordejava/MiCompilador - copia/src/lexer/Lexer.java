package lexer;

import tokens.Token;
import tokens.TokenType;
import java.io.PushbackReader;
import java.io.StringReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Lexer {
    private PushbackReader reader;
    private int line = 1;
    private int column = 1;

    //  palabras reservadas
    private static final Map<String, TokenType> keywords = new HashMap<>();

    // palabras clave de tu lenguaje
    static {
        // Accesibilidad
        keywords.put("pub", TokenType.KW_PUB);
        keywords.put("priv", TokenType.KW_PRIV);
        keywords.put("protect", TokenType.KW_PROTECT);
        
        // Tipos de dato
        keywords.put("int", TokenType.KW_INT);
        keywords.put("long", TokenType.KW_LONG);
        keywords.put("str", TokenType.KW_STR);
        keywords.put("double", TokenType.KW_DOUBLE);
        keywords.put("char", TokenType.KW_CHAR);
        keywords.put("float", TokenType.KW_FLOAT);
        keywords.put("short", TokenType.KW_SHORT);
        keywords.put("byte", TokenType.KW_BYTE);
        keywords.put("bool", TokenType.KW_BOOL);
        keywords.put("void", TokenType.KW_VOID);
        
        // Condicionales y Ciclos
        keywords.put("exist", TokenType.KW_EXIST);
        keywords.put("if", TokenType.KW_IF);
        keywords.put("else", TokenType.KW_ELSE);
        keywords.put("repeat", TokenType.KW_REPEAT);
        keywords.put("while", TokenType.KW_WHILE);
        keywords.put("each", TokenType.KW_EACH);
        keywords.put("in", TokenType.KW_IN);
        
        // Definiciones y Estructuras
        keywords.put("enum", TokenType.KW_ENUM);
        keywords.put("struct", TokenType.KW_STRUCT);
        keywords.put("trait", TokenType.KW_TRAIT);
        keywords.put("class", TokenType.KW_CLASS);
        keywords.put("let", TokenType.KW_LET);
        keywords.put("const", TokenType.KW_CONST);
        keywords.put("mut", TokenType.KW_MUT);
        keywords.put("static", TokenType.KW_STATIC);
        
        // Funciones y Control
        keywords.put("fn", TokenType.KW_FN);
        keywords.put("lambda", TokenType.KW_LAMBDA);
        keywords.put("async", TokenType.KW_ASYNC);
        keywords.put("await", TokenType.KW_AWAIT);
        keywords.put("return", TokenType.KW_RETURN);
        keywords.put("break", TokenType.KW_BREAK);
        keywords.put("continue", TokenType.KW_CONTINUE);
        
        // Lógicos
        keywords.put("and", TokenType.KW_AND);
        keywords.put("or", TokenType.KW_OR);
        keywords.put("not", TokenType.KW_NOT);
        
        // Otros
        keywords.put("use", TokenType.KW_USE);
        keywords.put("from", TokenType.KW_FROM);
        keywords.put("export", TokenType.KW_EXPORT);
        keywords.put("module", TokenType.KW_MODULE);
        keywords.put("package", TokenType.KW_PACKAGE);
        keywords.put("try", TokenType.KW_TRY);
        keywords.put("catch", TokenType.KW_CATCH);
        keywords.put("throw", TokenType.KW_THROW);
        keywords.put("finally", TokenType.KW_FINALLY);
        keywords.put("raise", TokenType.KW_RAISE);
    }

    public Lexer(String input) {
        this.reader = new PushbackReader(new StringReader(input));
    }

    public Token getNextToken() throws IOException {
    int state = 0;
    StringBuilder lexeme = new StringBuilder();
    int c;

    while ((c = reader.read()) != -1) {
        char ch = (char) c;
        column++;

        switch (state) {
            case 0: // Estado inicial q0
                if (Character.isWhitespace(ch)) {
                    if (ch == '\n') { line++; column = 1; }
                    continue;
                }

                if (Character.isLetter(ch) || ch == '_') { state = 1; lexeme.append(ch); } 
                else if (Character.isDigit(ch)) { state = 4; lexeme.append(ch); }
                else if (ch == '"') { state = 7; lexeme.append(ch); } // Literales de texto
                else if (ch == '<') { state = 14; lexeme.append(ch); }
                else if (ch == '>') { state = 15; lexeme.append(ch); }
                else if (ch == '=') { state = 12; lexeme.append(ch); }
                else if (ch == '!') { state = 16; lexeme.append(ch); }
                else if (ch == ':') { state = 17; lexeme.append(ch); }
                else if (ch == '/') { state = 23; lexeme.append(ch); } // División o Comentarios
                else if (ch == '+') return new Token(TokenType.TOKEN_PLUS, "+", line, column);
                else if (ch == '-') return new Token(TokenType.TOKEN_MINUS, "-", line, column);
                else if (ch == '*') return new Token(TokenType.TOKEN_MULT, "*", line, column);
                else if (ch == '%') return new Token(TokenType.TOKEN_MOD, "%", line, column);
                else if (ch == ';') return new Token(TokenType.TOKEN_SEMICOLON, ";", line, column);
                else if (ch == ',') return new Token(TokenType.TOKEN_COMMA, ",", line, column);
                else if (ch == '.') return new Token(TokenType.TOKEN_DOT, ".", line, column);
                else if (ch == '(') return new Token(TokenType.TOKEN_LPAREN, "(", line, column);
                else if (ch == ')') return new Token(TokenType.TOKEN_RPAREN, ")", line, column);
                else if (ch == '{') return new Token(TokenType.TOKEN_LBRACE, "{", line, column);
                else if (ch == '}') return new Token(TokenType.TOKEN_RBRACE, "}", line, column);
                else if (ch == '[') return new Token(TokenType.TOKEN_LBRACKET, "[", line, column);
                else if (ch == ']') return new Token(TokenType.TOKEN_RBRACKET, "]", line, column);
                else {
                    return new Token(TokenType.TOKEN_ERR, String.valueOf(ch), line, column);
                }
                break;

            case 1: // q1: Identificadores / Keywords
                if (Character.isLetterOrDigit(ch) || ch == '_') {
                    lexeme.append(ch);
                } else {
                    reader.unread(c); column--;
                    String text = lexeme.toString();
                    TokenType type = keywords.getOrDefault(text, TokenType.TOKEN_ID);
                    return new Token(type, text, line, column);
                }
                break;

            case 4: // q4: Parte entera de un número
                if (Character.isDigit(ch)) {
                    lexeme.append(ch);
                } else if (ch == '.') {
                    state = 5;
                    lexeme.append(ch);
                } else {
                    reader.unread(c); column--;
                    return new Token(TokenType.TOKEN_NUM, lexeme.toString(), line, column);
                }
                break;

            case 5: // q5: Parte decimal
                if (Character.isDigit(ch)) {
                    lexeme.append(ch);
                } else {
                    reader.unread(c); column--;
                    return new Token(TokenType.TOKEN_NUM, lexeme.toString(), line, column);
                }
                break;

            case 7: // q7: Cadenas de texto
                if (ch == '"') {
                    lexeme.append(ch);
                    return new Token(TokenType.TOKEN_STRING, lexeme.toString(), line, column);
                } else if (ch == '\n' || ch == (char)-1) {
                    return new Token(TokenType.TOKEN_ERR, "String sin cerrar", line, column);
                } else { lexeme.append(ch); }
                break;

            case 12: // q12: '=' o '=='
                if (ch == '=') return new Token(TokenType.TOKEN_REL_EQ, "==", line, column);
                else { reader.unread(c); column--; return new Token(TokenType.TOKEN_ASSIGN, "=", line, column); }

            case 14: // q14: '<' o '<='
                if (ch == '=') return new Token(TokenType.TOKEN_REL_LE, "<=", line, column);
                else { reader.unread(c); column--; return new Token(TokenType.TOKEN_REL_LT, "<", line, column); }

            case 15: // q15: '>' o '>='
                if (ch == '=') return new Token(TokenType.TOKEN_REL_GE, ">=", line, column);
                else { reader.unread(c); column--; return new Token(TokenType.TOKEN_REL_GT, ">", line, column); }

            case 16: // q16: '!' o '!='
                if (ch == '=') return new Token(TokenType.TOKEN_REL_NE, "!=", line, column);
                else { reader.unread(c); column--; return new Token(TokenType.TOKEN_EXCL, "!", line, column); }

            case 17: // q17: ':' o ':='
                if (ch == '=') return new Token(TokenType.TOKEN_ASSIGN_DEF, ":=", line, column);
                else { reader.unread(c); column--; return new Token(TokenType.TOKEN_COLON, ":", line, column); }

            case 23: // q23: '/' o '//' (comentarios)
                if (ch == '/') {
                    // Ignorar todo hasta el final de la línea
                    while ((c = reader.read()) != -1 && (char)c != '\n');
                    line++; column = 1; state = 0; lexeme.setLength(0);
                } else {
                    reader.unread(c); column--;
                    return new Token(TokenType.TOKEN_DIV, "/", line, column);
                }
                break;
        }
    }
    return new Token(TokenType.TOKEN_EOF, "EOF", line, column);
}
}