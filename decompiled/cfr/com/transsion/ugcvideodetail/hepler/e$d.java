/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.hepler.e;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

public final class e$d
extends FragmentStateAdapter {
    final /* synthetic */ e a;

    e$d(e e9, Fragment fragment) {
        this.a = e9;
        super(fragment);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public Fragment createFragment(int var1_1) {
        var2_2 = 4;
        var3_3 = 3;
        var4_4 = 2;
        var5_5 = 1;
        var7_7 = e.h(this.a);
        var8_8 = null;
        if (var7_7 != null && (var7_7 = var7_7.getOps()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var9_9 /* !! */  = var7_7;
                break;
            }
        } else {
            var7_7 = e.b(this.a);
            if (var7_7 != null) {
                var7_7 = var7_7.getOps();
                ** continue;
            }
            var9_9 /* !! */  = null;
        }
        var7_7 = e.h(this.a);
        if (var7_7 != null && (var7_7 = var7_7.getUgcVideoId()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var10_10 = var7_7;
                break;
            }
        } else {
            var7_7 = e.b(this.a);
            if (var7_7 != null) {
                var7_7 = var7_7.getUgcVideoId();
                ** continue;
            }
            var11_11 = 0;
            var10_10 = null;
        }
        var7_7 = e.h(this.a);
        if (var7_7 != null && (var7_7 = var7_7.getBelongToCollection()) != null) {
            var7_7 = var7_7.getCollectionId();
            var12_12 = var7_7;
        } else {
            var12_12 = null;
        }
        var7_7 = e.h(this.a);
        if (var7_7 != null && (var7_7 = var7_7.getSubjectId()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var13_13 = var7_7;
                break;
            }
        } else {
            var7_7 = e.b(this.a);
            if (var7_7 != null) {
                var7_7 = var7_7.getSubjectId();
                ** continue;
            }
            var13_13 = null;
        }
        var7_7 = e.h(this.a);
        if (var7_7 != null && (var7_7 = var7_7.getCategory()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var14_14 = var7_7;
                break;
            }
        } else {
            var7_7 = e.b(this.a);
            if (var7_7 != null) {
                var7_7 = var7_7.getUgcVideoType();
                ** continue;
            }
            var14_14 = null;
        }
        var7_7 = var6_6 /* !! */ ;
        var6_6 /* !! */  = new UGCVideoDetailParams((String)var9_9 /* !! */ , (String)var10_10, (String)var12_12, (String)var13_13, (String)var14_14);
        var7_7 = e.f(this.a);
        var9_9 /* !! */  = UGCVideoPlayFrom.ON_LINE_VIDEO;
        var10_10 = "TYPE_LOCAL_OUT";
        var7_7 = var7_7 == var9_9 /* !! */  ? "TYPE_ONLINE" : ((var7_7 = e.b(this.a)) != null && (var15_15 = var7_7.isInnerRes()) == var5_5 ? "TYPE_LOCAL_INNER" : var10_10);
        var9_9 /* !! */  = "from_opt_id";
        var12_12 = "video_params";
        var13_13 = "page_name";
        if (var1_1 == 0) {
            var16_16 = UGCVideoDetailForYouFragment.j.a();
            var14_14 = this.a;
            var17_17 = e.e((e)var14_14);
            var13_13 = TuplesKt.a(var13_13, var17_17);
            var12_12 = TuplesKt.a(var12_12, var6_6 /* !! */ );
            var6_6 /* !! */  = TuplesKt.a("type", var7_7);
            var15_15 = Intrinsics.c(var7_7, var10_10);
            if (var15_15 != 0 && (var7_7 = e.b((e)var14_14)) != null) {
                var8_8 = var7_7.getName();
            }
            var7_7 = TuplesKt.a("content_name", var8_8);
            var10_10 = e.c((e)var14_14);
            var9_9 /* !! */  = TuplesKt.a(var9_9 /* !! */ , var10_10);
            var11_11 = 5;
            var10_10 = new Pair[var11_11];
            var10_10[0] = var13_13;
            var10_10[var5_5] = var12_12;
            var10_10[var4_4] = var6_6 /* !! */ ;
            var10_10[var3_3] = var7_7;
            var10_10[var2_2] = var9_9 /* !! */ ;
            var18_18 = d.b(var10_10);
            var16_16.setArguments(var18_18);
        } else {
            var16_16 = UGCVideoDetailCommentFragment.h.a();
            var7_7 = this.a;
            var10_10 = e.e((e)var7_7);
            var10_10 = TuplesKt.a(var13_13, var10_10);
            var12_12 = TuplesKt.a(var12_12, var6_6 /* !! */ );
            var14_14 = e.e((e)var7_7);
            var13_13 = TuplesKt.a("page_from", var14_14);
            var7_7 = e.c((e)var7_7);
            var7_7 = TuplesKt.a(var9_9 /* !! */ , var7_7);
            var18_19 /* !! */  = new Pair[var2_2];
            var18_19 /* !! */ [0] = var10_10;
            var18_19 /* !! */ [var5_5] = var12_12;
            var18_19 /* !! */ [var4_4] = var13_13;
            var18_19 /* !! */ [var3_3] = var7_7;
            var18_19 /* !! */  = d.b(var18_19 /* !! */ );
            var16_16.setArguments((Bundle)var18_19 /* !! */ );
        }
        return var16_16;
    }

    public int getItemCount() {
        int n8;
        UGCVideoPlayFrom uGCVideoPlayFrom;
        Object object = e.f(this.a);
        if (object == (uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO)) {
            object = e.g(this.a);
            n8 = object.size() + -1;
        } else {
            object = e.g(this.a);
            n8 = object.size();
        }
        return n8;
    }
}

