/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.subtitle.bean.OpenSubtitleData;
import com.transsion.subtitle.bean.SubtitleSearchListBean;
import com.transsion.subtitle.helper.d;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getDownloadedList$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getLanguageAllList$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchSubtitleList$1;
import com.transsion.subtitle.viewmodel.a;
import com.transsion.subtitle.viewmodel.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.d1;
import zg.c;

public final class SubtitleDownloadViewModel
extends t0 {
    private final Lazy a;
    private final Lazy b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final b0 k;

    public SubtitleDownloadViewModel() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
        this.k = object = new b0();
    }

    public static /* synthetic */ iu.a b() {
        return SubtitleDownloadViewModel.v();
    }

    public static /* synthetic */ d1 c() {
        return SubtitleDownloadViewModel.w();
    }

    public static final /* synthetic */ d1 d(SubtitleDownloadViewModel subtitleDownloadViewModel) {
        return subtitleDownloadViewModel.q();
    }

    public static final /* synthetic */ Object e(SubtitleDownloadViewModel subtitleDownloadViewModel, com.transsion.subtitle.fragment.i i8, String string2, DownloadBean downloadBean, String string3, int n8, Continuation continuation) {
        return subtitleDownloadViewModel.r(i8, string2, downloadBean, string3, n8, continuation);
    }

    public static final /* synthetic */ Object f(SubtitleDownloadViewModel subtitleDownloadViewModel, DownloadBean downloadBean, com.transsion.subtitle.fragment.i i8, List list2, Continuation continuation) {
        return subtitleDownloadViewModel.s(downloadBean, i8, list2, continuation);
    }

    private final iu.a p() {
        return (iu.a)this.a.getValue();
    }

    private final d1 q() {
        return (d1)this.b.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final Object r(com.transsion.subtitle.fragment.i var1_1, String var2_2, DownloadBean var3_3, String var4_4, int var5_5, Continuation var6_6) {
        block15: {
            block14: {
                block12: {
                    block13: {
                        var7_7 = var4_4;
                        var8_8 = var6_6;
                        var9_9 = var6_6 instanceof SubtitleDownloadViewModel$searchFromMovieBox$1;
                        if (var9_9 != 0) {
                            var10_10 = var6_6;
                            var10_10 = (SubtitleDownloadViewModel$searchFromMovieBox$1)var6_6;
                            var11_11 = var10_10.label;
                            var12_12 = -1 << -1;
                            var13_13 = var11_11 & var12_12;
                            if (var13_13 != 0) {
                                var10_10.label = var11_11 -= var12_12;
lbl12:
                                // 2 sources

                                while (true) {
                                    continue;
                                    break;
                                }
                            }
                        }
                        var10_10 = new SubtitleDownloadViewModel$searchFromMovieBox$1(this, (Continuation)var8_8);
                        ** while (true)
                        var14_14 = var10_10;
                        var8_8 = var10_10.result;
                        var15_15 = IntrinsicsKt.f();
                        var9_9 = var10_10.label;
                        var16_16 = "1";
                        var17_17 = 1;
                        if (var9_9 == 0) break block12;
                        if (var9_9 != var17_17) break block13;
                        var10_10 = (String)var10_10.L$0;
                        ResultKt.b(var8_8);
                        var7_7 = var10_10;
                        var18_18 = var17_17;
                        break block14;
                    }
                    var8_8 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var8_8;
                }
                ResultKt.b(var8_8);
                if (var1_1 != null && (var19_20 = (var8_8 = var1_1.b()).length()) != 0) {
                    var10_10 = lg.a.a;
                    var8_8 = var1_1.b();
                    var11_11 = var1_1.a();
                    var12_12 = var1_1.c();
                    var20_21 = new StringBuilder();
                    var21_22 = "222 searchFromMovieBox name:";
                    var20_21.append(var21_22);
                    var20_21.append((String)var8_8);
                    var20_21.append(",ep:");
                    var20_21.append(var11_11);
                    var20_21.append(",se:");
                    var20_21.append(var12_12);
                    var22_23 = var20_21.toString();
                    var23_24 = 4;
                    var24_25 = 0;
                    var13_13 = 0;
                    var20_21 = null;
                    a$a.v(var10_10, "ORSubtitle_search", (String)var22_23, false, var23_24, null);
                    var8_8 = this.p();
                    var25_26 = var1_1.b();
                    if (var3_3 != null && (var10_10 = var3_3.getSubjectId()) != null) lbl-1000:
                    // 2 sources

                    {
                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var10_10 = "";
                    ** continue;
                    var20_21 = var10_10;
                    var23_24 = var1_1.c();
                    var24_25 = var1_1.a();
                    var14_14.L$0 = var7_7;
                    var14_14.label = var17_17;
                    var9_9 = 0;
                    var10_10 = null;
                    var26_27 = 1;
                    var22_23 = var2_2;
                    var18_18 = var17_17;
                    var17_17 = 0;
                    var8_8 = iu.a$a.a((iu.a)var8_8, null, (String)var25_26, var2_2, (String)var20_21, var23_24, var24_25, var4_4, var5_5, var14_14, var26_27, null);
                    if (var8_8 == var15_15) {
                        return var15_15;
                    } else {
                        ** GOTO lbl81
                    }
                }
                break block15;
            }
            var8_8 = (BaseDto)var8_8;
            var10_10 = var8_8.getCode();
            var25_26 = "0";
            var9_9 = (int)Intrinsics.c(var10_10, var25_26);
            if (var9_9 == 0) {
                var27_28 = 12;
                var12_12 = 0;
                var22_23 = null;
                var13_13 = 0;
                var20_21 = null;
                var23_24 = 0;
                var21_22 = null;
                var24_25 = 0;
                var25_26 = var8_8;
                var8_8 = new SubtitleSearchListBean(null, null, 0, false, var27_28, null);
                var8_8.setSearchType(var18_18);
                var9_9 = (int)Intrinsics.c(var7_7, var16_16);
                var8_8.setRefresh((boolean)var9_9);
            } else {
                var10_10 = com.transsion.subtitle.helper.d.a;
                var25_26 = var8_8.getReason();
                var10_10.j(var18_18, (String)var25_26);
                var10_10 = (SubtitleSearchListBean)var8_8.getData();
                if (var10_10 != null) {
                    var10_10.setSearchType(var18_18);
                    var11_11 = (int)Intrinsics.c(var7_7, var16_16);
                    var10_10.setRefresh((boolean)var11_11);
                    var10_10 = var10_10.getItems();
                    if (var10_10 != null) {
                        var10_10 = ((Iterable)var10_10).iterator();
                        while ((var11_11 = var10_10.hasNext()) != 0) {
                            var25_26 = (SubtitleItem)var10_10.next();
                            var12_12 = 2;
                            var22_23 = Boxing.d(var12_12);
                            var25_26.setType((Integer)var22_23);
                        }
                    }
                }
                var8_8 = (SubtitleSearchListBean)var8_8.getData();
            }
            return var8_8;
        }
        var18_19 = var17_17;
        var10_10 = var8_8;
        var8_8 = new SubtitleSearchListBean(null, null, 0, false, 12, null);
        var8_8.setSearchType(var17_17);
        var9_9 = (int)Intrinsics.c(var7_7, var16_16);
        var8_8.setRefresh((boolean)var9_9);
        return var8_8;
    }

    /*
     * Unable to fully structure code
     */
    private final Object s(DownloadBean var1_1, com.transsion.subtitle.fragment.i var2_2, List var3_3, Continuation var4_4) {
        block24: {
            block21: {
                block23: {
                    block22: {
                        block18: {
                            block19: {
                                block20: {
                                    var5_5 = var4_4 instanceof SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1;
                                    if (var5_5) {
                                        var6_6 = var4_4;
                                        var6_6 = (SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1)var4_4;
                                        var7_7 = var6_6.label;
                                        var8_8 = -1 << -1;
                                        var9_9 = var7_7 & var8_8;
                                        if (var9_9 != 0) {
                                            var6_6.label = var7_7 -= var8_8;
lbl10:
                                            // 2 sources

                                            while (true) {
                                                continue;
                                                break;
                                            }
                                        }
                                    }
                                    var6_6 = new SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1(this, (Continuation)var4_4);
                                    ** while (true)
                                    var10_10 = var6_6;
                                    var4_4 = var6_6.result;
                                    var6_6 = IntrinsicsKt.f();
                                    var7_7 = var10_10.label;
                                    var8_8 = 2;
                                    var11_11 = 1;
                                    if (var7_7 == 0) break block18;
                                    if (var7_7 == var11_11) break block19;
                                    if (var7_7 != var8_8) break block20;
                                    ResultKt.b(var4_4);
                                    break block21;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            ResultKt.b(var4_4);
                            break block22;
                        }
                        ResultKt.b(var4_4);
                        var4_4 = lg.a.a;
                        var12_12 = com.transsion.baselib.report.a.a.a();
                        var13_13 = "searchFromOpenSubtitleNewApi -start";
                        var4_4.c((String)var12_12, (String)var13_13, (boolean)var11_11);
                        var4_4 = "";
                        if (var1_1 != null && (var7_7 = var1_1.isSeries()) == var11_11) {
                            var12_12 = com.transsion.subtitle.helper.d.a;
                            if (var2_2 == null || (var14_14 = var2_2.b()) == null) {
                                var14_14 = (var1_1 = var1_1.getName()) == null ? var4_4 : var1_1;
                            }
                            var13_13 = (var1_1 = (SubtitleLanguageMapBean)CollectionsKt.k0((List)var3_3)) != null && (var1_1 = var1_1.getLan()) != null ? var1_1 : var4_4;
                            if (var2_2 != null) {
                                var15_15 = var2_2.c();
                                var16_16 = var1_1 = Boxing.d(var15_15);
                            } else {
                                var16_16 = null;
                            }
                            if (var2_2 != null) {
                                var15_15 = var2_2.a();
                                var17_17 = var1_1 = Boxing.d(var15_15);
                            } else {
                                var17_17 = null;
                            }
                            var10_10.label = var11_11;
                            var4_4 = var12_12.h((String)var14_14, (String)var13_13, (Integer)var16_16, (Integer)var17_17, var10_10);
                            if (var4_4 == var6_6) {
                                return var6_6;
                            } else {
                                ** GOTO lbl58
                            }
                        }
                        break block23;
                    }
                    var4_4 = (List)var4_4;
                    break block24;
                }
                var12_12 = com.transsion.subtitle.helper.d.a;
                if (var2_2 != null && (var2_2 = var2_2.b()) != null) {
                    var1_1 = var2_2;
                } else {
                    if (var1_1 != null) {
                        var1_1 = var1_1.getName();
                    } else {
                        var15_15 = 0;
                        var1_1 = null;
                    }
                    if (var1_1 == null) {
                        var1_1 = var4_4;
                    }
                }
                var2_2 = (SubtitleLanguageMapBean)CollectionsKt.k0((List)var3_3);
                var13_13 = var2_2 != null && (var2_2 = var2_2.getLan()) != null ? var2_2 : var4_4;
                var10_10.label = var8_8;
                var16_16 = null;
                var17_17 = null;
                var14_14 = var1_1;
                var4_4 = var12_12.h((String)var1_1, (String)var13_13, null, null, var10_10);
                if (var4_4 == var6_6) {
                    return var6_6;
                }
            }
            var4_4 = (List)var4_4;
        }
        var1_1 = var4_4;
        var1_1 = (Collection)var4_4;
        if (var1_1 != null && (var15_15 = var1_1.isEmpty()) == 0) {
            var1_1 = lg.a.a;
            var2_2 = com.transsion.baselib.report.a.a.a();
            var3_3 = "searchFromOpenSubtitleNewApi -success";
            var1_1.c((String)var2_2, (String)var3_3, (boolean)var11_11);
            var14_14 = new ArrayList();
            var4_4 = (Iterable)var4_4;
            var1_1 = var4_4.iterator();
            while (var18_18 = var1_1.hasNext()) {
                var2_2 = ((OpenSubtitleData)var1_1.next()).toSubtitleBean();
                if (var2_2 == null) continue;
                var14_14.add(var2_2);
            }
            var6_6 = var1_1;
            var1_1 = new SubtitleSearchListBean(null, (List)var14_14, 0, false, 12, null);
            var1_1.setSearchType(3);
            var1_1.setRefresh((boolean)var11_11);
            return var1_1;
        }
        var1_1 = lg.a.a;
        var2_2 = com.transsion.baselib.report.a.a.a();
        var1_1.c((String)var2_2, "searchFromOpenSubtitleNewApi -fail", (boolean)var11_11);
        return null;
    }

    public static /* synthetic */ void u(SubtitleDownloadViewModel subtitleDownloadViewModel, com.transsion.subtitle.fragment.i i8, String string2, List list2, DownloadBean downloadBean, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 0x10;
        if (n10 != 0) {
            string3 = "1";
        }
        String string4 = string3;
        int n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = 20;
        }
        subtitleDownloadViewModel.t(i8, string2, list2, downloadBean, string4, n8);
    }

    private static final iu.a v() {
        return (iu.a)zg.c.e.a().h(iu.a.class);
    }

    private static final d1 w() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).A1();
        } else {
            object = null;
        }
        return object;
    }

    public final void g(String string2) {
        Intrinsics.h(string2, "subtitleResId");
        n0 n02 = u0.a(this);
        SubtitleDownloadViewModel$getDownloadedList$1 subtitleDownloadViewModel$getDownloadedList$1 = new SubtitleDownloadViewModel$getDownloadedList$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, subtitleDownloadViewModel$getDownloadedList$1, 3, null);
    }

    public final b0 h() {
        return this.d;
    }

    public final void i() {
        n0 n02 = o0.a(y0.b());
        SubtitleDownloadViewModel$getLanguageAllList$1 subtitleDownloadViewModel$getLanguageAllList$1 = new SubtitleDownloadViewModel$getLanguageAllList$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, subtitleDownloadViewModel$getLanguageAllList$1, 3, null);
    }

    public final b0 j() {
        return this.f;
    }

    public final void k(eu.a a9) {
        Intrinsics.h(a9, "item");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1 subtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1 = new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1(a9, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, subtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1, 2, null);
    }

    public final b0 l() {
        return this.j;
    }

    public final b0 m() {
        return this.k;
    }

    public final b0 n() {
        return this.e;
    }

    public final b0 o() {
        return this.i;
    }

    public final void t(com.transsion.subtitle.fragment.i object, String object2, List list2, DownloadBean object3, String string2, int n8) {
        Intrinsics.h(object2, "languages");
        Intrinsics.h(list2, "languageList");
        Intrinsics.h(string2, "nextPage");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SubtitleDownloadViewModel$searchSubtitleList$1 subtitleDownloadViewModel$searchSubtitleList$1 = new SubtitleDownloadViewModel$searchSubtitleList$1(this, (DownloadBean)object3, (com.transsion.subtitle.fragment.i)object, list2, (String)object2, string2, n8, null);
        object = n02;
        object2 = i02;
        object3 = subtitleDownloadViewModel$searchSubtitleList$1;
        int n9 = 2;
        kotlinx.coroutines.i.d(n02, i02, null, subtitleDownloadViewModel$searchSubtitleList$1, n9, null);
    }
}

