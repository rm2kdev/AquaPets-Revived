package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;
import java.util.List;

/* loaded from: classes.dex */
class AdResponse extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"AdResponse\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"adUnits\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"AdUnit\",\"fields\":[{\"name\":\"adSpace\",\"type\":\"string\"},{\"name\":\"expiration\",\"type\":\"long\"},{\"name\":\"adFrames\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"AdFrame\",\"fields\":[{\"name\":\"binding\",\"type\":\"int\"},{\"name\":\"display\",\"type\":\"string\"},{\"name\":\"content\",\"type\":\"string\"},{\"name\":\"adSpaceLayout\",\"type\":{\"type\":\"record\",\"name\":\"AdSpaceLayout\",\"fields\":[{\"name\":\"adWidth\",\"type\":\"int\"},{\"name\":\"adHeight\",\"type\":\"int\"},{\"name\":\"fix\",\"type\":\"string\"},{\"name\":\"format\",\"type\":\"string\"},{\"name\":\"alignment\",\"type\":\"string\"}]}},{\"name\":\"callbacks\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"Callback\",\"fields\":[{\"name\":\"event\",\"type\":\"string\"},{\"name\":\"actions\",\"type\":{\"type\":\"array\",\"items\":\"string\"}}]}}},{\"name\":\"adGuid\",\"type\":\"string\"}]}}},{\"name\":\"combinable\",\"type\":\"int\",\"default\":0},{\"name\":\"groupId\",\"type\":\"string\"},{\"name\":\"idHash\",\"type\":\"string\",\"default\":\"null\"},{\"name\":\"serveTime\",\"type\":\"long\"},{\"name\":\"newCap\",\"type\":\"int\",\"default\":-1},{\"name\":\"previousCap\",\"type\":\"int\",\"default\":-1},{\"name\":\"previousCapType\",\"type\":\"int\",\"default\":0},{\"name\":\"expirationTime\",\"type\":\"long\"},{\"name\":\"price\",\"type\":\"long\",\"default\":0},{\"name\":\"adomain\",\"type\":\"string\",\"default\":\"null\"}]}}},{\"name\":\"errors\",\"type\":{\"type\":\"array\",\"items\":\"string\"},\"default\":[]}]}");
    public List<CharSequence> fq;
    public List<AdUnit> gk;

    AdResponse() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return this.gk;
            case 1:
                return this.fq;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.gk = (List) obj;
                return;
            case 1:
                this.fq = (List) obj;
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public final List<AdUnit> getAdUnits() {
        return this.gk;
    }

    public final List<CharSequence> getErrors() {
        return this.fq;
    }

    public class Builder extends SpecificRecordBuilderBase<AdResponse> implements RecordBuilder<AdResponse> {
        private List<CharSequence> fq;
        private List<AdUnit> gk;

        private Builder() {
            super(AdResponse.SCHEMA$);
        }

        public List<AdUnit> getAdUnits() {
            return this.gk;
        }

        public Builder setAdUnits(List<AdUnit> list) {
            validate(fields()[0], list);
            this.gk = list;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasAdUnits() {
            return fieldSetFlags()[0];
        }

        public Builder clearAdUnits() {
            this.gk = null;
            fieldSetFlags()[0] = false;
            return this;
        }

        public List<CharSequence> getErrors() {
            return this.fq;
        }

        public Builder setErrors(List<CharSequence> list) {
            validate(fields()[1], list);
            this.fq = list;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasErrors() {
            return fieldSetFlags()[1];
        }

        public Builder clearErrors() {
            this.fq = null;
            fieldSetFlags()[1] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public AdResponse build() {
            try {
                AdResponse adResponse = new AdResponse();
                adResponse.gk = fieldSetFlags()[0] ? this.gk : (List) defaultValue(fields()[0]);
                adResponse.fq = fieldSetFlags()[1] ? this.fq : (List) defaultValue(fields()[1]);
                return adResponse;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
