/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.room.widget.RoomsHomeBaseView;
import kotlin.jvm.internal.Intrinsics;

public final class RoomsHomeBaseView$a
extends RecyclerView$r {
    final /* synthetic */ RoomsHomeBaseView a;

    RoomsHomeBaseView$a(RoomsHomeBaseView roomsHomeBaseView) {
        this.a = roomsHomeBaseView;
    }

    public void onScrollStateChanged(RecyclerView viewGroup, int n8) {
        String string2 = "recyclerView";
        Intrinsics.h(viewGroup, string2);
        super.onScrollStateChanged((RecyclerView)viewGroup, n8);
        if (n8 == 0) {
            viewGroup = this.a;
            RoomsHomeBaseView.access$handleExposureEvent((RoomsHomeBaseView)viewGroup);
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, n8, n9);
        RoomsHomeBaseView.access$handleExposureEvent(this.a);
    }
}

