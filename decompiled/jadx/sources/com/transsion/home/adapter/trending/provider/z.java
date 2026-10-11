package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.moviedetailapi.bean.RoomItem;

/* compiled from: source */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.RoomAdapter f53956a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RoomItem f53957b;

    public /* synthetic */ z(RoomProvider.RoomAdapter roomAdapter, RoomItem roomItem) {
        this.f53956a = roomAdapter;
        this.f53957b = roomItem;
    }

    public final void onClick(View view) {
        RoomProvider.RoomAdapter.D1(this.f53956a, this.f53957b, view);
    }
}
