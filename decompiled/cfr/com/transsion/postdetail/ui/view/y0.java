/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import in.b;
import kotlin.jvm.functions.Function1;

public final class y0
implements Function1 {
    public final /* synthetic */ CommentBean a;
    public final /* synthetic */ PostBaseItemView b;

    public /* synthetic */ y0(CommentBean commentBean, PostBaseItemView postBaseItemView) {
        this.a = commentBean;
        this.b = postBaseItemView;
    }

    public final Object invoke(Object object) {
        CommentBean commentBean = this.a;
        PostBaseItemView postBaseItemView = this.b;
        object = (b)object;
        return PostBaseItemView.k(commentBean, postBaseItemView, (b)object);
    }
}

