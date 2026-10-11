/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider$RoomAdapter;
import com.transsion.moviedetailapi.bean.RoomItem;

public final class z
implements View.OnClickListener {
    public final /* synthetic */ RoomProvider$RoomAdapter a;
    public final /* synthetic */ RoomItem b;

    public /* synthetic */ z(RoomProvider$RoomAdapter roomProvider$RoomAdapter, RoomItem roomItem) {
        this.a = roomProvider$RoomAdapter;
        this.b = roomItem;
    }

    public final void onClick(View view) {
        RoomProvider$RoomAdapter roomProvider$RoomAdapter = this.a;
        RoomItem roomItem = this.b;
        RoomProvider$RoomAdapter.B1(roomProvider$RoomAdapter, roomItem, view);
    }
}

