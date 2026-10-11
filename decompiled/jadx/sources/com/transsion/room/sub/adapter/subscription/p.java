package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.subscription.k;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f60543a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f60544b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f60545c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k.b f60546d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f60547e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ItemTrending f60548f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f60549g;

    public /* synthetic */ p(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, BaseViewHolder baseViewHolder, k.b bVar, Ref.ObjectRef objectRef2, ItemTrending itemTrending, Ref.IntRef intRef) {
        this.f60543a = booleanRef;
        this.f60544b = objectRef;
        this.f60545c = baseViewHolder;
        this.f60546d = bVar;
        this.f60547e = objectRef2;
        this.f60548f = itemTrending;
        this.f60549g = intRef;
    }

    public final void onClick(View view) {
        k.b.H(this.f60543a, this.f60544b, this.f60545c, this.f60546d, this.f60547e, this.f60548f, this.f60549g, view);
    }
}
