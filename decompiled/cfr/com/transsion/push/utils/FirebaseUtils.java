/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.FirebaseUtils$2;
import com.transsion.push.utils.FirebaseUtils$a;
import com.transsion.push.utils.FirebaseUtils$b;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ThreadManager;

public final class FirebaseUtils {
    static /* synthetic */ boolean a() {
        return FirebaseUtils.b();
    }

    private static boolean b() {
        try {}
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        return true;
    }

    public static void c() {
        boolean bl = FirebaseUtils.b();
        if (!bl) {
            PushLogUtils.LOG.g("firebase not integrated");
            return;
        }
        Object object = FirebaseMessaging.p();
        object = ((FirebaseMessaging)object).s();
        Object object2 = new FirebaseUtils$a();
        try {
            ((Task)object).addOnCompleteListener((OnCompleteListener)object2);
        }
        catch (Exception exception) {
            object2 = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "updateToken fail";
            stringBuilder.append(string2);
            stringBuilder.append(exception);
            String string3 = stringBuilder.toString();
            ((ObjectLogUtils)object2).i(string3);
        }
    }

    public static void d(FirebaseUtils$b firebaseUtils$b) {
        FirebaseUtils$2 firebaseUtils$2 = new FirebaseUtils$2(firebaseUtils$b);
        ThreadManager.executeInBackground(firebaseUtils$2);
    }
}

