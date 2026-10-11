/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

import com.transsion.push.tracker.PushTracker;
import com.transsion.push.utils.PushLogUtils;
import java.util.List;
import org.json.JSONObject;
import pp.a;

class PushTracker$2
implements Runnable {
    final /* synthetic */ PushTracker this$0;

    PushTracker$2(PushTracker pushTracker) {
        this.this$0 = pushTracker;
    }

    public void run() {
        int n8;
        List list2 = a.b().d();
        if (list2 != null && (n8 = list2.size()) > 0) {
            JSONObject jSONObject = PushTracker.b(this.this$0);
            PushTracker.d(this.this$0, jSONObject, list2);
            return;
        }
        PushLogUtils.LOG.g("No tracker content reporting");
    }
}

