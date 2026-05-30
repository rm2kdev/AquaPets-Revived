package com.flurry.org.codehaus.jackson.sym;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public final class Name1 extends Name {
    static final Name1 sEmptyName = new Name1(PlayerData.csf, 0, 0);
    final int mQuad;

    Name1(String str, int i, int i2) {
        super(str, i);
        this.mQuad = i2;
    }

    static final Name1 getEmptyName() {
        return sEmptyName;
    }

    @Override // com.flurry.org.codehaus.jackson.sym.Name
    public boolean equals(int i) {
        return i == this.mQuad;
    }

    @Override // com.flurry.org.codehaus.jackson.sym.Name
    public boolean equals(int i, int i2) {
        return i == this.mQuad && i2 == 0;
    }

    @Override // com.flurry.org.codehaus.jackson.sym.Name
    public boolean equals(int[] iArr, int i) {
        return i == 1 && iArr[0] == this.mQuad;
    }
}
