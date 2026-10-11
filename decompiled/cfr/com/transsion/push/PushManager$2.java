/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.PushManager;
import com.transsion.push.config.PushRepository;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import qk.a;

class PushManager$2
implements Runnable {
    final /* synthetic */ PushManager this$0;
    final /* synthetic */ String val$appId;
    final /* synthetic */ String val$appKey;
    final /* synthetic */ boolean val$isTest;

    PushManager$2(PushManager pushManager, String string2, String string3, boolean bl) {
        this.this$0 = pushManager;
        this.val$appId = string2;
        this.val$appKey = string3;
        this.val$isTest = bl;
    }

    public void run() {
        Tracker.getInstance().init();
        PushRepository pushRepository = PushRepository.getInstance();
        String string2 = this.val$appId;
        pushRepository.putSpValue("push_app_id", string2);
        pushRepository = PushRepository.getInstance();
        string2 = this.val$appKey;
        pushRepository.putSpValue("push_app_key", string2);
        pushRepository = PushRepository.getInstance();
        Boolean bl = this.val$isTest;
        pushRepository.putSpValue("push_is_test_env", bl);
        a.f(PushUtils.o());
        Tracker.getInstance().trackInit();
        PushLogUtils.LOG.i("start update token: ");
        FirebaseUtils.c();
    }
}

