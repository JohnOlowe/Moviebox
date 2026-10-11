/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import ak.t;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView$n;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class v0
extends BaseQuickAdapter {
    public v0(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.item_movie_rec;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, Subject serializable) {
        Object object2;
        Object object3;
        Object object4;
        Intrinsics.h(object, "holder");
        Intrinsics.h(serializable, "item");
        int n8 = R$id.iv_cover;
        Object object5 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object5 != null) {
            object4 = f.a;
            object3 = ((View)object5).getContext();
            Intrinsics.g(object3, "getContext(...)");
            object4 = ((f$a)object4).m((Context)object3);
            object3 = ((Subject)serializable).getCover();
            object2 = "";
            if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
                object3 = object2;
            }
            object4 = ((f$b)object4).g((String)object3);
            object3 = ((Subject)serializable).getCover();
            if (object3 != null && (object3 = ((Cover)object3).getThumbnail()) != null) {
                object2 = object3;
            }
            object4 = ((f$b)object4).l((String)object2);
            ((f$b)object4).d((ImageView)object5);
        }
        n8 = R$id.tv_score;
        object4 = ((Subject)serializable).getImdbRate();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
        n8 = R$id.tv_title;
        object4 = ((Subject)serializable).getTitle();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
        n8 = R$id.download;
        object4 = object5 = ((BaseViewHolder)object).getViewOrNull(n8);
        object4 = (DownloadView)object5;
        if (object4 != null) {
            object5 = t.a;
            n8 = ((t)object5).b() ? 1 : 0;
            if (n8 != 0) {
                ((DownloadView)object4).setShowPlayType();
            } else {
                object5 = ((Subject)serializable).getHasResource();
                n8 = Intrinsics.c(object5, object3 = Boolean.TRUE) ? 1 : 0;
                if (n8 != 0) {
                    c.k((View)object4);
                    object5 = ((Subject)serializable).getResourceDetector();
                    if (object5 != null) {
                        Boolean bl;
                        int n9;
                        object3 = ((Subject)serializable).getSubjectId();
                        object2 = ((ResourceDetectors)object5).getResourceId();
                        if ((object5 = ((ResourceDetectors)object5).getType()) == null || (n8 = ((Integer)object5).intValue()) != (n9 = 1)) {
                            n9 = 0;
                            bl = null;
                        }
                        bl = n9 != 0;
                        int n10 = 24;
                        DownloadView.setShowType$default((DownloadView)object4, (String)object3, (String)object2, bl, false, 0, n10, null);
                    }
                } else {
                    c.g((View)object4);
                }
            }
        }
        if ((object5 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.icon_download)) != null) {
            object4 = t.a;
            boolean bl = ((t)object4).b();
            if (bl) {
                c.g((View)object5);
            } else {
                c.k((View)object5);
            }
        }
        n8 = R$id.tv_download_corner;
        object = (CornerTextView)((BaseViewHolder)object).getView(n8);
        object5 = ((Subject)serializable).getCorner();
        serializable = ((Subject)serializable).getSubjectType();
        ((CornerTextView)object).setTextWithType((CharSequence)object5, (Integer)serializable);
    }

    public void w0(BaseViewHolder object, int n8) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.w0((BaseViewHolder)object, n8);
        int n9 = R$id.item;
        object = (ConstraintLayout)((BaseViewHolder)object).getViewOrNull(n9);
        if (object != null) {
            object = ((View)object).getLayoutParams();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            object = (RecyclerView$n)object;
            n9 = 0;
            string2 = null;
            float f9 = 16.0f;
            if (n8 == 0) {
                n8 = a0.a(f9);
                ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
                ((ViewGroup.MarginLayoutParams)object).setMarginEnd(0);
            } else {
                int n10 = this.getItemCount() + -1;
                float f10 = 8.0f;
                if (n8 == n10) {
                    n8 = a0.a(f10);
                    ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
                    n8 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n8);
                } else {
                    n8 = a0.a(f10);
                    ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
                    ((ViewGroup.MarginLayoutParams)object).setMarginEnd(0);
                }
            }
        }
    }
}

