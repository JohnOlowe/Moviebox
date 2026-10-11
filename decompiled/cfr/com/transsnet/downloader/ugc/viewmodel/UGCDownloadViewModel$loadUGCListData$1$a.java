/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadList;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCDownloadViewModel$loadUGCListData$1$a
implements c {
    final /* synthetic */ UGCDownloadViewModel a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ b0 e;

    UGCDownloadViewModel$loadUGCListData$1$a(UGCDownloadViewModel uGCDownloadViewModel, int n8, String string2, String string3, b0 b02) {
        this.a = uGCDownloadViewModel;
        this.b = n8;
        this.c = string2;
        this.d = string3;
        this.e = b02;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(BaseDto var1_1, Continuation var2_2) {
        block61: {
            block60: {
                block59: {
                    block58: {
                        var3_3 = 0;
                        var2_2 = null;
                        if (var1_1 != null) {
                            var1_1 = (UGCVideoDownloadList)var1_1.getData();
                        } else {
                            var4_4 = 0;
                            var1_1 = null;
                        }
                        if (var1_1 == null || (var5_5 = var1_1.getItems()) == null) {
                            var5_5 = CollectionsKt.l();
                        }
                        var5_5 = (Iterable)var5_5;
                        var6_6 = new ArrayList<E>();
                        var5_5 = var5_5.iterator();
                        while (true) {
                            var7_7 = var5_5.hasNext();
                            var8_8 = 0;
                            var9_9 = 1;
                            if (var7_7 == 0) break;
                            var11_11 = var10_10 = var5_5.next();
                            var11_11 = ((UGCVideoDownload)var10_10).getResources();
                            if (var11_11 == null || (var12_12 = var11_11.isEmpty()) != 0) {
                                var8_8 = var9_9;
                            }
                            if (var8_8 != 0) continue;
                            var6_6.add(var10_10);
                        }
                        if (var1_1 != null) {
                            var5_5 = var1_1.getCollection();
                        } else {
                            var13_13 = 0;
                            var5_5 = null;
                        }
                        if (var5_5 != null && (var5_5 = this.a.n().f()) == null) {
                            var11_11 = lg.a.a;
                            var5_5 = var1_1.getCollection();
                            if (var5_5 != null) {
                                var5_5 = var5_5.getTitle();
                            } else {
                                var13_13 = 0;
                                var5_5 = null;
                            }
                            var10_10 = new StringBuilder();
                            var10_10.append("loadUGCListData collection:");
                            var10_10.append((String)var5_5);
                            var14_14 = var10_10.toString();
                            var15_15 = 4;
                            var16_16 = "UGCDownload";
                            var17_17 = 0;
                            var18_18 = null;
                            a$a.f(var11_11, var16_16, (String)var14_14, false, var15_15, null);
                            var5_5 = this.a.n();
                            var10_10 = var1_1.getCollection();
                            var5_5.q(var10_10);
                        }
                        if (var1_1 != null) {
                            var1_1 = var1_1.getPager();
                            if (var1_1 == null) break block58;
                            var1_1 = var1_1.getTotalCount();
                            if (var1_1 == null) break block58;
                            var4_4 = var1_1.intValue();
                            break block59;
                        }
                    }
                    var4_4 = 0;
                    var1_1 = null;
                }
                var5_5 = this.a;
                var5_5.M(var4_4);
                var5_5 = this.a;
                var5_5 = UGCDownloadViewModel.h((UGCDownloadViewModel)var5_5);
                var7_7 = this.b;
                var10_10 = Boxing.d(var7_7);
                var5_5 = var5_5.get(var10_10);
                var5_5 = (Integer)var5_5;
                var11_11 = lg.a.a;
                var16_16 = "UGCDownload";
                var7_7 = this.b;
                var14_14 = new StringBuilder();
                var18_18 = "loadUGCListData resolution ";
                var14_14.append(var18_18);
                var14_14.append(var7_7);
                var10_10 = ", totalCount: ";
                var14_14.append((String)var10_10);
                var14_14.append(var4_4);
                var10_10 = ", existingTotal: ";
                var14_14.append((String)var10_10);
                var14_14.append(var5_5);
                var14_14 = var14_14.toString();
                var15_15 = 4;
                var17_17 = 0;
                var18_18 = null;
                a$a.f((a$a)var11_11, var16_16, (String)var14_14, false, var15_15, null);
                if (var5_5 == null) break block60;
                try {
                    var13_13 = var5_5.intValue();
                    if (var13_13 == var4_4) break block61;
                }
                catch (Throwable v0) {
                    ** continue;
                }
            }
            if (var4_4 > 0) {
                var5_5 = Boxing.d(var4_4);
                var10_10 = this.a;
                var10_10 = UGCDownloadViewModel.h((UGCDownloadViewModel)var10_10);
                var12_12 = this.b;
                var11_11 = Boxing.d(var12_12);
                var10_10.put(var11_11, var5_5);
                var5_5 = this.a;
                var7_7 = this.b;
                UGCDownloadViewModel.c((UGCDownloadViewModel)var5_5, var7_7, var4_4);
            }
        }
lbl141:
        // 2 sources

        while (true) {
            block63: {
                block62: {
                    var1_1 = this.a;
                    var5_5 = this.c;
                    var10_10 = this.d;
                    var12_12 = this.b;
                    var4_4 = UGCDownloadViewModel.d((UGCDownloadViewModel)var1_1, (String)var5_5, var10_10, var12_12);
                    var5_5 = this.a;
                    var10_10 = var6_6.iterator();
                    while ((var12_12 = (int)var10_10.hasNext()) != 0) {
                        var11_11 = var10_10.next();
                        var19_19 = var8_8 + 1;
                        if (var8_8 < 0) {
                            CollectionsKt.u();
                        }
                        var11_11 = (UGCVideoDownload)var11_11;
                        var20_20 = var4_4 + -1;
                        var17_17 = UGCDownloadViewModel.g((UGCDownloadViewModel)var5_5);
                        var20_20 = var20_20 * var17_17 + var8_8 + var9_9;
                        var11_11.setPlayListPosition(var20_20);
                        var8_8 = var19_19;
                    }
                    var1_1 = this.d;
                    if (var1_1 == null) {
                        var1_1 = (Map)this.a.s().f();
                        if (var1_1 != null && (var1_1 = (List)var1_1.get(var5_5 = Boxing.d(var13_13 = this.b))) != null) {
                            var1_1 = (String)CollectionsKt.k0((List)var1_1);
                        } else {
                            var4_4 = 0;
                            var1_1 = null;
                        }
                        if (var1_1 == null) {
                            var1_1 = "tab";
                        }
                    }
                    if ((var5_5 = (Map)this.e.f()) == null || (var5_5 = MapsKt.w((Map)var5_5)) == null) {
                        var5_5 = new LinkedHashMap();
                    }
                    var5_5.put(var1_1, var6_6);
                    this.e.q(var5_5);
                    this.a.p().q(var6_6);
                    var1_1 = (Integer)this.a.q().f();
                    if (var1_1 == null) break block62;
                    var13_13 = this.b;
                    var4_4 = var1_1.intValue();
                    if (var4_4 != var13_13) break block63;
                }
                if ((var1_1 = (Map)this.a.s().f()) != null) {
                    var3_3 = this.b;
                    var2_2 = Boxing.d(var3_3);
                    var2_2 = var1_1 = var1_1.get(var2_2);
                    var2_2 = (List)var1_1;
                }
                var1_1 = (List)this.a.o().f();
                var5_5 = var2_2;
                var5_5 = (Collection)var2_2;
                if (var5_5 != null && (var13_13 = (int)var5_5.isEmpty()) == 0 && (var4_4 = (int)Intrinsics.c(var2_2, var1_1)) == 0) {
                    var1_1 = this.a.o();
                    Intrinsics.e(var2_2);
                    var1_1.q(var2_2);
                }
            }
            if ((var4_4 = (int)Intrinsics.c(var1_1 = this.a.C().f(), var2_2 = Boxing.a((boolean)var9_9))) != 0) {
                var1_1 = this.a;
                var1_1.K((boolean)var9_9);
            }
            return Unit.a;
        }
    }
}

