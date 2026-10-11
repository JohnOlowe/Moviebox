/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import android.os.Bundle;
import com.transsion.push.tracker.PushTracker;
import com.transsion.push.tracker.Tracker$KEY;
import com.transsion.push.utils.v;
import org.json.JSONObject;
import pp.a;

class PushTracker$1
implements Runnable {
    final /* synthetic */ PushTracker this$0;
    final /* synthetic */ Bundle val$bundle;
    final /* synthetic */ Tracker$KEY val$key;

    PushTracker$1(PushTracker pushTracker, Tracker$KEY tracker$KEY, Bundle bundle) {
        this.this$0 = pushTracker;
        this.val$key = tracker$KEY;
        this.val$bundle = bundle;
    }

    public void run() {
        Object object = this.this$0;
        Object object2 = this.val$key;
        Bundle bundle = this.val$bundle;
        object = PushTracker.a((PushTracker)object, (Tracker$KEY)((Object)object2), bundle);
        boolean bl = v.g();
        if (!bl) {
            object2 = a.b();
            object = ((JSONObject)object).toString();
            ((a)object2).c((String)object);
            return;
        }
        object2 = PushTracker.b(this.this$0);
        PushTracker.c(this.this$0, (JSONObject)object2, (JSONObject)object);
    }
}

