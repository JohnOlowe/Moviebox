/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.PushManager;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import qk.a;

class PushManager$4
implements Runnable {
    final /* synthetic */ PushManager this$0;

    PushManager$4(PushManager pushManager) {
        this.this$0 = pushManager;
    }

    public void run() {
        Tracker.getInstance().init();
        PushUtils.n();
        a.f(PushUtils.o());
        Tracker.getInstance().trackInit();
        PushLogUtils.LOG.g("start update token 2: ");
        FirebaseUtils.c();
    }
}

