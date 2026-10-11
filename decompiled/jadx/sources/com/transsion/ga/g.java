package com.transsion.ga;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.transsion.athena.athena;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.taaneh.aethna;
import java.util.Iterator;

/* compiled from: source */
class g implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ AthenaAnalytics f53332a;

    g(AthenaAnalytics athenaAnalytics) {
        this.f53332a = athenaAnalytics;
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            athena unused = this.f53332a.f1763c = athena.C0661athena.a(iBinder);
            boolean unused2 = this.f53332a.f1764d = true;
            aethna.c("AthenaTrackService onServiceConnected");
            Iterator it = this.f53332a.f1765e.iterator();
            while (it.hasNext()) {
                TrackDataWrapper trackDataWrapper = (TrackDataWrapper) it.next();
                if (trackDataWrapper.c().c() < 524288) {
                    this.f53332a.A(trackDataWrapper.a(), trackDataWrapper.c(), trackDataWrapper.b());
                } else {
                    aethna.b("TrackData size is too large, ignored !!");
                }
            }
            this.f53332a.f1765e.clear();
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        boolean unused = this.f53332a.f1764d = false;
        aethna.c("AthenaTrackService onServiceDisconnected");
    }
}
