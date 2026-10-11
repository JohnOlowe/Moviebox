/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.tasks.OnSuccessListener;
import com.transsion.room.helper.e;
import kotlin.jvm.functions.Function1;

public final class c
implements OnSuccessListener {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ c(Function1 function1) {
        this.a = function1;
    }

    public final void onSuccess(Object object) {
        e.c(this.a, object);
    }
}

