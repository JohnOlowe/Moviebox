/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$PostItemProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$PostItemProvider$PostItemVH;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class x
implements View.OnClickListener {
    public final /* synthetic */ RoomProvider$PostAdapter$PostItemProvider a;
    public final /* synthetic */ PostSubjectItem b;
    public final /* synthetic */ RoomProvider$PostAdapter$PostItemProvider$PostItemVH c;

    public /* synthetic */ x(RoomProvider$PostAdapter$PostItemProvider roomProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomProvider$PostAdapter$PostItemProvider$PostItemVH roomProvider$PostAdapter$PostItemProvider$PostItemVH) {
        this.a = roomProvider$PostAdapter$PostItemProvider;
        this.b = postSubjectItem;
        this.c = roomProvider$PostAdapter$PostItemProvider$PostItemVH;
    }

    public final void onClick(View view) {
        RoomProvider$PostAdapter$PostItemProvider roomProvider$PostAdapter$PostItemProvider = this.a;
        PostSubjectItem postSubjectItem = this.b;
        RoomProvider$PostAdapter$PostItemProvider$PostItemVH roomProvider$PostAdapter$PostItemProvider$PostItemVH = this.c;
        RoomProvider$PostAdapter$PostItemProvider.y(roomProvider$PostAdapter$PostItemProvider, postSubjectItem, roomProvider$PostAdapter$PostItemProvider$PostItemVH, view);
    }
}

