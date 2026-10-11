/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends BaseItemProvider {
    private final int e;

    public l(int n8) {
        int n9;
        int n10 = a0.a((float)((n8 + -1) * 8) + 24.0f);
        this.e = n9 = (y.e() - n10) / n8;
    }

    public int l() {
        return PostItemType.GRID_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.item_grid_feeds_subject;
    }

    public void y(BaseViewHolder object, OperateItem object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        int n8 = R$id.iv_cover;
        Object object3 = (ShapeableImageView)((BaseViewHolder)object).getView(n8);
        Object object4 = f.a;
        Object object5 = this.k();
        object4 = ((f$a)object4).m((Context)object5);
        object5 = ((OperateItem)object2).getFeedsSubject();
        Object object6 = "";
        if (object5 == null || (object5 = ((Subject)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
            object5 = object6;
        }
        object4 = ((f$b)object4).g((String)object5);
        object5 = ((OperateItem)object2).getFeedsSubject();
        if (object5 != null && (object5 = ((Subject)object5).getCover()) != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
            object6 = object5;
        }
        object4 = ((f$b)object4).l((String)object6);
        int n9 = this.e;
        ((f$b)object4).m(n9).d((ImageView)object3);
        n8 = R$id.tv_title;
        object4 = ((OperateItem)object2).getFeedsSubject();
        n9 = 0;
        object5 = null;
        object4 = object4 != null ? ((Subject)object4).getTitle() : null;
        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
        n8 = R$id.tv_tips;
        object = (CornerTextView)((BaseViewHolder)object).getView(n8);
        object3 = ((OperateItem)object2).getFeedsSubject();
        if (object3 != null) {
            object3 = ((Subject)object3).getCorner();
        } else {
            n8 = 0;
            object3 = null;
        }
        object2 = ((OperateItem)object2).getFeedsSubject();
        if (object2 != null) {
            object5 = ((Subject)object2).getSubjectType();
        }
        ((CornerTextView)object).setTextWithType((CharSequence)object3, (Integer)object5);
    }
}

