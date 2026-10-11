package com.transsion.web.share;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.web.share.WebShareDialog;
import java.util.List;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class f implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f70226a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebShareDialog f70227b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WebShareDialog.b f70228c;

    public /* synthetic */ f(List list, WebShareDialog webShareDialog, WebShareDialog.b bVar) {
        this.f70226a = list;
        this.f70227b = webShareDialog;
        this.f70228c = bVar;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        WebShareDialog.q0(this.f70226a, this.f70227b, this.f70228c, baseQuickAdapter, view, i11);
    }
}
