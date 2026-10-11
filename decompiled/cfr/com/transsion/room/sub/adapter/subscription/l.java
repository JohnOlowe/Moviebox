/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k$b;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import kotlin.jvm.internal.Ref$IntRef;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ k$b a;
    public final /* synthetic */ ItemTrending b;
    public final /* synthetic */ Ref$IntRef c;

    public /* synthetic */ l(k$b k$b, ItemTrending itemTrending, Ref$IntRef ref$IntRef) {
        this.a = k$b;
        this.b = itemTrending;
        this.c = ref$IntRef;
    }

    public final void onClick(View view) {
        k$b k$b = this.a;
        ItemTrending itemTrending = this.b;
        Ref$IntRef ref$IntRef = this.c;
        k$b.E(k$b, itemTrending, ref$IntRef, view);
    }
}

