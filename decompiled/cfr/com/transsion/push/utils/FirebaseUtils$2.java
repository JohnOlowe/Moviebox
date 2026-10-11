/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.FirebaseUtils;
import com.transsion.push.utils.FirebaseUtils$2$a;
import com.transsion.push.utils.FirebaseUtils$b;
import com.transsion.push.utils.PushLogUtils;

class FirebaseUtils$2
implements Runnable {
    final /* synthetic */ FirebaseUtils$b val$listener;

    FirebaseUtils$2(FirebaseUtils$b firebaseUtils$b) {
        this.val$listener = firebaseUtils$b;
    }

    public void run() {
        Object object;
        Object object2;
        boolean bl = FirebaseUtils.a();
        if (!bl) {
            PushLogUtils.LOG.g("firebase  is not integrated");
            return;
        }
        try {
            object2 = FirebaseMessaging.p();
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            ((ObjectLogUtils)object).i(exception);
            FirebaseUtils$b firebaseUtils$b = this.val$listener;
            if (firebaseUtils$b != null) {
                firebaseUtils$b.onFail();
            }
            return;
        }
        object2 = ((FirebaseMessaging)object2).s();
        object = new FirebaseUtils$2$a(this);
        ((Task)object2).addOnCompleteListener((OnCompleteListener)object);
    }
}

