package com.flurry.android;

import java.util.Collections;

/* loaded from: classes.dex */
final class w implements com.google.ads.c {
    private /* synthetic */ em al;

    /* synthetic */ w(em emVar) {
        this(emVar, (byte) 0);
    }

    private w(em emVar, byte b) {
        this.al = emVar;
    }

    @Override // com.google.ads.c
    public final void onReceiveAd(com.google.ads.a aVar) {
        String str;
        this.al.onAdShown(Collections.emptyMap());
        str = em.gm;
        cy.e(str, "Admob AdView received ad.");
    }

    @Override // com.google.ads.c
    public final void onFailedToReceiveAd(com.google.ads.a aVar, com.google.ads.e eVar) {
        String str;
        this.al.onRenderFailed(Collections.emptyMap());
        str = em.gm;
        cy.g(str, "Admob AdView failed to receive ad.");
    }

    @Override // com.google.ads.c
    public final void onPresentScreen(com.google.ads.a aVar) {
        String str;
        str = em.gm;
        cy.e(str, "Admob AdView present on screen.");
    }

    @Override // com.google.ads.c
    public final void onDismissScreen(com.google.ads.a aVar) {
        String str;
        this.al.onAdClosed(Collections.emptyMap());
        str = em.gm;
        cy.e(str, "Admob AdView dismissed from screen.");
    }

    @Override // com.google.ads.c
    public final void onLeaveApplication(com.google.ads.a aVar) {
        String str;
        this.al.onAdClicked(Collections.emptyMap());
        str = em.gm;
        cy.e(str, "Admob AdView leave application.");
    }
}
