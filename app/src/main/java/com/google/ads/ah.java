package com.google.ads;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ah extends ag {
    private static Method d = null;
    private static Method e = null;
    private static Method f = null;
    private static Method g = null;
    private static Method h = null;
    private static String i = null;
    private static long j = 0;
    static boolean c = false;

    public static ah a(String str, Context context) {
        b(str, context);
        return new ah(context);
    }

    protected static synchronized void b(String str, Context context) {
        synchronized (ah.class) {
            if (!c) {
                try {
                    i = str;
                    f(context);
                    j = b().longValue();
                    c = true;
                } catch (ai e2) {
                } catch (UnsupportedOperationException e3) {
                }
            }
        }
    }

    protected ah(Context context) {
        super(context);
    }

    @Override // com.google.ads.ag
    protected void b(Context context) {
        try {
            try {
                a(1, c());
            } catch (ai e2) {
            }
            try {
                a(2, a());
            } catch (ai e3) {
            }
            try {
                a(25, b().longValue());
            } catch (ai e4) {
            }
            try {
                a(24, d(context));
            } catch (ai e5) {
            }
        } catch (IOException e6) {
        }
    }

    @Override // com.google.ads.ag
    protected void c(Context context) {
        try {
            try {
                a(2, a());
            } catch (IOException e2) {
                return;
            }
        } catch (ai e3) {
        }
        try {
            a(1, c());
        } catch (ai e4) {
        }
        try {
            long longValue = b().longValue();
            a(25, longValue);
            if (j != 0) {
                a(17, longValue - j);
                a(23, j);
            }
        } catch (ai e5) {
        }
        try {
            ArrayList<Long> a2 = a(this.f403a, this.b);
            a(14, a2.get(0).longValue());
            a(15, a2.get(1).longValue());
            if (a2.size() >= 3) {
                a(16, a2.get(2).longValue());
            }
        } catch (ai e6) {
        }
        try {
            a(27, e(context));
        } catch (ai e7) {
        }
    }

    static String a() {
        if (i == null) {
            throw new ai();
        }
        return i;
    }

    static Long b() {
        if (d == null) {
            throw new ai();
        }
        try {
            return (Long) d.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new ai(e2);
        } catch (InvocationTargetException e3) {
            throw new ai(e3);
        }
    }

    static String d(Context context) {
        if (h == null) {
            throw new ai();
        }
        try {
            String str = (String) h.invoke(null, context);
            if (str == null) {
                throw new ai();
            }
            return str;
        } catch (IllegalAccessException e2) {
            throw new ai(e2);
        } catch (InvocationTargetException e3) {
            throw new ai(e3);
        }
    }

    static String c() {
        if (e == null) {
            throw new ai();
        }
        try {
            return (String) e.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new ai(e2);
        } catch (InvocationTargetException e3) {
            throw new ai(e3);
        }
    }

    static ArrayList<Long> a(MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        if (g == null || motionEvent == null) {
            throw new ai();
        }
        try {
            return (ArrayList) g.invoke(null, motionEvent, displayMetrics);
        } catch (IllegalAccessException e2) {
            throw new ai(e2);
        } catch (InvocationTargetException e3) {
            throw new ai(e3);
        }
    }

    static String e(Context context) {
        if (f == null) {
            throw new ai();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) f.invoke(null, context);
            if (byteBuffer == null) {
                throw new ai();
            }
            return ap.a(byteBuffer.array(), false);
        } catch (IllegalAccessException e2) {
            throw new ai(e2);
        } catch (InvocationTargetException e3) {
            throw new ai(e3);
        }
    }

    private static String b(byte[] bArr, String str) {
        try {
            return new String(al.a(bArr, str), "UTF-8");
        } catch (am e2) {
            throw new ai(e2);
        } catch (ao e3) {
            throw new ai(e3);
        } catch (UnsupportedEncodingException e4) {
            throw new ai(e4);
        }
    }

    private static void f(Context context) {
        try {
            byte[] a2 = al.a(an.a());
            byte[] a3 = al.a(a2, an.b());
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                throw new ai();
            }
            File createTempFile = File.createTempFile("ads", ".jar", cacheDir);
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(a3, 0, a3.length);
            fileOutputStream.close();
            DexClassLoader dexClassLoader = new DexClassLoader(createTempFile.getAbsolutePath(), cacheDir.getAbsolutePath(), null, context.getClassLoader());
            Class loadClass = dexClassLoader.loadClass(b(a2, an.c()));
            Class loadClass2 = dexClassLoader.loadClass(b(a2, an.i()));
            Class loadClass3 = dexClassLoader.loadClass(b(a2, an.g()));
            Class loadClass4 = dexClassLoader.loadClass(b(a2, an.k()));
            Class loadClass5 = dexClassLoader.loadClass(b(a2, an.e()));
            d = loadClass.getMethod(b(a2, an.d()), new Class[0]);
            e = loadClass2.getMethod(b(a2, an.j()), new Class[0]);
            f = loadClass3.getMethod(b(a2, an.h()), Context.class);
            g = loadClass4.getMethod(b(a2, an.l()), MotionEvent.class, DisplayMetrics.class);
            h = loadClass5.getMethod(b(a2, an.f()), Context.class);
            String name = createTempFile.getName();
            createTempFile.delete();
            new File(cacheDir, name.replace(".jar", ".dex")).delete();
        } catch (am e2) {
            throw new ai(e2);
        } catch (ao e3) {
            throw new ai(e3);
        } catch (FileNotFoundException e4) {
            throw new ai(e4);
        } catch (IOException e5) {
            throw new ai(e5);
        } catch (ClassNotFoundException e6) {
            throw new ai(e6);
        } catch (NoSuchMethodException e7) {
            throw new ai(e7);
        } catch (NullPointerException e8) {
            throw new ai(e8);
        }
    }
}
