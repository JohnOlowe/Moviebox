/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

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
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.enum.LayoutStyleEnum;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import ej.f;
import ej.f$a;
import ej.f$b;
import hl.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseQuickAdapter
implements i {
    public static final int I = 8;
    private final b F;
    private LayoutStyle G;
    private final int H;

    public a(List list2, b b9, LayoutStyle layoutStyle, int n8) {
        Intrinsics.h(list2, "dataList");
        int n9 = R$layout.home_adapter_movie;
        super(n9, list2);
        this.F = b9;
        this.G = layoutStyle;
        this.H = n8;
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        b b9 = this.F;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (GridLayoutManager)recyclerView$m;
            boolean bl = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl);
        }
    }

    protected void B1(BaseViewHolder object, MovieItem object2) {
        Object object3;
        Object object4;
        Object object5;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        Object object6;
        block17: {
            block18: {
                Object object7;
                block19: {
                    int n14;
                    block16: {
                        boolean bl;
                        Object object8;
                        block14: {
                            block15: {
                                Intrinsics.h(object, "holder");
                                object6 = "item";
                                Intrinsics.h(object2, (String)object6);
                                n13 = a0.a(107.0f);
                                n12 = a0.a(149.0f);
                                n11 = this.H;
                                n10 = 1;
                                float f9 = n11 - n10;
                                float f10 = 8.0f;
                                f9 *= f10;
                                float f11 = 24.0f;
                                n11 = a0.a(f9 += f11);
                                n14 = y.e();
                                n11 = n14 - n11;
                                n9 = this.H;
                                float f12 = n11 /= n9;
                                float f13 = n12;
                                float f14 = 1.0f;
                                f13 *= f14;
                                float f15 = n13;
                                n13 = (int)(f12 * (f13 /= f15));
                                f13 = (float)(n9 - n10) * f10 + f11;
                                n12 = a0.a(f13);
                                f10 = 109.0f;
                                a0.a(f10);
                                a0.a(f10);
                                n14 -= n12;
                                n12 = this.H;
                                n12 = n14 / n12;
                                n8 = a0.a(164.0f);
                                int n15 = a0.a(92.0f);
                                n9 = this.H;
                                float f16 = n14 /= n9;
                                f11 = (float)n15 * f14;
                                f10 = n8;
                                n8 = (int)(f16 * (f11 /= f10));
                                object5 = ((MovieItem)object2).getNonAdDelegate();
                                n9 = 8;
                                f16 = 1.1E-44f;
                                f12 = 0.0f;
                                int n16 = 0;
                                f14 = 0.0f;
                                object7 = null;
                                if (object5 != null) {
                                    object6 = cy.b.a;
                                    Object object9 = this.getContext();
                                    Object object10 = ((MovieItem)object2).getNonAdDelegate();
                                    if (object10 != null) {
                                        object10 = ((AbsAdBidding)object10).getSceneId();
                                    } else {
                                        n11 = 0;
                                        object10 = null;
                                        f9 = 0.0f;
                                    }
                                    object6 = ((cy.b)object6).a((Context)object9, (String)object10);
                                    n12 = R$id.nativeView;
                                    object9 = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n12);
                                    if (object9 != null) {
                                        object10 = ((MovieItem)object2).getNonAdDelegate();
                                        if ((object2 = ((MovieItem)object2).getNonAdDelegate()) != null) {
                                            object7 = ((AbsAdBidding)object2).n0();
                                        }
                                        ((NativeWrapperAdView)object9).bindNativeView((BiddingNativeManager)object10, (r)object6, (BiddingIntermediateMaterialBean)object7);
                                    }
                                    int n17 = R$id.nativeView;
                                    ((FrameLayout)((BaseViewHolder)object).getView(n17)).setVisibility(0);
                                    n17 = R$id.group;
                                    ((Group)((BaseViewHolder)object).getView(n17)).setVisibility(n9);
                                    return;
                                }
                                n15 = R$id.nativeView;
                                ((FrameLayout)((BaseViewHolder)object).getView(n15)).setVisibility(n9);
                                n15 = R$id.group;
                                ((Group)((BaseViewHolder)object).getView(n15)).setVisibility(0);
                                n15 = R$id.iv_cover;
                                object5 = (ShapeableImageView)((BaseViewHolder)object).getView(n15);
                                object8 = this.G;
                                if (object8 != null) break block14;
                                object7 = ((MovieItem)object2).getSubjectType();
                                object8 = SubjectType.AUDIO;
                                int n18 = ((SubjectType)((Object)object8)).getValue();
                                if (object7 != null && (n16 = ((Integer)object7).intValue()) == n18) break block15;
                                object7 = ((MovieItem)object2).getSubjectType();
                                SubjectType subjectType = SubjectType.MOVIE;
                                n18 = subjectType.getValue();
                                if (object7 != null && (n16 = ((Integer)object7).intValue()) == n18) break block15;
                                object7 = ((MovieItem)object2).getSubjectType();
                                subjectType = SubjectType.VSHOW;
                                n18 = subjectType.getValue();
                                if (object7 != null && (n16 = ((Integer)object7).intValue()) == n18) break block15;
                                object7 = ((MovieItem)object2).getSubjectType();
                                subjectType = SubjectType.TV;
                                n18 = subjectType.getValue();
                                if (object7 != null && (n16 = ((Integer)object7).intValue()) == n18) break block15;
                                object7 = ((MovieItem)object2).getSubjectType();
                                subjectType = SubjectType.SHORT_TV;
                                n18 = subjectType.getValue();
                                if (object7 == null || (n16 = ((Integer)object7).intValue()) != n18) break block16;
                            }
                            object4 = ((MovieItem)object2).getSubjectType();
                            n14 = ((SubjectType)((Object)object8)).getValue();
                            if (object4 == null || (n8 = ((Integer)object4).intValue()) != n14) break block17;
                            break block18;
                        }
                        if (object8 != null) {
                            object7 = ((LayoutStyle)object8).getShape();
                        }
                        if (!(bl = Intrinsics.c(object7, object8 = LayoutStyleEnum.Horizontal.getValue()))) break block19;
                    }
                    n13 = n8;
                    n11 = n14;
                    break block17;
                }
                object4 = LayoutStyleEnum.Square.getValue();
                n8 = Intrinsics.c(object7, object4) ? 1 : 0;
                if (n8 == 0) break block17;
            }
            n13 = n12;
            n11 = n12;
        }
        Object object11 = ((View)object5).getLayoutParams();
        Intrinsics.f(object11, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object11 = (ConstraintLayout$b)object11;
        ((ViewGroup.MarginLayoutParams)object11).height = n13;
        ((View)object5).setLayoutParams((ViewGroup.LayoutParams)object11);
        object11 = f.a;
        object4 = this.getContext();
        object11 = ((f$a)object11).m((Context)object4);
        object4 = ((MovieItem)object2).getCover();
        Object object12 = "";
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = object12;
        }
        object11 = ((f$b)object11).g((String)object4);
        n8 = R$color.cl37;
        object6 = ((f$b)object11).i(n8).m(n11).c(n13);
        object11 = ((MovieItem)object2).getCover();
        if (object11 == null || (object11 = ((Cover)object11).getThumbnail()) == null) {
            object11 = object12;
        }
        ((f$b)object6).l((String)object11).d((ImageView)object5);
        n13 = R$id.iv_vip_type;
        object6 = (ImageView)((BaseViewHolder)object).getView(n13);
        object11 = ((MovieItem)object2).getVipInfo();
        if (object11 != null && (object11 = ((VipInfo)object11).getRequireMemberType()) != null && (n12 = ((Integer)object11).intValue()) == n10) {
            ((View)object6).setVisibility(0);
            object11 = Glide.with(this.getContext());
            object3 = ((MovieItem)object2).getVipInfo();
            if (object3 != null && (object3 = ((VipInfo)object3).getMemberIcon()) != null) {
                object12 = object3;
            }
            object11 = ((RequestManager)object11).load((String)object12);
            n11 = R$drawable.icon_subject_premium;
            object11 = (RequestBuilder)((BaseRequestOptions)object11).placeholder(n11);
            object6 = ((RequestBuilder)object11).into((ImageView)object6);
            Intrinsics.e(object6);
        } else {
            ((View)object6).setVisibility(n9);
        }
        n13 = R$id.tv_title;
        object11 = ((MovieItem)object2).getTitle();
        ((BaseViewHolder)object).setText(n13, (CharSequence)object11);
        n13 = R$id.tv_tabs;
        object11 = ((MovieItem)object2).getGenre();
        object3 = ((MovieItem)object2).getCountryName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object11);
        stringBuilder.append("\u2022");
        stringBuilder.append((String)object3);
        object11 = stringBuilder.toString();
        ((BaseViewHolder)object).setText(n13, (CharSequence)object11);
        n13 = R$id.tv_score;
        object11 = ((MovieItem)object2).getImdbRatingValue();
        ((BaseViewHolder)object).setText(n13, (CharSequence)object11);
        n13 = R$id.tv_tips;
        object = (CornerTextView)((BaseViewHolder)object).getView(n13);
        object6 = ((MovieItem)object2).getCorner();
        object2 = ((MovieItem)object2).getSubjectType();
        ((CornerTextView)object).setTextWithType((CharSequence)object6, (Integer)object2);
    }

    public final int C1() {
        return this.H;
    }

    public final LayoutStyle D1() {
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

    public final void F1(LayoutStyle layoutStyle) {
        this.G = layoutStyle;
    }
}

