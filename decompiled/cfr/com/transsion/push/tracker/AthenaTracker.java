/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.athena.data.TrackData;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.push.PushManager;
import com.transsion.push.tracker.Tracker$KEY;
import com.transsion.push.utils.PushLogUtils;
import java.util.Iterator;
import qk.a;

class AthenaTracker {
    private static AthenaTracker a;

    private AthenaTracker() {
    }

    private TrackData a(Bundle bundle) {
        boolean bl;
        TrackData trackData = new TrackData();
        if (bundle == null) {
            return trackData;
        }
        Iterator<String> iterator = bundle.keySet().iterator();
        while (bl = iterator.hasNext()) {
            String string2 = iterator.next();
            CharSequence charSequence = new StringBuilder();
            Object object = bundle.get(string2);
            charSequence.append(object);
            object = "";
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            trackData.add(string2, (String)charSequence);
        }
        return trackData;
    }

    private boolean c() {
        try {}
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        return true;
    }

    private void d(Tracker$KEY object, Bundle object2) {
        Object object3;
        String string2;
        if (object2 == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        Object object4 = ((BaseBundle)object2).keySet().iterator();
        while (true) {
            boolean bl = object4.hasNext();
            string2 = ", ";
            if (!bl) break;
            object3 = object4.next();
            stringBuilder.append((String)object3);
            String string3 = ":";
            stringBuilder.append(string3);
            object3 = ((BaseBundle)object2).get((String)object3);
            stringBuilder.append(object3);
            stringBuilder.append(string2);
        }
        object2 = PushLogUtils.LOG;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("Athena track event:");
        object3 = object.event;
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(", tid:");
        int n8 = object.tid;
        ((StringBuilder)object4).append(n8);
        ((StringBuilder)object4).append(string2);
        object = stringBuilder.toString();
        ((StringBuilder)object4).append((String)object);
        object = ((StringBuilder)object4).toString();
        ((ObjectLogUtils)object2).g(object);
    }

    public static AthenaTracker getInstance() {
        AthenaTracker athenaTracker = a;
        if (athenaTracker == null) {
            a = athenaTracker = new AthenaTracker();
        }
        return a;
    }

    void b() {
        boolean bl = this.c();
        if (!bl) {
            return;
        }
        AthenaAnalytics.P(qk.a.a().getApplicationContext(), "push", 1041, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    void e(Tracker$KEY tracker$KEY, Bundle parcelable) {
        int n8 = this.c();
        if (n8 == 0) {
            return;
        }
        Object object = PushManager.getInstance();
        n8 = ((PushManager)object).getIsSdkInitFinished();
        if (n8 == 0) {
            object = qk.a.a().getApplicationContext();
            int n9 = 1041;
            String string2 = "push";
            AthenaAnalytics.P((Context)object, string2, n9, false);
        }
        try {
            this.d(tracker$KEY, (Bundle)parcelable);
            n8 = tracker$KEY.tid;
        }
        catch (Exception exception) {
            return;
        }
        object = AthenaAnalytics.K(n8);
        String string3 = tracker$KEY.event;
        TrackData trackData = this.a((Bundle)parcelable);
        int n10 = tracker$KEY.tid;
        ((AthenaAnalytics)object).g0(string3, trackData, n10);
    }
}

