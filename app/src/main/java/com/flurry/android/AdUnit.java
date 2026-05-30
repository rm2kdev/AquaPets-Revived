package com.flurry.android;

import com.facebook.android.R;
import com.flurry.org.apache.avro.AvroRuntimeException;
import com.flurry.org.apache.avro.Schema;
import com.flurry.org.apache.avro.data.RecordBuilder;
import com.flurry.org.apache.avro.specific.SpecificRecord;
import com.flurry.org.apache.avro.specific.SpecificRecordBase;
import com.flurry.org.apache.avro.specific.SpecificRecordBuilderBase;
import java.util.List;

/* loaded from: classes.dex */
class AdUnit extends SpecificRecordBase implements SpecificRecord {
    public static final Schema SCHEMA$ = new Schema.Parser().parse("{\"type\":\"record\",\"name\":\"AdUnit\",\"namespace\":\"com.flurry.android\",\"fields\":[{\"name\":\"adSpace\",\"type\":\"string\"},{\"name\":\"expiration\",\"type\":\"long\"},{\"name\":\"adFrames\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"AdFrame\",\"fields\":[{\"name\":\"binding\",\"type\":\"int\"},{\"name\":\"display\",\"type\":\"string\"},{\"name\":\"content\",\"type\":\"string\"},{\"name\":\"adSpaceLayout\",\"type\":{\"type\":\"record\",\"name\":\"AdSpaceLayout\",\"fields\":[{\"name\":\"adWidth\",\"type\":\"int\"},{\"name\":\"adHeight\",\"type\":\"int\"},{\"name\":\"fix\",\"type\":\"string\"},{\"name\":\"format\",\"type\":\"string\"},{\"name\":\"alignment\",\"type\":\"string\"}]}},{\"name\":\"callbacks\",\"type\":{\"type\":\"array\",\"items\":{\"type\":\"record\",\"name\":\"Callback\",\"fields\":[{\"name\":\"event\",\"type\":\"string\"},{\"name\":\"actions\",\"type\":{\"type\":\"array\",\"items\":\"string\"}}]}}},{\"name\":\"adGuid\",\"type\":\"string\"}]}}},{\"name\":\"combinable\",\"type\":\"int\",\"default\":0},{\"name\":\"groupId\",\"type\":\"string\"},{\"name\":\"idHash\",\"type\":\"string\",\"default\":\"null\"},{\"name\":\"serveTime\",\"type\":\"long\"},{\"name\":\"newCap\",\"type\":\"int\",\"default\":-1},{\"name\":\"previousCap\",\"type\":\"int\",\"default\":-1},{\"name\":\"previousCapType\",\"type\":\"int\",\"default\":0},{\"name\":\"expirationTime\",\"type\":\"long\"},{\"name\":\"price\",\"type\":\"long\",\"default\":0},{\"name\":\"adomain\",\"type\":\"string\",\"default\":\"null\"}]}");
    public CharSequence bE;
    public long bF;
    public List<AdFrame> bG;
    public int bH;
    public CharSequence bI;
    public CharSequence bJ;
    public long bK;
    public int bL;
    public int bM;
    public int bN;
    public long bO;
    public long bP;
    public CharSequence bQ;

    AdUnit() {
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.GenericContainer
    public Schema getSchema() {
        return SCHEMA$;
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public Object get(int i) {
        switch (i) {
            case 0:
                return this.bE;
            case 1:
                return Long.valueOf(this.bF);
            case 2:
                return this.bG;
            case 3:
                return Integer.valueOf(this.bH);
            case 4:
                return this.bI;
            case 5:
                return this.bJ;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                return Long.valueOf(this.bK);
            case 7:
                return Integer.valueOf(this.bL);
            case 8:
                return Integer.valueOf(this.bM);
            case 9:
                return Integer.valueOf(this.bN);
            case 10:
                return Long.valueOf(this.bO);
            case 11:
                return Long.valueOf(this.bP);
            case 12:
                return this.bQ;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    @Override // com.flurry.org.apache.avro.specific.SpecificRecordBase, com.flurry.org.apache.avro.generic.IndexedRecord
    public void put(int i, Object obj) {
        switch (i) {
            case 0:
                this.bE = (CharSequence) obj;
                return;
            case 1:
                this.bF = ((Long) obj).longValue();
                return;
            case 2:
                this.bG = (List) obj;
                return;
            case 3:
                this.bH = ((Integer) obj).intValue();
                return;
            case 4:
                this.bI = (CharSequence) obj;
                return;
            case 5:
                this.bJ = (CharSequence) obj;
                return;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                this.bK = ((Long) obj).longValue();
                return;
            case 7:
                this.bL = ((Integer) obj).intValue();
                return;
            case 8:
                this.bM = ((Integer) obj).intValue();
                return;
            case 9:
                this.bN = ((Integer) obj).intValue();
                return;
            case 10:
                this.bO = ((Long) obj).longValue();
                return;
            case 11:
                this.bP = ((Long) obj).longValue();
                return;
            case 12:
                this.bQ = (CharSequence) obj;
                return;
            default:
                throw new AvroRuntimeException("Bad index");
        }
    }

    public final CharSequence getAdSpace() {
        return this.bE;
    }

    public final Long getExpiration() {
        return Long.valueOf(this.bF);
    }

    public final List<AdFrame> getAdFrames() {
        return this.bG;
    }

    public final Integer getCombinable() {
        return Integer.valueOf(this.bH);
    }

    public final CharSequence getGroupId() {
        return this.bI;
    }

    public final CharSequence getIdHash() {
        return this.bJ;
    }

    public final Long getServeTime() {
        return Long.valueOf(this.bK);
    }

    public final Integer getNewCap() {
        return Integer.valueOf(this.bL);
    }

    public final Integer getPreviousCap() {
        return Integer.valueOf(this.bM);
    }

    public final Integer getPreviousCapType() {
        return Integer.valueOf(this.bN);
    }

    public final Long getExpirationTime() {
        return Long.valueOf(this.bO);
    }

    public class Builder extends SpecificRecordBuilderBase<AdUnit> implements RecordBuilder<AdUnit> {
        private CharSequence bE;
        private long bF;
        private List<AdFrame> bG;
        private int bH;
        private CharSequence bI;
        private CharSequence bJ;
        private long bK;
        private int bL;
        private int bM;
        private int bN;
        private long bO;
        private long bP;
        private CharSequence bQ;

        private Builder() {
            super(AdUnit.SCHEMA$);
        }

        public CharSequence getAdSpace() {
            return this.bE;
        }

        public Builder setAdSpace(CharSequence charSequence) {
            validate(fields()[0], charSequence);
            this.bE = charSequence;
            fieldSetFlags()[0] = true;
            return this;
        }

        public boolean hasAdSpace() {
            return fieldSetFlags()[0];
        }

        public Builder clearAdSpace() {
            this.bE = null;
            fieldSetFlags()[0] = false;
            return this;
        }

        public Long getExpiration() {
            return Long.valueOf(this.bF);
        }

        public Builder setExpiration(long j) {
            validate(fields()[1], Long.valueOf(j));
            this.bF = j;
            fieldSetFlags()[1] = true;
            return this;
        }

        public boolean hasExpiration() {
            return fieldSetFlags()[1];
        }

        public Builder clearExpiration() {
            fieldSetFlags()[1] = false;
            return this;
        }

        public List<AdFrame> getAdFrames() {
            return this.bG;
        }

        public Builder setAdFrames(List<AdFrame> list) {
            validate(fields()[2], list);
            this.bG = list;
            fieldSetFlags()[2] = true;
            return this;
        }

        public boolean hasAdFrames() {
            return fieldSetFlags()[2];
        }

        public Builder clearAdFrames() {
            this.bG = null;
            fieldSetFlags()[2] = false;
            return this;
        }

        public Integer getCombinable() {
            return Integer.valueOf(this.bH);
        }

        public Builder setCombinable(int i) {
            validate(fields()[3], Integer.valueOf(i));
            this.bH = i;
            fieldSetFlags()[3] = true;
            return this;
        }

        public boolean hasCombinable() {
            return fieldSetFlags()[3];
        }

        public Builder clearCombinable() {
            fieldSetFlags()[3] = false;
            return this;
        }

        public CharSequence getGroupId() {
            return this.bI;
        }

        public Builder setGroupId(CharSequence charSequence) {
            validate(fields()[4], charSequence);
            this.bI = charSequence;
            fieldSetFlags()[4] = true;
            return this;
        }

        public boolean hasGroupId() {
            return fieldSetFlags()[4];
        }

        public Builder clearGroupId() {
            this.bI = null;
            fieldSetFlags()[4] = false;
            return this;
        }

        public CharSequence getIdHash() {
            return this.bJ;
        }

        public Builder setIdHash(CharSequence charSequence) {
            validate(fields()[5], charSequence);
            this.bJ = charSequence;
            fieldSetFlags()[5] = true;
            return this;
        }

        public boolean hasIdHash() {
            return fieldSetFlags()[5];
        }

        public Builder clearIdHash() {
            this.bJ = null;
            fieldSetFlags()[5] = false;
            return this;
        }

        public Long getServeTime() {
            return Long.valueOf(this.bK);
        }

        public Builder setServeTime(long j) {
            validate(fields()[6], Long.valueOf(j));
            this.bK = j;
            fieldSetFlags()[6] = true;
            return this;
        }

        public boolean hasServeTime() {
            return fieldSetFlags()[6];
        }

        public Builder clearServeTime() {
            fieldSetFlags()[6] = false;
            return this;
        }

        public Integer getNewCap() {
            return Integer.valueOf(this.bL);
        }

        public Builder setNewCap(int i) {
            validate(fields()[7], Integer.valueOf(i));
            this.bL = i;
            fieldSetFlags()[7] = true;
            return this;
        }

        public boolean hasNewCap() {
            return fieldSetFlags()[7];
        }

        public Builder clearNewCap() {
            fieldSetFlags()[7] = false;
            return this;
        }

        public Integer getPreviousCap() {
            return Integer.valueOf(this.bM);
        }

        public Builder setPreviousCap(int i) {
            validate(fields()[8], Integer.valueOf(i));
            this.bM = i;
            fieldSetFlags()[8] = true;
            return this;
        }

        public boolean hasPreviousCap() {
            return fieldSetFlags()[8];
        }

        public Builder clearPreviousCap() {
            fieldSetFlags()[8] = false;
            return this;
        }

        public Integer getPreviousCapType() {
            return Integer.valueOf(this.bN);
        }

        public Builder setPreviousCapType(int i) {
            validate(fields()[9], Integer.valueOf(i));
            this.bN = i;
            fieldSetFlags()[9] = true;
            return this;
        }

        public boolean hasPreviousCapType() {
            return fieldSetFlags()[9];
        }

        public Builder clearPreviousCapType() {
            fieldSetFlags()[9] = false;
            return this;
        }

        public Long getExpirationTime() {
            return Long.valueOf(this.bO);
        }

        public Builder setExpirationTime(long j) {
            validate(fields()[10], Long.valueOf(j));
            this.bO = j;
            fieldSetFlags()[10] = true;
            return this;
        }

        public boolean hasExpirationTime() {
            return fieldSetFlags()[10];
        }

        public Builder clearExpirationTime() {
            fieldSetFlags()[10] = false;
            return this;
        }

        public Long getPrice() {
            return Long.valueOf(this.bP);
        }

        public Builder setPrice(long j) {
            validate(fields()[11], Long.valueOf(j));
            this.bP = j;
            fieldSetFlags()[11] = true;
            return this;
        }

        public boolean hasPrice() {
            return fieldSetFlags()[11];
        }

        public Builder clearPrice() {
            fieldSetFlags()[11] = false;
            return this;
        }

        public CharSequence getAdomain() {
            return this.bQ;
        }

        public Builder setAdomain(CharSequence charSequence) {
            validate(fields()[12], charSequence);
            this.bQ = charSequence;
            fieldSetFlags()[12] = true;
            return this;
        }

        public boolean hasAdomain() {
            return fieldSetFlags()[12];
        }

        public Builder clearAdomain() {
            this.bQ = null;
            fieldSetFlags()[12] = false;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.flurry.org.apache.avro.data.RecordBuilder
        public AdUnit build() {
            try {
                AdUnit adUnit = new AdUnit();
                adUnit.bE = fieldSetFlags()[0] ? this.bE : (CharSequence) defaultValue(fields()[0]);
                adUnit.bF = fieldSetFlags()[1] ? this.bF : ((Long) defaultValue(fields()[1])).longValue();
                adUnit.bG = fieldSetFlags()[2] ? this.bG : (List) defaultValue(fields()[2]);
                adUnit.bH = fieldSetFlags()[3] ? this.bH : ((Integer) defaultValue(fields()[3])).intValue();
                adUnit.bI = fieldSetFlags()[4] ? this.bI : (CharSequence) defaultValue(fields()[4]);
                adUnit.bJ = fieldSetFlags()[5] ? this.bJ : (CharSequence) defaultValue(fields()[5]);
                adUnit.bK = fieldSetFlags()[6] ? this.bK : ((Long) defaultValue(fields()[6])).longValue();
                adUnit.bL = fieldSetFlags()[7] ? this.bL : ((Integer) defaultValue(fields()[7])).intValue();
                adUnit.bM = fieldSetFlags()[8] ? this.bM : ((Integer) defaultValue(fields()[8])).intValue();
                adUnit.bN = fieldSetFlags()[9] ? this.bN : ((Integer) defaultValue(fields()[9])).intValue();
                adUnit.bO = fieldSetFlags()[10] ? this.bO : ((Long) defaultValue(fields()[10])).longValue();
                adUnit.bP = fieldSetFlags()[11] ? this.bP : ((Long) defaultValue(fields()[11])).longValue();
                adUnit.bQ = fieldSetFlags()[12] ? this.bQ : (CharSequence) defaultValue(fields()[12]);
                return adUnit;
            } catch (Exception e) {
                throw new AvroRuntimeException(e);
            }
        }
    }
}
