/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter$convert$1$1;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import et.b;
import et.b$a;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class ShortTvOpRankingAdapter
extends BaseQuickAdapter {
    private final int F;
    private final String G;
    private final int H;
    private final int I;
    private OperateItem J;

    public ShortTvOpRankingAdapter(int n8, int n9, String string2, boolean bl, boolean bl2) {
        float f9;
        Intrinsics.h(string2, "pageName");
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = n9;
        this.G = string2;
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
        n9 = y.e();
        int n11 = y.c();
        n9 = a0.b(RangesKt.i(n9, n11)) + -12;
        n11 = n10 * 8;
        float f10 = (float)(n9 - n11 + -12) * 1.0f;
        float f11 = n10;
        this.H = n9 = a0.a(f10 / f11);
        this.I = n8 = (int)((float)n9 * f9);
    }

    public /* synthetic */ ShortTvOpRankingAdapter(int n8, int n9, String string2, boolean bl, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.pugc_short_tv_op_item_movie_rank;
        }
        this(n8, n9, string2, bl, bl2);
    }

    private final void C1(Subject object, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_rank_item";
        hashMap.put("event_type", string2);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.F;
        object2 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object2);
        object2 = this.J;
        if (object2 != null) {
            ShortTvExtKt.a((OperateItem)object2, hashMap);
        }
        ShortTvExtKt.c((Subject)object, hashMap);
        object = hj.i.a;
        object2 = this.G;
        ((hj.i)object).D((String)object2, hashMap);
    }

    protected void B1(BaseViewHolder baseViewHolder, Subject subject) {
        Object object;
        int n8;
        Object object2;
        int n9;
        int n10;
        Subject subject2;
        BaseViewHolder baseViewHolder2;
        ShortTvOpRankingAdapter shortTvOpRankingAdapter;
        block7: {
            int n11;
            block8: {
                shortTvOpRankingAdapter = this;
                baseViewHolder2 = baseViewHolder;
                subject2 = subject;
                Intrinsics.h(baseViewHolder, "holder");
                Intrinsics.h(subject, "item");
                List list2 = this.getData();
                n10 = ht.b.a(list2, subject);
                n9 = this.getItemViewType(n10);
                this.z(baseViewHolder, n9);
                n9 = R$id.main_op_movie_rank_image;
                object2 = (ShapeableImageView)baseViewHolder.getViewOrNull(n9);
                if (object2 == null) break block7;
                n8 = subject.getBuiltIn();
                if (n8 != 0) {
                    n0 n02 = o0.a(y0.c());
                    n8 = 0;
                    object = null;
                    ShortTvOpRankingAdapter$convert$1$1 shortTvOpRankingAdapter$convert$1$1 = new ShortTvOpRankingAdapter$convert$1$1(subject, (ShapeableImageView)object2, null);
                    int n12 = 3;
                    boolean bl = false;
                    Object var16_20 = null;
                    Object var17_22 = null;
                    i.d(n02, null, null, shortTvOpRankingAdapter$convert$1$1, n12, null);
                } else {
                    object = b.a;
                    Context context = ((View)object2).getContext();
                    Intrinsics.g(context, "getContext(...)");
                    Object object3 = subject.getCover();
                    Object object4 = "";
                    Object object5 = object3 != null && (object3 = ((Cover)object3).getUrl()) != null ? object3 : object4;
                    int n13 = shortTvOpRankingAdapter.H;
                    int n14 = shortTvOpRankingAdapter.I;
                    object3 = subject.getCover();
                    Object object6 = object3 != null && (object3 = ((Cover)object3).getThumbnail()) != null ? object3 : object4;
                    int n15 = 8096;
                    object3 = object2;
                    object4 = object5;
                    int n16 = n13;
                    n13 = n14;
                    n14 = 0;
                    b$a.m((b$a)object, context, (ImageView)object2, (String)object5, n16, n13, false, (String)object6, false, false, false, false, false, 0, n15, null);
                }
                object = ((View)object2).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object).width;
                n11 = shortTvOpRankingAdapter.H;
                if (n8 != n11) break block8;
                object = ((View)object2).getLayoutParams();
                n8 = ((ViewGroup.LayoutParams)object).height;
                n11 = shortTvOpRankingAdapter.I;
                if (n8 == n11) break block7;
            }
            object = ((View)object2).getLayoutParams();
            ((ViewGroup.LayoutParams)object).width = n11 = shortTvOpRankingAdapter.H;
            object2 = ((View)object2).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).height = n8 = shortTvOpRankingAdapter.I;
        }
        if ((n9 = shortTvOpRankingAdapter.P(n10)) == (n8 = 100)) {
            return;
        }
        n9 = R$id.main_op_movie_rank_title;
        object2 = (TextView)baseViewHolder2.getViewOrNull(n9);
        if (object2 != null) {
            object = subject.getTitle();
            ((TextView)object2).setText((CharSequence)object);
            n8 = shortTvOpRankingAdapter.H;
            ((TextView)object2).setMaxWidth(n8);
        }
        n9 = R$id.main_op_movie_rank_corner;
        object = subject.getCorner();
        baseViewHolder2.setText(n9, (CharSequence)object);
        shortTvOpRankingAdapter.C1(subject2, n10);
    }

    public final void D1(OperateItem operateItem) {
        Intrinsics.h(operateItem, "item");
        this.J = operateItem;
    }

    protected BaseViewHolder y0(ViewGroup object, int n8) {
        Object object2 = "parent";
        Intrinsics.h(object, (String)object2);
        int n9 = 100;
        if (n8 == n9) {
            Object object3 = LayoutInflater.from(((View)object).getContext());
            n9 = R$layout.pugc_short_tv_op_item_movie_rank_more;
            int n10 = 0;
            if ((object3 = ((View)(object = ((LayoutInflater)object3).inflate(n9, (ViewGroup)object, false))).findViewById(n8 = R$id.main_op_movie_rank_image)) != null) {
                object2 = ((View)object3).getLayoutParams();
                ((ViewGroup.LayoutParams)object2).width = n10 = this.H;
                object3 = ((View)object3).getLayoutParams();
                ((ViewGroup.LayoutParams)object3).height = n9 = this.I;
            }
            n8 = R$id.main_op_movie_rank_more_mask;
            object3 = ((View)object).findViewById(n8);
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n10 = this.H;
            object3 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n9 = this.I;
            Intrinsics.e(object);
            object3 = new BaseViewHolder((View)object);
            return object3;
        }
        Object object4 = (ShapeableImageView)((BaseViewHolder)(object = super.y0((ViewGroup)object, n8))).getViewOrNull(n8 = R$id.main_op_movie_rank_image);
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

