package com.bionicpanda.aquapets.utilities;

import android.os.AsyncTask;
import com.bionicpanda.aquapets.R;

/* loaded from: classes.dex */
class SoundLoaderTask extends AsyncTask<Object, Integer, Object> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BPApplication f354a;

    private SoundLoaderTask(BPApplication bPApplication) {
        this.f354a = bPApplication;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        this.f354a.j.a(this.f354a.getApplicationContext());
        this.f354a.j.a(4, R.raw.event_achievement_reached);
        this.f354a.j.a(5, R.raw.event_button_tap);
        this.f354a.j.a(6, R.raw.event_button_tap2);
        this.f354a.j.a(7, R.raw.event_fail);
        this.f354a.j.a(8, R.raw.event_gift_claimed);
        this.f354a.j.a(9, R.raw.event_hooked);
        this.f354a.j.a(10, R.raw.event_item_purchased);
        this.f354a.j.a(11, R.raw.event_item_sold);
        this.f354a.j.a(12, R.raw.event_level_up);
        this.f354a.j.a(13, R.raw.event_pull_minigame_end_good);
        this.f354a.j.a(14, R.raw.event_pull_minigame_end_excellent);
        this.f354a.j.a(15, R.raw.event_pull_minigame_end_amazing);
        this.f354a.j.a(16, R.raw.event_pull_minigame_end_perfect);
        this.f354a.j.a(17, R.raw.event_success_common);
        this.f354a.j.a(18, R.raw.event_success_uncommon);
        this.f354a.j.a(19, R.raw.event_success_rare);
        this.f354a.j.a(20, R.raw.event_success_rare);
        this.f354a.j.a(21, R.raw.event_throw_minigame_end_good);
        this.f354a.j.a(22, R.raw.event_throw_minigame_end_excellent);
        this.f354a.j.a(23, R.raw.event_throw_minigame_end_amazing);
        this.f354a.j.a(24, R.raw.event_throw_minigame_end_perfect);
        this.f354a.j.a(25, R.raw.event_wait_bite);
        this.f354a.j.a(26, R.raw.event_wait_nibble);
        this.f354a.j.a(27, R.raw.reel_reeling_in);
        this.f354a.j.a(28, R.raw.reel_spinning_out);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        LogUtil.a("Post Execute", new Object[0]);
        this.f354a.x();
    }
}
