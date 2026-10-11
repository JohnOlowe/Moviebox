/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.mpush.core.fcm.m;
import kotlin.jvm.functions.Function1;

public final class l
implements OnCompleteListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ l(String string2, Function1 function1) {
        this.a = string2;
        this.b = function1;
    }

    public final void onComplete(Task task2) {
        String string2 = this.a;
        Function1 function1 = this.b;
        m.a(string2, function1, task2);
    }
}

