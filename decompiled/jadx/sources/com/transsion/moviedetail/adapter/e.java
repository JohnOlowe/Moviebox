package com.transsion.moviedetail.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f55852a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i.a f55853b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f55854c;

    public /* synthetic */ e(BaseViewHolder baseViewHolder, i.a aVar, i iVar) {
        this.f55852a = baseViewHolder;
        this.f55853b = aVar;
        this.f55854c = iVar;
    }

    public final Object invoke(Object obj) {
        return i.B(this.f55852a, this.f55853b, this.f55854c, (RoomEntranceResponse) obj);
    }
}
