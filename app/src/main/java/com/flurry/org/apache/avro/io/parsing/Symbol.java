package com.flurry.org.apache.avro.io.parsing;

import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.file.DataFileConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class Symbol {
    public static final Symbol DEFAULT_END_ACTION;
    public static final Symbol FIELD_END;
    public static final Symbol RECORD_END;
    public static final Symbol RECORD_START;
    public static final Symbol UNION_END;
    public final Kind kind;
    public final Symbol[] production;
    public static final Symbol NULL = new Terminal(DataFileConstants.NULL_CODEC);
    public static final Symbol BOOLEAN = new Terminal("boolean");
    public static final Symbol INT = new Terminal("int");
    public static final Symbol LONG = new Terminal("long");
    public static final Symbol FLOAT = new Terminal("float");
    public static final Symbol DOUBLE = new Terminal("double");
    public static final Symbol STRING = new Terminal("string");
    public static final Symbol BYTES = new Terminal("bytes");
    public static final Symbol FIXED = new Terminal("fixed");
    public static final Symbol ENUM = new Terminal("enum");
    public static final Symbol UNION = new Terminal("union");
    public static final Symbol ARRAY_START = new Terminal("array-start");
    public static final Symbol ARRAY_END = new Terminal("array-end");
    public static final Symbol MAP_START = new Terminal("map-start");
    public static final Symbol MAP_END = new Terminal("map-end");
    public static final Symbol ITEM_END = new Terminal("item-end");
    public static final Symbol FIELD_ACTION = new Terminal("field-action");
    public static final Symbol MAP_KEY_MARKER = new Terminal("map-key-marker");

    public enum Kind {
        TERMINAL,
        ROOT,
        SEQUENCE,
        REPEATER,
        ALTERNATIVE,
        IMPLICIT_ACTION,
        EXPLICIT_ACTION
    }

    protected Symbol(Kind kind) {
        this(kind, null);
    }

    protected Symbol(Kind kind, Symbol[] symbolArr) {
        this.production = symbolArr;
        this.kind = kind;
    }

    static Symbol root(Symbol... symbolArr) {
        return new Root(symbolArr);
    }

    static Symbol seq(Symbol... symbolArr) {
        return new Sequence(symbolArr);
    }

    static Symbol repeat(Symbol symbol, Symbol... symbolArr) {
        return new Repeater(symbolArr);
    }

    static Symbol alt(Symbol[] symbolArr, String[] strArr) {
        return new Alternative(symbolArr, strArr);
    }

    static Symbol error(String str) {
        return new ErrorAction(str);
    }

    static Symbol resolve(Symbol symbol, Symbol symbol2) {
        return new ResolvingAction(symbol2);
    }

    class Fixup {
        public final int pos;
        public final Symbol[] symbols;

        public Fixup(Symbol[] symbolArr, int i) {
            this.symbols = symbolArr;
            this.pos = i;
        }
    }

    public Symbol flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
        return this;
    }

    public int flattenedSize() {
        return 1;
    }

    static void flatten(Symbol[] symbolArr, int i, Symbol[] symbolArr2, int i2, Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
        while (i < symbolArr.length) {
            Symbol flatten = symbolArr[i].flatten(map, map2);
            if (flatten instanceof Sequence) {
                Symbol[] symbolArr3 = flatten.production;
                List<Fixup> list = map2.get(flatten);
                if (list == null) {
                    System.arraycopy(symbolArr3, 0, symbolArr2, i2, symbolArr3.length);
                } else {
                    list.add(new Fixup(symbolArr2, i2));
                }
                i2 += symbolArr3.length;
            } else {
                symbolArr2[i2] = flatten;
                i2++;
            }
            i++;
        }
    }

    protected static int flattenedSize(Symbol[] symbolArr, int i) {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i < symbolArr.length) {
                if (symbolArr[i] instanceof Sequence) {
                    i2 = ((Sequence) symbolArr[i]).flattenedSize() + i3;
                } else {
                    i2 = i3 + 1;
                }
                i++;
            } else {
                return i3;
            }
        }
    }

    class Terminal extends Symbol {
        private final String printName;

        public Terminal(String str) {
            super(Kind.TERMINAL);
            this.printName = str;
        }

        public String toString() {
            return this.printName;
        }
    }

    public class ImplicitAction extends Symbol {
        public final boolean isTrailing;

        private ImplicitAction() {
            this(false);
        }

        private ImplicitAction(boolean z) {
            super(Kind.IMPLICIT_ACTION);
            this.isTrailing = z;
        }
    }

    public class Root extends Symbol {
        private Root(Symbol... symbolArr) {
            super(Kind.ROOT, makeProduction(symbolArr));
            this.production[0] = this;
        }

        private static Symbol[] makeProduction(Symbol[] symbolArr) {
            Symbol[] symbolArr2 = new Symbol[flattenedSize(symbolArr, 0) + 1];
            flatten(symbolArr, 0, symbolArr2, 1, new HashMap(), new HashMap());
            return symbolArr2;
        }
    }

    public class Sequence extends Symbol implements Iterable<Symbol> {
        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        private Sequence(Symbol[] symbolArr) {
            super(Kind.SEQUENCE, symbolArr);
        }

        public Symbol get(int i) {
            return this.production[i];
        }

        public int size() {
            return this.production.length;
        }

        @Override // java.lang.Iterable
        public Iterator<Symbol> iterator() {
            return new Iterator<Symbol>() { // from class: com.flurry.org.apache.avro.io.parsing.Symbol.Sequence.1
                private int pos;

                {
                    this.pos = Sequence.this.production.length;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.pos > 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Iterator
                public Symbol next() {
                    if (this.pos > 0) {
                        Symbol[] symbolArr = Sequence.this.production;
                        int i = this.pos - 1;
                        this.pos = i;
                        return symbolArr[i];
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public Sequence flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            Sequence sequence = map.get(this);
            if (sequence == null) {
                Sequence sequence2 = new Sequence(new Symbol[flattenedSize()]);
                map.put(this, sequence2);
                ArrayList arrayList = new ArrayList();
                map2.put(sequence2, arrayList);
                flatten(this.production, 0, sequence2.production, 0, map, map2);
                for (Fixup fixup : arrayList) {
                    System.arraycopy(sequence2.production, 0, fixup.symbols, fixup.pos, sequence2.production.length);
                }
                map2.remove(sequence2);
                return sequence2;
            }
            return sequence;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public final int flattenedSize() {
            return flattenedSize(this.production, 0);
        }
    }

    public class Repeater extends Symbol {
        public final Symbol end;

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        private Repeater(Symbol symbol, Symbol... symbolArr) {
            super(Kind.REPEATER, makeProduction(symbolArr));
            this.end = symbol;
            this.production[0] = this;
        }

        private static Symbol[] makeProduction(Symbol[] symbolArr) {
            Symbol[] symbolArr2 = new Symbol[symbolArr.length + 1];
            System.arraycopy(symbolArr, 0, symbolArr2, 1, symbolArr.length);
            return symbolArr2;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public Repeater flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            Repeater repeater = new Repeater(this.end, new Symbol[flattenedSize(this.production, 1)]);
            flatten(this.production, 1, repeater.production, 1, map, map2);
            return repeater;
        }
    }

    public class Alternative extends Symbol {
        public final String[] labels;
        public final Symbol[] symbols;

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        private Alternative(Symbol[] symbolArr, String[] strArr) {
            super(Kind.ALTERNATIVE);
            this.symbols = symbolArr;
            this.labels = strArr;
        }

        public Symbol getSymbol(int i) {
            return this.symbols[i];
        }

        public String getLabel(int i) {
            return this.labels[i];
        }

        public int size() {
            return this.symbols.length;
        }

        public int findLabel(String str) {
            if (str != null) {
                for (int i = 0; i < this.labels.length; i++) {
                    if (str.equals(this.labels[i])) {
                        return i;
                    }
                }
            }
            return -1;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public Alternative flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            Symbol[] symbolArr = new Symbol[this.symbols.length];
            for (int i = 0; i < symbolArr.length; i++) {
                symbolArr[i] = this.symbols[i].flatten(map, map2);
            }
            return new Alternative(symbolArr, this.labels);
        }
    }

    public class ErrorAction extends ImplicitAction {
        public final String msg;

        private ErrorAction(String str) {
            super();
            this.msg = str;
        }
    }

    public class IntCheckAction extends Symbol {
        public final int size;

        public IntCheckAction(int i) {
            super(Kind.EXPLICIT_ACTION);
            this.size = i;
        }
    }

    public class EnumAdjustAction extends IntCheckAction {
        public final Object[] adjustments;

        public EnumAdjustAction(int i, Object[] objArr) {
            super(i);
            this.adjustments = objArr;
        }
    }

    public class WriterUnionAction extends ImplicitAction {
        public WriterUnionAction() {
            super();
        }
    }

    public class ResolvingAction extends ImplicitAction {
        public final Symbol reader;
        public final Symbol writer;

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        private ResolvingAction(Symbol symbol, Symbol symbol2) {
            super();
            this.writer = symbol;
            this.reader = symbol2;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public ResolvingAction flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            return new ResolvingAction(this.writer.flatten(map, map2), this.reader.flatten(map, map2));
        }
    }

    public class SkipAction extends ImplicitAction {
        public final Symbol symToSkip;

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        public SkipAction(Symbol symbol) {
            super(true);
            this.symToSkip = symbol;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public SkipAction flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            return new SkipAction(this.symToSkip.flatten(map, map2));
        }
    }

    public class FieldAdjustAction extends ImplicitAction {
        public final String fname;
        public final int rindex;

        public FieldAdjustAction(int i, String str) {
            super();
            this.rindex = i;
            this.fname = str;
        }
    }

    public final class FieldOrderAction extends ImplicitAction {
        public final Schema.Field[] fields;

        public FieldOrderAction(Schema.Field[] fieldArr) {
            super();
            this.fields = fieldArr;
        }
    }

    public class DefaultStartAction extends ImplicitAction {
        public final byte[] contents;

        public DefaultStartAction(byte[] bArr) {
            super();
            this.contents = bArr;
        }
    }

    public class UnionAdjustAction extends ImplicitAction {
        public final int rindex;
        public final Symbol symToParse;

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public /* bridge */ /* synthetic */ Symbol flatten(Map map, Map map2) {
            return flatten((Map<Sequence, Sequence>) map, (Map<Sequence, List<Fixup>>) map2);
        }

        public UnionAdjustAction(int i, Symbol symbol) {
            super();
            this.rindex = i;
            this.symToParse = symbol;
        }

        @Override // com.flurry.org.apache.avro.io.parsing.Symbol
        public UnionAdjustAction flatten(Map<Sequence, Sequence> map, Map<Sequence, List<Fixup>> map2) {
            return new UnionAdjustAction(this.rindex, this.symToParse.flatten(map, map2));
        }
    }

    public class EnumLabelsAction extends IntCheckAction {
        public final List<String> symbols;

        public EnumLabelsAction(List<String> list) {
            super(list.size());
            this.symbols = list;
        }

        public String getLabel(int i) {
            return this.symbols.get(i);
        }

        public int findLabel(String str) {
            if (str != null) {
                for (int i = 0; i < this.symbols.size(); i++) {
                    if (str.equals(this.symbols.get(i))) {
                        return i;
                    }
                }
            }
            return -1;
        }
    }

    static {
        boolean z = true;
        RECORD_START = new ImplicitAction(false);
        RECORD_END = new ImplicitAction(z);
        UNION_END = new ImplicitAction(z);
        FIELD_END = new ImplicitAction(z);
        DEFAULT_END_ACTION = new ImplicitAction(z);
    }
}
