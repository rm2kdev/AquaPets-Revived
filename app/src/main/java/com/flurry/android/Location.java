package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;

/* loaded from: classes.dex */
class Location extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"Location\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"lat\",\"type\":\"float\",\"default\":0.0},{\"name\":\"lon\",\"type\":\"float\",\"default\":0.0}]}");
    public float eO;
    public float eP;

    Location() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return Float.valueOf(this.eO);
            case 1:
                return Float.valueOf(this.eP);
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.eO = ((Float) obj).floatValue();
                return;
            case 1:
                this.eP = ((Float) obj).floatValue();
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public static Builder bS() {
        return new Builder();
    }

    public class Builder extends SpecificRecordBuilderBase<Location> implements RecordBuilder<Location> {
        private float eO;
        private float eP;

        /* synthetic */ Builder() {
            this((byte) 0);
        }

        private Builder(byte b) {
            super(Location.SCHEMA$);
        }

        public Float getLat() {
            return Float.valueOf(this.eO);
        }

        public Builder setLat(float f) {
            validate(fields()[0], Float.valueOf(f));
            this.eO = f;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasLat() {
            return fieldSetFlags()[0];
        }

        public Builder clearLat() {
            fieldSetFlags()[0] = false;
            return this;
        }

        public Float getLon() {
            return Float.valueOf(this.eP);
        }

        public Builder setLon(float f) {
            validate(fields()[1], Float.valueOf(f));
            this.eP = f;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasLon() {
            return fieldSetFlags()[1];
        }

        public Builder clearLon() {
            fieldSetFlags()[1] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public Location build() {
            try {
                Location location = new Location();
                location.eO = fieldSetFlags()[0] ? this.eO : ((Float) defaultValue(fields()[0])).floatValue();
                location.eP = fieldSetFlags()[1] ? this.eP : ((Float) defaultValue(fields()[1])).floatValue();
                return location;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
