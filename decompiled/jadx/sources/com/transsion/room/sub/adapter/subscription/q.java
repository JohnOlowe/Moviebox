package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f60550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ItemTrending f60551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60552c;

    public /* synthetic */ q(k.b bVar, ItemTrending itemTrending, Ref.IntRef intRef) {
        this.f60550a = bVar;
        this.f60551b = itemTrending;
        this.f60552c = intRef;
    }

    public final void onClick(View view) {
        k.b.I(this.f60550a, this.f60551b, this.f60552c, view);
    }
}
