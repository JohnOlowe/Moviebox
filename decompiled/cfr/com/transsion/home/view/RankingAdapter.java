/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.view.RankingAdapter$convert$2$1;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oh.h;

public final class RankingAdapter
extends BaseQuickAdapter {
    public static final int G = 8;
    private final Pair F;

    public RankingAdapter(List object) {
        Intrinsics.h(object, "datas");
        int n8 = R$layout.item_ranking;
        super(n8, (List)object);
        this.F = object = h.a.b();
    }

    protected void B1(BaseViewHolder object, Subject object2) {
        Object object3;
        int n8;
        RankingAdapter$convert$2$1 rankingAdapter$convert$2$1;
        Object object4;
        int n9;
        Object object5;
        Object object6;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n10 = R$id.item_root;
        Object object7 = (ConstraintLayout)((BaseViewHolder)object).getViewOrNull(n10);
        if (object7 != null) {
            object6 = ((View)object7).getLayoutParams();
            object5 = (Number)this.F.getFirst();
            ((ViewGroup.LayoutParams)object6).width = n9 = ((Number)object5).intValue();
            ((ViewGroup.LayoutParams)object6).height = n9 = -2;
            ((View)object7).setLayoutParams((ViewGroup.LayoutParams)object6);
        }
        n10 = R$id.iv_cover;
        object7 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n10);
        int n11 = 0;
        object6 = null;
        if (object7 != null) {
            int n12;
            object5 = ((View)object7).getLayoutParams();
            ((ViewGroup.LayoutParams)object5).width = -1;
            object4 = (Number)this.F.getSecond();
            ((ViewGroup.LayoutParams)object5).height = n12 = ((Number)object4).intValue();
            n9 = ((Subject)object2).getBuiltIn() ? 1 : 0;
            if (n9 != 0) {
                object5 = y0.c();
                object4 = o0.a((CoroutineContext)object5);
                rankingAdapter$convert$2$1 = new RankingAdapter$convert$2$1((Subject)object2, (ShapeableImageView)object7, null);
                n8 = 3;
                object3 = null;
                i.d((n0)object4, null, null, rankingAdapter$convert$2$1, n8, null);
            } else {
                object5 = f.a;
                object4 = ((View)object7).getContext();
                Intrinsics.g(object4, "getContext(...)");
                object5 = ((f$a)object5).m((Context)object4);
                object4 = ((Subject)object2).getCover();
                object3 = "";
                if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = object3;
                }
                object5 = ((f$b)object5).g((String)object4);
                n12 = ((Number)this.F.getFirst()).intValue();
                object5 = ((f$b)object5).m(n12);
                n12 = ((Number)this.F.getSecond()).intValue();
                object5 = ((f$b)object5).c(n12);
                object4 = ((Subject)object2).getCover();
                if (object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
                    object3 = object4;
                }
                object5 = ((f$b)object5).l((String)object3);
                ((f$b)object5).d((ImageView)object7);
            }
        }
        if ((object7 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.tv_score)) != null) {
            c.k((View)object7);
            object5 = ((Subject)object2).getImdbRate();
            ((TextView)object7).setText((CharSequence)object5);
        }
        if ((object7 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.tv_title)) != null) {
            object5 = ((Subject)object2).getTitle();
            ((TextView)object7).setText((CharSequence)object5);
        }
        if ((object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.tv_tag)) != null) {
            object7 = ((Subject)object2).getTag();
            if (object7 != null && (n10 = object7.length()) != 0) {
                object7 = ((View)object).getContext();
                n11 = R$color.rank_tag_color;
                n10 = b.getColor((Context)object7, n11);
                ((TextView)object).setTextColor(n10);
                object2 = ((Subject)object2).getTag();
            } else {
                object7 = ((View)object).getContext();
                n9 = R$color.text_03;
                n10 = b.getColor((Context)object7, n9);
                ((TextView)object).setTextColor(n10);
                object7 = new StringBuilder();
                object5 = ((Subject)object2).getCountryName();
                ((StringBuilder)object7).append((String)object5);
                object4 = ((Subject)object2).getGenre();
                if (object4 != null) {
                    object2 = ",";
                    object3 = new String[]{object2};
                    n8 = 6;
                    rankingAdapter$convert$2$1 = null;
                    object6 = StringsKt.S0((CharSequence)object4, object3, false, 0, n8, null);
                }
                if (object6 != null) {
                    object2 = object6;
                    object2 = (Collection)object6;
                    int n12 = object2.isEmpty() ? 1 : 0;
                    n12 = n12 ^ (n9 = 1);
                    if (n12 == n9) {
                        ((StringBuilder)object7).append(" ");
                        boolean bl = false;
                        object2 = (String)object6.get(0);
                        ((StringBuilder)object7).append((String)object2);
                    }
                }
                object2 = ((StringBuilder)object7).toString();
            }
            ((TextView)object).setText((CharSequence)object2);
        }
    }
}

