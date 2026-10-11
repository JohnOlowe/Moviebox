package com.transsion.postdetail.ui.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Image;

/* compiled from: source */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostContentImageAdapter f58296a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f58297b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Image f58298c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ShapeableImageView f58299d;

    public /* synthetic */ j(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, Image image, ShapeableImageView shapeableImageView) {
        this.f58296a = roomPostContentImageAdapter;
        this.f58297b = baseViewHolder;
        this.f58298c = image;
        this.f58299d = shapeableImageView;
    }

    public final void run() {
        RoomPostContentImageAdapter.E1(this.f58296a, this.f58297b, this.f58298c, this.f58299d);
    }
}
