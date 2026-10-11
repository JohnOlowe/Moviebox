/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.tn.lib.view.CheckInAnimationView;
import com.transsion.room.fragment.RoomDetailFragment;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ RoomDetailFragment a;
    public final /* synthetic */ CheckInAnimationView b;

    public /* synthetic */ m(RoomDetailFragment roomDetailFragment, CheckInAnimationView checkInAnimationView) {
        this.a = roomDetailFragment;
        this.b = checkInAnimationView;
    }

    public final void onClick(View view) {
        RoomDetailFragment roomDetailFragment = this.a;
        CheckInAnimationView checkInAnimationView = this.b;
        RoomDetailFragment.o0(roomDetailFragment, checkInAnimationView, view);
    }
}

