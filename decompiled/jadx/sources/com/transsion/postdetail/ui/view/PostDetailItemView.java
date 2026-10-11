package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLView;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.web.api.WebConstants;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011"}, d2 = {"Lcom/transsion/postdetail/ui/view/PostDetailItemView;", "Lcom/transsion/postdetail/ui/view/PostBaseItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "res", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setHeaderData", "", "item", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "setSubjectAndRoomContent", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostDetailItemView extends PostBaseItemView {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostDetailItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    public void setHeaderData(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = getViewBinding().f63581l;
        Intrinsics.g(shapeableImageView, "ivRoomCover");
        c.g(shapeableImageView);
        ShapeableImageView shapeableImageView2 = getViewBinding().f63582m;
        Intrinsics.g(shapeableImageView2, "ivUserAvatar");
        c.g(shapeableImageView2);
        BLView bLView = getViewBinding().I;
        if (bLView != null) {
            c.g(bLView);
        }
        ShapeableImageView shapeableImageView3 = getViewBinding().f63583n;
        Intrinsics.g(shapeableImageView3, "ivUserAvatar2");
        c.k(shapeableImageView3);
        BLView bLView2 = getViewBinding().J;
        if (bLView2 != null) {
            c.k(bLView2);
        }
        PostBaseItemView.setHeaderPostData$default(this, postSubjectItem, false, 2, (Object) null);
    }

    public void setSubjectAndRoomContent(PostSubjectItem postSubjectItem) {
        boolean z10;
        String str;
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        boolean z11 = false;
        if (postSubjectItem.getSubject() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (postSubjectItem.getGroup() != null) {
            z11 = true;
        }
        setBottomSubjectAndRoomVisibility(z10, z11);
        if (postSubjectItem.getSubject() != null) {
            setBottomSubjectModuleData(postSubjectItem);
        }
        if (postSubjectItem.getGroup() != null) {
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str = group.getName();
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                setBottomRoomModuleData(postSubjectItem);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostDetailItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostDetailItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
    }
}
