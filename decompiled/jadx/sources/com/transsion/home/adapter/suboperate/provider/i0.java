package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* compiled from: source */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53725a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f53726b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f53727c;

    public /* synthetic */ i0(BaseViewHolder baseViewHolder, View view, float f11) {
        this.f53725a = baseViewHolder;
        this.f53726b = view;
        this.f53727c = f11;
    }

    public final void run() {
        SubMyCourseProvider.V(this.f53725a, this.f53726b, this.f53727c);
    }
}
