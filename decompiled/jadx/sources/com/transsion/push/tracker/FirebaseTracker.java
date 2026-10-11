package com.transsion.push.tracker;

import android.os.Bundle;
import com.transsion.push.tracker.Tracker;

/* compiled from: source */
public class FirebaseTracker {

    /* renamed from: a  reason: collision with root package name */
    private static FirebaseTracker f2018a;

    /* renamed from: b  reason: collision with root package name */
    private static ITracker f2019b;

    private FirebaseTracker() {
    }

    public static FirebaseTracker getInstance() {
        if (f2018a == null) {
            f2018a = new FirebaseTracker();
        }
        return f2018a;
    }

    /* access modifiers changed from: package-private */
    public void a(Tracker.KEY key, Bundle bundle) {
        ITracker iTracker;
        if (bundle != null && (iTracker = f2019b) != null) {
            iTracker.track(key, bundle);
        }
    }

    public void setListener(ITracker iTracker) {
        f2019b = iTracker;
    }
}
