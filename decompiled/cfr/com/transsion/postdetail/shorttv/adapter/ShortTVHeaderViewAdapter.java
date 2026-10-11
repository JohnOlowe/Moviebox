/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.adapter.ShortTVHeaderViewAdapter$loadBuiltInCover$1;
import com.transsion.postdetail.shorttv.adapter.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import sj.b;

public final class ShortTVHeaderViewAdapter
extends BaseQuickAdapter {
    private final b F;

    public ShortTVHeaderViewAdapter() {
        this(null, 1, null);
    }

    public ShortTVHeaderViewAdapter(b b9) {
        int n8 = R$layout.item_short_tv_history;
        super(n8, null, 2, null);
        this.F = b9;
    }

    public /* synthetic */ ShortTVHeaderViewAdapter(b b9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            b9 = null;
        }
        this(b9);
    }

    private final void C1(AppCompatImageView appCompatImageView, Subject subject) {
        n0 n02 = o0.a(y0.c());
        ShortTVHeaderViewAdapter$loadBuiltInCover$1 shortTVHeaderViewAdapter$loadBuiltInCover$1 = new ShortTVHeaderViewAdapter$loadBuiltInCover$1(subject, appCompatImageView, null);
        i.d(n02, null, null, shortTVHeaderViewAdapter$loadBuiltInCover$1, 3, null);
    }

    private final void D1(AppCompatImageView appCompatImageView, Subject object) {
        Object object2 = f.a;
        Object object3 = appCompatImageView.getContext();
        Intrinsics.g(object3, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((Subject)object).getCover();
        Object object4 = "";
        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n8 = R$color.module_04;
        object2 = ((f$b)object2).i(n8);
        if ((object = ((Subject)object).getCover()) != null && (object = ((Cover)object).getThumbnail()) != null) {
            object4 = object;
        }
        ((f$b)object2).l((String)object4).d(appCompatImageView);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        b b9 = this.F;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (LinearLayoutManager)recyclerView$m;
            boolean bl = true;
            b9.i(recyclerView$m, n8, bl, bl);
        }
    }

    /*
     * Unable to fully structure code
     */
    protected void B1(BaseViewHolder var1_1, Subject var2_2) {
        block13: {
            block12: {
                block11: {
                    var3_3 = 1;
                    Intrinsics.h(var1_1, "holder");
                    Intrinsics.h(var2_2, "item");
                    var4_4 = R$id.iv_cover;
                    var5_5 = (AppCompatImageView)var1_1.getView(var4_4);
                    var6_6 = var2_2.getBuiltIn();
                    if (var6_6 != 0) {
                        this.C1((AppCompatImageView)var5_5, (Subject)var2_2);
                    } else {
                        this.D1((AppCompatImageView)var5_5, (Subject)var2_2);
                    }
                    var4_4 = R$id.tv_title;
                    var5_5 = (TextView)var1_1.getView(var4_4);
                    var7_7 = var2_2.getTitle();
                    var5_5.setText((CharSequence)var7_7);
                    var5_5 = var2_2.getTags();
                    if (var5_5 == null) break block11;
                    var7_7 = var5_5;
                    var7_7 = (Collection)var5_5;
                    var6_6 = var7_7.isEmpty();
                    if ((var5_5 = var6_6 == 0 ? CollectionsKt.e(CollectionsKt.i0(CollectionsKt.f((Iterable)var5_5))) : CollectionsKt.l()) != null) break block12;
                }
                var5_5 = CollectionsKt.l();
            }
            var8_8 = var5_5;
            var8_8 = CollectionsKt.U0((Collection)var5_5);
            var7_7 = new a((List)var8_8);
            var9_9 = R$id.rv_list;
            var8_8 = (RecyclerView)var1_1.getView(var9_9);
            var10_10 = var2_2.getShortTVFirstEp();
            if (var10_10 == null) break block13;
            var10_10 = var2_2.getShortTVFirstEp();
            Intrinsics.e(var10_10);
            var11_11 = var10_10.getEp();
            if (var11_11 > 0) ** GOTO lbl-1000
        }
        if ((var4_4 = (int)var5_5.isEmpty()) != 0) lbl-1000:
        // 2 sources

        {
            c.g((View)var8_8);
        } else {
            var10_10 = var8_8.getContext();
            var5_5 = new FlexboxLayoutManager((Context)var10_10);
            var5_5.c0(0);
            var5_5.d0(var3_3);
            var5_5.e0(0);
            var8_8.setLayoutManager((RecyclerView$m)var5_5);
            var8_8.setAdapter((RecyclerView$Adapter)var7_7);
            c.k((View)var8_8);
        }
        var4_4 = R$id.tv_ep;
        var1_1 = (TextView)var1_1.getView(var4_4);
        var4_4 = var2_2.getTotalEpisode();
        if (var4_4 == 0) {
            if ((var2_2 = var2_2.getResourceDetectors()) != null && (var2_2 = (ResourceDetectors)CollectionsKt.i0((List)var2_2)) != null && (var2_2 = var2_2.getTotalEpisode()) != null) {
                var12_12 = var2_2.intValue();
            } else {
                var12_12 = 0;
                var2_2 = null;
            }
        } else {
            var12_12 = var2_2.getTotalEpisode();
        }
        var5_5 = Utils.a();
        var6_6 = R$string.short_tv_watch_ad_tips;
        var2_2 = String.valueOf(var12_12);
        var13_13 = new Object[var3_3];
        var13_13[0] = var2_2;
        var2_2 = var5_5.getString(var6_6, var13_13);
        var1_1.setText((CharSequence)var2_2);
    }
}

