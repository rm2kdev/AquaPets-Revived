package com.bionicpanda.aquapets.utilities;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

/* loaded from: classes.dex */
public class DefaultEglConfigChooser extends ComponentSizeEglConfigChooser {
    public DefaultEglConfigChooser(boolean z) {
        super(4, 4, 4, 0, PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 16 : 0, 0);
        this.b = 5;
        this.c = 6;
        this.d = 5;
    }
}
