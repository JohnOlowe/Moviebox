/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.push.IClientIdListener;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.FirebaseUtils$b;

class PushRepository$a
implements FirebaseUtils$b {
    final /* synthetic */ IClientIdListener a;
    final /* synthetic */ PushRepository b;

    PushRepository$a(PushRepository pushRepository, IClientIdListener iClientIdListener) {
        this.b = pushRepository;
        this.a = iClientIdListener;
    }

    public void onFail() {
        IClientIdListener iClientIdListener = this.a;
        if (iClientIdListener != null) {
            String string2 = "get token fail";
            iClientIdListener.onFail(string2);
        }
    }

    public void onSuccess() {
        PushRepository pushRepository = this.b;
        IClientIdListener iClientIdListener = this.a;
        PushRepository.b(pushRepository, iClientIdListener);
    }
}

