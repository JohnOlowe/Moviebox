/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.commercialization.aha.AhaGameAllFragment;
import com.transsion.commercialization.aha.adapter.a;
import p6.d;

public final class e
implements d {
    public final /* synthetic */ a a;
    public final /* synthetic */ AhaGameAllFragment b;

    public /* synthetic */ e(a a9, AhaGameAllFragment ahaGameAllFragment) {
        this.a = a9;
        this.b = ahaGameAllFragment;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        a a9 = this.a;
        AhaGameAllFragment ahaGameAllFragment = this.b;
        AhaGameAllFragment.l0(a9, ahaGameAllFragment, baseQuickAdapter, view, n8);
    }
}

