/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;
import kotlin.jvm.internal.Ref$ObjectRef;
import p6.d;
import rl.j;

public final class k0
implements d {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ l0 b;
    public final /* synthetic */ OperateItem c;
    public final /* synthetic */ j d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ k0(Ref$ObjectRef ref$ObjectRef, l0 l02, OperateItem operateItem, j j8, boolean bl) {
        this.a = ref$ObjectRef;
        this.b = l02;
        this.c = operateItem;
        this.d = j8;
        this.e = bl;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Ref$ObjectRef ref$ObjectRef = this.a;
        l0 l02 = this.b;
        OperateItem operateItem = this.c;
        j j8 = this.d;
        boolean bl = this.e;
        l0.A(ref$ObjectRef, l02, operateItem, j8, bl, baseQuickAdapter, view, n8);
    }
}

