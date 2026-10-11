/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$a;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class w
implements View.OnClickListener {
    public final /* synthetic */ RoomProvider$PostAdapter$a a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ PostSubjectItem c;

    public /* synthetic */ w(RoomProvider$PostAdapter$a roomProvider$PostAdapter$a, BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
        this.a = roomProvider$PostAdapter$a;
        this.b = baseViewHolder;
        this.c = postSubjectItem;
    }

    public final void onClick(View view) {
        RoomProvider$PostAdapter$a roomProvider$PostAdapter$a = this.a;
        BaseViewHolder baseViewHolder = this.b;
        PostSubjectItem postSubjectItem = this.c;
        RoomProvider$PostAdapter$a.y(roomProvider$PostAdapter$a, baseViewHolder, postSubjectItem, view);
    }
}

