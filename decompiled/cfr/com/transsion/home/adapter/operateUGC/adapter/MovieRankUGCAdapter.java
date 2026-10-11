/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.MovieRankUGCAdapter$convert$1$1;
import com.transsion.home.adapter.operateUGC.adapter.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import hl.d;
import hl.d$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ov.c;

public final class MovieRankUGCAdapter
extends BaseQuickAdapter {
    public static final int J = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;

    public MovieRankUGCAdapter(int n8, OperateItem operateItem, int n9, boolean bl) {
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = operateItem;
        this.G = n9;
        if (bl) {
            n10 = 3;
        }
        n8 = y.e();
        int n11 = y.c();
        n8 = a0.b(RangesKt.i(n8, n11)) + -12;
        n11 = n10 * 8;
        float f9 = (float)(n8 - n11 + -12) * 1.0f;
        float f10 = n10;
        this.H = n8 = a0.a(f9 / f10);
        this.I = n8 = (int)((float)n8 * 0.56f);
    }

    public /* synthetic */ MovieRankUGCAdapter(int n8, OperateItem operateItem, int n9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_ugc_movie_rank;
        }
        this(n8, operateItem, n9, bl);
    }

    public static /* synthetic */ void B1(UGCVideo uGCVideo, MovieRankUGCAdapter movieRankUGCAdapter, int n8, View view) {
        MovieRankUGCAdapter.D1(uGCVideo, movieRankUGCAdapter, n8, view);
    }

    private static final void D1(UGCVideo uGCVideo, MovieRankUGCAdapter movieRankUGCAdapter, int n8, View object) {
        int n9 = movieRankUGCAdapter.G;
        object = n9;
        Object object2 = movieRankUGCAdapter.F;
        object2 = object2 != null ? ((OperateItem)object2).getOpId() : null;
        c.h(uGCVideo, (Integer)object, (String)object2);
        movieRankUGCAdapter.E1(uGCVideo, n8);
    }

    private final void E1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        d$a.g(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    private final void F1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        d$a.e(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    /*
     * Unable to fully structure code
     */
    protected void C1(BaseViewHolder var1_1, UGCContent var2_2) {
        block17: {
            block16: {
                Intrinsics.h(var1_1, "holder");
                Intrinsics.h(var2_2, "item");
                var3_3 = this.getData();
                var4_4 = k.e(var3_3, var2_2);
                var5_5 = this.getItemViewType(var4_4);
                this.z((BaseViewHolder)var1_1, var5_5);
                var2_2 = var2_2.getVideo();
                if (var2_2 == null) {
                    return;
                }
                var5_5 = R$id.home_ugc_movie_rank_image;
                var6_6 = (ShapeableImageView)var1_1.getViewOrNull(var5_5);
                var7_7 = "";
                var8_8 = 0;
                var9_9 = null;
                if (var6_6 != null) {
                    var10_10 = var2_2.getBuiltIn();
                    if (var10_10 != 0) {
                        var11_11 = y0.c();
                        var12_12 = o0.a((CoroutineContext)var11_11);
                        var13_13 = new MovieRankUGCAdapter$convert$1$1((UGCVideo)var2_2, (ShapeableImageView)var6_6, null);
                        var14_14 = 3;
                        var15_15 = null;
                        i.d((n0)var12_12, null, null, var13_13, var14_14, null);
                    } else {
                        var11_11 = f.a;
                        var12_12 = var6_6.getContext();
                        var15_16 = "getContext(...)";
                        Intrinsics.g(var12_12, var15_16);
                        var11_11 = var11_11.m((Context)var12_12);
                        var12_12 = var2_2.getCover();
                        if (var12_12 == null || (var12_12 = var12_12.getUrl()) == null) {
                            var12_12 = var7_7;
                        }
                        var11_11 = var11_11.g((String)var12_12);
                        var12_12 = var2_2.getCover();
                        if (var12_12 == null || (var12_12 = var12_12.getThumbnail()) == null) {
                            var12_12 = var7_7;
                        }
                        var11_11 = var11_11.l((String)var12_12);
                        var16_17 = this.H;
                        var11_11 = var11_11.m(var16_17);
                        var11_11.d((ImageView)var6_6);
                    }
                }
                if ((var6_6 = (TextView)var1_1.getViewOrNull(var5_5 = R$id.home_ugc_movie_rank_title)) != null) {
                    var11_11 = var2_2.getTitle();
                    var6_6.setText((CharSequence)var11_11);
                }
                var5_5 = R$id.home_ugc_movie_rank_corner;
                var11_11 = var2_2.getCorner();
                var1_1.setText(var5_5, (CharSequence)var11_11);
                var5_5 = R$id.home_ugc_movie_rank_type_icon;
                var6_6 = (ImageView)var1_1.getViewOrNull(var5_5);
                if (var6_6 != null) {
                    var10_10 = 4;
                    UGCVideoTypeKt.i((ImageView)var6_6, (UGCVideo)var2_2, null, var10_10, null);
                }
                var5_5 = R$id.home_ugc_movie_rank_time_text;
                var11_11 = this.getContext();
                var11_11 = var2_2.getTimeOrCount((Context)var11_11);
                var1_1.setText(var5_5, (CharSequence)var11_11);
                var5_5 = R$id.home_ugc_movie_rank_title;
                var11_11 = var2_2.getTitle();
                var1_1.setText(var5_5, (CharSequence)var11_11);
                var5_5 = (int)var2_2.isVerticalImmStyle();
                if (var5_5 == 0) break block16;
                var6_6 = Utils.a();
                var17_18 = R$string.ugc_video_shorts;
                var6_6 = var6_6.getString(var17_18);
                var7_7 = var2_2.getWatchNum();
                var9_9 = this.getContext();
                var7_7 = j.c((String)var7_7, (Context)var9_9);
                var9_9 = "special_#shorts_icon";
                var6_6 = CollectionsKt.q(new String[]{var9_9, var6_6, var7_7});
                break block17;
            }
            var6_6 = HomeTabId.Companion;
            var10_10 = this.G;
            var11_11 = var10_10;
            var16_17 = 0;
            var12_12 = null;
            var5_5 = (int)var6_6.h((Integer)var11_11, false);
            if (var5_5 == 0) ** GOTO lbl-1000
            var6_6 = var2_2.getCreator();
            if (var6_6 != null) {
                var9_9 = var6_6.getNickname();
            }
            if (var9_9 != null && (var5_5 = var9_9.length()) != 0) {
                var6_6 = var2_2.getWatchNum();
                var9_9 = this.getContext();
                var6_6 = j.c((String)var6_6, (Context)var9_9);
                var9_9 = var2_2.getCreator();
                if (var9_9 != null && (var9_9 = var9_9.getNickname()) != null) {
                    var7_7 = var9_9;
                }
                var9_9 = "special_#user_icon";
                var6_6 = CollectionsKt.q(new String[]{var6_6, var9_9, var7_7});
            } else lbl-1000:
            // 2 sources

            {
                var6_6 = var2_2.getWatchNum();
                var7_7 = this.getContext();
                var6_6 = j.c((String)var6_6, (Context)var7_7);
                var17_18 = this.G;
                var9_9 = HomeTabId.UGC_Trending;
                var8_8 = var9_9.getValue();
                var18_19 = 0L;
                if (var17_18 == var8_8) {
                    var7_7 = var2_2.getPublishTime();
                    if (var7_7 != null) {
                        var18_19 = var7_7.longValue();
                    }
                    var7_7 = TimeUtilKt.j(var18_19);
                } else {
                    var7_7 = var2_2.getPublishTime();
                    if (var7_7 != null) {
                        var18_19 = var7_7.longValue();
                    }
                    var7_7 = TimeUtilKt.i(var18_19);
                }
                var6_6 = CollectionsKt.q(new String[]{var6_6, var7_7});
            }
        }
        var17_18 = R$id.home_ugc_movie_rank_subtitle;
        var9_9 = this.getContext();
        var6_6 = q.e((List)var6_6, (Context)var9_9);
        var1_1.setText(var17_18, (CharSequence)var6_6);
        this.F1((UGCVideo)var2_2, var4_4);
        var1_1 = var1_1.itemView;
        var6_6 = new b((UGCVideo)var2_2, this, var4_4);
        var1_1.setOnClickListener((View.OnClickListener)var6_6);
    }

    protected BaseViewHolder y0(ViewGroup object, int n8) {
        Object object2 = "parent";
        Intrinsics.h(object, (String)object2);
        object = super.y0((ViewGroup)object, n8);
        n8 = R$id.home_ugc_movie_rank_image;
        Object object3 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object3 != null) {
            int n9;
            int n10;
            object2 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n10 = this.H;
            object3 = ((View)object3).getLayoutParams();
            ((ViewGroup.LayoutParams)object3).height = n9 = this.I;
        }
        return object;
    }
}

