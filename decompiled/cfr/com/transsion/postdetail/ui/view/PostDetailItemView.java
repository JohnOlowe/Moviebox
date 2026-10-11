/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class PostDetailItemView
extends PostBaseItemView {
    public PostDetailItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostDetailItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostDetailItemView(Context context, AttributeSet attributeSet, int n8) {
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
        int n8;
        Intrinsics.h(postSubjectItem, "item");
        Object object = postSubjectItem.getSubject();
        int n9 = 0;
        int n10 = 1;
        if (object != null) {
            n8 = n10;
        } else {
            n8 = 0;
            object = null;
        }
        Group group = postSubjectItem.getGroup();
        if (group != null) {
            n9 = n10;
        }
        this.setBottomSubjectAndRoomVisibility(n8 != 0, n9 != 0);
        object = postSubjectItem.getSubject();
        if (object != null) {
            this.setBottomSubjectModuleData(postSubjectItem);
        }
        if ((object = postSubjectItem.getGroup()) != null) {
            object = postSubjectItem.getGroup();
            if (object != null) {
                object = ((Group)object).getName();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n8 = object.length()) != 0) {
                this.setBottomRoomModuleData(postSubjectItem);
            }
        }
    }
}

