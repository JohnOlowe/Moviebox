/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter$convert$1$1;
import com.transsion.home.adapter.suboperate.adapter.NewStyleRankContentAdapter$convert$2$1;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class NewStyleRankContentAdapter
extends BaseQuickAdapter {
    public static final int K = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;
    private final int J;

    public NewStyleRankContentAdapter(int n8, OperateItem operateItem, int n9, boolean bl, boolean bl2) {
        float f9;
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = operateItem;
        this.G = n9;
        if (!bl) {
            n10 = bl2 ? 4 : 3;
        }
        if (bl) {
            n8 = 1057971241;
            f9 = 0.56f;
        } else {
            n8 = 1068624773;
            f9 = 1.39f;
        }
        int n11 = y.e();
        n9 = y.c();
        n11 = a0.b(RangesKt.i(n11, n9)) + -12;
        n9 = n10 * 8;
        float f10 = (float)(n11 - n9 + -24) * 1.0f;
        float f11 = n10;
        this.H = n11 = a0.a(f10 / f11);
        this.I = n8 = (int)((float)n11 * f9);
        this.J = n8 = a0.a(27.0f);
    }

    public /* synthetic */ NewStyleRankContentAdapter(int n8, OperateItem operateItem, int n9, boolean bl, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.home_item_new_style_rank_content;
        }
        this(n8, operateItem, n9, bl, bl2);
    }

    protected void B1(BaseViewHolder object, Subject object2) {
        int n8;
        int n9;
        Object object3;
        Object object4;
        Object object5;
        int n11;
        Object object6;
        Object object7;
        int n12;
        block24: {
            block25: {
                NewStyleRankContentAdapter$convert$2$1 newStyleRankContentAdapter$convert$2$1;
                int n10;
                int n13;
                Object object8;
                block22: {
                    int n14;
                    block23: {
                        Intrinsics.h(object, "holder");
                        Intrinsics.h(object2, "item");
                        n12 = R$id.main_op_movie_rank_image;
                        object7 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n12);
                        object6 = "getContext(...)";
                        n11 = 0;
                        object5 = null;
                        object4 = "";
                        if (object7 == null) break block22;
                        boolean n102 = ((Subject)object2).getBuiltIn();
                        if (n102) {
                            object8 = y0.c();
                            object3 = o0.a((CoroutineContext)object8);
                            NewStyleRankContentAdapter$convert$1$1 newStyleRankContentAdapter$convert$1$1 = new NewStyleRankContentAdapter$convert$1$1((Subject)object2, (ShapeableImageView)object7, null);
                            n13 = 3;
                            n10 = 0;
                            newStyleRankContentAdapter$convert$2$1 = null;
                            i.d((n0)object3, null, null, newStyleRankContentAdapter$convert$1$1, n13, null);
                        } else {
                            object8 = f.a;
                            object3 = ((View)object7).getContext();
                            Intrinsics.g(object3, (String)object6);
                            object8 = ((f$a)object8).m((Context)object3);
                            object3 = ((Subject)object2).getCover();
                            if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
                                object3 = object4;
                            }
                            object8 = ((f$b)object8).g((String)object3);
                            object3 = ((Subject)object2).getCover();
                            if (object3 == null || (object3 = ((Cover)object3).getThumbnail()) == null) {
                                object3 = object4;
                            }
                            object8 = ((f$b)object8).l((String)object3);
                            n9 = R$mipmap.ic_img_placeholder;
                            object8 = ((f$b)object8).i(n9);
                            n9 = this.H;
                            object8 = ((f$b)object8).m(n9);
                            n9 = this.I;
                            n10 = this.J;
                            object8 = ((f$b)object8).c(n9 += n10);
                            ((f$b)object8).d((ImageView)object7);
                        }
                        object8 = ((View)object7).getLayoutParams();
                        int n15 = ((ViewGroup.LayoutParams)object8).width;
                        n9 = this.H;
                        if (n15 != n9) break block23;
                        object8 = ((View)object7).getLayoutParams();
                        int n16 = ((ViewGroup.LayoutParams)object8).height;
                        n9 = this.I;
                        n10 = this.J;
                        if (n16 == (n9 += n10)) break block22;
                    }
                    object8 = ((View)object7).getLayoutParams();
                    ((ViewGroup.LayoutParams)object8).width = n9 = this.H;
                    object7 = ((View)object7).getLayoutParams();
                    int n17 = this.I;
                    n9 = this.J;
                    ((ViewGroup.LayoutParams)object7).height = n14 = n17 + n9;
                }
                if ((object7 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n12 = R$id.mainOpMovieRankImage)) == null) break block24;
                boolean bl = ((Subject)object2).getBuiltIn();
                if (bl) {
                    object6 = y0.c();
                    object8 = o0.a((CoroutineContext)object6);
                    newStyleRankContentAdapter$convert$2$1 = new NewStyleRankContentAdapter$convert$2$1((Subject)object2, (ShapeableImageView)object7, null);
                    int n18 = 3;
                    n13 = 0;
                    n9 = 0;
                    object3 = null;
                    n10 = 0;
                    i.d((n0)object8, null, null, newStyleRankContentAdapter$convert$2$1, n18, null);
                } else {
                    object5 = f.a;
                    object8 = ((View)object7).getContext();
                    Intrinsics.g(object8, (String)object6);
                    object6 = ((f$a)object5).m((Context)object8);
                    object5 = ((Subject)object2).getCover();
                    if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object4;
                    }
                    object6 = ((f$b)object6).g((String)object5);
                    object5 = ((Subject)object2).getCover();
                    if (object5 == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
                        object5 = object4;
                    }
                    object6 = ((f$b)object6).l((String)object5);
                    n11 = R$mipmap.ic_img_placeholder;
                    object6 = ((f$b)object6).i(n11);
                    n11 = this.H;
                    object6 = ((f$b)object6).m(n11);
                    n11 = this.I;
                    object6 = ((f$b)object6).c(n11);
                    ((f$b)object6).d((ImageView)object7);
                }
                object6 = ((View)object7).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object6).width;
                n11 = this.H;
                if (n8 != n11) break block25;
                object6 = ((View)object7).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object6).height;
                n11 = this.I;
                if (n8 == n11) break block24;
            }
            object6 = ((View)object7).getLayoutParams();
            ((ViewGroup.LayoutParams)object6).width = n11 = this.H;
            object7 = ((View)object7).getLayoutParams();
            ((ViewGroup.LayoutParams)object7).height = n8 = this.I;
        }
        object7 = this.getData();
        n12 = k.e((List)object7, object2);
        if ((n12 = this.P(n12)) == (n8 = 100)) {
            return;
        }
        n12 = R$id.main_op_movie_rank_title;
        object7 = (TextView)((BaseViewHolder)object).getViewOrNull(n12);
        if (object7 != null) {
            object6 = ((Subject)object2).getTitle();
            ((TextView)object7).setText((CharSequence)object6);
            n8 = this.H;
            ((TextView)object7).setMaxWidth(n8);
        }
        n12 = R$id.tvRank;
        object7 = (TextView)((BaseViewHolder)object).getView(n12);
        n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        n11 = 1;
        object6 = String.valueOf(n8 += n11);
        ((TextView)object7).setText((CharSequence)object6);
        n12 = R$id.iv_vip_type;
        object7 = (ImageView)((BaseViewHolder)object).getView(n12);
        object6 = ((Subject)object2).getVipInfo();
        int n19 = 8;
        n9 = 0;
        object3 = null;
        if (object6 != null && (object6 = ((VipInfo)object6).getRequireMemberType()) != null && (n8 = ((Integer)object6).intValue()) == n11) {
            ((View)object7).setVisibility(0);
            object6 = Glide.with(this.getContext());
            object5 = ((Subject)object2).getVipInfo();
            if (object5 == null || (object5 = ((VipInfo)object5).getMemberIcon()) == null) {
                object5 = object4;
            }
            object6 = ((RequestManager)object6).load((String)object5);
            n11 = R$drawable.icon_subject_premium;
            object6 = (RequestBuilder)((BaseRequestOptions)object6).placeholder(n11);
            object7 = ((RequestBuilder)object6).into((ImageView)object7);
            Intrinsics.e(object7);
        } else {
            ((View)object7).setVisibility(n19);
        }
        n12 = R$id.main_op_movie_rank_corner;
        object = (TextView)((BaseViewHolder)object).getView(n12);
        object2 = ((Subject)object2).getCorner();
        if (object2 != null) {
            object4 = object2;
        }
        int n20 = object4.length();
        if (n20 > 0) {
            ((View)object).setVisibility(0);
            ((TextView)object).setText((CharSequence)object4);
        } else {
            ((View)object).setVisibility(n19);
        }
    }

    protected int P(int n8) {
        int n9 = this.getItemCount() + -1;
        n8 = n8 == n9 ? 100 : super.P(n8);
        return n8;
    }

    protected BaseViewHolder y0(ViewGroup object, int n8) {
        Object object2 = "parent";
        Intrinsics.h(object, (String)object2);
        int n9 = 100;
        if (n8 == n9) {
            Object object3 = LayoutInflater.from(((View)object).getContext());
            n9 = R$layout.item_main_operation_movie_rank_more;
            int n10 = 0;
            if ((object3 = ((View)(object = ((LayoutInflater)object3).inflate(n9, (ViewGroup)object, false))).findViewById(n8 = R$id.main_op_movie_rank_image)) != null) {
                object2 = ((View)object3).getLayoutParams();
                ((ViewGroup.LayoutParams)object2).width = n10 = this.H;
                object3 = ((View)object3).getLayoutParams();
                n9 = this.I;
                n10 = this.J;
                ((ViewGroup.LayoutParams)object3).height = n9 += n10;
            }
            n8 = R$id.main_op_movie_rank_more_mask;
            object3 = ((View)object).findViewById(n8);
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n10 = this.H;
            object3 = ((View)object3).getLayoutParams();
            n9 = this.I;
            n10 = this.J;
            ((ViewGroup.LayoutParams)object3).height = n9 += n10;
            Intrinsics.e(object);
            object3 = new BaseViewHolder((View)object);
            return object3;
        }
        Object object4 = (ShapeableImageView)((BaseViewHolder)(object = super.y0((ViewGroup)object, n8))).getViewOrNull(n8 = R$id.mainOpMovieRankImage);
        if (object4 != null) {
            int n11;
            object2 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n11 = this.H;
            object4 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object4).height = n9 = this.I;
        }
        return object;
    }
}

