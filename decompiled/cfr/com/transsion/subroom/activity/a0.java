/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.MainDialogAdManager;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ MainDialogAdManager a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ a0(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity) {
        this.a = mainDialogAdManager;
        this.b = mainActivity;
    }

    public final Object invoke(Object object) {
        MainDialogAdManager mainDialogAdManager = this.a;
        MainActivity mainActivity = this.b;
        object = (Throwable)object;
        return MainDialogAdManager.z(mainDialogAdManager, mainActivity, (Throwable)object);
    }
}

