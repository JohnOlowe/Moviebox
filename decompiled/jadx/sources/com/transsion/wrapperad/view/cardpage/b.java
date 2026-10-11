package com.transsion.wrapperad.view.cardpage;

import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f70442a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NativeCardPageAdHelper f70443b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f70444c;

    public /* synthetic */ b(AppCompatTextView appCompatTextView, NativeCardPageAdHelper nativeCardPageAdHelper, f fVar) {
        this.f70442a = appCompatTextView;
        this.f70443b = nativeCardPageAdHelper;
        this.f70444c = fVar;
    }

    public final void run() {
        NativeCardPageAdHelper.t(this.f70442a, this.f70443b, this.f70444c);
    }
}
