package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomUGCProvider.PostAdapter.PostItemProvider f53450a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f53451b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RoomUGCProvider.PostAdapter.PostItemProvider.PostItemVH f53452c;

    public /* synthetic */ b0(RoomUGCProvider.PostAdapter.PostItemProvider postItemProvider, PostSubjectItem postSubjectItem, RoomUGCProvider.PostAdapter.PostItemProvider.PostItemVH postItemVH) {
        this.f53450a = postItemProvider;
        this.f53451b = postSubjectItem;
        this.f53452c = postItemVH;
    }

    public final void onClick(View view) {
        RoomUGCProvider.PostAdapter.PostItemProvider.A(this.f53450a, this.f53451b, this.f53452c, view);
    }
}
