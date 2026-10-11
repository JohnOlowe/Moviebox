package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f60537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ItemTrending f60538b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60539c;

    public /* synthetic */ n(k.b bVar, ItemTrending itemTrending, Ref.IntRef intRef) {
        this.f60537a = bVar;
        this.f60538b = itemTrending;
        this.f60539c = intRef;
    }

    public final void onClick(View view) {
        k.b.L(this.f60537a, this.f60538b, this.f60539c, view);
    }
}
