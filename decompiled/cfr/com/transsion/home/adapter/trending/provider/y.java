/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$PostItemProvider;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ PostSubjectItem a;

    public /* synthetic */ y(PostSubjectItem postSubjectItem) {
        this.a = postSubjectItem;
    }

    public final void onClick(View view) {
        RoomProvider$PostAdapter$PostItemProvider.z(this.a, view);
    }
}

