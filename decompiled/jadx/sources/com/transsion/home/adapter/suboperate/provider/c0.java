package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.b0;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class c0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53690a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b0.b f53691b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b0.a f53692c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f53693d;

    public /* synthetic */ c0(Subject subject, b0.b bVar, b0.a aVar, int i11) {
        this.f53690a = subject;
        this.f53691b = bVar;
        this.f53692c = aVar;
        this.f53693d = i11;
    }

    public final void onClick(View view) {
        b0.b.D1(this.f53690a, this.f53691b, this.f53692c, this.f53693d, view);
    }
}
