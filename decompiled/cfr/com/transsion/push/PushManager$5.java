/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.PushManager;
import com.transsion.push.bean.PushConfig;
import com.transsion.push.utils.PushUtils;

class PushManager$5
implements Runnable {
    final /* synthetic */ PushManager this$0;
    final /* synthetic */ PushConfig val$config;

    PushManager$5(PushManager pushManager, PushConfig pushConfig) {
        this.this$0 = pushManager;
        this.val$config = pushConfig;
    }

    public void run() {
        PushUtils.v(this.val$config);
    }
}

