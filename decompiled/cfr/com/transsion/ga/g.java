/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.transsion.athena.athena;
import com.transsion.athena.athena$athena;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import java.util.concurrent.CopyOnWriteArrayList;

class g
implements ServiceConnection {
    final /* synthetic */ AthenaAnalytics a;

    g(AthenaAnalytics athenaAnalytics) {
        this.a = athenaAnalytics;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onServiceConnected(ComponentName object, IBinder object2) {
        boolean bl;
        block5: {
            try {
                object = this.a;
                object2 = athena$athena.a((IBinder)object2);
                AthenaAnalytics.h((AthenaAnalytics)object, (athena)object2);
                object = this.a;
                bl = true;
                AthenaAnalytics.q((AthenaAnalytics)object, bl);
                object = "AthenaTrackService onServiceConnected";
                aethna.c((String)object);
                object = this.a;
                object = AthenaAnalytics.j((AthenaAnalytics)object);
                object = ((CopyOnWriteArrayList)object).iterator();
                break block5;
            }
            catch (Exception exception) {}
            String string2 = Log.getStackTraceString(exception);
            aethna.b(string2);
            return;
        }
        while (true) {
            int n8;
            if (!(bl = object.hasNext())) {
                object = this.a;
                object = AthenaAnalytics.j((AthenaAnalytics)object);
                ((CopyOnWriteArrayList)object).clear();
                return;
            }
            object2 = object.next();
            Object object3 = ((TrackDataWrapper)(object2 = (TrackDataWrapper)object2)).c();
            int n9 = ((TrackData)object3).c();
            if (n9 < (n8 = 524288)) {
                object3 = this.a;
                String string3 = ((TrackDataWrapper)object2).a();
                TrackData trackData = ((TrackDataWrapper)object2).c();
                long l8 = ((TrackDataWrapper)object2).b();
                AthenaAnalytics.o((AthenaAnalytics)object3, string3, trackData, l8);
                continue;
            }
            object2 = "TrackData size is too large, ignored !!";
            aethna.b((String)object2);
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        AthenaAnalytics.q(this.a, false);
        aethna.c("AthenaTrackService onServiceDisconnected");
    }
}

