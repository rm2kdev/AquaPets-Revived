package com.bionicpanda.aquapets.utilities;

import android.content.Context;
import android.widget.Toast;
import com.bionicpanda.aquapets.activity.GameMainMenuActivity;
import com.bionicpanda.aquapets.game.PlayerData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public class PlayerDataSaveHelper {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f350a = false;

    public static void a(boolean z) {
        f350a = z;
    }

    public synchronized void a(Context context, PlayerData playerData) {
        LogUtil.a("BEGIN SAVE GAME ATTEMPT", new Object[0]);
        try {
            try {
                try {
                    try {
                        try {
                            File fileStreamPath = context.getFileStreamPath("bptPd.dat");
                            FileOutputStream openFileOutput = context.openFileOutput("bptPd.dat", 0);
                            while (openFileOutput.getChannel().tryLock() == null) {
                                LogUtil.a("WAIT FOR READ " + fileStreamPath.canWrite(), new Object[0]);
                                Thread.sleep(50L);
                            }
                            XmlSerializer xMLFileSerializer = playerData.getXMLFileSerializer(openFileOutput);
                            xMLFileSerializer.endDocument();
                            xMLFileSerializer.flush();
                            LogUtil.a("SAVED GAME: " + openFileOutput.toString(), new Object[0]);
                            openFileOutput.close();
                            LogUtil.a("OUTPUT CLOSED", new Object[0]);
                        } catch (IOException e) {
                            LogUtil.b("ERROR SAVING PLAYER DATA, IO EXCEPTION");
                        }
                    } catch (IllegalArgumentException e2) {
                        LogUtil.b("ERROR SAVING PLAYER DATA, ILLEGAL ARGUMENT");
                    }
                } catch (Exception e3) {
                    LogUtil.b("ERROR SAVING PLAYER DATA, ERROR = " + e3.toString());
                }
            } catch (IllegalStateException e4) {
                LogUtil.b("ERROR SAVING PLAYER DATA, ILLEGAL STATE");
            }
        } catch (FileNotFoundException e5) {
            LogUtil.b("ERROR SAVING PLAYER DATA, FILE NOT FOUND");
        }
        if (a(context, "bptPd.dat") == null) {
            if (a(context, "bpPd.dat") != null) {
                LogUtil.b("save fail 1");
                Toast.makeText(context, "A system error was encountered saving your game. Reverting to last good save.", 1).show();
            }
        } else if (!context.getFileStreamPath("bptPd.dat").renameTo(context.getFileStreamPath("bpPd.dat"))) {
            LogUtil.b("save fail 2");
            Toast.makeText(context, "A system error was encountered saving your game. Reverting to last good save.", 1).show();
        }
    }

    public PlayerData a(Context context) {
        LogUtil.a("Getting player from context", new Object[0]);
        return a(context, "bpPd.dat");
    }

    public PlayerData a(Context context, String str) {
        try {
            LogUtil.a("beginning getPlayer in PersistenceManager", new Object[0]);
            File fileStreamPath = context.getFileStreamPath(str);
            LogUtil.a("Verifying save game file exists: " + fileStreamPath, new Object[0]);
            if (fileStreamPath.exists()) {
                LogUtil.a("Creating file input stream from save path", new Object[0]);
                FileInputStream openFileInput = context.openFileInput(str);
                LogUtil.a("File input stream created", new Object[0]);
                while (openFileInput.getChannel().tryLock(0L, Long.MAX_VALUE, true) == null) {
                    try {
                        LogUtil.a("WAIT FOR READ " + fileStreamPath.canWrite(), new Object[0]);
                        Thread.sleep(50L);
                    } catch (Exception e) {
                        LogUtil.a("FILE EXCEPTION 1", new Object[0]);
                        LogUtil.a(e.toString(), new Object[0]);
                        StackTraceElement[] stackTrace = e.getStackTrace();
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            LogUtil.a("stackTrace = " + stackTraceElement.toString(), new Object[0]);
                        }
                        return null;
                    }
                }
                LogUtil.a("Getting player from input " + openFileInput, new Object[0]);
                PlayerData playerData = new PlayerData(openFileInput);
                if (openFileInput != null) {
                    openFileInput.close();
                }
                if (f350a) {
                    a();
                    a(false);
                    return playerData;
                }
                return playerData;
            }
            return new PlayerData();
        } catch (Exception e2) {
            LogUtil.a("FAILED TO GET PLAYER IN STRANGE WAY", new Object[0]);
            LogUtil.b(e2);
            return null;
        }
    }

    private void a() {
        GameMainMenuActivity.l();
    }
}
