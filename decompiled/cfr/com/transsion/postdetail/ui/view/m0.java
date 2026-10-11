/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.PostBaseItemView;

public final class m0
implements Runnable {
    public final /* synthetic */ PostSubjectItem a;
    public final /* synthetic */ PostBaseItemView b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m0(PostSubjectItem postSubjectItem, PostBaseItemView postBaseItemView, boolean bl) {
        this.a = postSubjectItem;
        this.b = postBaseItemView;
        this.c = bl;
    }

    public final void run() {
        PostSubjectItem postSubjectItem = this.a;
        PostBaseItemView postBaseItemView = this.b;
        boolean bl = this.c;
        PostBaseItemView.x(postSubjectItem, postBaseItemView, bl);
    }
}

