/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.transsion.room.fragment.RoomListMainFragment;
import com.transsion.room.fragment.RoomListMainFragment$b;

public final class x1
implements View.OnClickListener {
    public final /* synthetic */ RoomListMainFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ x1(RoomListMainFragment roomListMainFragment, int n8) {
        this.a = roomListMainFragment;
        this.b = n8;
    }

    public final void onClick(View view) {
        RoomListMainFragment roomListMainFragment = this.a;
        int n8 = this.b;
        RoomListMainFragment$b.i(roomListMainFragment, n8, view);
    }
}

