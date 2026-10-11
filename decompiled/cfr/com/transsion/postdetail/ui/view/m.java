/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import in.b;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ CommentBean a;
    public final /* synthetic */ ImmVideoItemView b;

    public /* synthetic */ m(CommentBean commentBean, ImmVideoItemView immVideoItemView) {
        this.a = commentBean;
        this.b = immVideoItemView;
    }

    public final Object invoke(Object object) {
        CommentBean commentBean = this.a;
        ImmVideoItemView immVideoItemView = this.b;
        object = (b)object;
        return ImmVideoItemView.l(commentBean, immVideoItemView, (b)object);
    }
}

