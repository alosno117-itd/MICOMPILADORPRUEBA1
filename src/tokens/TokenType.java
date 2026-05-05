package tokens;

public enum TokenType {
    // --- Identificadores y Literales ---
    TOKEN_ID,           // Nombres de variables, funciones, etc.
    TOKEN_KW_WHILE,     // Ciclos
    TOKEN_NUM,          // Números (enteros o decimales)
    TOKEN_STRING,       // Cadenas de texto "..."
    TOKEN_CHAR,         // Caracteres individuales '...'

    // --- Palabras Reservadas (Keywords de tu PDF) ---
    // Accesibilidad
    KW_PUB, KW_PRIV, KW_PROTECT,
    // Tipos de dato
    KW_INT, KW_LONG, KW_STR, KW_DOUBLE, KW_CHAR, KW_FLOAT, 
    KW_SHORT, KW_BYTE, KW_BOOL, KW_VOID,
    // Condicionales y Ciclos
    KW_EXIST, KW_IF, KW_ELSE, KW_REPEAT, KW_WHILE, KW_EACH, KW_IN,
    // Definiciones y Estructuras
    KW_ENUM, KW_STRUCT, KW_TRAIT, KW_CLASS, KW_LET, KW_CONST, KW_MUT, KW_STATIC,
    // Funciones y Control
    KW_FN, KW_LAMBDA, KW_ASYNC, KW_AWAIT, KW_RETURN, KW_BREAK, KW_CONTINUE,
    // Lógicos
    KW_AND, KW_OR, KW_NOT,
    // Otros
    KW_USE, KW_FROM, KW_EXPORT, KW_MODULE, KW_PACKAGE,
    KW_TRY, KW_CATCH, KW_THROW, KW_FINALLY, KW_RAISE,

    // --- Operadores Aritméticos ---
    TOKEN_PLUS,         // +
    TOKEN_MINUS,        // -
    TOKEN_MULT,         // *
    TOKEN_DIV,          // /
    TOKEN_POW,          // **
    TOKEN_MOD,          // %
    TOKEN_ARITH,        // Genérico para otros de q11

    // --- Operadores de Comparación (Relacionales) ---
    TOKEN_REL_EQ,       // ==
    TOKEN_REL_NE,       // !=
    TOKEN_REL_LT,       // <
    TOKEN_REL_GT,       // >
    TOKEN_REL_LE,       // <=
    TOKEN_REL_GE,       // >=

    // --- Asignación y Puntuación ---
    TOKEN_ASSIGN,       // =
    TOKEN_ASSIGN_DEF,   // := (q19)
    TOKEN_COLON,        // :
    TOKEN_SEMICOLON,    // ;
    TOKEN_COMMA,        // ,
    TOKEN_DOT,          // .
    TOKEN_EXCL,         // !

    // --- Delimitadores ---
    TOKEN_LBRACE,       // {
    TOKEN_RBRACE,       // }
    TOKEN_LPAREN,       // (
    TOKEN_RPAREN,       // )
    TOKEN_LBRACKET,     // [
    TOKEN_RBRACKET,     // ]

    // --- Especiales ---
    TOKEN_COMMENT,      // Para // o /* ... */
    TOKEN_EOF,          // Fin de archivo
    TOKEN_ERR           // Error léxico
}