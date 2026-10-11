package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.tn.lib.view.FlowLayout;
import com.transsion.home.bean.OperateItem;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f53493a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCVideoHashTag f53494b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53495c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FlowLayout f53496d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f53497e;

    public /* synthetic */ k(l lVar, UGCVideoHashTag uGCVideoHashTag, OperateItem operateItem, FlowLayout flowLayout, View view) {
        this.f53493a = lVar;
        this.f53494b = uGCVideoHashTag;
        this.f53495c = operateItem;
        this.f53496d = flowLayout;
        this.f53497e = view;
    }

    public final void onClick(View view) {
        l.A(this.f53493a, this.f53494b, this.f53495c, this.f53496d, this.f53497e, view);
    }
}
