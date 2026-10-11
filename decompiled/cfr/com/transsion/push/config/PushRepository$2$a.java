/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.push.ITopicListener;
import com.transsion.push.config.PushRepository;
import com.transsion.push.config.PushRepository$2;
import java.util.HashSet;

class PushRepository$2$a
implements ITopicListener {
    final /* synthetic */ PushRepository$2 a;

    PushRepository$2$a(PushRepository$2 pushRepository$2) {
        this.a = pushRepository$2;
    }

    public void onFail(String string2) {
        ITopicListener iTopicListener = this.a.val$listener;
        if (iTopicListener != null) {
            iTopicListener.onFail(string2);
        }
    }

    public void onSuccess() {
        Object object = this.a.this$0;
        HashSet object2 = new HashSet();
        String string2 = "topics";
        object = (HashSet)((PushRepository)object).getSpValue(string2, object2);
        String string3 = this.a.val$topic;
        String string4 = "app_topic_unsubscribe_all";
        boolean bl = string3.equals(string4);
        if (bl) {
            ((HashSet)object).clear();
        } else {
            String string5 = this.a.val$topic;
            string4 = ",";
            bl = string5.contains(string4);
            if (bl) {
                for (String string6 : this.a.val$topic.split(string4)) {
                    ((HashSet)object).remove(string6);
                }
            } else {
                String string7 = this.a.val$topic;
                ((HashSet)object).remove(string7);
            }
        }
        PushRepository pushRepository = this.a.this$0;
        pushRepository.putSpValue(string2, object);
        object = this.a.val$listener;
        if (object != null) {
            object.onSuccess();
        }
    }
}

