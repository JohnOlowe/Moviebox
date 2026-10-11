/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.view.View;
import com.transsion.room.sub.adapter.subscription.k$b;
import com.transsion.room.sub.bean.subscription.ItemTrending;

public final class r
implements View.OnClickListener {
    public final /* synthetic */ k$b a;
    public final /* synthetic */ ItemTrending b;

    public /* synthetic */ r(k$b k$b, ItemTrending itemTrending) {
        this.a = k$b;
        this.b = itemTrending;
    }

    public final void onClick(View view) {
        k$b k$b = this.a;
        ItemTrending itemTrending = this.b;
        k$b.A(k$b, itemTrending, view);
    }
}

