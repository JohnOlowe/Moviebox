/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$a
implements c {
    final /* synthetic */ UGCImmVideoDetailViewModel a;

    UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$a(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        this.a = uGCImmVideoDetailViewModel;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(UGCContentList var1_1, Continuation var2_2) {
        block18: {
            block17: {
                var2_2 = null;
                if (var1_1 == null) break block17;
                var3_3 = this.a;
                var4_4 = var1_1.getItems();
                if (var4_4 == null) ** GOTO lbl-1000
                var4_4 = (Iterable)var4_4;
                var5_5 = new ArrayList();
                var4_4 = var4_4.iterator();
                while (var6_6 = var4_4.hasNext()) {
                    var7_7 = var4_4.next();
                    var8_8 = var7_7;
                    var8_8 = ((UGCContent)var7_7).getTopicType();
                    var10_10 = Intrinsics.c(var8_8, var9_9 = "UGC_VIDEO");
                    if (var10_10 == 0) continue;
                    var5_5.add(var7_7);
                }
                var4_4 = new ArrayList();
                var5_5 = var5_5.iterator();
                while (var6_6 = var5_5.hasNext()) {
                    var7_7 = ((UGCContent)var5_5.next()).getVideo();
                    if (var7_7 != null) {
                        var8_8 = var7_7.getOps();
                        if (var8_8 == null || (var10_10 = var8_8.length()) == 0) {
                            var8_8 = var3_3.W0();
                            var7_7.setOps((String)var8_8);
                        }
                    } else {
                        var6_6 = false;
                        var7_7 = null;
                    }
                    if (var7_7 == null) continue;
                    var4_4.add(var7_7);
                }
                var11_11 = (int)var4_4.isEmpty();
                if (var11_11 != 0) {
                    var12_12 = 0;
                    var4_4 = null;
                }
                if (var4_4 != null) {
                    var4_4 = CollectionsKt.U0((Collection)var4_4);
                    var5_5 = var1_1.getPager();
                    var3_3 = new UGCVideoList((List)var4_4, (Pager)var5_5);
                } else lbl-1000:
                // 2 sources

                {
                    var11_11 = 0;
                    var3_3 = null;
                }
                var7_7 = var3_3;
                break block18;
            }
            var6_6 = false;
            var7_7 = null;
        }
        var3_3 = (Map)UGCImmVideoDetailViewModel.x0(this.a).f();
        if (var3_3 == null) {
            var3_3 = new LinkedHashMap();
        }
        if (var7_7 != null && (var4_4 = var7_7.getItems()) != null) {
            var4_4 = ((Iterable)var4_4).iterator();
            while ((var13_13 = var4_4.hasNext()) != 0) {
                var5_5 = (UGCVideo)var4_4.next();
                var8_8 = var5_5.getBelongToCollection();
                if (var8_8 == null || (var8_8 = var5_5.getBelongToCollection()) == null || (var8_8 = var8_8.getCollectionId()) == null) continue;
                var13_13 = (var5_5 = var5_5.getBelongToCollection()) != null && (var5_5 = var5_5.getVideoNum()) != null ? var5_5.intValue() : 1;
                var5_5 = Boxing.d(var13_13);
                var3_3.put(var8_8, var5_5);
            }
        }
        var4_4 = UGCImmVideoDetailViewModel.x0(this.a);
        var4_4.q(var3_3);
        if (var1_1 != null && (var3_3 = var1_1.getPager()) != null && (var3_3 = var3_3.getNextPage()) != null) {
            var4_4 = this.a;
            UGCImmVideoDetailViewModel.D0((UGCImmVideoDetailViewModel)var4_4, (String)var3_3);
        }
        var8_8 = lg.a.a;
        if (var1_1 != null && (var3_3 = var1_1.getItems()) != null) {
            var11_11 = var3_3.size();
            var3_3 = Boxing.d(var11_11);
        } else {
            var11_11 = 0;
            var3_3 = null;
        }
        if (var7_7 != null && (var4_4 = var7_7.getItems()) != null) {
            var12_12 = var4_4.size();
            var4_4 = Boxing.d(var12_12);
        } else {
            var12_12 = 0;
            var4_4 = null;
        }
        var5_5 = new StringBuilder();
        var5_5.append("getImmVideoRecommentList,success:");
        var5_5.append(var3_3);
        var5_5.append(", videoList size:");
        var5_5.append(var4_4);
        var3_3 = " ";
        var5_5.append((String)var3_3);
        var14_14 = var5_5.toString();
        var15_15 = 4;
        var9_9 = "UGCImmVideoDetailViewModel";
        a$a.f((a$a)var8_8, var9_9, (String)var14_14, false, var15_15, null);
        var4_4 = this.a;
        if (var1_1 != null) {
            var2_2 = var1_1.getPager();
        }
        var14_14 = var2_2;
        UGCImmVideoDetailViewModel.G0((UGCImmVideoDetailViewModel)var4_4, false, (UGCVideoList)var7_7, 0, false, (Pager)var2_2, 12, null);
        return Unit.a;
    }
}

