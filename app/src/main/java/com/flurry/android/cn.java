package com.flurry.android;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.DigestOutputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class cn {
    private static final String p = cn.class.getSimpleName();
    private byte[] cF;

    public cn(String str, String str2, String str3, long j, long j2, List<am> list, File file, Map<ReportedIdType, ByteBuffer> map, Map<String, List<String>> map2, Map<String, List<String>> map3) {
        DataOutputStream dataOutputStream;
        byte[] bArr;
        this.cF = null;
        DataOutputStream dataOutputStream2 = null;
        try {
            CrcMessageDigest crcMessageDigest = new CrcMessageDigest();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, crcMessageDigest);
            dataOutputStream = new DataOutputStream(digestOutputStream);
            try {
                dataOutputStream.writeShort(26);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeLong(0L);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeShort(3);
                dataOutputStream.writeShort(FlurryAgent.getAgentVersion());
                dataOutputStream.writeLong(System.currentTimeMillis());
                dataOutputStream.writeUTF(str);
                dataOutputStream.writeUTF(str2);
                dataOutputStream.writeShort(map.size() + 1);
                dataOutputStream.writeShort(0);
                dataOutputStream.writeUTF(str3);
                if (!map.isEmpty()) {
                    for (Map.Entry<ReportedIdType, ByteBuffer> entry : map.entrySet()) {
                        dataOutputStream.writeShort(entry.getKey().eS);
                        byte[] array = entry.getValue().array();
                        dataOutputStream.writeShort(array.length);
                        dataOutputStream.write(array);
                    }
                }
                dataOutputStream.writeByte(0);
                dataOutputStream.writeLong(j);
                dataOutputStream.writeLong(j2);
                dataOutputStream.writeShort(6);
                dataOutputStream.writeUTF("device.model");
                dataOutputStream.writeUTF(Build.MODEL);
                dataOutputStream.writeUTF("build.brand");
                dataOutputStream.writeUTF(Build.BRAND);
                dataOutputStream.writeUTF("build.id");
                dataOutputStream.writeUTF(Build.ID);
                dataOutputStream.writeUTF("version.release");
                dataOutputStream.writeUTF(Build.VERSION.RELEASE);
                dataOutputStream.writeUTF("build.device");
                dataOutputStream.writeUTF(Build.DEVICE);
                dataOutputStream.writeUTF("build.product");
                dataOutputStream.writeUTF(Build.PRODUCT);
                int size = map2 != null ? map2.keySet().size() : 0;
                String str4 = "refMapSize is:  " + size;
                map2 = size == 0 ? new ar(file).W() : map2;
                dataOutputStream.writeShort(size);
                if (map2 != null) {
                    for (Map.Entry<String, List<String>> entry2 : map2.entrySet()) {
                        String str5 = "Referrer Entry:  " + entry2.getKey() + "=" + entry2.getValue();
                        dataOutputStream.writeUTF(entry2.getKey());
                        String str6 = "referrer key is :" + entry2.getKey();
                        dataOutputStream.writeShort(entry2.getValue().size());
                        for (String str7 : entry2.getValue()) {
                            dataOutputStream.writeUTF(str7);
                            String str8 = "referrer value is :" + str7;
                        }
                    }
                }
                es aW = es.aW();
                if (FlurryAgent.q() && aW != null && aW.getPushToken().length() > 0) {
                    dataOutputStream.writeBoolean(true);
                    dataOutputStream.writeUTF(aW.getPushToken());
                } else {
                    dataOutputStream.writeBoolean(false);
                }
                int size2 = map3 != null ? map3.keySet().size() : 0;
                String str9 = "optionsMapSize is:  " + size2;
                dataOutputStream.writeShort(size2);
                if (map3 != null) {
                    for (Map.Entry<String, List<String>> entry3 : map3.entrySet()) {
                        String str10 = "Launch Options Key:  " + entry3.getKey();
                        dataOutputStream.writeUTF(entry3.getKey());
                        dataOutputStream.writeShort(entry3.getValue().size());
                        for (String str11 : entry3.getValue()) {
                            dataOutputStream.writeUTF(str11);
                            String str12 = "Launch Options value is :" + str11;
                        }
                    }
                }
                int size3 = list.size();
                dataOutputStream.writeShort(size3);
                for (int i = 0; i < size3; i++) {
                    dataOutputStream.write(list.get(i).N());
                }
                digestOutputStream.on(false);
                dataOutputStream.write(crcMessageDigest.getDigest());
                dataOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
                fl.a(dataOutputStream);
            } catch (Throwable th) {
                th = th;
                dataOutputStream2 = dataOutputStream;
                try {
                    cy.b(p, "Error when generating report", th);
                    fl.a(dataOutputStream2);
                    bArr = null;
                    this.cF = bArr;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    fl.a(dataOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        this.cF = bArr;
    }

    public final byte[] N() {
        return this.cF;
    }
}
