package com.transsion.publish.adapter;

import android.view.View;
import com.transsion.publish.api.AudioEntity;

/* compiled from: source */
public final /* synthetic */ class a0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f59203a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AudioEntity f59204b;

    public /* synthetic */ a0(b0 b0Var, AudioEntity audioEntity) {
        this.f59203a = b0Var;
        this.f59204b = audioEntity;
    }

    public final void onClick(View view) {
        b0.m(this.f59203a, this.f59204b, view);
    }
}
