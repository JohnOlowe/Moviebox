/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.config;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.baselib.config.e;
import kotlin.jvm.functions.Function2;

public final class d
implements OnCompleteListener {
    public final /* synthetic */ e a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ d(e e9, Function2 function2) {
        this.a = e9;
        this.b = function2;
    }

    public final void onComplete(Task task2) {
        e e9 = this.a;
        Function2 function2 = this.b;
        e.b(e9, function2, task2);
    }
}

