package com.transsion.push.tracker;

import android.os.Bundle;
import com.transsion.athena.data.TrackData;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.push.PushManager;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import qk.a;

/* compiled from: source */
class AthenaTracker {

    /* renamed from: a  reason: collision with root package name */
    private static AthenaTracker f2017a;

    private AthenaTracker() {
    }

    private TrackData a(Bundle bundle) {
        TrackData trackData = new TrackData();
        if (bundle == null) {
            return trackData;
        }
        for (String next : bundle.keySet()) {
            trackData.add(next, bundle.get(next) + "");
        }
        return trackData;
    }

    private boolean c() {
        try {
            int i11 = AthenaAnalytics.f1758p;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private void d(Tracker.KEY key, Bundle bundle) {
        if (bundle != null) {
            StringBuilder sb2 = new StringBuilder();
            for (String next : bundle.keySet()) {
                sb2.append(next);
                sb2.append(":");
                sb2.append(bundle.get(next));
                sb2.append(", ");
            }
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("Athena track event:" + key.event + ", tid:" + key.tid + ", " + sb2.toString());
        }
    }

    public static AthenaTracker getInstance() {
        if (f2017a == null) {
            f2017a = new AthenaTracker();
        }
        return f2017a;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (c()) {
            AthenaAnalytics.P(a.a().getApplicationContext(), PushMsgSource.SOURCE_PUSH, 1041, false);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(Tracker.KEY key, Bundle bundle) {
        if (c()) {
            if (!PushManager.getInstance().getIsSdkInitFinished()) {
                AthenaAnalytics.P(a.a().getApplicationContext(), PushMsgSource.SOURCE_PUSH, 1041, false);
            }
            try {
                d(key, bundle);
                AthenaAnalytics.K(key.tid).g0(key.event, a(bundle), key.tid);
            } catch (Exception unused) {
            }
        }
    }
}
