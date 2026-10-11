/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.view.View;
import com.transsion.room.widget.TrendingRoomsView;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ TrendingRoomsView a;

    public /* synthetic */ t(TrendingRoomsView trendingRoomsView) {
        this.a = trendingRoomsView;
    }

    public final void onClick(View view) {
        TrendingRoomsView.E(this.a, view);
    }
}

