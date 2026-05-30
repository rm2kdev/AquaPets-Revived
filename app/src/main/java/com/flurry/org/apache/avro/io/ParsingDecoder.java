package com.flurry.org.apache.avro.io;

import com.flurry.org.apache.avro.io.parsing.Parser;
import com.flurry.org.apache.avro.io.parsing.SkipParser;
import com.flurry.org.apache.avro.io.parsing.Symbol;

/* loaded from: classes.dex */
public abstract class ParsingDecoder extends Decoder implements Parser.ActionHandler, SkipParser.SkipHandler {
    protected final SkipParser parser;

    protected abstract void skipFixed();

    protected ParsingDecoder(Symbol symbol) {
        this.parser = new SkipParser(symbol, this, this);
    }

    @Override // com.flurry.org.apache.avro.io.parsing.SkipParser.SkipHandler
    public void skipAction() {
        this.parser.popSymbol();
    }

    @Override // com.flurry.org.apache.avro.io.parsing.SkipParser.SkipHandler
    public void skipTopSymbol() {
        Symbol symbol = this.parser.topSymbol();
        if (symbol == Symbol.NULL) {
            readNull();
        }
        if (symbol == Symbol.BOOLEAN) {
            readBoolean();
            return;
        }
        if (symbol == Symbol.INT) {
            readInt();
            return;
        }
        if (symbol == Symbol.LONG) {
            readLong();
            return;
        }
        if (symbol == Symbol.FLOAT) {
            readFloat();
            return;
        }
        if (symbol == Symbol.DOUBLE) {
            readDouble();
            return;
        }
        if (symbol == Symbol.STRING) {
            skipString();
            return;
        }
        if (symbol == Symbol.BYTES) {
            skipBytes();
            return;
        }
        if (symbol == Symbol.ENUM) {
            readEnum();
            return;
        }
        if (symbol == Symbol.FIXED) {
            skipFixed();
            return;
        }
        if (symbol == Symbol.UNION) {
            readIndex();
        } else if (symbol == Symbol.ARRAY_START) {
            skipArray();
        } else if (symbol == Symbol.MAP_START) {
            skipMap();
        }
    }
}
