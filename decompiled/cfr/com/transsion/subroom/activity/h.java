/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.home.bean.AppTab;
import com.transsion.subroom.activity.MainActivity;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ MainActivity a;

    public /* synthetic */ h(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public final Object invoke(Object object) {
        MainActivity mainActivity = this.a;
        object = (AppTab)object;
        return MainActivity.h0(mainActivity, (AppTab)object);
    }
}

