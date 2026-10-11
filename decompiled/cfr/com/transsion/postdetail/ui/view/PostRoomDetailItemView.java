/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class PostRoomDetailItemView
extends PostBaseItemView {
    public PostRoomDetailItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostRoomDetailItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostRoomDetailItemView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public void setHeaderData(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "item");
        View view = this.getViewBinding().l;
        Intrinsics.g(view, "ivRoomCover");
        c.g(view);
        view = this.getViewBinding().m;
        String string2 = "ivUserAvatar";
        Intrinsics.g(view, string2);
        c.g(view);
        view = this.getViewBinding().I;
        if (view != null) {
            c.g(view);
        }
        view = this.getViewBinding().n;
        string2 = "ivUserAvatar2";
        Intrinsics.g(view, string2);
        c.k(view);
        view = this.getViewBinding().J;
        if (view != null) {
            c.k(view);
        }
        PostBaseItemView.setHeaderPostData$default(this, postSubjectItem, false, 2, null);
    }

    public void setSubjectAndRoomContent(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "item");
        Subject subject = postSubjectItem.getSubject();
        if (subject == null) {
            this.setBottomSubjectAndRoomVisibility(false, false);
            return;
        }
        this.setBottomSubjectAndRoomVisibility(true, false);
        this.setBottomSubjectModuleData(postSubjectItem);
    }
}

