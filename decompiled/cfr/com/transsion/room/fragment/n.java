/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.tn.lib.view.ToolBarCheckInAnimationView;
import com.transsion.room.fragment.RoomDetailFragment;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ RoomDetailFragment a;
    public final /* synthetic */ ToolBarCheckInAnimationView b;

    public /* synthetic */ n(RoomDetailFragment roomDetailFragment, ToolBarCheckInAnimationView toolBarCheckInAnimationView) {
        this.a = roomDetailFragment;
        this.b = toolBarCheckInAnimationView;
    }

    public final void onClick(View view) {
        RoomDetailFragment roomDetailFragment = this.a;
        ToolBarCheckInAnimationView toolBarCheckInAnimationView = this.b;
        RoomDetailFragment.v0(roomDetailFragment, toolBarCheckInAnimationView, view);
    }
}

