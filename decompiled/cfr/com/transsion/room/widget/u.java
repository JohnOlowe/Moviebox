/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.view.View;
import com.transsion.room.widget.TrendingRoomsView;

public final class u
implements View.OnClickListener {
    public final /* synthetic */ TrendingRoomsView a;

    public /* synthetic */ u(TrendingRoomsView trendingRoomsView) {
        this.a = trendingRoomsView;
    }

    public final void onClick(View view) {
        TrendingRoomsView.D(this.a, view);
    }
}

