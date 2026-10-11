package com.transsion.baseui.widget;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: source */
public final /* synthetic */ class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f52797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f52798b;

    public /* synthetic */ a(c cVar, TextView textView) {
        this.f52797a = cVar;
        this.f52798b = textView;
    }

    public final boolean onPreDraw() {
        return c.i(this.f52797a, this.f52798b);
    }
}
