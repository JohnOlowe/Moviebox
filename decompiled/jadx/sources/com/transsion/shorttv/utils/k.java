package com.transsion.shorttv.utils;

import android.view.View;
import android.widget.PopupWindow;
import com.chad.library.adapter.base.BaseQuickAdapter;
import kotlin.jvm.functions.Function1;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class k implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupWindow f65867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f65868b;

    public /* synthetic */ k(PopupWindow popupWindow, Function1 function1) {
        this.f65867a = popupWindow;
        this.f65868b = function1;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        l.d(this.f65867a, this.f65868b, baseQuickAdapter, view, i11);
    }
}
