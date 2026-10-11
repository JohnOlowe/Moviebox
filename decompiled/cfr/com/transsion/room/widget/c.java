/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.view.View;
import com.transsion.room.widget.RecommendRoomsView;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ RecommendRoomsView a;

    public /* synthetic */ c(RecommendRoomsView recommendRoomsView) {
        this.a = recommendRoomsView;
    }

    public final void onClick(View view) {
        RecommendRoomsView.D(this.a, view);
    }
}

