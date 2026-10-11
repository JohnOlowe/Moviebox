/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter;

public final class j
implements Runnable {
    public final /* synthetic */ RoomPostContentImageAdapter a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ Image c;
    public final /* synthetic */ ShapeableImageView d;

    public /* synthetic */ j(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, Image image, ShapeableImageView shapeableImageView) {
        this.a = roomPostContentImageAdapter;
        this.b = baseViewHolder;
        this.c = image;
        this.d = shapeableImageView;
    }

    public final void run() {
        RoomPostContentImageAdapter roomPostContentImageAdapter = this.a;
        BaseViewHolder baseViewHolder = this.b;
        Image image = this.c;
        ShapeableImageView shapeableImageView = this.d;
        RoomPostContentImageAdapter.C1(roomPostContentImageAdapter, baseViewHolder, image, shapeableImageView);
    }
}

