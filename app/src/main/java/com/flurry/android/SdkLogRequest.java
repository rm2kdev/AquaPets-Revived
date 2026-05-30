package com.flurry.android;

import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;
import java.util.List;

/* loaded from: classes.dex */
class SdkLogRequest extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"SdkLogRequest\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"apiKey\",\"type\":\"string\"},{\"name\":\"adReportedIds\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"AdReportedId\",\"fields\":[{\"name\":\"type\",\"type\":\"int\"},{\"name\":\"id\",\"type\":\"bytes\"}]}}},{\"name\":\"sdkAdLogs\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"SdkAdLog\",\"fields\":[{\"name\":\"sessionId\",\"type\":\"long\"},{\"name\":\"adLogGUID\",\"type\":\"string\"},{\"name\":\"sdkAdEvents\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"SdkAdEvent\",\"fields\":[{\"name\":\"type\",\"type\":\"string\"},{\"name\":\"params\",\"type\":{\"type\":\"map\",\"values\":\"string\"}},{\"name\":\"timeOffset\",\"type\":\"long\"}]}}}]}}},{\"name\":\"agentTimestamp\",\"type\":\"long\"},{\"name\":\"testDevice\",\"type\":\"boolean\",\"default\":false}]}");
    public List<SdkAdLog> cR;
    public long cS;
    public CharSequence ch;
    public List<AdReportedId> ck;
    public boolean cm;

    SdkLogRequest() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return this.ch;
            case 1:
                return this.ck;
            case 2:
                return this.cR;
            case 3:
                return Long.valueOf(this.cS);
            case 4:
                return Boolean.valueOf(this.cm);
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.ch = (CharSequence) obj;
                return;
            case 1:
                this.ck = (List) obj;
                return;
            case 2:
                this.cR = (List) obj;
                return;
            case 3:
                this.cS = ((Long) obj).longValue();
                return;
            case 4:
                this.cm = ((Boolean) obj).booleanValue();
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public static Builder X() {
        return new Builder();
    }

    public class Builder extends SpecificRecordBuilderBase<SdkLogRequest> implements RecordBuilder<SdkLogRequest> {
        private List<SdkAdLog> cR;
        private long cS;
        private CharSequence ch;
        private List<AdReportedId> ck;
        private boolean cm;

        /* synthetic */ Builder() {
            this((byte) 0);
        }

        private Builder(byte b) {
            super(SdkLogRequest.SCHEMA$);
        }

        public CharSequence getApiKey() {
            return this.ch;
        }

        public Builder setApiKey(CharSequence charSequence) {
            validate(fields()[0], charSequence);
            this.ch = charSequence;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasApiKey() {
            return fieldSetFlags()[0];
        }

        public Builder clearApiKey() {
            this.ch = null;
            fieldSetFlags()[0] = false;
            return this;
        }

        public List<AdReportedId> getAdReportedIds() {
            return this.ck;
        }

        public Builder setAdReportedIds(List<AdReportedId> list) {
            validate(fields()[1], list);
            this.ck = list;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasAdReportedIds() {
            return fieldSetFlags()[1];
        }

        public Builder clearAdReportedIds() {
            this.ck = null;
            fieldSetFlags()[1] = false;
            return this;
        }

        public List<SdkAdLog> getSdkAdLogs() {
            return this.cR;
        }

        public Builder setSdkAdLogs(List<SdkAdLog> list) {
            validate(fields()[2], list);
            this.cR = list;
            fieldSetFlags()[2] = true;
            return this;
        }

        public boolean hasSdkAdLogs() {
            return fieldSetFlags()[2];
        }

        public Builder clearSdkAdLogs() {
            this.cR = null;
            fieldSetFlags()[2] = false;
            return this;
        }

        public Long getAgentTimestamp() {
            return Long.valueOf(this.cS);
        }

        public Builder setAgentTimestamp(long j) {
            validate(fields()[3], Long.valueOf(j));
            this.cS = j;
            fieldSetFlags()[3] = true;
            return this;
        }

        public boolean hasAgentTimestamp() {
            return fieldSetFlags()[3];
        }

        public Builder clearAgentTimestamp() {
            fieldSetFlags()[3] = false;
            return this;
        }

        public Boolean getTestDevice() {
            return Boolean.valueOf(this.cm);
        }

        public Builder setTestDevice(boolean z) {
            validate(fields()[4], Boolean.valueOf(z));
            this.cm = z;
            fieldSetFlags()[4] = true;
            return this;
        }

        public boolean hasTestDevice() {
            return fieldSetFlags()[4];
        }

        public Builder clearTestDevice() {
            fieldSetFlags()[4] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public SdkLogRequest build() {
            try {
                SdkLogRequest sdkLogRequest = new SdkLogRequest();
                sdkLogRequest.ch = fieldSetFlags()[0] ? this.ch : (CharSequence) defaultValue(fields()[0]);
                sdkLogRequest.ck = fieldSetFlags()[1] ? this.ck : (List) defaultValue(fields()[1]);
                sdkLogRequest.cR = fieldSetFlags()[2] ? this.cR : (List) defaultValue(fields()[2]);
                sdkLogRequest.cS = fieldSetFlags()[3] ? this.cS : ((Long) defaultValue(fields()[3])).longValue();
                sdkLogRequest.cm = fieldSetFlags()[4] ? this.cm : ((Boolean) defaultValue(fields()[4])).booleanValue();
                return sdkLogRequest;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
