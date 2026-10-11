package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class y implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f53955a;

    public /* synthetic */ y(PostSubjectItem postSubjectItem) {
        this.f53955a = postSubjectItem;
    }

    public final void onClick(View view) {
        RoomProvider.PostAdapter.PostItemProvider.C(this.f53955a, view);
    }
}
