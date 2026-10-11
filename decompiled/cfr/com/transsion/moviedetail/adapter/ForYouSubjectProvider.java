/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.ForYouSubjectProvider$convert$1$1;
import com.transsion.moviedetailapi.SubjectLayoutStyle;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

final class ForYouSubjectProvider
extends BaseItemProvider {
    private final Subject e;
    private final int f;
    private final int g;
    private final float h;
    private final float i;

    public ForYouSubjectProvider(Subject subject, int n8) {
        int n9;
        this.e = subject;
        this.f = n8;
        this.g = n9 = y.e();
        int n10 = a0.a((n8 + -1) * 8 + 24);
        float f9 = n9 - n10;
        float f10 = n8;
        this.h = f9 /= f10;
        this.i = f9 = f9 * 149.0f / 107.0f;
    }

    public int l() {
        return 1002;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int m() {
        int n8;
        int n9;
        Object object = this.e;
        if (object != null) {
            object = ((Subject)object).getSubjectType();
            SubjectType subjectType = SubjectType.MUSIC;
            n9 = subjectType.getValue();
            if (object != null && (n8 = ((Integer)object).intValue()) == n9) {
                return R$layout.movie_detail_item_for_you_hor;
            }
        }
        if ((object = this.e) != null && (object = ((Subject)object).getStyle()) != null) {
            object = ((LayoutStyle)object).getShape();
        } else {
            n8 = 0;
            object = null;
        }
        String string2 = SubjectLayoutStyle.Horizontal.getValue();
        n9 = Intrinsics.c(object, string2) ? 1 : 0;
        if (n9 != 0) {
            return R$layout.movie_detail_item_for_you_hor;
        }
        String string3 = SubjectLayoutStyle.Square.getValue();
        n8 = Intrinsics.c(object, string3) ? 1 : 0;
        if (n8 == 0) return R$layout.movie_detail_item_for_you;
        return R$layout.movie_detail_item_for_you_square;
    }

    public void y(BaseViewHolder object, Subject object2) {
        int n8;
        Object object3;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object4 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        boolean bl = object4 instanceof StaggeredGridLayoutManager$b;
        int n10 = 0;
        if (bl) {
            object4 = (StaggeredGridLayoutManager$b)object4;
            ((StaggeredGridLayoutManager$b)object4).c(false);
        }
        if ((object4 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n9 = R$id.iv_cover)) != null) {
            bl = ((Subject)object2).getBuiltIn();
            int n11 = 0;
            float f9 = 0.0f;
            Object object5 = null;
            if (bl) {
                object3 = y0.c();
                n0 n02 = o0.a((CoroutineContext)object3);
                ForYouSubjectProvider$convert$1$1 forYouSubjectProvider$convert$1$1 = new ForYouSubjectProvider$convert$1$1((Subject)object2, (ShapeableImageView)object4, null);
                int n12 = 3;
                Object var14_15 = null;
                kotlinx.coroutines.i.d(n02, null, null, forYouSubjectProvider$convert$1$1, n12, null);
            } else {
                object3 = ej.f.a;
                Object object6 = ((View)object4).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object6, string2);
                object3 = ((f$a)object3).m((Context)object6);
                object6 = ((Subject)object2).getCover();
                if (object6 != null) {
                    object5 = ((Cover)object6).getUrl();
                }
                object3 = ((f$b)object3).g((String)object5);
                n11 = (int)this.h;
                object3 = ((f$b)object3).m(n11);
                f9 = this.i;
                n11 = (int)f9;
                object3 = ((f$b)object3).c(n11);
                object5 = ((Subject)object2).getCover();
                if (object5 == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
                    object5 = "";
                }
                object3 = ((f$b)object3).l((String)object5);
                ((f$b)object3).d((ImageView)object4);
            }
        }
        if ((object4 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n9 = R$id.tv_title)) != null) {
            object3 = ((Subject)object2).getTitle();
            ((TextView)object4).setText((CharSequence)object3);
        }
        n9 = R$id.tv_for_you_corner;
        object = (TextView)((BaseViewHolder)object).getView(n9);
        object4 = ((Subject)object2).getCorner();
        ((TextView)object).setText((CharSequence)object4);
        object2 = ((Subject)object2).getCorner();
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = 1;
        }
        if (n8 != 0) {
            n10 = 8;
        }
        ((View)object).setVisibility(n10);
    }
}

