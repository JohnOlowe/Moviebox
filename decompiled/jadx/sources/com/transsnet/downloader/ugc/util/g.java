package com.transsnet.downloader.ugc.util;

import android.view.View;
import android.widget.PopupWindow;
import com.chad.library.adapter.base.BaseQuickAdapter;
import kotlin.jvm.functions.Function1;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class g implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupWindow f71829a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f71830b;

    public /* synthetic */ g(PopupWindow popupWindow, Function1 function1) {
        this.f71829a = popupWindow;
        this.f71830b = function1;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        h.c(this.f71829a, this.f71830b, baseQuickAdapter, view, i11);
    }
}
