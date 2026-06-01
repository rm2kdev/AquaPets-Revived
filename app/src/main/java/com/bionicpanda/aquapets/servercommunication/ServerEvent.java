package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.facebook.widget.PlacePickerFragment;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;

/* loaded from: classes.dex */
public abstract class ServerEvent implements Comparable<ServerEvent> {
    protected static ServerEventListener c;

    /* renamed from: a, reason: collision with root package name */
    public String f331a;
    public int b;
    public int d;
    private boolean e;

    public abstract void a(Context context);

    public abstract void b(Context context);

    public abstract String toString();

    public void a(ServerEventListener bVar) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(bVar + " event manager set " + c);
        c = bVar;
    }

    public boolean a() {
        return this.e;
    }

    protected void a(boolean z) {
        this.e = z;
    }

    public static ServerEvent a(String str) {
        String[] split = str.split("\\|");
        int parseInt = Integer.parseInt(split[0]);
        switch (parseInt) {
            case 100:
                TapjoyPearlEvent kVar = new TapjoyPearlEvent(false);
                kVar.a(split);
                return kVar;
            case HttpResponseCode.BAD_REQUEST /* 400 */:
            case HttpResponseCode.UNAUTHORIZED /* 401 */:
                FriendRequestEvent cVar = new FriendRequestEvent();
                cVar.a(split);
                return cVar;
            case HttpResponseCode.INTERNAL_SERVER_ERROR /* 500 */:
                return new ServerErrorEvent();
            case 600:
                MessageEvent dVar = new MessageEvent();
                dVar.a(split);
                return dVar;
            case 700:
                NewsEvent eVar = new NewsEvent();
                eVar.a(split);
                return eVar;
            case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                GiftEvent hVar = new GiftEvent();
                hVar.a(split);
                return hVar;
            default:
                com.bionicpanda.aquapets.utilities.LogUtil.a("WARNING: Could not find event of type " + parseInt, new Object[0]);
                return null;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ServerEvent aVar) {
        if (this.d < aVar.d) {
            return -1;
        }
        if (this.d > aVar.d) {
            return 1;
        }
        return 0;
    }
}
