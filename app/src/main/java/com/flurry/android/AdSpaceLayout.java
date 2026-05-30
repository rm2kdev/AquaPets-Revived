package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;

/* loaded from: classes.dex */
class AdSpaceLayout extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"AdSpaceLayout\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"adWidth\",\"type\":\"int\"},{\"name\":\"adHeight\",\"type\":\"int\"},{\"name\":\"fix\",\"type\":\"string\"},{\"name\":\"format\",\"type\":\"string\"},{\"name\":\"alignment\",\"type\":\"string\"}]}");
    public int cU;
    public int cV;
    public CharSequence cW;
    public CharSequence cX;
    public CharSequence cY;

    AdSpaceLayout() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return Integer.valueOf(this.cU);
            case 1:
                return Integer.valueOf(this.cV);
            case 2:
                return this.cW;
            case 3:
                return this.cX;
            case 4:
                return this.cY;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.cU = ((Integer) obj).intValue();
                return;
            case 1:
                this.cV = ((Integer) obj).intValue();
                return;
            case 2:
                this.cW = (CharSequence) obj;
                return;
            case 3:
                this.cX = (CharSequence) obj;
                return;
            case 4:
                this.cY = (CharSequence) obj;
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public final Integer getAdWidth() {
        return Integer.valueOf(this.cU);
    }

    public final Integer getAdHeight() {
        return Integer.valueOf(this.cV);
    }

    public final CharSequence getFix() {
        return this.cW;
    }

    public final CharSequence getFormat() {
        return this.cX;
    }

    public final CharSequence getAlignment() {
        return this.cY;
    }

    public class Builder extends SpecificRecordBuilderBase<AdSpaceLayout> implements RecordBuilder<AdSpaceLayout> {
        private int cU;
        private int cV;
        private CharSequence cW;
        private CharSequence cX;
        private CharSequence cY;

        private Builder() {
            super(AdSpaceLayout.SCHEMA$);
        }

        public Integer getAdWidth() {
            return Integer.valueOf(this.cU);
        }

        public Builder setAdWidth(int i) {
            validate(fields()[0], Integer.valueOf(i));
            this.cU = i;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasAdWidth() {
            return fieldSetFlags()[0];
        }

        public Builder clearAdWidth() {
            fieldSetFlags()[0] = false;
            return this;
        }

        public Integer getAdHeight() {
            return Integer.valueOf(this.cV);
        }

        public Builder setAdHeight(int i) {
            validate(fields()[1], Integer.valueOf(i));
            this.cV = i;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasAdHeight() {
            return fieldSetFlags()[1];
        }

        public Builder clearAdHeight() {
            fieldSetFlags()[1] = false;
            return this;
        }

        public CharSequence getFix() {
            return this.cW;
        }

        public Builder setFix(CharSequence charSequence) {
            validate(fields()[2], charSequence);
            this.cW = charSequence;
            fieldSetFlags()[2] = true;
            return this;
        }

        public boolean hasFix() {
            return fieldSetFlags()[2];
        }

        public Builder clearFix() {
            this.cW = null;
            fieldSetFlags()[2] = false;
            return this;
        }

        public CharSequence getFormat() {
            return this.cX;
        }

        public Builder setFormat(CharSequence charSequence) {
            validate(fields()[3], charSequence);
            this.cX = charSequence;
            fieldSetFlags()[3] = true;
            return this;
        }

        public boolean hasFormat() {
            return fieldSetFlags()[3];
        }

        public Builder clearFormat() {
            this.cX = null;
            fieldSetFlags()[3] = false;
            return this;
        }

        public CharSequence getAlignment() {
            return this.cY;
        }

        public Builder setAlignment(CharSequence charSequence) {
            validate(fields()[4], charSequence);
            this.cY = charSequence;
            fieldSetFlags()[4] = true;
            return this;
        }

        public boolean hasAlignment() {
            return fieldSetFlags()[4];
        }

        public Builder clearAlignment() {
            this.cY = null;
            fieldSetFlags()[4] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public AdSpaceLayout build() {
            try {
                AdSpaceLayout adSpaceLayout = new AdSpaceLayout();
                adSpaceLayout.cU = fieldSetFlags()[0] ? this.cU : ((Integer) defaultValue(fields()[0])).intValue();
                adSpaceLayout.cV = fieldSetFlags()[1] ? this.cV : ((Integer) defaultValue(fields()[1])).intValue();
                adSpaceLayout.cW = fieldSetFlags()[2] ? this.cW : (CharSequence) defaultValue(fields()[2]);
                adSpaceLayout.cX = fieldSetFlags()[3] ? this.cX : (CharSequence) defaultValue(fields()[3]);
                adSpaceLayout.cY = fieldSetFlags()[4] ? this.cY : (CharSequence) defaultValue(fields()[4]);
                return adSpaceLayout;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
