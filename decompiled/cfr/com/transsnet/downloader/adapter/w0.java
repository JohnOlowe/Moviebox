/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import ak.t;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class w0
extends BaseQuickAdapter {
    public w0(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_movie_rec_footview;
        super(n8, list2);
    }

    private final int[] C1() {
        float f9 = 6.0f;
        int n8 = a0.a(f9);
        float f10 = 8.0f;
        int n9 = a0.a(f10);
        Context context = this.getContext();
        int n10 = b.a(context);
        n10 = n10 != 0 ? 4 : 3;
        int n11 = y.e();
        n8 = n8 * 2 * n10;
        n11 -= n8;
        n11 = (n11 - (n9 *= 2)) / n10;
        n8 = (int)((float)n11 * 1.3925234f);
        return new int[]{n11, n8};
    }

    protected void B1(BaseViewHolder object, Subject object2) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object3 = this.C1();
        int n9 = R$id.iv_cover;
        Object object4 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n9);
        int n10 = 1;
        int n11 = 0;
        if (object4 != null) {
            int n12;
            Object object5 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object5).width = n12 = object3[0];
            ((ViewGroup.LayoutParams)object5).height = n8 = object3[n10];
            ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object5);
            object3 = f.a;
            object5 = ((View)object4).getContext();
            Intrinsics.g(object5, "getContext(...)");
            object3 = ((f$a)object3).m((Context)object5);
            object5 = ((Subject)object2).getCover();
            Object object6 = "";
            if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                object5 = object6;
            }
            object3 = ((f$b)object3).g((String)object5);
            object5 = ((Subject)object2).getCover();
            if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                object6 = object5;
            }
            object3 = ((f$b)object3).l((String)object6);
            ((f$b)object3).d((ImageView)object4);
        }
        n8 = R$id.tv_title;
        object4 = ((Subject)object2).getTitle();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
        n8 = R$id.icon_download;
        object3 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object3 != null) {
            object4 = t.a;
            n9 = ((t)object4).b() ? 1 : 0;
            if (n9 != 0) {
                c.g((View)object3);
            } else {
                c.k((View)object3);
            }
        }
        if ((object = (TextView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.tv_download_foryou_corner)) != null) {
            object3 = ((Subject)object2).getCorner();
            ((TextView)object).setText((CharSequence)object3);
        }
        if (object != null) {
            int n13;
            if ((object2 = ((Subject)object2).getCorner()) != null && (n13 = object2.length()) != 0) {
                n10 = 0;
            }
            if (n10 != 0) {
                n11 = 8;
            }
            ((View)object).setVisibility(n11);
        }
    }
}

