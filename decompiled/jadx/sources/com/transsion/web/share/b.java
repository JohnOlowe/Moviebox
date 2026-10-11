package com.transsion.web.share;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.web.share.ImageShareDialog;
import java.util.List;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class b implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f70218a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageShareDialog f70219b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageShareDialog.b f70220c;

    public /* synthetic */ b(List list, ImageShareDialog imageShareDialog, ImageShareDialog.b bVar) {
        this.f70218a = list;
        this.f70219b = imageShareDialog;
        this.f70220c = bVar;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ImageShareDialog.p0(this.f70218a, this.f70219b, this.f70220c, baseQuickAdapter, view, i11);
    }
}
