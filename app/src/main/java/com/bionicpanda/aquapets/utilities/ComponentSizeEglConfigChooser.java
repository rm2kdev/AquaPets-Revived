package com.bionicpanda.aquapets.utilities;

import com.facebook.widget.PlacePickerFragment;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes.dex */
public class ComponentSizeEglConfigChooser extends EglConfigChooserBase {
    protected int b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    private final int[] h;

    public ComponentSizeEglConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
        super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
        this.h = new int[1];
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
    }

    @Override // com.bionicpanda.aquapets.utilities.EglConfigChooserBase
    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        int i;
        EGLConfig eGLConfig = null;
        int i2 = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
        int length = eGLConfigArr.length;
        int i3 = 0;
        while (i3 < length) {
            EGLConfig eGLConfig2 = eGLConfigArr[i3];
            int a2 = a(egl10, eGLDisplay, eGLConfig2, 12325, 0);
            int a3 = a(egl10, eGLDisplay, eGLConfig2, 12326, 0);
            if (a2 >= this.f && a3 >= this.g) {
                int a4 = a(egl10, eGLDisplay, eGLConfig2, 12324, 0);
                int a5 = a(egl10, eGLDisplay, eGLConfig2, 12323, 0);
                int a6 = a(egl10, eGLDisplay, eGLConfig2, 12322, 0);
                i = Math.abs(a(egl10, eGLDisplay, eGLConfig2, 12321, 0) - this.e) + Math.abs(a4 - this.b) + Math.abs(a5 - this.c) + Math.abs(a6 - this.d);
                if (Base64Exception < i2) {
                    i3++;
                    i2 = i;
                    eGLConfig = eGLConfig2;
                }
            }
            i = i2;
            eGLConfig2 = eGLConfig;
            i3++;
            i2 = i;
            eGLConfig = eGLConfig2;
        }
        return eGLConfig;
    }

    private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
        if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.h)) {
            return this.h[0];
        }
        return i2;
    }
}
