package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.PostAdapter.PostItemProvider f53952a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f53953b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RoomProvider.PostAdapter.PostItemProvider.PostItemVH f53954c;

    public /* synthetic */ x(RoomProvider.PostAdapter.PostItemProvider postItemProvider, PostSubjectItem postSubjectItem, RoomProvider.PostAdapter.PostItemProvider.PostItemVH postItemVH) {
        this.f53952a = postItemProvider;
        this.f53953b = postSubjectItem;
        this.f53954c = postItemVH;
    }

    public final void onClick(View view) {
        RoomProvider.PostAdapter.PostItemProvider.B(this.f53952a, this.f53953b, this.f53954c, view);
    }
}
