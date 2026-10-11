/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.PushManager;
import com.transsion.push.config.PushRepository;

class PushManager$6
implements Runnable {
    final /* synthetic */ PushManager this$0;

    PushManager$6(PushManager pushManager) {
        this.this$0 = pushManager;
    }

    public void run() {
        PushRepository.getInstance().syncActive();
    }
}

