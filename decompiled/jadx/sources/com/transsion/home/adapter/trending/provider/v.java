package com.transsion.home.adapter.trending.provider;

import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class v implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f53945b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.RoomAdapter f53946c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f53947d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.PostAdapter f53948e;

    public /* synthetic */ v(BaseViewHolder baseViewHolder, RecyclerView recyclerView, RoomProvider.RoomAdapter roomAdapter, RecyclerView recyclerView2, RoomProvider.PostAdapter postAdapter) {
        this.f53944a = baseViewHolder;
        this.f53945b = recyclerView;
        this.f53946c = roomAdapter;
        this.f53947d = recyclerView2;
        this.f53948e = postAdapter;
    }

    public final Object invoke(Object obj) {
        return RoomProvider.L(this.f53944a, this.f53945b, this.f53946c, this.f53947d, this.f53948e, (RoomEntranceResponse) obj);
    }
}
