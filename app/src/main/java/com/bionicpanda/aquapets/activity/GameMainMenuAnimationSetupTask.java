package com.bionicpanda.aquapets.activity;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import com.bionicpanda.aquapets.R;
import java.lang.ref.WeakReference;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;

/* loaded from: classes.dex */
class GameMainMenuAnimationSetupTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<Context> f243a;
    WeakReference<GameMainMenuActivity> b;

    GameMainMenuAnimationSetupTask() {
    }

    public void a(Context context, GameMainMenuActivity gameMainMenuActivity) {
        this.f243a = new WeakReference<>(context);
        this.b = new WeakReference<>(gameMainMenuActivity);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr2;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr3;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr4;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr5;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr6;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr7;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr8;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr9;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr10;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr11;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr12;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr13;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr14;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr15;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr16;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr17;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr18;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr19;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr20;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr21;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr22;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr23;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr24;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr25;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr26;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr27;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr28;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr29;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr30;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr31;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr32;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr33;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr34;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr35;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr36;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr37;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr38;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr39;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr40;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr41;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr42;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr43;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr44;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr45;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr46;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr47;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr48;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aVarArr49;
        Resources resources = this.f243a.get().getResources();
        aVarArr = this.b.get().aq;
        aVarArr[0].addFrame(resources.getDrawable(R.drawable.anim_idle01), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr2 = this.b.get().aq;
        aVarArr2[0].addFrame(resources.getDrawable(R.drawable.anim_idle02), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr3 = this.b.get().aq;
        aVarArr3[0].addFrame(resources.getDrawable(R.drawable.anim_idle03), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr4 = this.b.get().aq;
        aVarArr4[0].addFrame(resources.getDrawable(R.drawable.anim_idle04), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr5 = this.b.get().aq;
        aVarArr5[0].addFrame(resources.getDrawable(R.drawable.anim_idle05), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr6 = this.b.get().aq;
        aVarArr6[0].addFrame(resources.getDrawable(R.drawable.anim_idle06), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr7 = this.b.get().aq;
        aVarArr7[0].addFrame(resources.getDrawable(R.drawable.anim_idle07), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr8 = this.b.get().aq;
        aVarArr8[0].addFrame(resources.getDrawable(R.drawable.anim_idle08), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr9 = this.b.get().aq;
        aVarArr9[0].addFrame(resources.getDrawable(R.drawable.anim_idle09), HttpResponseCode.INTERNAL_SERVER_ERROR);
        aVarArr10 = this.b.get().aq;
        aVarArr10[0].setOneShot(false);
        aVarArr11 = this.b.get().aq;
        aVarArr11[1].addFrame(resources.getDrawable(R.drawable.anim_throwing01), 80);
        aVarArr12 = this.b.get().aq;
        aVarArr12[1].addFrame(resources.getDrawable(R.drawable.anim_throwing02), 80);
        aVarArr13 = this.b.get().aq;
        aVarArr13[1].addFrame(resources.getDrawable(R.drawable.anim_throwing03), 80);
        aVarArr14 = this.b.get().aq;
        aVarArr14[1].addFrame(resources.getDrawable(R.drawable.anim_throwing04), 80);
        aVarArr15 = this.b.get().aq;
        aVarArr15[1].addFrame(resources.getDrawable(R.drawable.anim_throwing05), 80);
        aVarArr16 = this.b.get().aq;
        aVarArr16[1].addFrame(resources.getDrawable(R.drawable.anim_throwing06), 80);
        aVarArr17 = this.b.get().aq;
        aVarArr17[1].addFrame(resources.getDrawable(R.drawable.anim_throwing07), 80);
        aVarArr18 = this.b.get().aq;
        aVarArr18[1].addFrame(resources.getDrawable(R.drawable.anim_throwing08), 80);
        aVarArr19 = this.b.get().aq;
        aVarArr19[1].addFrame(resources.getDrawable(R.drawable.anim_throwing09), 80);
        aVarArr20 = this.b.get().aq;
        aVarArr20[1].addFrame(resources.getDrawable(R.drawable.anim_throwing10), 80);
        aVarArr21 = this.b.get().aq;
        aVarArr21[1].addFrame(resources.getDrawable(R.drawable.anim_throwing11), 80);
        aVarArr22 = this.b.get().aq;
        aVarArr22[1].setOneShot(true);
        aVarArr23 = this.b.get().aq;
        aVarArr23[2].addFrame(resources.getDrawable(R.drawable.anim_waiting01), HttpResponseCode.OK);
        aVarArr24 = this.b.get().aq;
        aVarArr24[2].addFrame(resources.getDrawable(R.drawable.anim_waiting02), HttpResponseCode.OK);
        aVarArr25 = this.b.get().aq;
        aVarArr25[2].addFrame(resources.getDrawable(R.drawable.anim_waiting03), HttpResponseCode.OK);
        aVarArr26 = this.b.get().aq;
        aVarArr26[2].addFrame(resources.getDrawable(R.drawable.anim_waiting04), HttpResponseCode.OK);
        aVarArr27 = this.b.get().aq;
        aVarArr27[2].addFrame(resources.getDrawable(R.drawable.anim_waiting05), HttpResponseCode.OK);
        aVarArr28 = this.b.get().aq;
        aVarArr28[2].setOneShot(false);
        aVarArr29 = this.b.get().aq;
        aVarArr29[3].addFrame(resources.getDrawable(R.drawable.anim_nibble01), 100);
        aVarArr30 = this.b.get().aq;
        aVarArr30[3].addFrame(resources.getDrawable(R.drawable.anim_nibble02), 100);
        aVarArr31 = this.b.get().aq;
        aVarArr31[3].addFrame(resources.getDrawable(R.drawable.anim_nibble03), 100);
        aVarArr32 = this.b.get().aq;
        aVarArr32[3].addFrame(resources.getDrawable(R.drawable.anim_nibble04), 100);
        aVarArr33 = this.b.get().aq;
        aVarArr33[3].addFrame(resources.getDrawable(R.drawable.anim_nibble05), 100);
        aVarArr34 = this.b.get().aq;
        aVarArr34[3].setOneShot(true);
        Drawable drawable = resources.getDrawable(R.drawable.anim_bite01);
        Drawable drawable2 = resources.getDrawable(R.drawable.anim_bite02);
        Drawable drawable3 = resources.getDrawable(R.drawable.anim_bite03);
        Drawable drawable4 = resources.getDrawable(R.drawable.anim_bite04);
        Drawable drawable5 = resources.getDrawable(R.drawable.anim_bite05);
        for (int i = 0; i < 4; i++) {
            aVarArr45 = this.b.get().aq;
            aVarArr45[4].addFrame(drawable, 100);
            aVarArr46 = this.b.get().aq;
            aVarArr46[4].addFrame(drawable2, 100);
            aVarArr47 = this.b.get().aq;
            aVarArr47[4].addFrame(drawable3, 100);
            aVarArr48 = this.b.get().aq;
            aVarArr48[4].addFrame(drawable4, 100);
            aVarArr49 = this.b.get().aq;
            aVarArr49[4].addFrame(drawable5, 100);
        }
        aVarArr35 = this.b.get().aq;
        aVarArr35[4].setOneShot(true);
        aVarArr36 = this.b.get().aq;
        aVarArr36[5].addFrame(resources.getDrawable(R.drawable.anim_pulling01), 100);
        aVarArr37 = this.b.get().aq;
        aVarArr37[5].addFrame(resources.getDrawable(R.drawable.anim_pulling02), 100);
        aVarArr38 = this.b.get().aq;
        aVarArr38[5].addFrame(resources.getDrawable(R.drawable.anim_pulling03), 100);
        aVarArr39 = this.b.get().aq;
        aVarArr39[5].addFrame(resources.getDrawable(R.drawable.anim_pulling04), 100);
        aVarArr40 = this.b.get().aq;
        aVarArr40[5].addFrame(resources.getDrawable(R.drawable.anim_pulling05), 100);
        aVarArr41 = this.b.get().aq;
        aVarArr41[5].addFrame(resources.getDrawable(R.drawable.anim_pulling06), 100);
        aVarArr42 = this.b.get().aq;
        aVarArr42[5].addFrame(resources.getDrawable(R.drawable.anim_pulling07), 100);
        aVarArr43 = this.b.get().aq;
        aVarArr43[5].addFrame(resources.getDrawable(R.drawable.anim_pulling08), 100);
        aVarArr44 = this.b.get().aq;
        aVarArr44[5].setOneShot(false);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.b.get().aE();
    }
}
