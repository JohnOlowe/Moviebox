/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv._channel.model.ShortTvLayoutStyle;
import com.transsion.shorttv._channel.model.ShortTvLayoutStyleEnum;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv.base.widget.CornerTextView;
import com.transsion.shorttv.bean.Cover;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import or.a;
import r6.i;
import xr.b;

public final class c
extends BaseQuickAdapter
implements i {
    private final b F;
    private ShortTvLayoutStyle G;
    private final int H;

    public c(List list2, b b9, ShortTvLayoutStyle shortTvLayoutStyle, int n8) {
        Intrinsics.h(list2, "dataList");
        int n9 = R$layout.short_tv_home_adapter_movie;
        super(n9, list2);
        this.F = b9;
        this.G = shortTvLayoutStyle;
        this.H = n8;
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        b b9 = this.F;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (GridLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.h(b9, (LinearLayoutManager)object2, n8, bl, false, n9, null);
        }
    }

    protected void B1(BaseViewHolder object, ShortTvMovieItem object2) {
        Object object3;
        Intrinsics.h(object, "holder");
        Object object4 = "item";
        Intrinsics.h(object2, (String)object4);
        int n8 = a0.a(107.0f);
        int n9 = a0.a(149.0f);
        float f9 = this.H + -1;
        float f10 = 8.0f;
        f9 *= f10;
        float f11 = 24.0f;
        int n10 = a0.a(f9 += f11);
        int n11 = y.e();
        n10 = n11 - n10;
        int n12 = this.H;
        float f12 = n10 /= n12;
        float f13 = n9;
        float f14 = 1.0f;
        f13 *= f14;
        float f15 = n8;
        n8 = (int)(f12 * (f13 /= f15));
        f13 = (float)(n12 + -1) * f10 + f11;
        n9 = a0.a(f13);
        f10 = 109.0f;
        a0.a(f10);
        a0.a(f10);
        n11 -= n9;
        n9 = this.H;
        n9 = n11 / n9;
        int n13 = a0.a(164.0f);
        int n14 = a0.a(92.0f);
        n12 = this.H;
        float f16 = n11 /= n12;
        f11 = (float)n14 * f14;
        f10 = n13;
        n13 = (int)(f16 * (f11 /= f10));
        Object object5 = ((ShortTvMovieItem)object2).getNonAdDelegate();
        n12 = 8;
        f16 = 1.1E-44f;
        f12 = 0.0f;
        f14 = 0.0f;
        Object object6 = null;
        if (object5 != null) {
            object4 = a.a;
            Object object7 = this.getContext();
            Object object8 = ((ShortTvMovieItem)object2).getNonAdDelegate();
            if (object8 != null) {
                object8 = ((AbsAdBidding)object8).getSceneId();
            } else {
                n10 = 0;
                object8 = null;
                f9 = 0.0f;
            }
            object4 = ((a)object4).a((Context)object7, (String)object8);
            n9 = R$id.nativeView;
            object7 = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n9);
            if (object7 != null) {
                object8 = ((ShortTvMovieItem)object2).getNonAdDelegate();
                if ((object2 = ((ShortTvMovieItem)object2).getNonAdDelegate()) != null) {
                    object6 = ((AbsAdBidding)object2).n0();
                }
                ((NativeWrapperAdView)object7).bindNativeView((BiddingNativeManager)object8, (r)object4, (BiddingIntermediateMaterialBean)object6);
            }
            int n15 = R$id.nativeView;
            ((FrameLayout)((BaseViewHolder)object).getView(n15)).setVisibility(0);
            n15 = R$id.group;
            ((Group)((BaseViewHolder)object).getView(n15)).setVisibility(n12);
            return;
        }
        n14 = R$id.nativeView;
        ((FrameLayout)((BaseViewHolder)object).getView(n14)).setVisibility(n12);
        n14 = R$id.group;
        ((Group)((BaseViewHolder)object).getView(n14)).setVisibility(0);
        n14 = R$id.iv_cover;
        object5 = (ShapeableImageView)((BaseViewHolder)object).getView(n14);
        Object object9 = this.G;
        if (object9 != null) {
            if (object9 != null) {
                object6 = ((ShortTvLayoutStyle)object9).getShape();
            }
            if ((n12 = (int)(Intrinsics.c(object6, object9 = ShortTvLayoutStyleEnum.Horizontal.getValue()) ? 1 : 0)) != 0) {
                n8 = n13;
                n10 = n11;
            } else {
                object3 = ShortTvLayoutStyleEnum.Square.getValue();
                n13 = Intrinsics.c(object6, object3) ? 1 : 0;
                if (n13 != 0) {
                    n8 = n9;
                    n10 = n9;
                }
            }
        }
        Object object10 = ((View)object5).getLayoutParams();
        Intrinsics.f(object10, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object10 = (ConstraintLayout$b)object10;
        ((ViewGroup.MarginLayoutParams)object10).height = n8;
        ((View)object5).setLayoutParams((ViewGroup.LayoutParams)object10);
        object10 = f.a;
        object3 = this.getContext();
        object10 = ((f$a)object10).m((Context)object3);
        object3 = ((ShortTvMovieItem)object2).getCover();
        Object object11 = "";
        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = object11;
        }
        object10 = ((f$b)object10).g((String)object3);
        n13 = R$color.short_tv_cl37;
        object4 = ((f$b)object10).i(n13).m(n10).c(n8);
        object10 = ((ShortTvMovieItem)object2).getCover();
        if (object10 != null && (object10 = ((Cover)object10).getThumbnail()) != null) {
            object11 = object10;
        }
        ((f$b)object4).l((String)object11).d((ImageView)object5);
        n8 = R$id.tv_title;
        object10 = ((ShortTvMovieItem)object2).getTitle();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object10);
        n8 = R$id.tv_tabs;
        object10 = ((ShortTvMovieItem)object2).getGenre();
        String string2 = ((ShortTvMovieItem)object2).getCountryName();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object10);
        ((StringBuilder)object3).append("\u2022");
        ((StringBuilder)object3).append(string2);
        object10 = ((StringBuilder)object3).toString();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object10);
        n8 = R$id.tv_score;
        object10 = ((ShortTvMovieItem)object2).getImdbRatingValue();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object10);
        n8 = R$id.tv_tips;
        object = (CornerTextView)((BaseViewHolder)object).getView(n8);
        object4 = ((ShortTvMovieItem)object2).getCorner();
        object2 = ((ShortTvMovieItem)object2).getSubjectType();
        ((CornerTextView)object).setTextWithType((CharSequence)object4, (Integer)object2);
    }

    public final int C1() {
        return this.H;
    }

    public final ShortTvLayoutStyle D1() {
        return this.G;
    }

    public void E1(BaseViewHolder object) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.onViewRecycled((RecyclerView$b0)object);
        int n8 = R$id.iv_cover;
        object = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null && (object2 = ((View)object).getContext()) != null) {
            object2 = ((View)object).getContext();
            int n9 = object2 instanceof Activity;
            Object object3 = null;
            if (n9 != 0) {
                object2 = (Activity)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            n9 = 1;
            if (object2 == null || (n8 = (int)(((Activity)object2).isDestroyed() ? 1 : 0)) != n9) {
                object2 = ((View)object).getContext();
                boolean bl = object2 instanceof Activity;
                if (bl) {
                    object3 = object2;
                    object3 = (Activity)object2;
                }
                if (object3 == null || (n8 = (int)(((Activity)object3).isFinishing() ? 1 : 0)) != n9) {
                    object2 = Glide.with(((View)object).getContext());
                    ((RequestManager)object2).clear((View)object);
                }
            }
        }
    }

    public final void F1(ShortTvLayoutStyle shortTvLayoutStyle) {
        this.G = shortTvLayoutStyle;
    }
}

