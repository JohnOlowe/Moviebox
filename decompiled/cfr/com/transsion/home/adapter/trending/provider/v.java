/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter;
import com.transsion.home.adapter.trending.provider.RoomProvider$RoomAdapter;
import com.transsion.home.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ BaseViewHolder a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ RoomProvider$RoomAdapter c;
    public final /* synthetic */ RecyclerView d;
    public final /* synthetic */ RoomProvider$PostAdapter e;

    public /* synthetic */ v(BaseViewHolder baseViewHolder, RecyclerView recyclerView, RoomProvider$RoomAdapter roomProvider$RoomAdapter, RecyclerView recyclerView2, RoomProvider$PostAdapter roomProvider$PostAdapter) {
        this.a = baseViewHolder;
        this.b = recyclerView;
        this.c = roomProvider$RoomAdapter;
        this.d = recyclerView2;
        this.e = roomProvider$PostAdapter;
    }

    public final Object invoke(Object object) {
        BaseViewHolder baseViewHolder = this.a;
        RecyclerView recyclerView = this.b;
        RoomProvider$RoomAdapter roomProvider$RoomAdapter = this.c;
        RecyclerView recyclerView2 = this.d;
        RoomProvider$PostAdapter roomProvider$PostAdapter = this.e;
        Object object2 = object;
        object2 = (RoomEntranceResponse)object;
        return RoomProvider.A(baseViewHolder, recyclerView, roomProvider$RoomAdapter, recyclerView2, roomProvider$PostAdapter, (RoomEntranceResponse)object2);
    }
}

