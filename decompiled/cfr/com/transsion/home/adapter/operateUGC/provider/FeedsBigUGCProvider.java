/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider$convert$1$1;
import com.transsion.home.adapter.operateUGC.provider.d;
import com.transsion.home.adapter.operateUGC.provider.e;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.wrapperad.R$color;
import ej.f;
import hl.d$a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ov.c;

public final class FeedsBigUGCProvider
extends b {
    private final int e;
    private final int f;
    private final Lazy g;

    public FeedsBigUGCProvider(int n8) {
        this.e = n8;
        n8 = y.e();
        int n9 = a0.a(12.0f) * 2;
        this.f = n8 -= n9;
        Object object = new e(this);
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ hl.d D(FeedsBigUGCProvider feedsBigUGCProvider) {
        return FeedsBigUGCProvider.I(feedsBigUGCProvider);
    }

    public static /* synthetic */ void E(OperateItem operateItem, FeedsBigUGCProvider feedsBigUGCProvider, BaseViewHolder baseViewHolder, View view) {
        FeedsBigUGCProvider.G(operateItem, feedsBigUGCProvider, baseViewHolder, view);
    }

    private static final void G(OperateItem operateItem, FeedsBigUGCProvider feedsBigUGCProvider, BaseViewHolder baseViewHolder, View object) {
        object = operateItem.getFeedsUGCVideo();
        if (object != null) {
            int n8 = feedsBigUGCProvider.e;
            Integer n9 = n8;
            Object object2 = operateItem.getOpId();
            if (object2 == null) {
                object2 = operateItem.getOriginalOperateItem();
                object2 = object2 != null ? ((OperateItem)object2).getOpId() : null;
            }
            c.h((UGCVideo)object, n9, (String)object2);
        }
        object = hl.d.c;
        int n10 = baseViewHolder.getLayoutPosition();
        int n11 = feedsBigUGCProvider.e;
        ((d$a)object).c(n10, operateItem, n11);
    }

    private final hl.d H() {
        return (hl.d)this.g.getValue();
    }

    private static final hl.d I(FeedsBigUGCProvider object) {
        SubTabFragment$a subTabFragment$a = SubTabFragment.u;
        int n8 = ((FeedsBigUGCProvider)object).e;
        object = subTabFragment$a.a(n8);
        hl.d d9 = new hl.d((String)object);
        return d9;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void F(BaseViewHolder var1_1, OperateItem var2_2) {
        block14: {
            block16: {
                block15: {
                    Intrinsics.h(var1_1, "helper");
                    Intrinsics.h(var2_2, "item");
                    var3_3 = var1_1.itemView;
                    var4_4 = "UGCFeedsBig";
                    var3_3.setTag(var4_4);
                    var3_3 = var2_2.getFeedsUGCVideo();
                    if (var3_3 == null || (var4_4 = var3_3.getUgcVideoId()) == null || (var5_5 = var4_4.length()) == 0) break block14;
                    var5_5 = R$id.main_op_trending_grid_image;
                    var4_4 = (ShapeableImageView)var1_1.getViewOrNull(var5_5);
                    var6_6 = "";
                    var7_7 = 0;
                    var8_8 /* !! */  = null;
                    if (var4_4 != null) {
                        var9_9 = var3_3.getBuiltIn();
                        if (var9_9 != 0) {
                            var10_10 = y0.c();
                            var11_11 = o0.a((CoroutineContext)var10_10);
                            var12_13 = new FeedsBigUGCProvider$convert$1$1((UGCVideo)var3_3, (ShapeableImageView)var4_4, null);
                            var13_14 = 3;
                            var14_15 = 0;
                            var15_16 = null;
                            i.d(var11_11, null, null, var12_13, var13_14, null);
                        } else {
                            var10_10 = ej.f.a;
                            var11_12 = var4_4.getContext();
                            var15_16 = "getContext(...)";
                            Intrinsics.g(var11_12, (String)var15_16);
                            var10_10 = var10_10.m((Context)var11_12);
                            var11_12 = var3_3.getCover();
                            if (var11_12 == null || (var11_12 = var11_12.getUrl()) == null) {
                                var11_12 = var6_6;
                            }
                            var10_10 = var10_10.g((String)var11_12);
                            var16_17 = this.f;
                            var10_10 = var10_10.m(var16_17);
                            var11_12 = var3_3.getCover();
                            if (var11_12 == null || (var11_12 = var11_12.getThumbnail()) == null) {
                                var11_12 = var6_6;
                            }
                            var10_10 = var10_10.l((String)var11_12);
                            var16_17 = R$color.module_01;
                            var10_10 = var10_10.i(var16_17);
                            var10_10.d((ImageView)var4_4);
                        }
                    }
                    if ((var4_4 = (TextView)var1_1.getViewOrNull(var5_5 = R$id.main_op_trending_grid_title)) != null) {
                        var10_10 = var3_3.getTitle();
                        var4_4.setText((CharSequence)var10_10);
                    }
                    var5_5 = R$id.main_op_trending_grid_corner;
                    var10_10 = var3_3.getCorner();
                    var1_1.setText(var5_5, (CharSequence)var10_10);
                    var5_5 = R$id.main_op_trending_grid_type_icon;
                    var4_4 = (ImageView)var1_1.getViewOrNull(var5_5);
                    if (var4_4 != null) {
                        var9_9 = 4;
                        UGCVideoTypeKt.i((ImageView)var4_4, (UGCVideo)var3_3, null, var9_9, null);
                    }
                    var5_5 = R$id.main_op_trending_grid_time_text;
                    var10_10 = this.k();
                    var10_10 = var3_3.getTimeOrCount((Context)var10_10);
                    var1_1.setText(var5_5, (CharSequence)var10_10);
                    var5_5 = R$id.main_op_trending_grid_title;
                    var10_10 = var3_3.getTitle();
                    var1_1.setText(var5_5, (CharSequence)var10_10);
                    var5_5 = (int)var3_3.isVerticalImmStyle();
                    var17_18 = 0L;
                    if (var5_5 == 0) break block15;
                    var4_4 = Utils.a();
                    var19_19 = R$string.ugc_video_shorts;
                    var4_4 = var4_4.getString(var19_19);
                    var3_3 = var3_3.getWatchNum();
                    var6_6 = this.k();
                    var3_3 = j.c((String)var3_3, (Context)var6_6);
                    var6_6 = "special_#shorts_icon";
                    var3_3 = CollectionsKt.q(new String[]{var6_6, var4_4, var3_3});
                    break block16;
                }
                var4_4 = HomeTabId.Companion;
                var14_15 = this.e;
                var15_16 = var14_15;
                var5_5 = (int)var4_4.h((Integer)var15_16, false);
                if (var5_5 == 0) ** GOTO lbl-1000
                var4_4 = var3_3.getCreator();
                if (var4_4 != null) {
                    var8_8 /* !! */  = var4_4.getNickname();
                }
                if (var8_8 /* !! */  != null && (var5_5 = var8_8 /* !! */ .length()) != 0) {
                    var4_4 = var3_3.getWatchNum();
                    var8_8 /* !! */  = this.k();
                    var4_4 = j.c((String)var4_4, (Context)var8_8 /* !! */ );
                    if ((var3_3 = var3_3.getCreator()) != null && (var3_3 = var3_3.getNickname()) != null) {
                        var6_6 = var3_3;
                    }
                    var3_3 = CollectionsKt.q(new String[]{var4_4, "special_#user_icon", var6_6});
                } else lbl-1000:
                // 2 sources

                {
                    var4_4 = var3_3.getWatchNum();
                    var6_6 = this.k();
                    var4_4 = j.c((String)var4_4, (Context)var6_6);
                    var19_20 = this.e;
                    var8_8 /* !! */  = HomeTabId.UGC_Trending;
                    var7_7 = var8_8 /* !! */ .getValue();
                    if (var19_20 == var7_7) {
                        var20_21 = (var3_3 = var3_3.getPublishTime()) != null ? var3_3.longValue() : var17_18;
                        var3_3 = TimeUtilKt.j(var20_21);
                    } else {
                        var20_22 = (var3_3 = var3_3.getPublishTime()) != null ? var3_3.longValue() : var17_18;
                        var3_3 = TimeUtilKt.i(var20_22);
                    }
                    var3_3 = CollectionsKt.q(new String[]{var4_4, var3_3});
                }
            }
            var5_5 = R$id.main_op_trending_grid_subtitle;
            var6_6 = this.k();
            var3_3 = q.e((List)var3_3, (Context)var6_6);
            var1_1.setText(var5_5, (CharSequence)var3_3);
            var3_3 = var1_1.itemView;
            var4_4 = new d(var2_2, this, var1_1);
            var3_3.setOnClickListener((View.OnClickListener)var4_4);
            var22_23 = this.e;
            var4_4 = HomeTabId.UGC_Trending;
            var5_5 = var4_4.getValue();
            if (var22_23 != var5_5) {
                var3_3 = this.H();
                var23_24 = var1_1.getLayoutPosition();
                var3_3.a(var2_2, var23_24, var17_18);
            }
        }
    }

    public int l() {
        return PostItemType.TRENDING_FEES_BIG.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_item_big;
    }
}

