/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ RoomPostContentImageAdapter a;
    public final /* synthetic */ BaseViewHolder b;

    public /* synthetic */ k(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder) {
        this.a = roomPostContentImageAdapter;
        this.b = baseViewHolder;
    }

    public final void onClick(View view) {
        RoomPostContentImageAdapter roomPostContentImageAdapter = this.a;
        BaseViewHolder baseViewHolder = this.b;
        RoomPostContentImageAdapter.B1(roomPostContentImageAdapter, baseViewHolder, view);
    }
}

