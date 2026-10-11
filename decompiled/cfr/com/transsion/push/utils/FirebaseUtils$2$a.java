/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.FirebaseUtils$2;
import com.transsion.push.utils.PushLogUtils;

class FirebaseUtils$2$a
implements OnCompleteListener {
    final /* synthetic */ FirebaseUtils$2 a;

    FirebaseUtils$2$a(FirebaseUtils$2 var1_1) {
        this.a = var1_1;
    }

    public void onComplete(Task object) {
        boolean bl = ((Task)object).isSuccessful();
        if (!bl) {
            return;
        }
        bl = TextUtils.isEmpty((CharSequence)(object = (String)((Task)object).getResult()));
        if (!bl) {
            PushRepository pushRepository = PushRepository.getInstance();
            String string2 = "push_token";
            pushRepository.putSpValue(string2, object);
            object = this.a.val$listener;
            if (object != null) {
                object.onSuccess();
            }
        } else {
            object = PushLogUtils.LOG;
            String string3 = "firebase  token is empty";
            ((ObjectLogUtils)object).g(string3);
            object = this.a.val$listener;
            if (object != null) {
                object.onFail();
            }
        }
    }
}

