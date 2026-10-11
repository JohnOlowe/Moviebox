/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.push.utils.PushUtils;

class FirebaseUtils$a
implements OnCompleteListener {
    FirebaseUtils$a() {
    }

    public void onComplete(Task object) {
        boolean bl = ((Task)object).isSuccessful();
        if (!bl) {
            return;
        }
        bl = TextUtils.isEmpty((CharSequence)(object = (String)((Task)object).getResult()));
        if (!bl) {
            PushUtils.B((String)object);
        }
    }
}

