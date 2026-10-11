/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.ITopicListener;
import com.transsion.push.config.PushRepository;
import com.transsion.push.config.PushRepository$1$a;
import com.transsion.push.config.a;
import com.transsion.push.utils.PushLogUtils;
import java.util.HashSet;

class PushRepository$1
implements Runnable {
    final /* synthetic */ PushRepository this$0;
    final /* synthetic */ ITopicListener val$listener;
    final /* synthetic */ String val$topic;

    PushRepository$1(PushRepository pushRepository, String string2, ITopicListener iTopicListener) {
        this.this$0 = pushRepository;
        this.val$topic = string2;
        this.val$listener = iTopicListener;
    }

    public void run() {
        Object object = this.this$0;
        Object object2 = new HashSet();
        String string2 = "topics";
        boolean bl = ((HashSet)(object = (HashSet)((PushRepository)object).getSpValue(string2, object2))).contains(object2 = this.val$topic);
        if (bl) {
            object = PushLogUtils.LOG;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("subscribe topic, ");
            string2 = this.val$topic;
            ((StringBuilder)object2).append(string2);
            string2 = " has been subscribed";
            ((StringBuilder)object2).append(string2);
            object2 = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object).g(object2);
            object = this.val$listener;
            if (object != null) {
                object.onSuccess();
            }
            return;
        }
        object2 = PushRepository.a(this.this$0);
        string2 = this.val$topic;
        PushRepository$1$a pushRepository$1$a = new PushRepository$1$a(this, (HashSet)object);
        ((a)object2).g(string2, "subscribe", pushRepository$1$a);
    }
}

