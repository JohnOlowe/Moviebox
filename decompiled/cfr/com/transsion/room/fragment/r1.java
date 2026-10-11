/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.transsion.room.fragment.RoomListFragment;

public final class r1
implements Runnable {
    public final /* synthetic */ RoomListFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ r1(RoomListFragment roomListFragment, View view) {
        this.a = roomListFragment;
        this.b = view;
    }

    public final void run() {
        RoomListFragment roomListFragment = this.a;
        View view = this.b;
        RoomListFragment.R0(roomListFragment, view);
    }
}

