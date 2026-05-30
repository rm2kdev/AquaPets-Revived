package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;

/* loaded from: classes.dex */
class AdViewContainer extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"AdViewContainer\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"viewWidth\",\"type\":\"int\",\"default\":0},{\"name\":\"viewHeight\",\"type\":\"int\",\"default\":0},{\"name\":\"screenWidth\",\"type\":\"int\",\"default\":0},{\"name\":\"screenHeight\",\"type\":\"int\",\"default\":0},{\"name\":\"density\",\"type\":\"float\",\"default\":1.0}]}");
    public int bp;
    public int bq;
    public int br;
    public int bs;
    public float density;

    AdViewContainer() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return Integer.valueOf(this.bp);
            case 1:
                return Integer.valueOf(this.bq);
            case 2:
                return Integer.valueOf(this.br);
            case 3:
                return Integer.valueOf(this.bs);
            case 4:
                return Float.valueOf(this.density);
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.bp = ((Integer) obj).intValue();
                return;
            case 1:
                this.bq = ((Integer) obj).intValue();
                return;
            case 2:
                this.br = ((Integer) obj).intValue();
                return;
            case 3:
                this.bs = ((Integer) obj).intValue();
                return;
            case 4:
                this.density = ((Float) obj).floatValue();
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public static Builder B() {
        return new Builder();
    }

    public class Builder extends SpecificRecordBuilderBase<AdViewContainer> implements RecordBuilder<AdViewContainer> {
        private int bp;
        private int bq;
        private int br;
        private int bs;
        private float density;

        /* synthetic */ Builder() {
            this((byte) 0);
        }

        private Builder(byte b) {
            super(AdViewContainer.SCHEMA$);
        }

        public Integer getViewWidth() {
            return Integer.valueOf(this.bp);
        }

        public Builder setViewWidth(int i) {
            validate(fields()[0], Integer.valueOf(i));
            this.bp = i;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasViewWidth() {
            return fieldSetFlags()[0];
        }

        public Builder clearViewWidth() {
            fieldSetFlags()[0] = false;
            return this;
        }

        public Integer getViewHeight() {
            return Integer.valueOf(this.bq);
        }

        public Builder setViewHeight(int i) {
            validate(fields()[1], Integer.valueOf(i));
            this.bq = i;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasViewHeight() {
            return fieldSetFlags()[1];
        }

        public Builder clearViewHeight() {
            fieldSetFlags()[1] = false;
            return this;
        }

        public Integer getScreenWidth() {
            return Integer.valueOf(this.br);
        }

        public Builder setScreenWidth(int i) {
            validate(fields()[2], Integer.valueOf(i));
            this.br = i;
            fieldSetFlags()[2] = true;
            return this;
        }

        public boolean hasScreenWidth() {
            return fieldSetFlags()[2];
        }

        public Builder clearScreenWidth() {
            fieldSetFlags()[2] = false;
            return this;
        }

        public Integer getScreenHeight() {
            return Integer.valueOf(this.bs);
        }

        public Builder setScreenHeight(int i) {
            validate(fields()[3], Integer.valueOf(i));
            this.bs = i;
            fieldSetFlags()[3] = true;
            return this;
        }

        public boolean hasScreenHeight() {
            return fieldSetFlags()[3];
        }

        public Builder clearScreenHeight() {
            fieldSetFlags()[3] = false;
            return this;
        }

        public Float getDensity() {
            return Float.valueOf(this.density);
        }

        public Builder setDensity(float f) {
            validate(fields()[4], Float.valueOf(f));
            this.density = f;
            fieldSetFlags()[4] = true;
            return this;
        }

        public boolean hasDensity() {
            return fieldSetFlags()[4];
        }

        public Builder clearDensity() {
            fieldSetFlags()[4] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public AdViewContainer build() {
            try {
                AdViewContainer adViewContainer = new AdViewContainer();
                adViewContainer.bp = fieldSetFlags()[0] ? this.bp : ((Integer) defaultValue(fields()[0])).intValue();
                adViewContainer.bq = fieldSetFlags()[1] ? this.bq : ((Integer) defaultValue(fields()[1])).intValue();
                adViewContainer.br = fieldSetFlags()[2] ? this.br : ((Integer) defaultValue(fields()[2])).intValue();
                adViewContainer.bs = fieldSetFlags()[3] ? this.bs : ((Integer) defaultValue(fields()[3])).intValue();
                adViewContainer.density = fieldSetFlags()[4] ? this.density : ((Float) defaultValue(fields()[4])).floatValue();
                return adViewContainer;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
