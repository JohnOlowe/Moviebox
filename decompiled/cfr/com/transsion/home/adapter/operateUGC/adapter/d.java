/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.c;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import hl.d$a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    public d(int n8, OperateItem operateItem, int n9) {
        Intrinsics.h(operateItem, "operateItem");
        super(n8, null, 2, null);
        this.F = operateItem;
        this.G = n9;
        n8 = y.e();
        int n10 = y.c();
        n8 = Math.min(n8, n10);
        n10 = a0.a(54.0f);
        this.H = n8 -= n10;
    }

    public /* synthetic */ d(int n8, OperateItem operateItem, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_ugc_provider_ranklist;
        }
        this(n8, operateItem, n9);
    }

    public static /* synthetic */ void B1(UGCContent uGCContent, d d9, RankingListItem rankingListItem, int n8, View view) {
        d.D1(uGCContent, d9, rankingListItem, n8, view);
    }

    private static final void D1(UGCContent object, d d9, RankingListItem rankingListItem, int n8, View object2) {
        object = ((UGCContent)object).getVideo();
        object2 = d9.G;
        String string2 = d9.F.getOpId();
        ov.c.h((UGCVideo)object, (Integer)object2, string2);
        d9.H1(rankingListItem, n8);
    }

    private final int E1(int n8) {
        int n9;
        n8 = n8 != 0 ? (n8 != (n9 = 1) ? (n8 != (n9 = 2) ? R$drawable.ic_ugc_rank_default : R$drawable.ic_ugc_rank_03) : R$drawable.ic_ugc_rank_02) : R$drawable.ic_ugc_rank_01;
        return n8;
    }

    /*
     * Unable to fully structure code
     */
    private final View F1(Context var1_1, UGCVideo var2_2, ViewGroup var3_3, int var4_4) {
        var5_5 = LayoutInflater.from((Context)var1_1);
        var6_6 = R$layout.item_ugc_provider_ranklist_items;
        var7_7 = 0;
        var8_8 = null;
        var3_3 = var5_5.inflate(var6_6, (ViewGroup)var3_3, false);
        var9_9 = R$id.home_ugc_rankinglist_cover;
        var5_5 = var3_3.findViewById(var9_9);
        Intrinsics.g(var5_5, "findViewById(...)");
        var5_5 = (ShapeableImageView)var5_5;
        var10_10 = f.a.m((Context)var1_1);
        var11_11 = "";
        if (var2_2 == null || (var12_12 = var2_2.getCover()) == null || (var12_12 = var12_12.getUrl()) == null) {
            var12_12 = var11_11;
        }
        var10_10 = var10_10.g((String)var12_12);
        if (var2_2 == null || (var12_12 = var2_2.getCover()) == null || (var12_12 = var12_12.getThumbnail()) == null) {
            var12_12 = var11_11;
        }
        var10_10.l((String)var12_12).d((ImageView)var5_5);
        var9_9 = R$id.home_ugc_rankinglist_title;
        var5_5 = (TextView)var3_3.findViewById(var9_9);
        var6_6 = 0;
        var10_10 = null;
        if (var2_2 != null) {
            var12_12 = var2_2.getTitle();
        } else {
            var13_13 = 0;
            var12_12 = null;
        }
        var5_5.setText((CharSequence)var12_12);
        var9_9 = R$id.home_ugc_rankinglist_corner_text;
        var5_5 = (TextView)var3_3.findViewById(var9_9);
        if (var2_2 == null || (var12_12 = var2_2.getCorner()) == null) {
            var12_12 = var11_11;
        }
        var5_5.setText((CharSequence)var12_12);
        var9_9 = R$id.home_ugc_ranklist_time_text;
        var5_5 = (TextView)var3_3.findViewById(var9_9);
        if (var2_2 == null || (var12_12 = var2_2.getTimeOrCount((Context)var1_1)) == null) {
            var12_12 = var11_11;
        }
        var5_5.setText((CharSequence)var12_12);
        var5_5 = HomeTabId.Companion;
        var13_13 = this.G;
        var12_12 = var13_13;
        var9_9 = (int)var5_5.h((Integer)var12_12, false);
        if (var9_9 == 0) ** GOTO lbl-1000
        if (var2_2 != null && (var5_5 = var2_2.getCreator()) != null) {
            var5_5 = var5_5.getNickname();
        } else {
            var9_9 = 0;
            var5_5 = null;
        }
        if (var5_5 != null && (var9_9 = var5_5.length()) != 0) {
            if (var2_2 != null) {
                var10_10 = var2_2.getWatchNum();
            }
            var5_5 = j.c((String)var10_10, (Context)var1_1);
            if (var2_2 == null || (var2_2 = var2_2.getCreator()) == null || (var2_2 = var2_2.getNickname()) == null) {
                var2_2 = var11_11;
            }
            var10_10 = "special_#user_icon";
            var2_2 = CollectionsKt.q(new String[]{var5_5, var10_10, var2_2});
        } else lbl-1000:
        // 2 sources

        {
            if (var2_2 != null) {
                var10_10 = var2_2.getWatchNum();
            }
            var5_5 = j.c((String)var10_10, (Context)var1_1);
            var6_6 = this.G;
            var8_8 = HomeTabId.UGC_Trending;
            var7_7 = var8_8.getValue();
            var14_14 = 0L;
            if (var6_6 == var7_7) {
                if (var2_2 != null && (var2_2 = var2_2.getPublishTime()) != null) {
                    var14_14 = var2_2.longValue();
                }
                var2_2 = TimeUtilKt.j(var14_14);
            } else {
                if (var2_2 != null && (var2_2 = var2_2.getPublishTime()) != null) {
                    var14_14 = var2_2.longValue();
                }
                var2_2 = TimeUtilKt.i(var14_14);
            }
            var2_2 = CollectionsKt.q(new String[]{var5_5, var2_2});
        }
        var9_9 = R$id.home_ugc_rankinglist_tag;
        var5_5 = (TextView)var3_3.findViewById(var9_9);
        var1_1 = q.e((List)var2_2, (Context)var1_1);
        var5_5.setText((CharSequence)var1_1);
        var16_15 = R$id.home_ugc_rankinglist_rank;
        var1_1 = (AppCompatImageView)var3_3.findViewById(var16_15);
        if (var1_1 != null) {
            var17_16 = this.E1(var4_4);
            var1_1.setImageResource(var17_16);
        }
        var16_15 = R$id.home_ugc_rankinglist_text;
        var1_1 = (TextView)var3_3.findViewById(var16_15);
        var17_16 = 2;
        if (var4_4 > var17_16) {
            var17_16 = 9;
            if (var4_4 < var17_16) {
                var2_2 = new StringBuilder();
                var5_5 = "0";
                var2_2.append((String)var5_5);
                var2_2.append(++var4_4);
                var2_2 = var2_2.toString();
            } else {
                var2_2 = String.valueOf(++var4_4);
            }
            var1_1.setText((CharSequence)var2_2);
        } else {
            var1_1.setText(var11_11);
        }
        Intrinsics.e(var3_3);
        return var3_3;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void G1(RankingListItem object, int n8) {
        Object object2 = ((RankingListItem)object).getContentList();
        object2 = object2 != null && (object2 = (UGCContent)object2.get(n8)) != null ? ((UGCContent)object2).getVideo() : null;
        List list2 = object2;
        d$a d$a = hl.d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        if ((object = ((RankingListItem)object).getTitle()) == null) {
            object = "";
        }
        Map map2 = MapsKt.f(TuplesKt.a("page_tab_name", object));
        d$a.d(n9, n8, operateItem, (UGCVideo)((Object)list2), map2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void H1(RankingListItem object, int n8) {
        Object object2 = ((RankingListItem)object).getContentList();
        object2 = object2 != null && (object2 = (UGCContent)object2.get(n8)) != null ? ((UGCContent)object2).getVideo() : null;
        List list2 = object2;
        d$a d$a = hl.d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        if ((object = ((RankingListItem)object).getTitle()) == null) {
            object = "";
        }
        Map map2 = MapsKt.f(TuplesKt.a("page_tab_name", object));
        d$a.f(n9, n8, operateItem, (UGCVideo)((Object)list2), map2);
    }

    protected void C1(BaseViewHolder object, RankingListItem rankingListItem) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(rankingListItem, "item");
        int n9 = R$id.home_ugc_rankinglist_liner;
        object = (LinearLayout)((BaseViewHolder)object).getView(n9);
        ((ViewGroup)object).removeAllViews();
        Iterator iterator = ((View)object).getLayoutParams();
        ((ViewGroup.LayoutParams)((Object)iterator)).width = n8 = this.H;
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)((Object)iterator));
        iterator = rankingListItem.getContentList();
        if (iterator != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            n8 = 0;
            while (bl = iterator.hasNext()) {
                Object object2 = iterator.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object2 = (UGCContent)object2;
                Object object3 = this.getContext();
                Object object4 = ((UGCContent)object2).getVideo();
                object3 = this.F1((Context)object3, (UGCVideo)object4, (ViewGroup)object, n8);
                ((ViewGroup)object).addView((View)object3);
                object4 = new c((UGCContent)object2, this, rankingListItem, n8);
                ((View)object3).setOnClickListener((View.OnClickListener)object4);
                this.G1(rankingListItem, n8);
                n8 = n10;
            }
        }
    }
}

