/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetail.adapter.p;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import java.util.List;
import p6.b;

public final class u0
implements b {
    public final /* synthetic */ p a;
    public final /* synthetic */ ResourceDetectorFragment b;
    public final /* synthetic */ List c;

    public /* synthetic */ u0(p p8, ResourceDetectorFragment resourceDetectorFragment, List list2) {
        this.a = p8;
        this.b = resourceDetectorFragment;
        this.c = list2;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        p p8 = this.a;
        ResourceDetectorFragment resourceDetectorFragment = this.b;
        List list2 = this.c;
        ResourceDetectorFragment.k0(p8, resourceDetectorFragment, list2, baseQuickAdapter, view, n8);
    }
}

