package com.flurry.android;

import android.content.Context;
import android.text.TextUtils;
import com.flurry.android.caching.ObjectData;
import java.util.UUID;

/* loaded from: classes.dex */
final class at extends dr {
    public at(Context context, String str) {
        this.fB = new by(context, str);
    }

    public final String a(ObjectData objectData) {
        String id;
        if (TextUtils.isEmpty(objectData.getId())) {
            id = UUID.randomUUID().toString();
        } else {
            id = objectData.getId();
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < objectData.getKeyValuesListSize()) {
                this.fB.addItem(new bm(objectData.getKeyValues().get(i2).getName(), objectData.getKeyValues().get(i2).getValue(), id, null, objectData.getCollectionName()));
                i = i2 + 1;
            } else {
                return id;
            }
        }
    }

    @Override // com.flurry.android.dr
    protected final boolean a(String str, String str2, String str3, String str4) {
        if (str2.equals(this.fB.getValueByKey(str, str3, str4))) {
            return false;
        }
        b(str3, str, str2);
        this.fB.updateItem(str, str2, str3, str4);
        return true;
    }
}
