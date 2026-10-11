package com.transsion.home.adapter.operateUGC.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53446b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RoomUGCProvider.PostAdapter f53447c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RoomUGCProvider f53448d;

    public /* synthetic */ a0(OperateItem operateItem, BaseViewHolder baseViewHolder, RoomUGCProvider.PostAdapter postAdapter, RoomUGCProvider roomUGCProvider) {
        this.f53445a = operateItem;
        this.f53446b = baseViewHolder;
        this.f53447c = postAdapter;
        this.f53448d = roomUGCProvider;
    }

    public final Object invoke(Object obj) {
        return RoomUGCProvider.G(this.f53445a, this.f53446b, this.f53447c, this.f53448d, (RoomEntranceResponse) obj);
    }
}
