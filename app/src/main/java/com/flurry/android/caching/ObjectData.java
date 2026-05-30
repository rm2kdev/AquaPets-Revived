package com.flurry.android.caching;

import com.bionicpanda.aquapets.game.PlayerData;
import java.util.Vector;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes.dex */
public class ObjectData {
    ExecutorType iW;
    private int iX;
    protected String mCollectionName;
    protected String mId;
    protected Vector<NameValuePair> mKeyValueList;

    public enum ExecutorType {
        OBJECT,
        USER,
        NONE
    }

    public ObjectData(String str) {
        this.mId = PlayerData.csf;
        this.mCollectionName = PlayerData.csf;
        this.mKeyValueList = new Vector<>();
        this.iW = ExecutorType.NONE;
        this.iX = 31;
        this.mId = str;
        this.iW = ExecutorType.USER;
    }

    public ObjectData(String str, String str2) {
        this.mId = PlayerData.csf;
        this.mCollectionName = PlayerData.csf;
        this.mKeyValueList = new Vector<>();
        this.iW = ExecutorType.NONE;
        this.iX = 31;
        this.mId = str;
        this.mCollectionName = str2;
        this.iW = ExecutorType.OBJECT;
    }

    public void addKeyValue(String str, String str2) {
        this.mKeyValueList.add(new BasicNameValuePair(str, str2));
    }

    public void setKeyValues(Vector<NameValuePair> vector) {
        this.mKeyValueList = vector;
    }

    public Vector<NameValuePair> getKeyValues() {
        return this.mKeyValueList;
    }

    public boolean isUser() {
        return this.iW != ExecutorType.OBJECT && this.iW == ExecutorType.USER;
    }

    public boolean isObject() {
        if (this.iW == ExecutorType.OBJECT) {
            return true;
        }
        if (this.iW == ExecutorType.USER) {
        }
        return false;
    }

    public void setCollectionName(String str) {
        this.mCollectionName = str;
    }

    public String getCollectionName() {
        return this.mCollectionName;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public String getId() {
        return this.mId;
    }

    public int getKeyValuesListSize() {
        return this.mKeyValueList.size();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ObjectOperationData objectOperationData = (ObjectOperationData) obj;
            return objectOperationData.mId.equals(this.mId) && objectOperationData.mCollectionName.equals(this.mCollectionName) && objectOperationData.mKeyValueList.equals(this.mKeyValueList);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.iX * this.iX) + this.mId.hashCode()) * this.iX) + this.mCollectionName.hashCode()) * this.iX) + this.mKeyValueList.hashCode();
    }
}
