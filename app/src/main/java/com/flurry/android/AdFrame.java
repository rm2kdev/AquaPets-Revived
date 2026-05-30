package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;
import java.util.List;

/* loaded from: classes.dex */
class AdFrame extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"AdFrame\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"binding\",\"type\":\"int\"},{\"name\":\"display\",\"type\":\"string\"},{\"name\":\"content\",\"type\":\"string\"},{\"name\":\"adSpaceLayout\",\"type\":{\"type\":\"record\",\"name\":\"AdSpaceLayout\",\"fields\":[{\"name\":\"adWidth\",\"type\":\"int\"},{\"name\":\"adHeight\",\"type\":\"int\"},{\"name\":\"fix\",\"type\":\"string\"},{\"name\":\"format\",\"type\":\"string\"},{\"name\":\"alignment\",\"type\":\"string\"}]}},{\"name\":\"callbacks\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"Callback\",\"fields\":[{\"name\":\"event\",\"type\":\"string\"},{\"name\":\"actions\",\"type\":{\"type\":\"array\",\"items\":\"string\"}}]}}},{\"name\":\"adGuid\",\"type\":\"string\"}]}");
    public int I;
    public CharSequence J;
    public CharSequence K;
    public AdSpaceLayout L;
    public CharSequence M;
    public List<Callback> callbacks;

    AdFrame() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return Integer.valueOf(this.I);
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.callbacks;
            case 5:
                return this.M;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.I = ((Integer) obj).intValue();
                return;
            case 1:
                this.J = (CharSequence) obj;
                return;
            case 2:
                this.K = (CharSequence) obj;
                return;
            case 3:
                this.L = (AdSpaceLayout) obj;
                return;
            case 4:
                this.callbacks = (List) obj;
                return;
            case 5:
                this.M = (CharSequence) obj;
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public final Integer getBinding() {
        return Integer.valueOf(this.I);
    }

    public final CharSequence getDisplay() {
        return this.J;
    }

    public final CharSequence getContent() {
        return this.K;
    }

    public final AdSpaceLayout getAdSpaceLayout() {
        return this.L;
    }

    public final List<Callback> getCallbacks() {
        return this.callbacks;
    }

    public final CharSequence getAdGuid() {
        return this.M;
    }

    public class Builder extends SpecificRecordBuilderBase<AdFrame> implements RecordBuilder<AdFrame> {
        private int I;
        private CharSequence J;
        private CharSequence K;
        private AdSpaceLayout L;
        private CharSequence M;
        private List<Callback> callbacks;

        private Builder() {
            super(AdFrame.SCHEMA$);
        }

        public Integer getBinding() {
            return Integer.valueOf(this.I);
        }

        public Builder setBinding(int i) {
            validate(fields()[0], Integer.valueOf(i));
            this.I = i;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasBinding() {
            return fieldSetFlags()[0];
        }

        public Builder clearBinding() {
            fieldSetFlags()[0] = false;
            return this;
        }

        public CharSequence getDisplay() {
            return this.J;
        }

        public Builder setDisplay(CharSequence charSequence) {
            validate(fields()[1], charSequence);
            this.J = charSequence;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasDisplay() {
            return fieldSetFlags()[1];
        }

        public Builder clearDisplay() {
            this.J = null;
            fieldSetFlags()[1] = false;
            return this;
        }

        public CharSequence getContent() {
            return this.K;
        }

        public Builder setContent(CharSequence charSequence) {
            validate(fields()[2], charSequence);
            this.K = charSequence;
            fieldSetFlags()[2] = true;
            return this;
        }

        public boolean hasContent() {
            return fieldSetFlags()[2];
        }

        public Builder clearContent() {
            this.K = null;
            fieldSetFlags()[2] = false;
            return this;
        }

        public AdSpaceLayout getAdSpaceLayout() {
            return this.L;
        }

        public Builder setAdSpaceLayout(AdSpaceLayout adSpaceLayout) {
            validate(fields()[3], adSpaceLayout);
            this.L = adSpaceLayout;
            fieldSetFlags()[3] = true;
            return this;
        }

        public boolean hasAdSpaceLayout() {
            return fieldSetFlags()[3];
        }

        public Builder clearAdSpaceLayout() {
            this.L = null;
            fieldSetFlags()[3] = false;
            return this;
        }

        public List<Callback> getCallbacks() {
            return this.callbacks;
        }

        public Builder setCallbacks(List<Callback> list) {
            validate(fields()[4], list);
            this.callbacks = list;
            fieldSetFlags()[4] = true;
            return this;
        }

        public boolean hasCallbacks() {
            return fieldSetFlags()[4];
        }

        public Builder clearCallbacks() {
            this.callbacks = null;
            fieldSetFlags()[4] = false;
            return this;
        }

        public CharSequence getAdGuid() {
            return this.M;
        }

        public Builder setAdGuid(CharSequence charSequence) {
            validate(fields()[5], charSequence);
            this.M = charSequence;
            fieldSetFlags()[5] = true;
            return this;
        }

        public boolean hasAdGuid() {
            return fieldSetFlags()[5];
        }

        public Builder clearAdGuid() {
            this.M = null;
            fieldSetFlags()[5] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public AdFrame build() {
            try {
                AdFrame adFrame = new AdFrame();
                adFrame.I = fieldSetFlags()[0] ? this.I : ((Integer) defaultValue(fields()[0])).intValue();
                adFrame.J = fieldSetFlags()[1] ? this.J : (CharSequence) defaultValue(fields()[1]);
                adFrame.K = fieldSetFlags()[2] ? this.K : (CharSequence) defaultValue(fields()[2]);
                adFrame.L = fieldSetFlags()[3] ? this.L : (AdSpaceLayout) defaultValue(fields()[3]);
                adFrame.callbacks = fieldSetFlags()[4] ? this.callbacks : (List) defaultValue(fields()[4]);
                adFrame.M = fieldSetFlags()[5] ? this.M : (CharSequence) defaultValue(fields()[5]);
                return adFrame;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
