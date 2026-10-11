package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.api.PhotoEntity;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f59231a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PhotoEntity f59232b;

    public /* synthetic */ e(g gVar, PhotoEntity photoEntity) {
        this.f59231a = gVar;
        this.f59232b = photoEntity;
    }

    public final void onClick(View view) {
        g.q(this.f59231a, this.f59232b, view);
    }
}
