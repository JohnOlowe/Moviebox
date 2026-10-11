package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.api.PhotoEntity;

/* compiled from: source */
public final /* synthetic */ class d0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f59227a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e0 f59228b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PhotoEntity f59229c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f59230d;

    public /* synthetic */ d0(f0 f0Var, e0 e0Var, PhotoEntity photoEntity, int i11) {
        this.f59227a = f0Var;
        this.f59228b = e0Var;
        this.f59229c = photoEntity;
        this.f59230d = i11;
    }

    public final void onClick(View view) {
        e0.v(this.f59227a, this.f59228b, this.f59229c, this.f59230d, view);
    }
}
