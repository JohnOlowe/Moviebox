package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f60532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ItemTrending f60533b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60534c;

    public /* synthetic */ l(k.b bVar, ItemTrending itemTrending, Ref.IntRef intRef) {
        this.f60532a = bVar;
        this.f60533b = itemTrending;
        this.f60534c = intRef;
    }

    public final void onClick(View view) {
        k.b.G(this.f60532a, this.f60533b, this.f60534c, view);
    }
}
