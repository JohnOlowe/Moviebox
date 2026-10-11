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

public final class PostSubjectItemView
extends PostBaseItemView {
    public PostSubjectItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostSubjectItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostSubjectItemView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public void setHeaderData(PostSubjectItem object) {
        Intrinsics.h(object, "item");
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
        int n8 = 2;
        string2 = null;
        PostBaseItemView.setHeaderPostData$default(this, (PostSubjectItem)object, false, n8, null);
        object = this.getViewBinding().j;
        if (object != null) {
            c.g((View)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setSubjectAndRoomContent(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "item");
        Object object = postSubjectItem.getGroup();
        if (object != null) {
            boolean bl;
            object = postSubjectItem.getGroup();
            if (object != null) {
                object = ((Group)object).getName();
            } else {
                bl = false;
                object = null;
            }
            if (object != null && (bl = object.length())) {
                bl = true;
                this.setBottomSubjectAndRoomVisibility(false, bl);
                this.setBottomRoomModuleData(postSubjectItem);
                return;
            }
        }
        this.setBottomSubjectAndRoomVisibility(false, false);
    }
}

