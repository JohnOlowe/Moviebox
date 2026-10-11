/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.subscription.k$b;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ BaseViewHolder c;
    public final /* synthetic */ k$b d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ ItemTrending f;
    public final /* synthetic */ Ref$IntRef g;

    public /* synthetic */ p(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, BaseViewHolder baseViewHolder, k$b k$b, Ref$ObjectRef ref$ObjectRef2, ItemTrending itemTrending, Ref$IntRef ref$IntRef) {
        this.a = ref$BooleanRef;
        this.b = ref$ObjectRef;
        this.c = baseViewHolder;
        this.d = k$b;
        this.e = ref$ObjectRef2;
        this.f = itemTrending;
        this.g = ref$IntRef;
    }

    public final void onClick(View view) {
        Ref$BooleanRef ref$BooleanRef = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        BaseViewHolder baseViewHolder = this.c;
        k$b k$b = this.d;
        Ref$ObjectRef ref$ObjectRef2 = this.e;
        ItemTrending itemTrending = this.f;
        Ref$IntRef ref$IntRef = this.g;
        k$b.y(ref$BooleanRef, ref$ObjectRef, baseViewHolder, k$b, ref$ObjectRef2, itemTrending, ref$IntRef, view);
    }
}

