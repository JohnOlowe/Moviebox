package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.PostAdapter.a f53949a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53950b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f53951c;

    public /* synthetic */ w(RoomProvider.PostAdapter.a aVar, BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
        this.f53949a = aVar;
        this.f53950b = baseViewHolder;
        this.f53951c = postSubjectItem;
    }

    public final void onClick(View view) {
        RoomProvider.PostAdapter.a.A(this.f53949a, this.f53950b, this.f53951c, view);
    }
}
