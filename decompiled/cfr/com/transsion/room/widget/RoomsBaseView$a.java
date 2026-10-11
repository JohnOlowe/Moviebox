/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.room.widget.RoomsBaseView;
import kotlin.jvm.internal.Intrinsics;

public final class RoomsBaseView$a
extends RecyclerView$r {
    final /* synthetic */ RoomsBaseView a;

    RoomsBaseView$a(RoomsBaseView roomsBaseView) {
        this.a = roomsBaseView;
    }

    public void onScrollStateChanged(RecyclerView viewGroup, int n8) {
        String string2 = "recyclerView";
        Intrinsics.h(viewGroup, string2);
        super.onScrollStateChanged((RecyclerView)viewGroup, n8);
        if (n8 == 0) {
            viewGroup = this.a;
            RoomsBaseView.access$handleExposureEvent((RoomsBaseView)viewGroup);
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, n8, n9);
        RoomsBaseView.access$handleExposureEvent(this.a);
    }
}

