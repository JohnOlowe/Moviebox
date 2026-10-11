/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import ak.o;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.baselib.db.video.e1;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.manager.DownloadEsHelper$checkSubtitle$1;
import com.transsnet.downloader.manager.DownloadEsHelper$deleteByUrl$1;
import com.transsnet.downloader.manager.DownloadEsHelper$deleteItem$1;
import com.transsnet.downloader.manager.DownloadEsHelper$deleteTransferReceived$1;
import com.transsnet.downloader.manager.DownloadEsHelper$findDownloadBySubjectId$1;
import com.transsnet.downloader.manager.DownloadEsHelper$findDownloadedByResourceId$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getEpisode$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getEpisodeBean$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getFailedDownload$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getLatestDownloadVideo$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getListComplete$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getListUnComplete$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3;
import com.transsnet.downloader.manager.DownloadEsHelper$getRecentlyByNum$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getSeries$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getSeriesCompleted$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getSubjectDownloadBean$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getTotalList$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getTransferReceivedList$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionList$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getUGCCollectionListByResourceId$1;
import com.transsnet.downloader.manager.DownloadEsHelper$getUGCVideoDownloadBean$1;
import com.transsnet.downloader.manager.DownloadEsHelper$insert$1;
import com.transsnet.downloader.manager.DownloadEsHelper$update$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateDuration$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateReadProgress$3;
import com.transsnet.downloader.manager.DownloadEsHelper$updateStatus$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateSubjectIfo$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateSubtitleSelectId$1;
import com.transsnet.downloader.manager.DownloadEsHelper$updateWH$1;
import com.transsnet.downloader.manager.a;
import com.transsnet.downloader.manager.b;
import com.transsnet.downloader.manager.c;
import com.transsnet.downloader.manager.d;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import lj.v0;

public final class DownloadEsHelper {
    public static final DownloadEsHelper$a m;
    private static final Lazy n;
    private final ConcurrentHashMap a;
    private final ConcurrentHashMap b;
    private final ConcurrentHashMap c;
    private final ConcurrentHashMap d;
    private final ConcurrentHashMap e;
    private final ConcurrentHashMap f;
    private String g;
    private String h;
    private int i;
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;

    static {
        Object object = new DownloadEsHelper$a(null);
        m = object;
        object = new d();
        n = LazyKt.b((Function0)object);
    }

    public DownloadEsHelper() {
        Object object = new ConcurrentHashMap();
        this.a = object;
        object = new ConcurrentHashMap();
        this.b = object;
        object = new ConcurrentHashMap();
        this.c = object;
        object = new ConcurrentHashMap();
        this.d = object;
        object = new ConcurrentHashMap();
        this.e = object;
        object = new ConcurrentHashMap();
        this.f = object;
        this.g = object = "";
        this.h = object;
        this.i = 1;
        object = new a();
        this.j = object = LazyKt.b((Function0)object);
        object = new b();
        this.k = object = LazyKt.b((Function0)object);
        object = new c();
        this.l = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Object B(DownloadEsHelper downloadEsHelper, boolean bl, Continuation continuation, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        return downloadEsHelper.A(bl, continuation);
    }

    public static /* synthetic */ Object F(DownloadEsHelper downloadEsHelper, String string2, boolean bl, Continuation continuation, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        return downloadEsHelper.E(string2, bl, continuation);
    }

    private final v0 L() {
        return (v0)this.k.getValue();
    }

    public static /* synthetic */ Object O(DownloadEsHelper downloadEsHelper, boolean bl, Continuation continuation, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        return downloadEsHelper.N(bl, continuation);
    }

    private static final DownloadEsHelper U() {
        DownloadEsHelper downloadEsHelper = new DownloadEsHelper();
        return downloadEsHelper;
    }

    private final void V(String string2, DownloadBean downloadBean) {
        ConcurrentHashMap concurrentHashMap;
        int n8;
        Object object = (DownloadBean)this.e.get(string2);
        if (object != null) {
            n8 = ((DownloadBean)object).getResolution();
        } else {
            n8 = 0;
            concurrentHashMap = null;
        }
        int n9 = downloadBean.getResolution();
        if (n8 < n9) {
            concurrentHashMap = this.e;
            n9 = downloadBean.getSe();
            if (object != null) {
                int n10 = ((DownloadBean)object).getEp();
                object = n10;
            } else {
                boolean bl = false;
                object = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(n9);
            stringBuilder.append(object);
            string2 = stringBuilder.toString();
            concurrentHashMap.put(string2, downloadBean);
        }
    }

    private final void W(String string2, DownloadBean downloadBean) {
        this.f.put(string2, downloadBean);
    }

    public static /* synthetic */ v0 a() {
        return DownloadEsHelper.a0();
    }

    private static final v0 a0() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).z1();
        } else {
            object = null;
        }
        return object;
    }

    public static /* synthetic */ e1 b() {
        return DownloadEsHelper.j0();
    }

    public static /* synthetic */ lj.c c() {
        return DownloadEsHelper.n();
    }

    public static /* synthetic */ DownloadEsHelper d() {
        return DownloadEsHelper.U();
    }

    public static final /* synthetic */ Object e(DownloadEsHelper downloadEsHelper, DownloadBean downloadBean, Continuation continuation) {
        return downloadEsHelper.j(downloadBean, continuation);
    }

    public static final /* synthetic */ Lazy f() {
        return n;
    }

    /*
     * Unable to fully structure code
     */
    private final Object j(DownloadBean var1_1, Continuation var2_2) {
        block24: {
            block19: {
                block22: {
                    block20: {
                        block23: {
                            block21: {
                                block15: {
                                    block16: {
                                        block17: {
                                            block18: {
                                                var3_3 = var2_2 instanceof DownloadEsHelper$checkSubtitle$1;
                                                if (!var3_3) ** GOTO lbl-1000
                                                var4_4 = var2_2;
                                                var4_4 = (DownloadEsHelper$checkSubtitle$1)var2_2;
                                                var5_5 = var4_4.label;
                                                var6_6 = -1 << -1;
                                                var7_7 = var5_5 & var6_6;
                                                if (var7_7 != 0) {
                                                    var4_4.label = var5_5 -= var6_6;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    var4_4 = new DownloadEsHelper$checkSubtitle$1(this, (Continuation)var2_2);
                                                }
                                                var2_2 = var4_4.result;
                                                var8_8 = IntrinsicsKt.f();
                                                var6_6 = var4_4.label;
                                                var7_7 = 3;
                                                var9_9 = 2;
                                                var10_10 = 1;
                                                if (var6_6 == 0) break block15;
                                                if (var6_6 == var10_10) break block16;
                                                if (var6_6 == var9_9) break block17;
                                                if (var6_6 != var7_7) break block18;
                                                var1_1 = (DownloadBean)var4_4.L$0;
                                                ResultKt.b(var2_2);
                                                break block19;
                                            }
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        var1_1 = (DownloadBean)var4_4.L$0;
                                        ResultKt.b(var2_2);
                                        break block20;
                                    }
                                    var1_1 = (DownloadBean)var4_4.L$0;
                                    ResultKt.b(var2_2);
                                    break block21;
                                }
                                ResultKt.b(var2_2);
                                var2_2 = var1_1.getSubtitleList();
                                var11_11 = var2_2.isEmpty();
                                if (!var11_11) {
                                    return Unit.a;
                                }
                                var2_2 = var1_1.getSubjectId();
                                var6_6 = 0;
                                var12_12 = null;
                                if (var2_2 == null) break block22;
                                var11_11 = var1_1.isSeries();
                                if (!var11_11) break block23;
                                var2_2 = this.L();
                                if (var2_2 != null) {
                                    var12_12 = var1_1.getSubjectId();
                                    Intrinsics.e(var12_12);
                                    var9_9 = var1_1.getEp();
                                    var13_13 = var1_1.getSe();
                                    var4_4.L$0 = var1_1;
                                    var4_4.label = var10_10;
                                    var2_2 = var2_2.e((String)var12_12, var9_9, var13_13, (Continuation)var4_4);
                                    if (var2_2 == var8_8) {
                                        return var8_8;
                                    } else {
                                        ** GOTO lbl60
                                    }
                                }
                                break block22;
                            }
                            var12_12 = var2_2;
                            var12_12 = (List)var2_2;
                            break block22;
                        }
                        var2_2 = this.L();
                        if (var2_2 != null) {
                            var12_12 = var1_1.getSubjectId();
                            Intrinsics.e(var12_12);
                            var4_4.L$0 = var1_1;
                            var4_4.label = var9_9;
                            var2_2 = var2_2.c((String)var12_12, (Continuation)var4_4);
                            if (var2_2 == var8_8) {
                                return var8_8;
                            } else {
                                ** GOTO lbl75
                            }
                        }
                        break block22;
                    }
                    var12_12 = var2_2;
                    var12_12 = (List)var2_2;
                }
                var2_2 = var12_12;
                var2_2 = (Collection)var12_12;
                if (var2_2 != null && !(var11_11 = var2_2.isEmpty())) {
                    var12_12 = (Iterable)var12_12;
                    var2_2 = var12_12.iterator();
                    while (var3_3 = var2_2.hasNext()) {
                        var8_8 = this.b;
                        var4_4 = (SubtitleBean)var2_2.next();
                        var12_12 = var4_4.getResourceId();
                        var5_5 = (int)var8_8.contains(var12_12);
                        if (var5_5 != 0) {
                            var8_8 = var1_1.getSubtitleList();
                            var12_12 = this.b;
                            var4_4 = var4_4.getResourceId();
                            var4_4 = var12_12.get(var4_4);
                            Intrinsics.e(var4_4);
                            var8_8.add(var4_4);
                            continue;
                        }
                        var8_8 = this.b;
                        var12_12 = var4_4.getResourceId();
                        var8_8.put(var12_12, var4_4);
                        var8_8 = var1_1.getSubtitleList();
                        var8_8.add(var4_4);
                    }
                } else {
                    var2_2 = var1_1.getPostId();
                    if (var2_2 != null && (var12_12 = this.L()) != null) {
                        var4_4.L$0 = var1_1;
                        var4_4.label = var7_7;
                        if ((var2_2 = var12_12.f((String)var2_2, (Continuation)var4_4)) == var8_8) {
                            return var8_8;
                        } else {
                            ** GOTO lbl114
                        }
                    }
                }
                break block24;
            }
            var2_2 = (List)var2_2;
            if (var2_2 == null) break block24;
            var2_2 = ((Iterable)var2_2).iterator();
            while (var3_3 = var2_2.hasNext()) {
                var8_8 = this.b;
                var4_4 = (SubtitleBean)var2_2.next();
                var12_12 = var4_4.getResourceId();
                var5_5 = (int)var8_8.contains(var12_12);
                if (var5_5 != 0) {
                    var8_8 = var1_1.getSubtitleList();
                    var12_12 = this.b;
                    var4_4 = var4_4.getResourceId();
                    var4_4 = var12_12.get(var4_4);
                    Intrinsics.e(var4_4);
                    var8_8.add(var4_4);
                    continue;
                }
                var8_8 = this.b;
                var12_12 = var4_4.getResourceId();
                var8_8.put(var12_12, var4_4);
                var8_8 = var1_1.getSubtitleList();
                var8_8.add(var4_4);
            }
        }
        return Unit.a;
    }

    private static final e1 j0() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).E1();
        } else {
            object = null;
        }
        return object;
    }

    private static final lj.c n() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).p1();
        } else {
            object = null;
        }
        return object;
    }

    private final lj.c r() {
        return (lj.c)this.j.getValue();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object A(boolean var1_1, Continuation var2_2) {
        block22: {
            block23: {
                block24: {
                    block25: {
                        block26: {
                            block27: {
                                var3_3 = var2_2 instanceof DownloadEsHelper$getListComplete$1;
                                if (!var3_3) ** GOTO lbl-1000
                                var4_4 = var2_2;
                                var4_4 = (DownloadEsHelper$getListComplete$1)var2_2;
                                var5_5 = var4_4.label;
                                var6_6 = -1 << -1;
                                var7_7 = var5_5 & var6_6;
                                if (var7_7 != 0) {
                                    var4_4.label = var5_5 -= var6_6;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var4_4 = new DownloadEsHelper$getListComplete$1(this, (Continuation)var2_2);
                                }
                                var2_2 = var4_4.result;
                                var8_8 = IntrinsicsKt.f();
                                var6_6 = var4_4.label;
                                var7_7 = 3;
                                var9_9 = 2;
                                var10_10 = 1;
                                if (var6_6 == 0) break block25;
                                if (var6_6 == var10_10) break block26;
                                if (var6_6 == var9_9) break block27;
                                if (var6_6 != var7_7) {
                                    var11_13 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var11_13;
                                }
                                var11_11 = (Iterator<E>)var4_4.L$1;
                                var12_15 = (List)var4_4.L$0;
                                try {
                                    ResultKt.b(var2_2);
                                    ** GOTO lbl74
                                }
                                catch (Throwable var11_12) {
                                    break block22;
                                }
                            }
                            var1_1 = var4_4.Z$0;
                            {
                                ResultKt.b(var2_2);
                                break block23;
                            }
                        }
                        var1_1 = var4_4.Z$0;
                        {
                            ResultKt.b(var2_2);
                            break block24;
                        }
                    }
                    ResultKt.b(var2_2);
                    {
                        var2_2 = o.a;
                        var2_2 = var2_2.d();
                        var6_6 = 0;
                        var12_15 = null;
                        if (var2_2 == null) ** GOTO lbl57
                        var13_16 = this.r();
                        if (var13_16 != null) {
                            var4_4.Z$0 = var1_1;
                            var4_4.label = var10_10;
                            if ((var2_2 = var13_16.u((String)var2_2, var4_4)) != var8_8) break block24;
                            return var8_8;
                        }
                        ** GOTO lbl67
                    }
                }
                var12_15 = var2_2;
                {
                    var12_15 = (List)var2_2;
                    ** GOTO lbl67
lbl57:
                    // 1 sources

                    var2_2 = this.r();
                    if (var2_2 != null) {
                        var4_4.Z$0 = var1_1;
                        var4_4.label = var9_9;
                        if ((var2_2 = var2_2.i(var4_4)) != var8_8) break block23;
                        return var8_8;
                    }
                    ** GOTO lbl67
                }
            }
            var12_15 = var2_2;
            {
                var12_15 = (List)var2_2;
lbl67:
                // 4 sources

                var2_2 = new ArrayList();
                if (var1_1) {
                    return var12_15;
                }
                if (var12_15 == null) return var2_2;
                var12_15 = (Iterable)var12_15;
                var11_11 = var12_15.iterator();
                var12_15 = var2_2;
lbl74:
                // 2 sources

                do {
                    if ((var14_17 = var11_11.hasNext()) == false) return var12_15;
                    var2_2 = var11_11.next();
                    var2_2 = (DownloadBean)var2_2;
                    var13_16 = this.a;
                    var15_18 = var2_2.getResourceId();
                    if (var15_18 == null) {
                        var15_18 = var2_2.getUrl();
                    }
                    if ((var9_9 = (int)var13_16.containsKey(var15_18)) != 0) {
                        var13_16 = this.a;
                        var15_18 = var2_2.getResourceId();
                        if (var15_18 == null) {
                            var15_18 = var2_2.getUrl();
                        }
                        var2_2 = var13_16.get(var15_18);
                        Intrinsics.e(var2_2);
                        var2_2 = (DownloadBean)var2_2;
                        var12_15.add(var2_2);
                    } else {
                        var9_9 = (int)var2_2.isShotTV();
                        if (var9_9 != 0) {
                            var13_16 = this.d;
                            var15_18 = var2_2.getSubjectId();
                            var16_19 = var2_2.getEp();
                            var17_20 = new StringBuilder();
                            var17_20.append(var15_18);
                            var17_20.append(var16_19);
                            var15_18 = var17_20.toString();
                            var13_16.put(var15_18, var2_2);
                        }
                        if ((var13_16 = var2_2.getSubjectId()) != null) {
                            this.V((String)var13_16, (DownloadBean)var2_2);
                        }
                        if ((var13_16 = var2_2.getUgcVideoId()) != null) {
                            this.W((String)var13_16, (DownloadBean)var2_2);
                        }
                        var13_16 = this.a;
                        var15_18 = var2_2.getResourceId();
                        if (var15_18 == null) {
                            var15_18 = var2_2.getUrl();
                        }
                        var13_16.put(var15_18, var2_2);
                        var12_15.add(var2_2);
                    }
                    var4_4.L$0 = var12_15;
                    var4_4.L$1 = var11_11;
                    var4_4.label = var7_7;
                } while ((var2_2 = this.j((DownloadBean)var2_2, var4_4)) != var8_8);
                return var8_8;
            }
        }
        var11_12.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object C(Continuation var1_1) {
        block20: {
            block21: {
                block22: {
                    block23: {
                        var2_4 = var1_1 instanceof DownloadEsHelper$getListUnComplete$1;
                        if (!var2_4) ** GOTO lbl-1000
                        var3_5 = var1_1;
                        var3_5 = (DownloadEsHelper$getListUnComplete$1)var1_1;
                        var4_6 = var3_5.label;
                        var5_7 = -1 << -1;
                        var6_8 = var4_6 & var5_7;
                        if (var6_8 != 0) {
                            var3_5.label = var4_6 -= var5_7;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var3_5 = new DownloadEsHelper$getListUnComplete$1(this, (Continuation)var1_1);
                        }
                        var1_1 = var3_5.result;
                        var7_9 = IntrinsicsKt.f();
                        var5_7 = var3_5.label;
                        var6_8 = 3;
                        var8_10 = 2;
                        var9_11 = 1;
                        if (var5_7 == 0) break block23;
                        if (var5_7 == var9_11) ** GOTO lbl33
                        if (var5_7 == var8_10) ** GOTO lbl-1000
                        if (var5_7 != var6_8) {
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var10_12 = (Iterator)var3_5.L$1;
                        var11_13 = (List)var3_5.L$0;
                        try {
                            ResultKt.b(var1_1);
                            ** GOTO lbl66
                        }
                        catch (Throwable var1_2) {
                            break block20;
                        }
lbl-1000:
                        // 1 sources

                        {
                            ResultKt.b(var1_1);
                            break block21;
lbl33:
                            // 1 sources

                            ResultKt.b(var1_1);
                            break block22;
                        }
                    }
                    ResultKt.b(var1_1);
                    {
                        var1_1 = o.a;
                        var1_1 = var1_1.d();
                        var5_7 = 0;
                        var10_12 = null;
                        if (var1_1 == null) ** GOTO lbl52
                        var11_13 = this.r();
                        if (var11_13 != null) {
                            var3_5.label = var9_11;
                            if ((var1_1 = var11_13.w((String)var1_1, var3_5)) != var7_9) break block22;
                            return var7_9;
                        }
                        ** GOTO lbl61
                    }
                }
                var10_12 = var1_1;
                {
                    var10_12 = (List)var1_1;
                    ** GOTO lbl61
lbl52:
                    // 1 sources

                    var1_1 = this.r();
                    if (var1_1 != null) {
                        var3_5.label = var8_10;
                        if ((var1_1 = var1_1.m(var3_5)) != var7_9) break block21;
                        return var7_9;
                    }
                    ** GOTO lbl61
                }
            }
            var10_12 = var1_1;
            {
                var10_12 = (List)var1_1;
lbl61:
                // 4 sources

                var1_1 = new ArrayList();
                if (var10_12 == null) return var1_1;
                var10_12 = (Iterable)var10_12;
                var10_12 = var10_12.iterator();
                var11_13 = var1_1;
lbl66:
                // 2 sources

                do {
                    if ((var12_14 = var10_12.hasNext()) == false) return var11_13;
                    var1_1 = var10_12.next();
                    var1_1 = (DownloadBean)var1_1;
                    var13_15 = this.a;
                    var14_16 = var1_1.getResourceId();
                    if (var14_16 == null) {
                        var14_16 = var1_1.getUrl();
                    }
                    if ((var9_11 = (int)var13_15.containsKey(var14_16)) != 0) {
                        var13_15 = this.a;
                        var14_16 = var1_1.getResourceId();
                        if (var14_16 == null) {
                            var14_16 = var1_1.getUrl();
                        }
                        var13_15 = var13_15.get(var14_16);
                        Intrinsics.e(var13_15);
                        var11_13.add(var13_15);
                    } else {
                        var9_11 = (int)var1_1.isShotTV();
                        if (var9_11 != 0) {
                            var13_15 = this.d;
                            var14_16 = var1_1.getSubjectId();
                            var15_17 = var1_1.getEp();
                            var16_18 = new StringBuilder();
                            var16_18.append(var14_16);
                            var16_18.append(var15_17);
                            var14_16 = var16_18.toString();
                            var13_15.put(var14_16, var1_1);
                        }
                        if ((var13_15 = var1_1.getSubjectId()) != null) {
                            this.V((String)var13_15, (DownloadBean)var1_1);
                        }
                        if ((var13_15 = var1_1.getUgcVideoId()) != null) {
                            this.W((String)var13_15, (DownloadBean)var1_1);
                        }
                        var13_15 = this.a;
                        var14_16 = var1_1.getResourceId();
                        if (var14_16 == null) {
                            var14_16 = var1_1.getUrl();
                        }
                        var13_15.put(var14_16, var1_1);
                        var11_13.add(var1_1);
                    }
                    var3_5.L$0 = var11_13;
                    var3_5.L$1 = var10_12;
                    var3_5.label = var6_8;
                } while ((var1_1 = this.j((DownloadBean)var1_1, var3_5)) != var7_9);
                return var7_9;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    public final Object D(Continuation continuation) {
        lj.c c9 = this.r();
        if (c9 != null) {
            return c9.C(continuation);
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    public final Object E(String var1_1, boolean var2_2, Continuation var3_3) {
        block9: {
            block11: {
                block10: {
                    block7: {
                        block8: {
                            block5: {
                                block6: {
                                    var4_4 = var3_3 instanceof DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3;
                                    if (!var4_4) ** GOTO lbl-1000
                                    var5_5 = var3_3;
                                    var5_5 = (DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3)var3_3;
                                    var6_6 = var5_5.label;
                                    var7_7 = -1 << -1;
                                    var8_8 = var6_6 & var7_7;
                                    if (var8_8 != 0) {
                                        var5_5.label = var6_6 -= var7_7;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var5_5 = new DownloadEsHelper$getOutsideVideoHistoricalPlayRecord$3(this, (Continuation)var3_3);
                                    }
                                    var3_3 = var5_5.result;
                                    var9_9 = IntrinsicsKt.f();
                                    var7_7 = var5_5.label;
                                    var8_8 = 1;
                                    if (var7_7 == 0) break block5;
                                    if (var7_7 != var8_8) break block6;
                                    var1_1 = (String)var5_5.L$0;
                                    ResultKt.b(var3_3);
                                    break block7;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            ResultKt.b(var3_3);
                            var3_3 = this.a;
                            var10_10 = var3_3.containsKey(var1_1);
                            if (!var10_10 || var2_2) break block8;
                            var11_11 = this.a;
                            var1_1 = (DownloadBean)var11_11.get(var1_1);
                            break block9;
                        }
                        var11_12 = this.r();
                        if (var11_12 != null) {
                            var5_5.L$0 = var1_1;
                            var5_5.label = var8_8;
                            var3_3 = var11_12.G((String)var1_1, var5_5);
                            if (var3_3 == var9_9) {
                                return var9_9;
                            } else {
                                ** GOTO lbl41
                            }
                        }
                        break block10;
                    }
                    var3_3 = (DownloadBean)var3_3;
                    var11_12 = var1_1;
                    var1_1 = var3_3;
                    break block11;
                }
                var2_2 = false;
                var11_12 = var1_1;
                var1_1 = null;
            }
            if (var1_1 != null) {
                var3_3 = this.a;
                var3_3.put(var11_12, var1_1);
            }
        }
        return var1_1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object G(int var1_1, Continuation var2_2) {
        block17: {
            block18: {
                var3_3 = var2_2 instanceof DownloadEsHelper$getRecentlyByNum$1;
                if (!var3_3) ** GOTO lbl-1000
                var4_4 = var2_2;
                var4_4 = (DownloadEsHelper$getRecentlyByNum$1)var2_2;
                var5_5 = var4_4.label;
                var6_6 = -1 << -1;
                var7_7 = var5_5 & var6_6;
                if (var7_7 != 0) {
                    var4_4.label = var5_5 -= var6_6;
                } else lbl-1000:
                // 2 sources

                {
                    var4_4 = new DownloadEsHelper$getRecentlyByNum$1(this, (Continuation)var2_2);
                }
                var2_2 = var4_4.result;
                var8_8 = IntrinsicsKt.f();
                var6_6 = var4_4.label;
                var7_7 = 2;
                var9_9 = 1;
                if (var6_6 == 0) break block18;
                if (var6_6 == var9_9) ** GOTO lbl-1000
                if (var6_6 != var7_7) {
                    var10_12 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var10_12;
                }
                var10_10 = (Iterator)var4_4.L$1;
                var11_14 = (List)var4_4.L$0;
                try {
                    ResultKt.b(var2_2);
                    ** GOTO lbl49
                }
                catch (Throwable var10_11) {
                    break block17;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var2_2);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_2);
            {
                var2_2 = this.r();
                if (var2_2 == null) ** GOTO lbl40
                var4_4.label = var9_9;
                if ((var2_2 = var2_2.r(var1_1, var4_4)) != var8_8) ** GOTO lbl-1000
                return var8_8;
            }
lbl-1000:
            // 2 sources

            {
                block19: {
                    var2_2 = (List)var2_2;
                    break block19;
lbl40:
                    // 1 sources

                    var12_15 = false;
                    var2_2 = null;
                }
                var10_10 = new ArrayList();
                if (var2_2 == null) return var10_10;
                var2_2 = (Iterable)var2_2;
                var2_2 = var2_2.iterator();
                var11_14 = var10_10;
                var10_10 = var2_2;
lbl49:
                // 2 sources

                do {
                    if ((var12_15 = var10_10.hasNext()) == false) return var11_14;
                    var2_2 = var10_10.next();
                    var2_2 = (DownloadBean)var2_2;
                    var13_16 = this.a;
                    var14_17 = var2_2.getResourceId();
                    if (var14_17 == null) {
                        var14_17 = var2_2.getUrl();
                    }
                    if ((var9_9 = (int)var13_16.containsKey(var14_17)) != 0) {
                        var13_16 = this.a;
                        var14_17 = var2_2.getResourceId();
                        if (var14_17 == null) {
                            var14_17 = var2_2.getUrl();
                        }
                        var2_2 = var13_16.get(var14_17);
                        Intrinsics.e(var2_2);
                        var2_2 = (DownloadBean)var2_2;
                        var11_14.add(var2_2);
                    } else {
                        var9_9 = (int)var2_2.isShotTV();
                        if (var9_9 != 0) {
                            var13_16 = this.d;
                            var14_17 = var2_2.getSubjectId();
                            var15_18 = var2_2.getEp();
                            var16_19 = new StringBuilder();
                            var16_19.append(var14_17);
                            var16_19.append(var15_18);
                            var14_17 = var16_19.toString();
                            var13_16.put(var14_17, var2_2);
                        }
                        if ((var13_16 = var2_2.getSubjectId()) != null) {
                            this.V((String)var13_16, (DownloadBean)var2_2);
                        }
                        if ((var13_16 = var2_2.getUgcVideoId()) != null) {
                            this.W((String)var13_16, (DownloadBean)var2_2);
                        }
                        var13_16 = this.a;
                        var14_17 = var2_2.getResourceId();
                        if (var14_17 == null) {
                            var14_17 = var2_2.getUrl();
                        }
                        var13_16.put(var14_17, var2_2);
                        var11_14.add(var2_2);
                    }
                    var4_4.L$0 = var11_14;
                    var4_4.L$1 = var10_10;
                    var4_4.label = var7_7;
                } while ((var2_2 = this.j((DownloadBean)var2_2, var4_4)) != var8_8);
                return var8_8;
            }
        }
        var10_11.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object H(String var1_1, Continuation var2_4) {
        block15: {
            block16: {
                var3_5 = var2_4 instanceof DownloadEsHelper$getSeries$1;
                if (!var3_5) ** GOTO lbl-1000
                var4_6 = var2_4;
                var4_6 = (DownloadEsHelper$getSeries$1)var2_4;
                var5_7 = var4_6.label;
                var6_8 = -1 << -1;
                var7_9 = var5_7 & var6_8;
                if (var7_9 != 0) {
                    var4_6.label = var5_7 -= var6_8;
                } else lbl-1000:
                // 2 sources

                {
                    var4_6 = new DownloadEsHelper$getSeries$1(this, (Continuation)var2_4);
                }
                var2_4 = var4_6.result;
                var8_10 = IntrinsicsKt.f();
                var6_8 = var4_6.label;
                var7_9 = 2;
                var9_11 = 1;
                if (var6_8 == 0) break block16;
                if (var6_8 == var9_11) ** GOTO lbl-1000
                if (var6_8 != var7_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var1_1 = (Iterator)var4_6.L$1;
                var10_12 = (List)var4_6.L$0;
                try {
                    ResultKt.b(var2_4);
                    ** GOTO lbl49
                }
                catch (Throwable var1_2) {
                    break block15;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var2_4);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_4);
            {
                var2_4 = this.r();
                if (var2_4 == null) ** GOTO lbl40
                var4_6.label = var9_11;
                if ((var2_4 = var2_4.e((String)var1_1, var4_6)) != var8_10) ** GOTO lbl-1000
                return var8_10;
            }
lbl-1000:
            // 2 sources

            {
                block17: {
                    var2_4 = (List)var2_4;
                    break block17;
lbl40:
                    // 1 sources

                    var11_13 = false;
                    var2_4 = null;
                }
                var1_1 = new ArrayList();
                if (var2_4 == null) return var1_1;
                var2_4 = (Iterable)var2_4;
                var2_4 = var2_4.iterator();
                var10_12 = var1_1;
                var1_1 = var2_4;
lbl49:
                // 2 sources

                do {
                    if ((var11_13 = var1_1.hasNext()) == false) return var10_12;
                    var2_4 = var1_1.next();
                    var2_4 = (DownloadBean)var2_4;
                    var12_14 = this.a;
                    var13_15 = var2_4.getResourceId();
                    if (var13_15 == null) {
                        var13_15 = var2_4.getUrl();
                    }
                    if ((var9_11 = (int)var12_14.containsKey(var13_15)) != 0) {
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var2_4 = var12_14.get(var13_15);
                        Intrinsics.e(var2_4);
                        var2_4 = (DownloadBean)var2_4;
                        var10_12.add(var2_4);
                    } else {
                        var9_11 = (int)var2_4.isShotTV();
                        if (var9_11 != 0) {
                            var12_14 = this.d;
                            var13_15 = var2_4.getSubjectId();
                            var14_16 = var2_4.getEp();
                            var15_17 = new StringBuilder();
                            var15_17.append(var13_15);
                            var15_17.append(var14_16);
                            var13_15 = var15_17.toString();
                            var12_14.put(var13_15, var2_4);
                        }
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var12_14.put(var13_15, var2_4);
                        var10_12.add(var2_4);
                    }
                    var4_6.L$0 = var10_12;
                    var4_6.L$1 = var1_1;
                    var4_6.label = var7_9;
                } while ((var2_4 = this.j((DownloadBean)var2_4, var4_6)) != var8_10);
                return var8_10;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object I(String var1_1, Continuation var2_4) {
        block15: {
            block16: {
                var3_5 = var2_4 instanceof DownloadEsHelper$getSeriesCompleted$1;
                if (!var3_5) ** GOTO lbl-1000
                var4_6 = var2_4;
                var4_6 = (DownloadEsHelper$getSeriesCompleted$1)var2_4;
                var5_7 = var4_6.label;
                var6_8 = -1 << -1;
                var7_9 = var5_7 & var6_8;
                if (var7_9 != 0) {
                    var4_6.label = var5_7 -= var6_8;
                } else lbl-1000:
                // 2 sources

                {
                    var4_6 = new DownloadEsHelper$getSeriesCompleted$1(this, (Continuation)var2_4);
                }
                var2_4 = var4_6.result;
                var8_10 = IntrinsicsKt.f();
                var6_8 = var4_6.label;
                var7_9 = 2;
                var9_11 = 1;
                if (var6_8 == 0) break block16;
                if (var6_8 == var9_11) ** GOTO lbl-1000
                if (var6_8 != var7_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var1_1 = (Iterator)var4_6.L$1;
                var10_12 = (List)var4_6.L$0;
                try {
                    ResultKt.b(var2_4);
                    ** GOTO lbl49
                }
                catch (Throwable var1_2) {
                    break block15;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var2_4);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_4);
            {
                var2_4 = this.r();
                if (var2_4 == null) ** GOTO lbl40
                var4_6.label = var9_11;
                if ((var2_4 = var2_4.g((String)var1_1, var4_6)) != var8_10) ** GOTO lbl-1000
                return var8_10;
            }
lbl-1000:
            // 2 sources

            {
                block17: {
                    var2_4 = (List)var2_4;
                    break block17;
lbl40:
                    // 1 sources

                    var11_13 = false;
                    var2_4 = null;
                }
                var1_1 = new ArrayList();
                if (var2_4 == null) return var1_1;
                var2_4 = (Iterable)var2_4;
                var2_4 = var2_4.iterator();
                var10_12 = var1_1;
                var1_1 = var2_4;
lbl49:
                // 2 sources

                do {
                    if ((var11_13 = var1_1.hasNext()) == false) return var10_12;
                    var2_4 = var1_1.next();
                    var2_4 = (DownloadBean)var2_4;
                    var12_14 = this.a;
                    var13_15 = var2_4.getResourceId();
                    if (var13_15 == null) {
                        var13_15 = var2_4.getUrl();
                    }
                    if ((var9_11 = (int)var12_14.containsKey(var13_15)) != 0) {
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var2_4 = var12_14.get(var13_15);
                        Intrinsics.e(var2_4);
                        var2_4 = (DownloadBean)var2_4;
                        var10_12.add(var2_4);
                    } else {
                        var9_11 = (int)var2_4.isShotTV();
                        if (var9_11 != 0) {
                            var12_14 = this.d;
                            var13_15 = var2_4.getSubjectId();
                            var14_16 = var2_4.getEp();
                            var15_17 = new StringBuilder();
                            var15_17.append(var13_15);
                            var15_17.append(var14_16);
                            var13_15 = var15_17.toString();
                            var12_14.put(var13_15, var2_4);
                        }
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var12_14.put(var13_15, var2_4);
                        var10_12.add(var2_4);
                    }
                    var4_6.L$0 = var10_12;
                    var4_6.L$1 = var1_1;
                    var4_6.label = var7_9;
                } while ((var2_4 = this.j((DownloadBean)var2_4, var4_6)) != var8_10);
                return var8_10;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object J(String var1_1, int var2_3, int var3_4, Continuation var4_5) {
        block12: {
            block13: {
                var5_6 = var4_5 instanceof DownloadEsHelper$getSubjectDownloadBean$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (DownloadEsHelper$getSubjectDownloadBean$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new DownloadEsHelper$getSubjectDownloadBean$1(this, (Continuation)var4_5);
                }
                var4_5 = var6_7.result;
                var10_11 = IntrinsicsKt.f();
                var8_9 = var6_7.label;
                var9_10 = 0;
                var11_12 = null;
                var12_13 = 1;
                if (var8_9 == 0) break block13;
                if (var8_9 != var12_13) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_5);
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block12;
                }
            }
            ResultKt.b(var4_5);
            {
                var4_5 = this.r();
                if (var4_5 == null) return null;
                var6_7.label = var12_13;
                if ((var4_5 = var4_5.F((String)var1_1, var2_3, var3_4, var6_7)) != var10_11) ** GOTO lbl-1000
                return var10_11;
            }
lbl-1000:
            // 2 sources

            {
                var4_5 = (DownloadBean)var4_5;
                if (var4_5 == null) {
                    return null;
                }
                var1_1 = this.a;
                var13_14 = var4_5.getResourceId();
                if (var13_14 == null) {
                    var13_14 = var4_5.getUrl();
                }
                if (var14_15 = var1_1.containsKey(var13_14)) {
                    var1_1 = this.a;
                    var13_14 = var4_5.getResourceId();
                    if (var13_14 == null) {
                        var13_14 = var4_5.getUrl();
                    }
                    var1_1 = var1_1.get(var13_14);
                    return var1_1 = (DownloadBean)var1_1;
                }
                var1_1 = this.a;
                var13_14 = var4_5.getResourceId();
                if (var13_14 == null) {
                    var13_14 = var4_5.getUrl();
                }
                var1_1.put(var13_14, var4_5);
                return var4_5;
            }
        }
        var1_2.printStackTrace();
        return var11_12;
    }

    public final DownloadBean K(String string2, int n8, int n9) {
        Intrinsics.h(string2, "subjectId");
        ConcurrentHashMap concurrentHashMap = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        stringBuilder.append(n9);
        string2 = stringBuilder.toString();
        return (DownloadBean)concurrentHashMap.get(string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object M(Continuation var1_1) {
        block17: {
            block18: {
                var2_4 = var1_1 instanceof DownloadEsHelper$getTotalList$1;
                if (!var2_4) ** GOTO lbl-1000
                var3_5 = var1_1;
                var3_5 = (DownloadEsHelper$getTotalList$1)var1_1;
                var4_6 = var3_5.label;
                var5_7 = -1 << -1;
                var6_8 = var4_6 & var5_7;
                if (var6_8 != 0) {
                    var3_5.label = var4_6 -= var5_7;
                } else lbl-1000:
                // 2 sources

                {
                    var3_5 = new DownloadEsHelper$getTotalList$1(this, (Continuation)var1_1);
                }
                var1_1 = var3_5.result;
                var7_9 = IntrinsicsKt.f();
                var5_7 = var3_5.label;
                var6_8 = 2;
                var8_10 = 1;
                if (var5_7 == 0) break block18;
                if (var5_7 == var8_10) ** GOTO lbl-1000
                if (var5_7 != var6_8) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var9_11 = (Iterator)var3_5.L$1;
                var10_12 = (List)var3_5.L$0;
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl49
                }
                catch (Throwable var1_2) {
                    break block17;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var1_1);
            {
                var1_1 = this.r();
                if (var1_1 == null) ** GOTO lbl40
                var3_5.label = var8_10;
                if ((var1_1 = var1_1.p(var3_5)) != var7_9) ** GOTO lbl-1000
                return var7_9;
            }
lbl-1000:
            // 2 sources

            {
                block19: {
                    var1_1 = (List)var1_1;
                    break block19;
lbl40:
                    // 1 sources

                    var11_13 = false;
                    var1_1 = null;
                }
                var9_11 = new ArrayList();
                if (var1_1 == null) return var9_11;
                var1_1 = (Iterable)var1_1;
                var1_1 = var1_1.iterator();
                var10_12 = var9_11;
                var9_11 = var1_1;
lbl49:
                // 2 sources

                do {
                    if ((var11_13 = var9_11.hasNext()) == false) return var10_12;
                    var1_1 = var9_11.next();
                    var1_1 = (DownloadBean)var1_1;
                    var12_14 = this.a;
                    var13_15 = var1_1.getResourceId();
                    if (var13_15 == null) {
                        var13_15 = var1_1.getUrl();
                    }
                    if (var14_16 = var12_14.containsKey(var13_15)) {
                        var12_14 = this.a;
                        var13_15 = var1_1.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var1_1.getUrl();
                        }
                        var1_1 = var12_14.get(var13_15);
                        Intrinsics.e(var1_1);
                        var1_1 = (DownloadBean)var1_1;
                        var10_12.add(var1_1);
                    } else {
                        var14_16 = var1_1.isShotTV();
                        if (var14_16) {
                            var12_14 = this.d;
                            var13_15 = var1_1.getSubjectId();
                            var15_17 = var1_1.getEp();
                            var16_18 = new StringBuilder();
                            var16_18.append(var13_15);
                            var16_18.append(var15_17);
                            var13_15 = var16_18.toString();
                            var12_14.put(var13_15, var1_1);
                        }
                        if ((var12_14 = var1_1.getSubjectId()) != null) {
                            this.V((String)var12_14, (DownloadBean)var1_1);
                        }
                        if ((var12_14 = var1_1.getUgcVideoId()) != null) {
                            this.W((String)var12_14, (DownloadBean)var1_1);
                        }
                        var12_14 = this.a;
                        var13_15 = var1_1.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var1_1.getUrl();
                        }
                        var12_14.put(var13_15, var1_1);
                        var10_12.add(var1_1);
                    }
                    var3_5.L$0 = var10_12;
                    var3_5.L$1 = var9_11;
                    var3_5.label = var6_8;
                } while ((var1_1 = this.j((DownloadBean)var1_1, var3_5)) != var7_9);
                return var7_9;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object N(boolean var1_1, Continuation var2_2) {
        block17: {
            var3_3 = var2_2 instanceof DownloadEsHelper$getTransferReceivedList$1;
            if (!var3_3) ** GOTO lbl-1000
            var4_4 = var2_2;
            var4_4 = (DownloadEsHelper$getTransferReceivedList$1)var2_2;
            var5_5 = var4_4.label;
            var6_6 = -1 << -1;
            var7_7 = var5_5 & var6_6;
            if (var7_7 != 0) {
                var4_4.label = var5_5 -= var6_6;
            } else lbl-1000:
            // 2 sources

            {
                var4_4 = new Iterator<T>(this, (Continuation)var2_2);
            }
            var2_2 = var4_4.result;
            var8_8 = IntrinsicsKt.f();
            var6_6 = var4_4.label;
            var7_7 = 0;
            var9_9 = null;
            var10_10 = 1;
            if (var6_6 == 0) break block17;
            if (var6_6 != var10_10) {
                var11_12 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var11_12;
            }
            var1_1 = var4_4.Z$0;
            var8_8 = (DownloadEsHelper)var4_4.L$1;
            var4_4 = (List)var4_4.L$0;
            try {
                ResultKt.b(var2_2);
            }
            catch (Throwable var11_11) {
                ** GOTO lbl92
            }
        }
        ResultKt.b(var2_2);
        var2_2 = new Iterator<T>();
        var12_15 = Result.Companion;
        var12_15 = this.r();
        if (var12_15 != null) {
            var4_4.L$0 = var2_2;
            var4_4.L$1 = this;
            var4_4.Z$0 = var1_1;
            var4_4.label = var10_10;
            if ((var4_4 = var12_15.l((Continuation)var4_4)) == var8_8) {
                return var8_8;
            }
            var8_8 = this;
            var13_16 = var4_4;
            var4_4 = var2_2;
            var2_2 = var13_16;
        }
        ** GOTO lbl54
        {
            block16: {
                block18: {
                    catch (Throwable var11_13) {
                        var4_4 = var2_2;
                        break block16;
                    }
                    var2_2 = (List)var2_2;
                    break block18;
lbl54:
                    // 1 sources

                    var8_8 = this;
                    var4_4 = var2_2;
                    var2_2 = null;
                }
                if (var2_2 != null) {
                    var2_2 = (Iterable)var2_2;
                    var2_2 = var2_2.iterator();
                    while ((var6_6 = (int)var2_2.hasNext()) != 0) {
                        var12_15 = var2_2.next();
                        var12_15 = (DownloadBean)var12_15;
                        var9_9 = var8_8.a;
                        var14_17 = var12_15.getResourceId();
                        if (var14_17 == null) {
                            var14_17 = var12_15.getUrl();
                        }
                        if ((var7_7 = (int)var9_9.containsKey(var14_17)) != 0 && !var1_1) {
                            var9_9 = var8_8.a;
                            var14_17 = var12_15.getResourceId();
                            if (var14_17 == null) {
                                var14_17 = var12_15.getUrl();
                            }
                            var12_15 = var9_9.get(var14_17);
                            if ((var12_15 = (DownloadBean)var12_15) == null) continue;
                            var4_4.add((Object)var12_15);
                            continue;
                        }
                        var9_9 = var8_8.a;
                        var14_17 = var12_15.getResourceId();
                        if (var14_17 == null) {
                            var14_17 = var12_15.getUrl();
                        }
                        var9_9.put(var14_17, var12_15);
                        var6_6 = (int)var4_4.add((Object)var12_15);
                        Boxing.a((boolean)var6_6);
                    }
                    var9_9 = Unit.a;
                }
                Result.constructor-impl(var9_9);
                return var4_4;
            }
            var2_2 = Result.Companion;
        }
        var11_14 = ResultKt.a((Throwable)var11_14);
        Result.constructor-impl(var11_14);
        return var4_4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object P(String var1_1, Continuation var2_4) {
        block14: {
            block15: {
                var3_5 = var2_4 instanceof DownloadEsHelper$getUGCCollectionList$1;
                if (!var3_5) ** GOTO lbl-1000
                var4_6 = var2_4;
                var4_6 = (DownloadEsHelper$getUGCCollectionList$1)var2_4;
                var5_7 = var4_6.label;
                var6_8 = -1 << -1;
                var7_9 = var5_7 & var6_8;
                if (var7_9 != 0) {
                    var4_6.label = var5_7 -= var6_8;
                } else lbl-1000:
                // 2 sources

                {
                    var4_6 = new DownloadEsHelper$getUGCCollectionList$1(this, (Continuation)var2_4);
                }
                var2_4 = var4_6.result;
                var8_10 = IntrinsicsKt.f();
                var6_8 = var4_6.label;
                var7_9 = 2;
                var9_11 = 1;
                if (var6_8 == 0) break block15;
                if (var6_8 == var9_11) ** GOTO lbl-1000
                if (var6_8 != var7_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var1_1 = (Iterator)var4_6.L$1;
                var10_12 = (List)var4_6.L$0;
                try {
                    ResultKt.b(var2_4);
                    ** GOTO lbl49
                }
                catch (Throwable var1_2) {
                    break block14;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var2_4);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_4);
            {
                var2_4 = this.r();
                if (var2_4 == null) ** GOTO lbl40
                var4_6.label = var9_11;
                if ((var2_4 = var2_4.A((String)var1_1, var4_6)) != var8_10) ** GOTO lbl-1000
                return var8_10;
            }
lbl-1000:
            // 2 sources

            {
                block16: {
                    var2_4 = (List)var2_4;
                    break block16;
lbl40:
                    // 1 sources

                    var11_13 = false;
                    var2_4 = null;
                }
                var1_1 = new ArrayList();
                if (var2_4 == null) return var1_1;
                var2_4 = (Iterable)var2_4;
                var2_4 = var2_4.iterator();
                var10_12 = var1_1;
                var1_1 = var2_4;
lbl49:
                // 2 sources

                do {
                    if ((var11_13 = var1_1.hasNext()) == false) return var10_12;
                    var2_4 = var1_1.next();
                    var2_4 = (DownloadBean)var2_4;
                    var12_14 = this.a;
                    var13_15 = var2_4.getResourceId();
                    if (var13_15 == null) {
                        var13_15 = var2_4.getUrl();
                    }
                    if ((var9_11 = (int)var12_14.containsKey(var13_15)) != 0) {
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var2_4 = var12_14.get(var13_15);
                        Intrinsics.e(var2_4);
                        var2_4 = (DownloadBean)var2_4;
                        var10_12.add(var2_4);
                    } else {
                        var12_14 = this.a;
                        var13_15 = var2_4.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var2_4.getUrl();
                        }
                        var12_14.put(var13_15, var2_4);
                        var10_12.add(var2_4);
                    }
                    var4_6.L$0 = var10_12;
                    var4_6.L$1 = var1_1;
                    var4_6.label = var7_9;
                } while ((var2_4 = this.j((DownloadBean)var2_4, var4_6)) != var8_10);
                return var8_10;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object Q(String var1_1, Continuation var2_3) {
        block17: {
            block18: {
                var3_4 = var2_3 instanceof DownloadEsHelper$getUGCCollectionListByResourceId$1;
                if (!var3_4) ** GOTO lbl-1000
                var4_5 = var2_3;
                var4_5 = (DownloadEsHelper$getUGCCollectionListByResourceId$1)var2_3;
                var5_6 = var4_5.label;
                var6_7 = -1 << -1;
                var7_8 = var5_6 & var6_7;
                if (var7_8 != 0) {
                    var4_5.label = var5_6 -= var6_7;
                } else lbl-1000:
                // 2 sources

                {
                    var4_5 = new DownloadEsHelper$getUGCCollectionListByResourceId$1(this, (Continuation)var2_3);
                }
                var2_3 = var4_5.result;
                var8_9 = IntrinsicsKt.f();
                var6_7 = var4_5.label;
                var7_8 = 2;
                var9_10 = 1;
                if (var6_7 == 0) break block18;
                if (var6_7 == var9_10) ** GOTO lbl-1000
                if (var6_7 != var7_8) {
                    var1_1 = new Object("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var2_3);
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block17;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var2_3);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_3);
            {
                var2_3 = this.r();
                if (var2_3 == null) return null;
                var4_5.label = var9_10;
                if ((var2_3 = var2_3.f((String)var1_1, (Continuation)var4_5)) != var8_9) ** GOTO lbl-1000
                return var8_9;
            }
lbl-1000:
            // 2 sources

            {
                var2_3 = (DownloadBean)var2_3;
                if (var2_3 == null) {
                    return null;
                }
                var1_1 = var2_3.getUgcVideoCollectionId();
                if (var1_1 == null) {
                    return null;
                }
                var2_3 = this.r();
                if (var2_3 == null) return null;
                var4_5.label = var7_8;
                if ((var2_3 = var2_3.A((String)var1_1, (Continuation)var4_5)) != var8_9) ** GOTO lbl-1000
                return var8_9;
            }
lbl-1000:
            // 2 sources

            {
                var2_3 = (List)var2_3;
                if (var2_3 == null) {
                    return null;
                }
                var1_1 = new Object();
                var2_3 = (Iterable)var2_3;
                var2_3 = var2_3.iterator();
                while ((var3_4 = var2_3.hasNext()) != false) {
                    var4_5 = var2_3.next();
                    var4_5 = (DownloadBean)var4_5;
                    var8_9 = this.a;
                    var10_11 = var4_5.getResourceId();
                    if (var10_11 == null) {
                        var10_11 = var4_5.getUrl();
                    }
                    if ((var5_6 = (int)var8_9.containsKey(var10_11)) != 0) {
                        var8_9 = this.a;
                        var10_11 = var4_5.getResourceId();
                        if (var10_11 == null) {
                            var10_11 = var4_5.getUrl();
                        }
                        var4_5 = var8_9.get(var10_11);
                        if ((var4_5 = (DownloadBean)var4_5) == null) continue;
                        var1_1.add(var4_5);
                        continue;
                    }
                    var8_9 = this.a;
                    var10_11 = var4_5.getResourceId();
                    if (var10_11 == null) {
                        var10_11 = var4_5.getUrl();
                    }
                    var8_9.put(var10_11, var4_5);
                    var3_4 = var1_1.add(var4_5);
                    Boxing.a(var3_4);
                }
                return var1_1;
            }
        }
        var1_2.printStackTrace();
        return new Object();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object R(String var1_1, Continuation var2_3) {
        block12: {
            block13: {
                var3_4 = var2_3 instanceof DownloadEsHelper$getUGCVideoDownloadBean$1;
                if (!var3_4) ** GOTO lbl-1000
                var4_5 = var2_3;
                var4_5 = (DownloadEsHelper$getUGCVideoDownloadBean$1)var2_3;
                var5_6 = var4_5.label;
                var6_7 = -1 << -1;
                var7_8 = var5_6 & var6_7;
                if (var7_8 != 0) {
                    var4_5.label = var5_6 -= var6_7;
                } else lbl-1000:
                // 2 sources

                {
                    var4_5 = new DownloadEsHelper$getUGCVideoDownloadBean$1(this, (Continuation)var2_3);
                }
                var2_3 = var4_5.result;
                var8_9 = IntrinsicsKt.f();
                var6_7 = var4_5.label;
                var7_8 = 0;
                var9_10 = null;
                var10_11 = 1;
                if (var6_7 == 0) break block13;
                if (var6_7 != var10_11) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var2_3);
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block12;
                }
            }
            ResultKt.b(var2_3);
            {
                var2_3 = this.r();
                if (var2_3 == null) return null;
                var4_5.label = var10_11;
                if ((var2_3 = var2_3.k((String)var1_1, (Continuation)var4_5)) != var8_9) ** GOTO lbl-1000
                return var8_9;
            }
lbl-1000:
            // 2 sources

            {
                var2_3 = (DownloadBean)var2_3;
                if (var2_3 == null) {
                    return null;
                }
                var1_1 = this.a;
                var4_5 = var2_3.getResourceId();
                if (var4_5 == null) {
                    var4_5 = var2_3.getUrl();
                }
                if (var11_12 = var1_1.containsKey(var4_5)) {
                    var1_1 = this.a;
                    var4_5 = var2_3.getResourceId();
                    if (var4_5 == null) {
                        var4_5 = var2_3.getUrl();
                    }
                    var1_1 = var1_1.get(var4_5);
                    return var1_1 = (DownloadBean)var1_1;
                }
                var1_1 = this.a;
                var4_5 = var2_3.getResourceId();
                if (var4_5 == null) {
                    var4_5 = var2_3.getUrl();
                }
                var1_1.put(var4_5, var2_3);
                return var2_3;
            }
        }
        var1_2.printStackTrace();
        return var9_10;
    }

    public final DownloadBean S(String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        return (DownloadBean)this.f.get(string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object T(DownloadBean var1_1, Continuation var2_3) {
        block11: {
            var3_4 = var2_3 instanceof DownloadEsHelper$insert$1;
            if (!var3_4) ** GOTO lbl-1000
            var4_5 = var2_3;
            var4_5 = (DownloadEsHelper$insert$1)var2_3;
            var5_6 = var4_5.label;
            var6_7 = -1 << -1;
            var7_8 = var5_6 & var6_7;
            if (var7_8 != 0) {
                var4_5.label = var5_6 -= var6_7;
            } else lbl-1000:
            // 2 sources

            {
                var4_5 = new DownloadEsHelper$insert$1(this, (Continuation)var2_3);
            }
            var2_3 = var4_5.result;
            var8_9 = IntrinsicsKt.f();
            var6_7 = var4_5.label;
            var7_8 = 1;
            if (var6_7 != 0) {
                if (var6_7 != var7_8) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var2_3);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block11;
                }
            }
            ResultKt.b(var2_3);
            {
                var9_10 = var1_1.getStatus();
                var6_7 = 7;
                if (var9_10 == var6_7) {
                    return Unit.a;
                }
                var9_10 = (int)var1_1.isShotTV();
                if (var9_10 != 0) {
                    var2_3 = this.d;
                    var10_11 = var1_1.getSubjectId();
                    var11_12 = var1_1.getEp();
                    var12_13 = new StringBuilder();
                    var12_13.append(var10_11);
                    var12_13.append(var11_12);
                    var10_11 = var12_13.toString();
                    var2_3.put(var10_11, var1_1);
                }
                var2_3 = this.a;
                var10_11 = var1_1.getResourceId();
                if (var10_11 == null) {
                    var10_11 = var1_1.getUrl();
                }
                var2_3.put(var10_11, var1_1);
                var2_3 = this.r();
                if (var2_3 == null) return Unit.a;
                var4_5.label = var7_8;
                if ((var1_1 = var2_3.v((DownloadBean)var1_1, var4_5)) != var8_9) return Unit.a;
                return var8_9;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    public final void X(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.g = string2;
    }

    public final void Y(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.h = string2;
    }

    public final void Z(int n8) {
        this.i = n8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object b0(DownloadBean var1_1, Continuation var2_3) {
        block14: {
            block15: {
                var3_4 = var2_3 instanceof DownloadEsHelper$update$1;
                if (!var3_4) ** GOTO lbl-1000
                var4_5 = var2_3;
                var4_5 = (DownloadEsHelper$update$1)var2_3;
                var5_6 = var4_5.label;
                var6_7 = -1 << -1;
                var7_8 = var5_6 & var6_7;
                if (var7_8 != 0) {
                    var4_5.label = var5_6 -= var6_7;
                } else lbl-1000:
                // 2 sources

                {
                    var4_5 = new DownloadEsHelper$update$1(this, (Continuation)var2_3);
                }
                var2_3 = var4_5.result;
                var8_9 = IntrinsicsKt.f();
                var6_7 = var4_5.label;
                var7_8 = 2;
                var9_10 = 1;
                if (var6_7 == 0) break block15;
                if (var6_7 != var9_10) {
                    if (var6_7 != var7_8) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var2_3);
                    return Unit.a;
                }
                var1_1 = (Iterator)var4_5.L$1;
                var10_11 = (DownloadBean)var4_5.L$0;
                try {
                    ResultKt.b(var2_3);
                    ** GOTO lbl64
                }
                catch (Throwable var1_2) {}
            }
            ResultKt.b(var2_3);
            var11_12 = var1_1.getStatus();
            var6_7 = 7;
            if (var11_12 == var6_7) {
                return Unit.a;
            }
            var2_3 = this.a;
            var10_11 = var1_1.getResourceId();
            if (var10_11 == null) {
                var10_11 = var1_1.getUrl();
            }
            var2_3.put(var10_11, var1_1);
            var2_3 = var1_1.getSubtitleList();
            var2_3 = (Iterable)var2_3;
            var12_13 = var2_3.iterator();
            var2_3 = var1_1;
            var1_1 = var12_13;
            break block14;
            var1_2.printStackTrace();
            return Unit.a;
        }
        while ((var6_7 = (int)var1_1.hasNext()) != 0) {
            var10_11 = var1_1.next();
            var10_11 = (SubtitleBean)var10_11;
            var13_14 = this.L();
            if (var13_14 == null) continue;
            var4_5.L$0 = var2_3;
            var4_5.L$1 = var1_1;
            var4_5.label = var9_10;
            if ((var10_11 = var13_14.a((SubtitleBean)var10_11, (Continuation)var4_5)) == var8_9) {
                return var8_9;
            }
            var10_11 = var2_3;
lbl64:
            // 2 sources

            var2_3 = var10_11;
        }
        {
            var1_1 = this.r();
            if (var1_1 == null) return Unit.a;
            var6_7 = 0;
            var10_11 = null;
            var4_5.L$0 = null;
            var4_5.L$1 = null;
            var4_5.label = var7_8;
            if ((var1_1 = var1_1.z((DownloadBean)var2_3, (Continuation)var4_5)) != var8_9) return Unit.a;
            return var8_9;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object c0(String var1_1, long var2_3, Continuation var4_4) {
        block9: {
            var5_5 = var4_4 instanceof DownloadEsHelper$updateDuration$1;
            if (!var5_5) ** GOTO lbl-1000
            var6_6 = var4_4;
            var6_6 = (DownloadEsHelper$updateDuration$1)var4_4;
            var7_7 = var6_6.label;
            var8_8 = -1 << -1;
            var9_9 = var7_7 & var8_8;
            if (var9_9 != 0) {
                var6_6.label = var7_7 -= var8_8;
            } else lbl-1000:
            // 2 sources

            {
                var6_6 = new DownloadEsHelper$updateDuration$1(this, (Continuation)var4_4);
            }
            var4_4 = var6_6.result;
            var10_10 = IntrinsicsKt.f();
            var8_8 = var6_6.label;
            var9_9 = 1;
            if (var8_8 != 0) {
                if (var8_8 != var9_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var4_4);
            {
                var4_4 = this.a;
                var4_4 = var4_4.get(var1_1);
                var4_4 = (DownloadBean)var4_4;
                if (var4_4 != null) {
                    var11_11 = Boxing.e(var2_3);
                    var4_4.setDuration(var11_11);
                }
                if ((var4_4 = this.r()) == null) return Unit.a;
                var6_6.label = var9_9;
                if ((var1_1 = var4_4.D((String)var1_1, var2_3, var6_6)) != var10_10) return Unit.a;
                return var10_10;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d0(String var1_1, int var2_2, long var3_3, Continuation var5_4) {
        block20: {
            block21: {
                block22: {
                    var6_5 = this;
                    var7_6 = var5_4;
                    var8_8 = var5_4 instanceof DownloadEsHelper$updateReadProgress$3;
                    if (!var8_8) ** GOTO lbl-1000
                    var9_9 = var5_4;
                    var9_9 = (DownloadEsHelper$updateReadProgress$3)var5_4;
                    var10_10 = var9_9.label;
                    var11_11 = -1 << -1;
                    var12_12 = var10_10 & var11_11;
                    if (var12_12 != 0) {
                        var9_9.label = var10_10 -= var11_11;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var9_9 = new DownloadEsHelper$updateReadProgress$3(var6_5, (Continuation)var7_6);
                    }
                    var7_6 = var9_9.result;
                    var13_13 = IntrinsicsKt.f();
                    var11_11 = var9_9.label;
                    var14_14 = 3;
                    var15_15 = 2;
                    var16_16 = 1;
                    if (var11_11 == 0) break block22;
                    if (var11_11 != var16_16) {
                        if (var11_11 != var15_15) {
                            if (var11_11 != var14_14) {
                                var7_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var7_6;
                            }
                            try {
                                ResultKt.b(var7_6);
                                return Unit.a;
                            }
                            catch (Throwable var7_7) {
                                break block20;
                            }
                        }
                        var17_17 = var9_9.J$0;
                        var19_18 = (String)var9_9.L$0;
                        {
                            ResultKt.b(var7_6);
                            break block21;
                        }
                    }
                    var20_19 = var9_9.J$0;
                    {
                        ResultKt.b(var7_6);
                        ** GOTO lbl-1000
                    }
                }
                ResultKt.b(var7_6);
                {
                    var7_6 = this.r();
                    if (var7_6 == null) ** GOTO lbl51
                    var9_9.J$0 = var3_3;
                    var9_9.label = var16_16;
                    var19_18 = var1_1;
                    var16_16 = var2_2;
                    if ((var7_6 = var7_6.B(var1_1, var2_2, var9_9)) == var13_13) {
                        return var13_13;
                    }
                    var20_19 = var3_3;
                }
lbl-1000:
                // 2 sources

                {
                    block23: {
                        var7_6 = (DownloadBean)var7_6;
                        break block23;
lbl51:
                        // 1 sources

                        var20_19 = var3_3;
                        var7_6 = null;
                    }
                    var22_20 = System.currentTimeMillis();
                    if (var7_6 != null) {
                        var19_18 = var6_5.a;
                        var24_21 = var7_6.getResourceId();
                        var19_18 = var19_18.get(var24_21);
                        if ((var19_18 = (DownloadBean)var19_18) != null) {
                            var19_18.setReadProgress(var20_19);
                            var19_18.setLastPlayTimeStamp(var22_20);
                        }
                        if ((var24_21 = var7_6.getResourceId()) == null) {
                            var24_21 = "";
                        }
                        var25_22 = var24_21;
                        var24_21 = var7_6.getDuration();
                        var26_23 = 0L;
                        var28_24 = var24_21 != null ? var24_21.longValue() : var26_23;
                        var30_25 = 16;
                        var31_26 = true;
                        var24_21 = var19_18;
                        var32_27 = var26_23;
                        var26_23 = var20_19;
                        var34_28 = var22_20;
                        var22_20 = var28_24;
                        var19_18 = new LocalVideoEvent((String)var25_22, var20_19, var28_24, var31_26, false, var30_25, null);
                        var24_21 = AppScopeVMlProvider.INSTANCE;
                        var25_22 = FlowEventBus.class;
                        var24_21 = var24_21.getApplicationScopeViewModel((Class)var25_22);
                        var24_21 = (FlowEventBus)var24_21;
                        var25_22 = LocalVideoEvent.class;
                        var25_22 = var25_22.getName();
                        var36_29 = "getName(...)";
                        Intrinsics.g(var25_22, var36_29);
                        var24_21.postEvent((String)var25_22, var19_18, var32_27);
                    } else {
                        var34_28 = var22_20;
                    }
                    if (var7_6 != null) {
                        var7_6.setReadProgress(var20_19);
                    }
                    if (var7_6 == null || (var19_18 = var7_6.getResourceId()) == null) return Unit.a;
                    var7_6 = this.r();
                    if (var7_6 == null) ** GOTO lbl-1000
                    var9_9.L$0 = var19_18;
                    var9_9.J$0 = var20_19;
                    var9_9.label = var15_15;
                    var32_27 = var34_28;
                    if ((var7_6 = var7_6.x((String)var19_18, var34_28, var9_9)) == var13_13) {
                        return var13_13;
                    }
                    var17_17 = var20_19;
                }
            }
            var20_19 = var17_17;
lbl-1000:
            // 2 sources

            {
                if ((var7_6 = this.r()) == null) return Unit.a;
                var12_12 = 0;
                var9_9.L$0 = null;
                var9_9.label = var12_12 = 3;
                if ((var7_6 = var7_6.t((String)var19_18, var20_19, var9_9)) != var13_13) return Unit.a;
                return var13_13;
            }
        }
        var7_7.printStackTrace();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object e0(String var1_1, long var2_3, Continuation var4_4) {
        block9: {
            var5_5 = var4_4 instanceof DownloadEsHelper$updateReadProgress$1;
            if (!var5_5) ** GOTO lbl-1000
            var6_6 = var4_4;
            var6_6 = (DownloadEsHelper$updateReadProgress$1)var4_4;
            var7_7 = var6_6.label;
            var8_8 = -1 << -1;
            var9_9 = var7_7 & var8_8;
            if (var9_9 != 0) {
                var6_6.label = var7_7 -= var8_8;
            } else lbl-1000:
            // 2 sources

            {
                var6_6 = new DownloadEsHelper$updateReadProgress$1(this, (Continuation)var4_4);
            }
            var4_4 = var6_6.result;
            var10_10 = IntrinsicsKt.f();
            var8_8 = var6_6.label;
            var9_9 = 1;
            if (var8_8 != 0) {
                if (var8_8 != var9_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var4_4);
            {
                var4_4 = this.a;
                var4_4 = var4_4.get(var1_1);
                var4_4 = (DownloadBean)var4_4;
                if (var4_4 != null) {
                    var4_4.setReadProgress(var2_3);
                }
                if ((var4_4 = this.r()) == null) return Unit.a;
                var6_6.label = var9_9;
                if ((var1_1 = var4_4.t((String)var1_1, var2_3, var6_6)) != var10_10) return Unit.a;
                return var10_10;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object f0(String var1_1, int var2_3, Continuation var3_4) {
        block9: {
            var4_5 = var3_4 instanceof DownloadEsHelper$updateStatus$1;
            if (!var4_5) ** GOTO lbl-1000
            var5_6 = var3_4;
            var5_6 = (DownloadEsHelper$updateStatus$1)var3_4;
            var6_7 = var5_6.label;
            var7_8 = -1 << -1;
            var8_9 = var6_7 & var7_8;
            if (var8_9 != 0) {
                var5_6.label = var6_7 -= var7_8;
            } else lbl-1000:
            // 2 sources

            {
                var5_6 = new DownloadEsHelper$updateStatus$1(this, (Continuation)var3_4);
            }
            var3_4 = var5_6.result;
            var9_10 = IntrinsicsKt.f();
            var7_8 = var5_6.label;
            var8_9 = 1;
            if (var7_8 != 0) {
                if (var7_8 != var8_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var3_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var3_4);
            {
                var3_4 = this.a;
                var3_4 = var3_4.get(var1_1);
                var3_4 = (DownloadBean)var3_4;
                if (var3_4 != null) {
                    var3_4.setStatus(var2_3);
                }
                if ((var3_4 = this.r()) == null) return Unit.a;
                var5_6.label = var8_9;
                if ((var1_1 = var3_4.c((String)var1_1, var2_3, var5_6)) != var9_10) return Unit.a;
                return var9_10;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    public final File g() {
        String string2;
        File file = lj.b.a.c();
        File file2 = new File(file, string2 = "builtIn");
        boolean bl = file2.exists();
        if (!bl) {
            file2.mkdirs();
        }
        return file2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object g0(String var1_1, Subject var2_3, Continuation var3_4) {
        block9: {
            var4_5 = var3_4 instanceof DownloadEsHelper$updateSubjectIfo$1;
            if (!var4_5) ** GOTO lbl-1000
            var5_6 = var3_4;
            var5_6 = (DownloadEsHelper$updateSubjectIfo$1)var3_4;
            var6_7 = var5_6.label;
            var7_8 = -1 << -1;
            var8_9 = var6_7 & var7_8;
            if (var8_9 != 0) {
                var5_6.label = var6_7 -= var7_8;
            } else lbl-1000:
            // 2 sources

            {
                var5_6 = new DownloadEsHelper$updateSubjectIfo$1(this, (Continuation)var3_4);
            }
            var9_10 = var5_6;
            var3_4 = var5_6.result;
            var5_6 = IntrinsicsKt.f();
            var6_7 = var9_10.label;
            var7_8 = 1;
            if (var6_7 != 0) {
                if (var6_7 != var7_8) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var3_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var3_4);
            {
                var3_4 = this.a;
                var3_4 = var3_4.get(var1_1);
                var3_4 = (DownloadBean)var3_4;
                if (var3_4 != null) {
                    var10_11 = var2_3.getRestrictLevel();
                    var3_4.setRestrictLevel((String)var10_11);
                    var10_11 = var2_3.getReleaseDate();
                    var3_4.setReleaseDate((String)var10_11);
                    var10_11 = var2_3.getCountryName();
                    var3_4.setCountryName((String)var10_11);
                    var10_11 = var2_3.getSeNum();
                    var3_4.setSeNum((Integer)var10_11);
                    var10_11 = var2_3.getGenre();
                    var3_4.setGenre((String)var10_11);
                    var10_11 = var2_3.getSubtitles();
                    var3_4.setSubtitles((String)var10_11);
                    var10_11 = var2_3.getImdbRate();
                    var3_4.setImdbRate((String)var10_11);
                }
                if ((var10_11 = this.r()) == null) return Unit.a;
                var11_12 = var2_3.getRestrictLevel();
                var12_13 = var2_3.getReleaseDate();
                var13_14 = var2_3.getCountryName();
                var14_15 = var2_3.getSeNum();
                var15_16 = var2_3.getGenre();
                var16_17 = var2_3.getSubtitles();
                var17_18 = var2_3.getImdbRate();
                var9_10.label = var7_8;
                if ((var1_1 = var10_11.I((String)var1_1, var11_12, var12_13, var13_14, var14_15, var15_16, var16_17, var17_18, var9_10)) != var5_6) return Unit.a;
                return var5_6;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    public final File h() {
        this.i();
        String string2 = lj.b.a.e();
        File file = new File(string2);
        boolean bl = file.exists();
        if (!bl) {
            file.mkdirs();
        }
        return file;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object h0(String var1_1, String var2_3, Continuation var3_4) {
        block9: {
            var4_5 = var3_4 instanceof DownloadEsHelper$updateSubtitleSelectId$1;
            if (!var4_5) ** GOTO lbl-1000
            var5_6 = var3_4;
            var5_6 = (DownloadEsHelper$updateSubtitleSelectId$1)var3_4;
            var6_7 = var5_6.label;
            var7_8 = -1 << -1;
            var8_9 = var6_7 & var7_8;
            if (var8_9 != 0) {
                var5_6.label = var6_7 -= var7_8;
            } else lbl-1000:
            // 2 sources

            {
                var5_6 = new DownloadEsHelper$updateSubtitleSelectId$1(this, (Continuation)var3_4);
            }
            var3_4 = var5_6.result;
            var9_10 = IntrinsicsKt.f();
            var7_8 = var5_6.label;
            var8_9 = 1;
            if (var7_8 != 0) {
                if (var7_8 != var8_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var3_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var3_4);
            {
                var3_4 = this.a;
                var3_4 = var3_4.get(var1_1);
                var3_4 = (DownloadBean)var3_4;
                if (var3_4 != null) {
                    var3_4.setSubtitleSelectId(var2_3);
                }
                if ((var3_4 = this.r()) == null) return Unit.a;
                var5_6.label = var8_9;
                if ((var1_1 = var3_4.b((String)var1_1, var2_3, var5_6)) != var9_10) return Unit.a;
                return var9_10;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    public final void i() {
        block8: {
            String string2 = lj.b.a.e();
            Object object = com.transsion.baselib.report.launch.b.a;
            Object object2 = ((com.transsion.baselib.report.launch.b)object).b().getString("download_root_path", string2);
            Object object3 = ((com.transsion.baselib.report.launch.b)object).b();
            int n8 = 0;
            Object object4 = null;
            object3 = ((MMKV)object3).getString("download_root_path_name", null);
            String string3 = "getString(...)";
            if (object3 == null) {
                object3 = Utils.a();
                n8 = R$string.str_download_dialog_path_moviebox_folder;
                object3 = ((Context)object3).getString(n8);
                Intrinsics.g(object3, string3);
            }
            object = ((com.transsion.baselib.report.launch.b)object).b();
            int n9 = 1;
            int n10 = ((MMKV)object).getInt("download_root_path_type", n9);
            object4 = DownloadUtil.a;
            n8 = ((DownloadUtil)object4).D() ? 1 : 0;
            if (n8 == 0) {
                object = Utils.a();
                int n11 = R$string.str_download_dialog_path_moviebox_folder;
                object = ((Context)object).getString(n11);
                Intrinsics.g(object, string3);
                this.h = object;
                this.g = string2;
                this.i = n9;
                return;
            }
            this.h = object3;
            this.i = n10;
            if (object2 == null || (n10 = object2.length()) == 0) {
                object2 = string2;
            }
            this.g = object2;
            object2 = this.g;
            object = new File((String)object2);
            boolean n12 = ((File)object).exists();
            if (n12) break block8;
            try {
                ((File)object).mkdirs();
            }
            catch (Throwable throwable) {
                object2 = lg.a.a;
                object3 = this.h;
                object4 = new StringBuilder();
                String string4 = "path error, path = ";
                ((StringBuilder)object4).append(string4);
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(", error = ");
                ((StringBuilder)object4).append(throwable);
                Object object5 = ((StringBuilder)object4).toString();
                object3 = "DownloadEsHelper";
                ((a$a)object2).i((String)object3, (String)object5, n9 != 0);
                object5 = Utils.a();
                int n11 = R$string.str_download_dialog_path_moviebox_folder;
                object5 = ((Context)object5).getString(n11);
                Intrinsics.g(object5, string3);
                this.h = object5;
                this.g = string2;
                this.i = n9;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object i0(String var1_1, int var2_3, int var3_4, Continuation var4_5) {
        block9: {
            var5_6 = var4_5 instanceof DownloadEsHelper$updateWH$1;
            if (!var5_6) ** GOTO lbl-1000
            var6_7 = var4_5;
            var6_7 = (DownloadEsHelper$updateWH$1)var4_5;
            var7_8 = var6_7.label;
            var8_9 = -1 << -1;
            var9_10 = var7_8 & var8_9;
            if (var9_10 != 0) {
                var6_7.label = var7_8 -= var8_9;
            } else lbl-1000:
            // 2 sources

            {
                var6_7 = new DownloadEsHelper$updateWH$1(this, (Continuation)var4_5);
            }
            var4_5 = var6_7.result;
            var10_11 = IntrinsicsKt.f();
            var8_9 = var6_7.label;
            var9_10 = 1;
            if (var8_9 != 0) {
                if (var8_9 != var9_10) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var4_5);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var4_5);
            {
                var4_5 = this.a;
                var4_5 = var4_5.get(var1_1);
                var4_5 = (DownloadBean)var4_5;
                if (var4_5 != null) {
                    var4_5.setVideoWidth(var2_3);
                    var4_5.setVideoHeight(var3_4);
                }
                if ((var4_5 = this.r()) == null) return Unit.a;
                var6_7.label = var9_10;
                if ((var1_1 = var4_5.j((String)var1_1, var2_3, var3_4, var6_7)) != var10_11) return Unit.a;
                return var10_11;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object k(String var1_1, String var2_3, Continuation var3_4) {
        block9: {
            var4_5 = var3_4 instanceof DownloadEsHelper$deleteByUrl$1;
            if (!var4_5) ** GOTO lbl-1000
            var5_6 = var3_4;
            var5_6 = (DownloadEsHelper$deleteByUrl$1)var3_4;
            var6_7 = var5_6.label;
            var7_8 = -1 << -1;
            var8_9 = var6_7 & var7_8;
            if (var8_9 != 0) {
                var5_6.label = var6_7 -= var7_8;
            } else lbl-1000:
            // 2 sources

            {
                var5_6 = new DownloadEsHelper$deleteByUrl$1(this, (Continuation)var3_4);
            }
            var3_4 = var5_6.result;
            var9_10 = IntrinsicsKt.f();
            var7_8 = var5_6.label;
            var8_9 = 1;
            if (var7_8 != 0) {
                if (var7_8 != var8_9) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var3_4);
                    return Unit.a;
                }
                catch (Throwable var1_2) {
                    break block9;
                }
            }
            ResultKt.b(var3_4);
            {
                var3_4 = this.a;
                var10_11 = var3_4.containsKey(var2_3);
                if (var10_11) {
                    var3_4 = this.a;
                    var3_4.remove(var2_3);
                }
                if ((var2_3 = this.r()) == null) return Unit.a;
                var5_6.label = var8_9;
                if ((var1_1 = var2_3.o((String)var1_1, var5_6)) != var9_10) return Unit.a;
                return var9_10;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object l(String var1_1, String var2_3, String var3_4, Continuation var4_5) {
        block12: {
            block13: {
                var5_6 = var4_5 instanceof DownloadEsHelper$deleteItem$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (DownloadEsHelper$deleteItem$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new DownloadEsHelper$deleteItem$1(this, (Continuation)var4_5);
                }
                var4_5 = var6_7.result;
                var10_11 = IntrinsicsKt.f();
                var8_9 = var6_7.label;
                var9_10 = 2;
                var11_12 = 1;
                if (var8_9 == 0) break block13;
                if (var8_9 != var11_12) {
                    if (var8_9 != var9_10) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var4_5);
                        return Unit.a;
                    }
                    catch (Throwable var1_2) {
                        break block12;
                    }
                }
                var1_1 = (String)var6_7.L$0;
                {
                    ResultKt.b(var4_5);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var4_5);
            {
                var4_5 = this.a;
                var12_13 = var4_5.containsKey(var1_1);
                if (var12_13) {
                    var4_5 = this.a;
                    var4_5.remove(var1_1);
                }
                if (var2_3 != null) {
                    var4_5 = this.f;
                    var2_3 = var4_5.remove(var2_3);
                    var2_3 = (DownloadBean)var2_3;
                }
                if (var3_4 == null || (var2_3 = this.L()) == null) ** GOTO lbl-1000
                var6_7.L$0 = var1_1;
                var6_7.label = var11_12;
                if ((var2_3 = var2_3.d(var3_4, var6_7)) != var10_11) ** GOTO lbl-1000
                return var10_11;
            }
lbl-1000:
            // 3 sources

            {
                var2_3 = this.r();
                if (var2_3 == null) return Unit.a;
                var3_4 = null;
                var6_7.L$0 = null;
                var6_7.label = var9_10;
                if ((var1_1 = var2_3.d((String)var1_1, var6_7)) != var10_11) return Unit.a;
                return var10_11;
            }
        }
        var1_2.printStackTrace();
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object m(DownloadBean var1_1, Continuation var2_3) {
        block16: {
            block14: {
                block15: {
                    block13: {
                        var3_5 = var2_3 instanceof DownloadEsHelper$deleteTransferReceived$1;
                        if (!var3_5) ** GOTO lbl-1000
                        var4_6 = var2_3;
                        var4_6 = (DownloadEsHelper$deleteTransferReceived$1)var2_3;
                        var5_7 = var4_6.label;
                        var6_8 = -1 << -1;
                        var7_9 = var5_7 & var6_8;
                        if (var7_9 != 0) {
                            var4_6.label = var5_7 -= var6_8;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var4_6 = new DownloadEsHelper$deleteTransferReceived$1(this, (Continuation)var2_3);
                        }
                        var2_3 = var4_6.result;
                        var8_10 = IntrinsicsKt.f();
                        var6_8 = var4_6.label;
                        var7_9 = 1;
                        if (var6_8 != 0) {
                            if (var6_8 != var7_9) {
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            var1_1 = (DownloadBean)var4_6.L$0;
                            try {
                                ResultKt.b(var2_3);
                                break block13;
                            }
                            finally {
                                break block14;
                            }
                        }
                        ResultKt.b(var2_3);
                        if (var1_1 == null) return Unit.a;
                        var2_3 = var1_1.getResourceId();
                        if (var2_3 != null) {
                            try {
                                var9_11 = Result.Companion;
                                var9_11 = this.r();
                                if (var9_11 == null) break block15;
                            }
                            catch (Throwable var2_4) {}
                            var4_6.L$0 = var1_1;
                            var4_6.label = var7_9;
                            if ((var2_3 = var9_11.n((String)var2_3, (Continuation)var4_6)) == var8_10) {
                                return var8_10;
                            } else {
                                ** GOTO lbl41
                            }
                        }
                        break block16;
                    }
                    var2_3 = Unit.a;
                    return Result.constructor-impl(var2_3);
                }
                var2_3 = null;
                return Result.constructor-impl(var2_3);
            }
            var4_6 = Result.Companion;
            var2_3 = Result.constructor-impl(ResultKt.a(var2_4));
            Result.box-impl(var2_3);
        }
        if ((var1_1 = var1_1.getPath()) == null) return Unit.a;
        try {
            var2_3 = Result.Companion;
            var2_3 = new File((String)var1_1);
            var10_12 = var2_3.delete();
            var1_1 = Boxing.a(var10_12);
            var1_1 = Result.constructor-impl(var1_1);
        }
        catch (Throwable var1_2) {
            var2_3 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        Result.box-impl(var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public final Object o(String var1_1, Continuation var2_2) {
        block12: {
            block11: {
                block9: {
                    block10: {
                        var3_3 = var2_2 instanceof DownloadEsHelper$findDownloadBySubjectId$1;
                        if (!var3_3) ** GOTO lbl-1000
                        var4_4 = var2_2;
                        var4_4 = (DownloadEsHelper$findDownloadBySubjectId$1)var2_2;
                        var5_5 = var4_4.label;
                        var6_6 = -1 << -1;
                        var7_7 = var5_5 & var6_6;
                        if (var7_7 != 0) {
                            var4_4.label = var5_5 -= var6_6;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var4_4 = new DownloadEsHelper$findDownloadBySubjectId$1(this, (Continuation)var2_2);
                        }
                        var2_2 = var4_4.result;
                        var8_8 = IntrinsicsKt.f();
                        var6_6 = var4_4.label;
                        var7_7 = 1;
                        if (var6_6 == 0) break block9;
                        if (var6_6 != var7_7) break block10;
                        ResultKt.b(var2_2);
                        break block11;
                    }
                    var1_1 = new ArrayList<Object>("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var2_2);
                var2_2 = null;
                if (var1_1 != null && (var9_9 = this.r()) != null) {
                    var4_4.label = var7_7;
                    var2_2 = var9_9.q((String)var1_1, (Continuation)var4_4);
                    if (var2_2 == var8_8) {
                        return var8_8;
                    } else {
                        ** GOTO lbl32
                    }
                }
                break block12;
            }
            var2_2 = (List)var2_2;
        }
        var1_1 = new ArrayList<Object>();
        if (var2_2 != null) {
            var2_2 = ((Iterable)var2_2).iterator();
            while (var3_3 = var2_2.hasNext()) {
                var4_4 = (DownloadBean)var2_2.next();
                var8_8 = this.a;
                var9_9 = var4_4.getResourceId();
                if (var9_9 == null) {
                    var9_9 = var4_4.getUrl();
                }
                if ((var5_5 = (int)var8_8.containsKey(var9_9)) != 0) {
                    var8_8 = this.a;
                    var9_9 = var4_4.getResourceId();
                    if (var9_9 == null) {
                        var9_9 = var4_4.getUrl();
                    }
                    if ((var4_4 = (DownloadBean)var8_8.get(var9_9)) == null) continue;
                    var1_1.add(var4_4);
                    continue;
                }
                var3_3 = var1_1.add(var4_4);
                Boxing.a(var3_3);
            }
        }
        return var1_1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object p(String var1_1, Continuation var2_3) {
        block11: {
            block9: {
                block10: {
                    var3_4 = var2_3 instanceof DownloadEsHelper$findDownloadedByResourceId$1;
                    if (!var3_4) ** GOTO lbl-1000
                    var4_5 = var2_3;
                    var4_5 = (DownloadEsHelper$findDownloadedByResourceId$1)var2_3;
                    var5_6 = var4_5.label;
                    var6_7 = -1 << -1;
                    var7_8 = var5_6 & var6_7;
                    if (var7_8 != 0) {
                        var4_5.label = var5_6 -= var6_7;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_5 = new DownloadEsHelper$findDownloadedByResourceId$1(this, (Continuation)var2_3);
                    }
                    var2_3 = var4_5.result;
                    var8_9 = IntrinsicsKt.f();
                    var6_7 = var4_5.label;
                    var7_8 = 0;
                    var9_10 = 2;
                    var10_11 = 1;
                    if (var6_7 == 0) break block9;
                    if (var6_7 == var10_11) break block10;
                    if (var6_7 != var9_10) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (DownloadBean)var4_5.L$0;
                    try {
                        ResultKt.b(var2_3);
                        return var1_1;
                    }
                    catch (Throwable var1_2) {}
                    break block11;
                }
                var1_1 = (String)var4_5.L$0;
                {
                    ResultKt.b(var2_3);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_3);
            {
                block12: {
                    var2_3 = this.a;
                    var11_12 = var2_3.containsKey(var1_1);
                    if (!var11_12) break block12;
                    var2_3 = this.a;
                    var1_1 = var2_3.get(var1_1);
                    var1_1 = (DownloadBean)var1_1;
                    ** GOTO lbl59
                }
                var2_3 = this.r();
                if (var2_3 == null) ** GOTO lbl51
                var4_5.L$0 = var1_1;
                var4_5.label = var10_11;
                if ((var2_3 = var2_3.f((String)var1_1, var4_5)) != var8_9) ** GOTO lbl-1000
                return var8_9;
            }
lbl-1000:
            // 2 sources

            {
                block13: {
                    var2_3 = (DownloadBean)var2_3;
                    break block13;
lbl51:
                    // 1 sources

                    var11_12 = false;
                    var2_3 = null;
                }
                if (var2_3 != null) {
                    var12_13 = this.a;
                    var12_13.put(var1_1, var2_3);
                }
                var1_1 = var2_3;
lbl59:
                // 2 sources

                if (var1_1 == null) return var1_1;
                var4_5.L$0 = var1_1;
                var4_5.label = var9_10;
                var2_3 = this.j((DownloadBean)var1_1, var4_5);
                if (var2_3 != var8_9) return var1_1;
                return var8_9;
            }
        }
        var1_2.printStackTrace();
        return null;
    }

    public final DownloadBean q(String object) {
        Intrinsics.h(object, "resourceId");
        ConcurrentHashMap concurrentHashMap = this.a;
        boolean bl = concurrentHashMap.containsKey(object);
        if (bl) {
            concurrentHashMap = this.a;
            object = (DownloadBean)concurrentHashMap.get(object);
        } else {
            object = null;
        }
        return object;
    }

    public final File s() {
        this.i();
        String string2 = lj.b.a.e();
        File file = new File(string2);
        return file;
    }

    public final String t() {
        return this.g;
    }

    public final int u() {
        return this.i;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object v(String var1_1, Continuation var2_4) {
        block14: {
            block15: {
                block16: {
                    var3_5 = var2_4 instanceof DownloadEsHelper$getEpisode$1;
                    if (!var3_5) ** GOTO lbl-1000
                    var4_6 = var2_4;
                    var4_6 = (DownloadEsHelper$getEpisode$1)var2_4;
                    var5_7 = var4_6.label;
                    var6_8 = -1 << -1;
                    var7_9 = var5_7 & var6_8;
                    if (var7_9 != 0) {
                        var4_6.label = var5_7 -= var6_8;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_6 = new DownloadEsHelper$getEpisode$1(this, (Continuation)var2_4);
                    }
                    var2_4 = var4_6.result;
                    var8_10 = IntrinsicsKt.f();
                    var6_8 = var4_6.label;
                    var7_9 = 2;
                    var9_11 = 1;
                    if (var6_8 == 0) break block15;
                    if (var6_8 == var9_11) break block16;
                    if (var6_8 != var7_9) {
                        var1_1 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (Iterator)var4_6.L$2;
                    var10_12 = (ArrayList<Object>)var4_6.L$1;
                    var11_13 = (String)var4_6.L$0;
                    try {
                        ResultKt.b(var2_4);
                        ** GOTO lbl53
                    }
                    catch (Throwable var1_2) {
                        break block14;
                    }
                }
                var1_1 = (String)var4_6.L$0;
                {
                    ResultKt.b(var2_4);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var2_4);
            {
                var2_4 = this.r();
                if (var2_4 == null) ** GOTO lbl44
                var4_6.L$0 = var1_1;
                var4_6.label = var9_11;
                if ((var2_4 = var2_4.H((String)var1_1, var4_6)) != var8_10) ** GOTO lbl-1000
                return var8_10;
            }
lbl-1000:
            // 2 sources

            {
                block17: {
                    var2_4 = (List)var2_4;
                    break block17;
lbl44:
                    // 1 sources

                    var12_14 = false;
                    var2_4 = null;
                }
                var10_12 = new ArrayList<Object>();
                if (var2_4 == null) return var10_12;
                var2_4 = (Iterable)var2_4;
                var2_4 = var2_4.iterator();
                var11_13 = var1_1;
                var1_1 = var2_4;
lbl53:
                // 2 sources

                do {
                    if ((var12_14 = var1_1.hasNext()) == false) return var10_12;
                    var2_4 = var1_1.next();
                    var2_4 = (DownloadBean)var2_4;
                    var13_15 = this.a;
                    var14_16 = var2_4.getResourceId();
                    if (var14_16 == null) {
                        var14_16 = var2_4.getUrl();
                    }
                    if (var15_17 = var13_15.containsKey(var14_16)) {
                        var13_15 = this.a;
                        var14_16 = var2_4.getResourceId();
                        if (var14_16 == null) {
                            var14_16 = var2_4.getUrl();
                        }
                        var2_4 = var13_15.get(var14_16);
                        Intrinsics.e(var2_4);
                        var2_4 = (DownloadBean)var2_4;
                        var10_12.add(var2_4);
                    } else {
                        var13_15 = this.d;
                        var16_18 = var2_4.getEp();
                        var17_19 = new StringBuilder();
                        var17_19.append((String)var11_13);
                        var17_19.append(var16_18);
                        var14_16 = var17_19.toString();
                        var13_15.put(var14_16, var2_4);
                        var13_15 = this.a;
                        var14_16 = var2_4.getResourceId();
                        if (var14_16 == null) {
                            var14_16 = var2_4.getUrl();
                        }
                        var13_15.put(var14_16, var2_4);
                        var10_12.add(var2_4);
                    }
                    var4_6.L$0 = var11_13;
                    var4_6.L$1 = var10_12;
                    var4_6.L$2 = var1_1;
                    var4_6.label = var7_9;
                } while ((var2_4 = this.j((DownloadBean)var2_4, var4_6)) != var8_10);
                return var8_10;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object w(String var1_1, int var2_3, Continuation var3_4) {
        block12: {
            block13: {
                var4_5 = var3_4 instanceof DownloadEsHelper$getEpisodeBean$1;
                if (!var4_5) ** GOTO lbl-1000
                var5_6 = var3_4;
                var5_6 = (DownloadEsHelper$getEpisodeBean$1)var3_4;
                var6_7 = var5_6.label;
                var7_8 = -1 << -1;
                var8_9 = var6_7 & var7_8;
                if (var8_9 != 0) {
                    var5_6.label = var6_7 -= var7_8;
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = new DownloadEsHelper$getEpisodeBean$1(this, (Continuation)var3_4);
                }
                var3_4 = var5_6.result;
                var9_10 = IntrinsicsKt.f();
                var7_8 = var5_6.label;
                var8_9 = 0;
                var10_11 = null;
                var11_12 = 1;
                if (var7_8 == 0) break block13;
                if (var7_8 != var11_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var2_3 = var5_6.I$0;
                var1_1 = (String)var5_6.L$0;
                try {
                    ResultKt.b(var3_4);
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block12;
                }
            }
            ResultKt.b(var3_4);
            {
                var3_4 = this.r();
                if (var3_4 == null) return null;
                var5_6.L$0 = var1_1;
                var5_6.I$0 = var2_3;
                var5_6.label = var11_12;
                if ((var3_4 = var3_4.h((String)var1_1, var2_3, (Continuation)var5_6)) != var9_10) ** GOTO lbl-1000
                return var9_10;
            }
lbl-1000:
            // 2 sources

            {
                var3_4 = (DownloadBean)var3_4;
                if (var3_4 == null) {
                    return null;
                }
                var5_6 = this.a;
                var9_10 = var3_4.getResourceId();
                if (var9_10 == null) {
                    var9_10 = var3_4.getUrl();
                }
                if (var4_5 = var5_6.containsKey(var9_10)) {
                    var1_1 = this.a;
                    var12_13 = var3_4.getResourceId();
                    if (var12_13 == null) {
                        var12_13 = var3_4.getUrl();
                    }
                    var1_1 = var1_1.get(var12_13);
                    return var1_1 = (DownloadBean)var1_1;
                }
                var5_6 = this.d;
                var9_10 = new StringBuilder();
                var9_10.append((String)var1_1);
                var9_10.append(var2_3);
                var1_1 = var9_10.toString();
                var5_6.put(var1_1, var3_4);
                var1_1 = this.a;
                var12_14 = var3_4.getResourceId();
                if (var12_14 == null) {
                    var12_14 = var3_4.getUrl();
                }
                var1_1.put(var12_14, var3_4);
                return var3_4;
            }
        }
        var1_2.printStackTrace();
        return var10_11;
    }

    public final DownloadBean x(String string2, int n8) {
        Intrinsics.h(string2, "subjectId");
        ConcurrentHashMap concurrentHashMap = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        return (DownloadBean)concurrentHashMap.get(string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object y(Continuation var1_1) {
        block17: {
            block18: {
                var2_4 = var1_1 instanceof DownloadEsHelper$getFailedDownload$1;
                if (!var2_4) ** GOTO lbl-1000
                var3_5 = var1_1;
                var3_5 = (DownloadEsHelper$getFailedDownload$1)var1_1;
                var4_6 = var3_5.label;
                var5_7 = -1 << -1;
                var6_8 = var4_6 & var5_7;
                if (var6_8 != 0) {
                    var3_5.label = var4_6 -= var5_7;
                } else lbl-1000:
                // 2 sources

                {
                    var3_5 = new DownloadEsHelper$getFailedDownload$1(this, (Continuation)var1_1);
                }
                var1_1 = var3_5.result;
                var7_9 = IntrinsicsKt.f();
                var5_7 = var3_5.label;
                var6_8 = 2;
                var8_10 = 1;
                if (var5_7 == 0) break block18;
                if (var5_7 == var8_10) ** GOTO lbl-1000
                if (var5_7 != var6_8) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var9_11 = (Iterator)var3_5.L$1;
                var10_12 = (List)var3_5.L$0;
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl49
                }
                catch (Throwable var1_2) {
                    break block17;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var1_1);
            {
                var1_1 = this.r();
                if (var1_1 == null) ** GOTO lbl40
                var3_5.label = var8_10;
                if ((var1_1 = var1_1.s(var3_5)) != var7_9) ** GOTO lbl-1000
                return var7_9;
            }
lbl-1000:
            // 2 sources

            {
                block19: {
                    var1_1 = (List)var1_1;
                    break block19;
lbl40:
                    // 1 sources

                    var11_13 = false;
                    var1_1 = null;
                }
                var9_11 = new ArrayList();
                if (var1_1 == null) return var9_11;
                var1_1 = (Iterable)var1_1;
                var1_1 = var1_1.iterator();
                var10_12 = var9_11;
                var9_11 = var1_1;
lbl49:
                // 2 sources

                do {
                    if ((var11_13 = var9_11.hasNext()) == false) return var10_12;
                    var1_1 = var9_11.next();
                    var1_1 = (DownloadBean)var1_1;
                    var12_14 = this.a;
                    var13_15 = var1_1.getResourceId();
                    if (var13_15 == null) {
                        var13_15 = var1_1.getUrl();
                    }
                    if (var14_16 = var12_14.containsKey(var13_15)) {
                        var12_14 = this.a;
                        var13_15 = var1_1.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var1_1.getUrl();
                        }
                        var1_1 = var12_14.get(var13_15);
                        Intrinsics.e(var1_1);
                        var1_1 = (DownloadBean)var1_1;
                        var10_12.add(var1_1);
                    } else {
                        var14_16 = var1_1.isShotTV();
                        if (var14_16) {
                            var12_14 = this.d;
                            var13_15 = var1_1.getSubjectId();
                            var15_17 = var1_1.getEp();
                            var16_18 = new StringBuilder();
                            var16_18.append(var13_15);
                            var16_18.append(var15_17);
                            var13_15 = var16_18.toString();
                            var12_14.put(var13_15, var1_1);
                        }
                        if ((var12_14 = var1_1.getSubjectId()) != null) {
                            this.V((String)var12_14, (DownloadBean)var1_1);
                        }
                        if ((var12_14 = var1_1.getUgcVideoId()) != null) {
                            this.W((String)var12_14, (DownloadBean)var1_1);
                        }
                        var12_14 = this.a;
                        var13_15 = var1_1.getResourceId();
                        if (var13_15 == null) {
                            var13_15 = var1_1.getUrl();
                        }
                        var12_14.put(var13_15, var1_1);
                        var10_12.add(var1_1);
                    }
                    var3_5.L$0 = var10_12;
                    var3_5.L$1 = var9_11;
                    var3_5.label = var6_8;
                } while ((var1_1 = this.j((DownloadBean)var1_1, var3_5)) != var7_9);
                return var7_9;
            }
        }
        var1_2.printStackTrace();
        return new ArrayList<E>();
    }

    /*
     * Unable to fully structure code
     */
    public final Object z(Continuation var1_1) {
        block27: {
            block29: {
                block28: {
                    block26: {
                        block25: {
                            block24: {
                                block23: {
                                    block22: {
                                        var2_2 = var1_1 instanceof DownloadEsHelper$getLatestDownloadVideo$1;
                                        if (!var2_2) ** GOTO lbl-1000
                                        var3_3 = var1_1;
                                        var3_3 = (DownloadEsHelper$getLatestDownloadVideo$1)var1_1;
                                        var4_4 = var3_3.label;
                                        var5_5 = -1 << -1;
                                        var6_6 = var4_4 & var5_5;
                                        if (var6_6 != 0) {
                                            var3_3.label = var4_4 -= var5_5;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var3_3 = new DownloadEsHelper$getLatestDownloadVideo$1(this, (Continuation)var1_1);
                                        }
                                        var1_1 = var3_3.result;
                                        var7_7 = IntrinsicsKt.f();
                                        var5_5 = var3_3.label;
                                        var6_6 = 1;
                                        if (var5_5 != 0) {
                                            if (var5_5 == var6_6) {
                                                ResultKt.b(var1_1);
                                                break block22;
                                            }
                                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var1_1;
                                        }
                                        ResultKt.b(var1_1);
                                        try {
                                            var1_1 = this.r();
                                            if (var1_1 == null) break block23;
                                        }
                                        catch (Throwable v0) {
                                            return null;
                                        }
                                        var3_3.label = var6_6;
                                        var1_1 = var1_1.y((Continuation)var3_3);
                                        if (var1_1 != var7_7) break block22;
                                        return var7_7;
                                    }
                                    var1_1 = (DownloadBean)var1_1;
                                    break block24;
                                }
                                var1_1 = null;
                            }
                            var3_3 = this.a;
                            if (var1_1 == null) break block25;
                            var7_7 = var1_1.getResourceId();
                            if (var7_7 != null) break block26;
                        }
                        if (var1_1 != null) {
                            var7_7 = var1_1.getUrl();
                        } else {
                            var4_4 = 0;
                            var7_7 = null;
                        }
                    }
                    var2_2 = var3_3.containsKey(var7_7);
                    if (!var2_2) break block27;
                    var3_3 = this.a;
                    if (var1_1 == null) break block28;
                    var7_7 = var1_1.getResourceId();
                    if (var7_7 != null) break block29;
                }
                if (var1_1 != null) {
                    var7_7 = var1_1.getUrl();
                } else {
                    var4_4 = 0;
                    var7_7 = null;
                }
            }
            var1_1 = var3_3.get(var7_7);
        }
        return var1_1;
    }
}

