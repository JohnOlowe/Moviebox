/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter$PostItemProvider;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class b0
implements View.OnClickListener {
    public final /* synthetic */ RoomUGCProvider$PostAdapter$PostItemProvider a;
    public final /* synthetic */ PostSubjectItem b;
    public final /* synthetic */ RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH c;

    public /* synthetic */ b0(RoomUGCProvider$PostAdapter$PostItemProvider roomUGCProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH) {
        this.a = roomUGCProvider$PostAdapter$PostItemProvider;
        this.b = postSubjectItem;
        this.c = roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH;
    }

    public final void onClick(View view) {
        RoomUGCProvider$PostAdapter$PostItemProvider roomUGCProvider$PostAdapter$PostItemProvider = this.a;
        PostSubjectItem postSubjectItem = this.b;
        RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH = this.c;
        RoomUGCProvider$PostAdapter$PostItemProvider.y(roomUGCProvider$PostAdapter$PostItemProvider, postSubjectItem, roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH, view);
    }
}

