package com.flurry.org.apache.avro.io;

import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroTypeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.apache.avro.io.parsing.JsonGrammarGenerator;
import com.flurry.org.apache.avro.io.parsing.Parser;
import com.flurry.org.apache.avro.io.parsing.Symbol;
import com.flurry.org.apache.avro.util.Utf8;
import com.flurry.org.codehaus.jackson.Base64Variant;
import com.flurry.org.codehaus.jackson.JsonFactory;
import com.flurry.org.codehaus.jackson.JsonLocation;
import com.flurry.org.codehaus.jackson.JsonParser;
import com.flurry.org.codehaus.jackson.JsonStreamContext;
import com.flurry.org.codehaus.jackson.JsonToken;
import com.flurry.org.codehaus.jackson.ObjectCodec;
import java.io.EOFException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* loaded from: classes.dex */
public class JsonDecoder extends ParsingDecoder implements Parser.ActionHandler {
    static final String CHARSET = "ISO-8859-1";
    private static JsonFactory jsonFactory = new JsonFactory();
    ReorderBuffer currentReorderBuffer;
    private JsonParser in;
    Stack<ReorderBuffer> reorderBuffers;

    class ReorderBuffer {
        public JsonParser origParser;
        public Map<String, List<JsonElement>> savedFields;

        private ReorderBuffer() {
            this.savedFields = new HashMap();
            this.origParser = null;
        }
    }

    private JsonDecoder(Symbol symbol, InputStream inputStream) {
        super(symbol);
        this.reorderBuffers = new Stack<>();
        configure(inputStream);
    }

    private JsonDecoder(Symbol symbol, String str) {
        super(symbol);
        this.reorderBuffers = new Stack<>();
        configure(str);
    }

    JsonDecoder(Schema schema, InputStream inputStream) {
        this(getSymbol(schema), inputStream);
    }

    JsonDecoder(Schema schema, String str) {
        this(getSymbol(schema), str);
    }

    private static Symbol getSymbol(Schema schema) {
        if (schema == null) {
            throw new NullPointerException("Schema cannot be null!");
        }
        return new JsonGrammarGenerator().generate(schema);
    }

    public JsonDecoder configure(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("InputStream to read from cannot be null!");
        }
        this.parser.reset();
        this.in = jsonFactory.createJsonParser(inputStream);
        this.in.nextToken();
        return this;
    }

    public JsonDecoder configure(String str) {
        if (str == null) {
            throw new NullPointerException("String to read from cannot be null!");
        }
        this.parser.reset();
        this.in = new JsonFactory().createJsonParser(str);
        this.in.nextToken();
        return this;
    }

    private void advance(Symbol symbol) {
        this.parser.processTrailingImplicitActions();
        if (this.in.getCurrentToken() == null && this.parser.depth() == 1) {
            throw new EOFException();
        }
        this.parser.advance(symbol);
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public void readNull() {
        advance(Symbol.NULL);
        if (this.in.getCurrentToken() == JsonToken.VALUE_NULL) {
            this.in.nextToken();
            return;
        }
        throw error(DataFileConstants.NULL_CODEC);
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public boolean readBoolean() {
        advance(Symbol.BOOLEAN);
        JsonToken currentToken = this.in.getCurrentToken();
        if (currentToken == JsonToken.VALUE_TRUE || currentToken == JsonToken.VALUE_FALSE) {
            this.in.nextToken();
            return currentToken == JsonToken.VALUE_TRUE;
        }
        throw error("boolean");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public int readInt() {
        advance(Symbol.INT);
        if (this.in.getCurrentToken() == JsonToken.VALUE_NUMBER_INT) {
            int intValue = this.in.getIntValue();
            this.in.nextToken();
            return intValue;
        }
        throw error("int");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long readLong() {
        advance(Symbol.LONG);
        if (this.in.getCurrentToken() == JsonToken.VALUE_NUMBER_INT) {
            long longValue = this.in.getLongValue();
            this.in.nextToken();
            return longValue;
        }
        throw error("long");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public float readFloat() {
        advance(Symbol.FLOAT);
        if (this.in.getCurrentToken() == JsonToken.VALUE_NUMBER_FLOAT) {
            float floatValue = this.in.getFloatValue();
            this.in.nextToken();
            return floatValue;
        }
        throw error("float");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public double readDouble() {
        advance(Symbol.DOUBLE);
        if (this.in.getCurrentToken() == JsonToken.VALUE_NUMBER_FLOAT) {
            double doubleValue = this.in.getDoubleValue();
            this.in.nextToken();
            return doubleValue;
        }
        throw error("double");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public Utf8 readString(Utf8 utf8) {
        return new Utf8(readString());
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public String readString() {
        advance(Symbol.STRING);
        if (this.parser.topSymbol() == Symbol.MAP_KEY_MARKER) {
            this.parser.advance(Symbol.MAP_KEY_MARKER);
            if (this.in.getCurrentToken() != JsonToken.FIELD_NAME) {
                throw error("map-key");
            }
        } else if (this.in.getCurrentToken() != JsonToken.VALUE_STRING) {
            throw error("string");
        }
        String text = this.in.getText();
        this.in.nextToken();
        return text;
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public void skipString() {
        advance(Symbol.STRING);
        if (this.parser.topSymbol() == Symbol.MAP_KEY_MARKER) {
            this.parser.advance(Symbol.MAP_KEY_MARKER);
            if (this.in.getCurrentToken() != JsonToken.FIELD_NAME) {
                throw error("map-key");
            }
        } else if (this.in.getCurrentToken() != JsonToken.VALUE_STRING) {
            throw error("string");
        }
        this.in.nextToken();
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public ByteBuffer readBytes(ByteBuffer byteBuffer) {
        advance(Symbol.BYTES);
        if (this.in.getCurrentToken() == JsonToken.VALUE_STRING) {
            byte[] readByteArray = readByteArray();
            this.in.nextToken();
            return ByteBuffer.wrap(readByteArray);
        }
        throw error("bytes");
    }

    private byte[] readByteArray() {
        return this.in.getText().getBytes(CHARSET);
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public void skipBytes() {
        advance(Symbol.BYTES);
        if (this.in.getCurrentToken() == JsonToken.VALUE_STRING) {
            this.in.nextToken();
            return;
        }
        throw error("bytes");
    }

    private void checkFixed(int i) {
        advance(Symbol.FIXED);
        Symbol.IntCheckAction intCheckAction = (Symbol.IntCheckAction) this.parser.popSymbol();
        if (i != intCheckAction.size) {
            throw new AvroTypeException("Incorrect length for fixed binary: expected " + intCheckAction.size + " but received " + i + " bytes.");
        }
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public void readFixed(byte[] bArr, int i, int i2) {
        checkFixed(i2);
        if (this.in.getCurrentToken() == JsonToken.VALUE_STRING) {
            byte[] readByteArray = readByteArray();
            this.in.nextToken();
            if (readByteArray.length != i2) {
                throw new AvroTypeException("Expected fixed length " + i2 + ", but got" + readByteArray.length);
            }
            System.arraycopy(readByteArray, 0, bArr, i, i2);
            return;
        }
        throw error("fixed");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public void skipFixed(int i) {
        checkFixed(i);
        doSkipFixed(i);
    }

    private void doSkipFixed(int i) {
        if (this.in.getCurrentToken() == JsonToken.VALUE_STRING) {
            byte[] readByteArray = readByteArray();
            this.in.nextToken();
            if (readByteArray.length != i) {
                throw new AvroTypeException("Expected fixed length " + i + ", but got" + readByteArray.length);
            }
            return;
        }
        throw error("fixed");
    }

    @Override // com.flurry.org.apache.avro.io.ParsingDecoder
    protected void skipFixed() {
        advance(Symbol.FIXED);
        doSkipFixed(((Symbol.IntCheckAction) this.parser.popSymbol()).size);
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public int readEnum() {
        advance(Symbol.ENUM);
        Symbol.EnumLabelsAction enumLabelsAction = (Symbol.EnumLabelsAction) this.parser.popSymbol();
        if (this.in.getCurrentToken() == JsonToken.VALUE_STRING) {
            this.in.getText();
            int findLabel = enumLabelsAction.findLabel(this.in.getText());
            if (findLabel >= 0) {
                this.in.nextToken();
                return findLabel;
            }
            throw new AvroTypeException("Unknown symbol in enum " + this.in.getText());
        }
        throw error("fixed");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long readArrayStart() {
        advance(Symbol.ARRAY_START);
        if (this.in.getCurrentToken() == JsonToken.START_ARRAY) {
            this.in.nextToken();
            return doArrayNext();
        }
        throw error("array-start");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long arrayNext() {
        advance(Symbol.ITEM_END);
        return doArrayNext();
    }

    private long doArrayNext() {
        if (this.in.getCurrentToken() != JsonToken.END_ARRAY) {
            return 1L;
        }
        this.parser.advance(Symbol.ARRAY_END);
        this.in.nextToken();
        return 0L;
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long skipArray() {
        advance(Symbol.ARRAY_START);
        if (this.in.getCurrentToken() == JsonToken.START_ARRAY) {
            this.in.skipChildren();
            this.in.nextToken();
            advance(Symbol.ARRAY_END);
            return 0L;
        }
        throw error("array-start");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long readMapStart() {
        advance(Symbol.MAP_START);
        if (this.in.getCurrentToken() == JsonToken.START_OBJECT) {
            this.in.nextToken();
            return doMapNext();
        }
        throw error("map-start");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long mapNext() {
        advance(Symbol.ITEM_END);
        return doMapNext();
    }

    private long doMapNext() {
        if (this.in.getCurrentToken() != JsonToken.END_OBJECT) {
            return 1L;
        }
        this.in.nextToken();
        advance(Symbol.MAP_END);
        return 0L;
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public long skipMap() {
        advance(Symbol.MAP_START);
        if (this.in.getCurrentToken() == JsonToken.START_OBJECT) {
            this.in.skipChildren();
            this.in.nextToken();
            advance(Symbol.MAP_END);
            return 0L;
        }
        throw error("map-start");
    }

    @Override // com.flurry.org.apache.avro.io.Decoder
    public int readIndex() {
        String text;
        advance(Symbol.UNION);
        Symbol.Alternative alternative = (Symbol.Alternative) this.parser.popSymbol();
        if (this.in.getCurrentToken() == JsonToken.VALUE_NULL) {
            text = DataFileConstants.NULL_CODEC;
        } else if (this.in.getCurrentToken() == JsonToken.START_OBJECT && this.in.nextToken() == JsonToken.FIELD_NAME) {
            text = this.in.getText();
            this.in.nextToken();
            this.parser.pushSymbol(Symbol.UNION_END);
        } else {
            throw error("start-union");
        }
        int findLabel = alternative.findLabel(text);
        if (findLabel < 0) {
            throw new AvroTypeException("Unknown union branch " + text);
        }
        this.parser.pushSymbol(alternative.getSymbol(findLabel));
        return findLabel;
    }

    @Override // com.flurry.org.apache.avro.io.parsing.Parser.ActionHandler
    public Symbol doAction(Symbol symbol, Symbol symbol2) {
        List<JsonElement> list;
        if (symbol2 instanceof Symbol.FieldAdjustAction) {
            Symbol.FieldAdjustAction fieldAdjustAction = (Symbol.FieldAdjustAction) symbol2;
            String str = fieldAdjustAction.fname;
            if (this.currentReorderBuffer != null && (list = this.currentReorderBuffer.savedFields.get(str)) != null) {
                this.currentReorderBuffer.savedFields.remove(str);
                this.currentReorderBuffer.origParser = this.in;
                this.in = makeParser(list);
            } else if (this.in.getCurrentToken() == JsonToken.FIELD_NAME) {
                do {
                    String text = this.in.getText();
                    this.in.nextToken();
                    if (!str.equals(text)) {
                        if (this.currentReorderBuffer == null) {
                            this.currentReorderBuffer = new ReorderBuffer();
                        }
                        this.currentReorderBuffer.savedFields.put(text, getVaueAsTree(this.in));
                    }
                } while (this.in.getCurrentToken() == JsonToken.FIELD_NAME);
                throw new AvroTypeException("Expected field name not found: " + fieldAdjustAction.fname);
            }
        } else if (symbol2 == Symbol.FIELD_END) {
            if (this.currentReorderBuffer != null && this.currentReorderBuffer.origParser != null) {
                this.in = this.currentReorderBuffer.origParser;
                this.currentReorderBuffer.origParser = null;
            }
        } else if (symbol2 == Symbol.RECORD_START) {
            if (this.in.getCurrentToken() == JsonToken.START_OBJECT) {
                this.in.nextToken();
                this.reorderBuffers.push(this.currentReorderBuffer);
                this.currentReorderBuffer = null;
            } else {
                throw error("record-start");
            }
        } else if (symbol2 == Symbol.RECORD_END || symbol2 == Symbol.UNION_END) {
            if (this.in.getCurrentToken() != JsonToken.END_OBJECT) {
                throw error(symbol2 == Symbol.RECORD_END ? "record-end" : "union-end");
            }
            this.in.nextToken();
            if (symbol2 == Symbol.RECORD_END) {
                if (this.currentReorderBuffer != null && !this.currentReorderBuffer.savedFields.isEmpty()) {
                    throw error("Unknown fields: " + this.currentReorderBuffer.savedFields.keySet());
                }
                this.currentReorderBuffer = this.reorderBuffers.pop();
            }
        } else {
            throw new AvroTypeException("Unknown action symbol " + symbol2);
        }
        return null;
    }

    class JsonElement {
        public final JsonToken token;
        public final String value;

        public JsonElement(JsonToken jsonToken, String str) {
            this.token = jsonToken;
            this.value = str;
        }

        public JsonElement(JsonToken jsonToken) {
            this(jsonToken, null);
        }
    }

    private static List<JsonElement> getVaueAsTree(JsonParser jsonParser) {
        int i = 0;
        ArrayList arrayList = new ArrayList();
        do {
            JsonToken currentToken = jsonParser.getCurrentToken();
            switch (AnonymousClass2.$SwitchMap$org$codehaus$jackson$JsonToken[currentToken.ordinal()]) {
                case 1:
                case 2:
                    i++;
                    arrayList.add(new JsonElement(currentToken));
                    break;
                case 3:
                case 4:
                    i--;
                    arrayList.add(new JsonElement(currentToken));
                    break;
                case 5:
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    arrayList.add(new JsonElement(currentToken, jsonParser.getText()));
                    break;
            }
            jsonParser.nextToken();
        } while (i != 0);
        arrayList.add(new JsonElement(null));
        return arrayList;
    }

    /* renamed from: com.flurry.org.apache.avro.io.JsonDecoder$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$org$codehaus$jackson$JsonToken = new int[JsonToken.values().length];

        static {
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$org$codehaus$jackson$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
        }
    }

    private JsonParser makeParser(final List<JsonElement> list) {
        return new JsonParser() { // from class: com.flurry.org.apache.avro.io.JsonDecoder.1
            int pos = 0;

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public ObjectCodec getCodec() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public void setCodec(ObjectCodec objectCodec) {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonToken nextToken() {
                this.pos++;
                return ((JsonElement) list.get(this.pos)).token;
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonParser skipChildren() {
                int i = 0;
                do {
                    int i2 = i;
                    int[] iArr = AnonymousClass2.$SwitchMap$org$codehaus$jackson$JsonToken;
                    List list2 = list;
                    int i3 = this.pos;
                    this.pos = i3 + 1;
                    switch (iArr[((JsonElement) list2.get(i3)).token.ordinal()]) {
                        case 1:
                        case 2:
                            i = i2 + 1;
                            break;
                        case 3:
                        case 4:
                            i = i2 - 1;
                            break;
                        default:
                            i = i2;
                            break;
                    }
                } while (i > 0);
                return this;
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public boolean isClosed() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public String getCurrentName() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonStreamContext getParsingContext() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonLocation getTokenLocation() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonLocation getCurrentLocation() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public String getText() {
                return ((JsonElement) list.get(this.pos)).value;
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public char[] getTextCharacters() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public int getTextLength() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public int getTextOffset() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public Number getNumberValue() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonParser.NumberType getNumberType() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public int getIntValue() {
                return Integer.parseInt(getText());
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public long getLongValue() {
                return Long.parseLong(getText());
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public BigInteger getBigIntegerValue() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public float getFloatValue() {
                return Float.parseFloat(getText());
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public double getDoubleValue() {
                return Double.parseDouble(getText());
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public BigDecimal getDecimalValue() {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public byte[] getBinaryValue(Base64Variant base64Variant) {
                throw new UnsupportedOperationException();
            }

            @Override // com.flurry.org.codehaus.jackson.JsonParser
            public JsonToken getCurrentToken() {
                return ((JsonElement) list.get(this.pos)).token;
            }
        };
    }

    private AvroTypeException error(String str) {
        return new AvroTypeException("Expected " + str + ". Got " + this.in.getCurrentToken());
    }
}
