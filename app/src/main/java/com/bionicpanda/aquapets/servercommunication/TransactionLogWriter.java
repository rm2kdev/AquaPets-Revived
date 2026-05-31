package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import android.util.Xml;
import com.bionicpanda.aquapets.game.PlayerData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public class TransactionLogWriter {
    public synchronized void a(Context context, String str) {
        try {
            File fileStreamPath = context.getFileStreamPath("tlog.txt");
            FileOutputStream openFileOutput = context.openFileOutput("tlog.txt", 32768);
            while (openFileOutput.getChannel().tryLock() == null) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WAIT FOR READ " + fileStreamPath.canWrite(), new Object[0]);
                Thread.sleep(50L);
            }
            a(openFileOutput, str).flush();
            com.bionicpanda.aquapets.utilities.LogUtil.a("SAVED GAME: " + openFileOutput.toString(), new Object[0]);
            openFileOutput.close();
            com.bionicpanda.aquapets.utilities.LogUtil.b("START SAVE LOG SUCCESS?");
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("STARTING SAVE LOG EXCEPTION FOUND: " + e.toString());
        }
    }

    public synchronized void a(Context context) {
        try {
            File fileStreamPath = context.getFileStreamPath("tlog.txt");
            FileOutputStream openFileOutput = context.openFileOutput("tlog.txt", 32768);
            while (openFileOutput.getChannel().tryLock() == null) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WAIT FOR READ " + fileStreamPath.canWrite(), new Object[0]);
                Thread.sleep(50L);
            }
            a(openFileOutput).flush();
            com.bionicpanda.aquapets.utilities.LogUtil.a("SAVED GAME: " + openFileOutput.toString(), new Object[0]);
            openFileOutput.close();
            com.bionicpanda.aquapets.utilities.LogUtil.b("START SAVE LOG SUCCESS?");
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("STARTING SAVE LOG EXCEPTION FOUND: " + e.toString());
        }
    }

    public XmlSerializer a(FileOutputStream fileOutputStream, String str) {
        XmlSerializer newSerializer = Xml.newSerializer();
        try {
            newSerializer.setOutput(fileOutputStream, "UTF-8");
            newSerializer.startTag(null, "transaction");
            newSerializer.attribute(null, "id", str);
            newSerializer.startTag(null, "start");
            newSerializer.text(PlayerData.csf + System.currentTimeMillis());
            newSerializer.endTag(null, "start");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        }
        return newSerializer;
    }

    public XmlSerializer a(FileOutputStream fileOutputStream) {
        XmlSerializer newSerializer = Xml.newSerializer();
        try {
            newSerializer.setOutput(fileOutputStream, "UTF-8");
            newSerializer.startTag(null, "end");
            newSerializer.text(PlayerData.csf + System.currentTimeMillis());
            newSerializer.endTag(null, "end");
            newSerializer.endTag(null, "transaction");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        }
        return newSerializer;
    }
}
