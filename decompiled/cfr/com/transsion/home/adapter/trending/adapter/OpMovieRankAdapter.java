/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.adapter.OpMovieRankAdapter$convert$1$1;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import rl.c;

public final class OpMovieRankAdapter
extends BaseQuickAdapter {
    public static final int K = 8;
    private final OperateItem F;
    private final boolean G;
    private final int H;
    private final int I;
    private final int J;

    /*
     * WARNING - void declaration
     */
    public OpMovieRankAdapter(int n8, OperateItem operateItem, boolean bl, int n9, boolean bl2, boolean bl3) {
        float f9;
        void var5_7;
        void var4_6;
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = operateItem;
        this.G = bl;
        this.H = var4_6;
        if (var5_7 == false) {
            void var6_8;
            n10 = var6_8 != false ? 4 : 3;
        }
        if (var5_7 != false) {
            n8 = 1057971241;
            f9 = 0.56f;
        } else {
            n8 = 1068624773;
            f9 = 1.39f;
        }
        int n11 = y.e();
        int n12 = y.c();
        n11 = a0.b(RangesKt.i(n11, n12)) + -12;
        int n13 = n10 * 8;
        float f10 = (float)(n11 - n13 + -24) * 1.0f;
        float f11 = n10;
        this.I = n11 = a0.a(f10 / f11);
        this.J = n8 = (int)((float)n11 * f9);
    }

    public /* synthetic */ OpMovieRankAdapter(int n8, OperateItem operateItem, boolean bl, int n9, boolean bl2, boolean bl3, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_main_operation_movie_rank;
        }
        this(n8, operateItem, bl, n9, bl2, bl3);
    }

    private final void C1(Subject object, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_rank_item";
        hashMap.put("event_type", string2);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.H;
        object2 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object2);
        object2 = this.F;
        if (object2 != null) {
            b.a((OperateItem)object2, hashMap);
        }
        b.e((Subject)object, hashMap);
        object = a.a;
        object2 = SubTabFragment.u;
        int n9 = this.H;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).e((String)object2, hashMap);
    }

    protected void B1(BaseViewHolder object, Subject subject) {
        Object object2;
        int n8;
        Object object3;
        Object object4;
        int n9;
        int n10;
        block14: {
            int n11;
            block15: {
                Intrinsics.h(object, "holder");
                Intrinsics.h(subject, "item");
                List list2 = this.getData();
                n10 = k.e(list2, subject);
                n9 = this.getItemViewType(n10);
                this.z((BaseViewHolder)object, n9);
                n9 = R$id.main_op_movie_rank_image;
                object4 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n9);
                object3 = "";
                if (object4 == null) break block14;
                n8 = subject.getBuiltIn();
                if (n8 != 0) {
                    n0 n02 = o0.a(y0.c());
                    n8 = 0;
                    object2 = null;
                    OpMovieRankAdapter$convert$1$1 opMovieRankAdapter$convert$1$1 = new OpMovieRankAdapter$convert$1$1(subject, (ShapeableImageView)object4, null);
                    int n12 = 3;
                    Object var13_14 = null;
                    i.d(n02, null, null, opMovieRankAdapter$convert$1$1, n12, null);
                } else {
                    object2 = f.a;
                    Object object5 = ((View)object4).getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(object5, string2);
                    object2 = ((f$a)object2).m((Context)object5);
                    object5 = subject.getCover();
                    if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                        object5 = object3;
                    }
                    object2 = ((f$b)object2).g((String)object5);
                    object5 = subject.getCover();
                    if (object5 == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
                        object5 = object3;
                    }
                    object2 = ((f$b)object2).l((String)object5);
                    n11 = R$mipmap.ic_img_placeholder;
                    object2 = ((f$b)object2).i(n11);
                    n11 = this.I;
                    object2 = ((f$b)object2).m(n11);
                    n11 = this.J;
                    object2 = ((f$b)object2).c(n11);
                    ((f$b)object2).d((ImageView)object4);
                }
                object2 = ((View)object4).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object2).width;
                n11 = this.I;
                if (n8 != n11) break block15;
                object2 = ((View)object4).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object2).height;
                n11 = this.J;
                if (n8 == n11) break block14;
            }
            object2 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n11 = this.I;
            object4 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object4).height = n8 = this.J;
        }
        if ((n9 = this.P(n10)) == (n8 = 100)) {
            return;
        }
        n9 = R$id.main_op_movie_rank_title;
        object4 = (TextView)((BaseViewHolder)object).getViewOrNull(n9);
        if (object4 != null) {
            object2 = subject.getTitle();
            ((TextView)object4).setText((CharSequence)object2);
            n8 = this.I;
            ((TextView)object4).setMaxWidth(n8);
        }
        n9 = R$id.main_op_movie_rank_corner;
        object2 = subject.getCorner();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        n9 = R$id.iv_vip_type;
        object = (ImageView)((BaseViewHolder)object).getView(n9);
        object4 = subject.getVipInfo();
        if (object4 != null && (object4 = ((VipInfo)object4).getRequireMemberType()) != null && (n9 = ((Integer)object4).intValue()) == (n8 = 1)) {
            n9 = 0;
            ((View)object).setVisibility(0);
            object4 = Glide.with(this.getContext());
            object2 = subject.getVipInfo();
            if (object2 != null && (object2 = ((VipInfo)object2).getMemberIcon()) != null) {
                object3 = object2;
            }
            object4 = ((RequestManager)object4).load((String)object3);
            int n13 = R$drawable.icon_subject_premium;
            object4 = (RequestBuilder)((BaseRequestOptions)object4).placeholder(n13);
            object = ((RequestBuilder)object4).into((ImageView)object);
            Intrinsics.e(object);
        } else {
            n9 = 8;
            ((View)object).setVisibility(n9);
        }
        boolean bl = this.G;
        if (bl) {
            this.C1(subject, n10);
        } else {
            object = c.a;
            object4 = this.F;
            ((c)object).g(subject, n10, (OperateItem)object4);
        }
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
                ((ViewGroup.LayoutParams)object2).width = n10 = this.I;
                object3 = ((View)object3).getLayoutParams();
                ((ViewGroup.LayoutParams)object3).height = n9 = this.J;
            }
            n8 = R$id.main_op_movie_rank_more_mask;
            object3 = ((View)object).findViewById(n8);
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n10 = this.I;
            object3 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n9 = this.J;
            Intrinsics.e(object);
            object3 = new BaseViewHolder((View)object);
            return object3;
        }
        Object object4 = (ShapeableImageView)((BaseViewHolder)(object = super.y0((ViewGroup)object, n8))).getViewOrNull(n8 = R$id.main_op_movie_rank_image);
        if (object4 != null) {
            int n11;
            object2 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n11 = this.I;
            object4 = ((View)object4).getLayoutParams();
            ((ViewGroup.LayoutParams)object4).height = n9 = this.J;
        }
        return object;
    }
}

