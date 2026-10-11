package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f60540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ItemTrending f60541b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60542c;

    public /* synthetic */ o(k.b bVar, ItemTrending itemTrending, Ref.IntRef intRef) {
        this.f60540a = bVar;
        this.f60541b = itemTrending;
        this.f60542c = intRef;
    }

    public final void onClick(View view) {
        k.b.M(this.f60540a, this.f60541b, this.f60542c, view);
    }
}
