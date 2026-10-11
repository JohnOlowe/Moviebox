/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.push.ITopicListener;
import com.transsion.push.config.PushRepository;
import com.transsion.push.config.PushRepository$1;
import java.util.HashSet;

class PushRepository$1$a
implements ITopicListener {
    final /* synthetic */ HashSet a;
    final /* synthetic */ PushRepository$1 b;

    PushRepository$1$a(PushRepository$1 pushRepository$1, HashSet hashSet) {
        this.b = pushRepository$1;
        this.a = hashSet;
    }

    public void onFail(String string2) {
        ITopicListener iTopicListener = this.b.val$listener;
        if (iTopicListener != null) {
            iTopicListener.onFail(string2);
        }
    }

    public void onSuccess() {
        HashSet hashSet;
        Object object = this.b.val$topic;
        String string2 = ",";
        boolean bl = ((String)object).contains(string2);
        if (bl) {
            object = this.b.val$topic.split(string2);
            int n8 = ((String[])object).length;
            hashSet = null;
            for (int i8 = 0; i8 < n8; ++i8) {
                String string3 = object[i8];
                HashSet hashSet2 = this.a;
                hashSet2.add(string3);
            }
        } else {
            object = this.a;
            string2 = this.b.val$topic;
            ((HashSet)object).add(string2);
        }
        object = PushRepository.getInstance();
        string2 = "topics";
        hashSet = this.a;
        ((PushRepository)object).putSpValue(string2, hashSet);
        object = this.b.val$listener;
        if (object != null) {
            object.onSuccess();
        }
    }
}

