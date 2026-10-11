/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.tn.lib.view.FlowLayout;
import com.transsion.home.adapter.operateUGC.provider.l;
import com.transsion.home.bean.OperateItem;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ l a;
    public final /* synthetic */ UGCVideoHashTag b;
    public final /* synthetic */ OperateItem c;
    public final /* synthetic */ FlowLayout d;
    public final /* synthetic */ View e;

    public /* synthetic */ k(l l8, UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, FlowLayout flowLayout, View view) {
        this.a = l8;
        this.b = uGCVideoHashTag;
        this.c = operateItem;
        this.d = flowLayout;
        this.e = view;
    }

    public final void onClick(View view) {
        l l8 = this.a;
        UGCVideoHashTag uGCVideoHashTag = this.b;
        OperateItem operateItem = this.c;
        FlowLayout flowLayout = this.d;
        View view2 = this.e;
        l.y(l8, uGCVideoHashTag, operateItem, flowLayout, view2, view);
    }
}

