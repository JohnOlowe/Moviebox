/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.push.ITopicListener;
import com.transsion.push.config.PushRepository;
import com.transsion.push.config.PushRepository$2$a;
import com.transsion.push.config.a;

class PushRepository$2
implements Runnable {
    final /* synthetic */ PushRepository this$0;
    final /* synthetic */ ITopicListener val$listener;
    final /* synthetic */ String val$topic;

    PushRepository$2(PushRepository pushRepository, String string2, ITopicListener iTopicListener) {
        this.this$0 = pushRepository;
        this.val$topic = string2;
        this.val$listener = iTopicListener;
    }

    public void run() {
        a a9 = PushRepository.a(this.this$0);
        String string2 = this.val$topic;
        PushRepository$2$a pushRepository$2$a = new PushRepository$2$a(this);
        a9.g(string2, "unsubscribe", pushRepository$2$a);
    }
}

