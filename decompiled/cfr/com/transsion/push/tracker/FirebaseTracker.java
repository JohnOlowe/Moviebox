/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import android.os.Bundle;
import com.transsion.push.tracker.ITracker;
import com.transsion.push.tracker.Tracker$KEY;

public class FirebaseTracker {
    private static FirebaseTracker a;
    private static ITracker b;

    private FirebaseTracker() {
    }

    public static FirebaseTracker getInstance() {
        FirebaseTracker firebaseTracker = a;
        if (firebaseTracker == null) {
            a = firebaseTracker = new FirebaseTracker();
        }
        return a;
    }

    void a(Tracker$KEY tracker$KEY, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ITracker iTracker = b;
        if (iTracker != null) {
            iTracker.track(tracker$KEY, bundle);
        }
    }

    public void setListener(ITracker iTracker) {
        b = iTracker;
    }
}

