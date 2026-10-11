/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$delete$2;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAll$2;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideLocalFileList$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$loadVideoCover$1;
import com.transsnet.downloader.viewmodel.a;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.viewmodel.b0;
import com.transsnet.downloader.viewmodel.c0;
import com.transsnet.downloader.viewmodel.d0;
import com.transsnet.downloader.viewmodel.e0;
import com.transsnet.downloader.viewmodel.f0;
import com.transsnet.downloader.viewmodel.g0;
import com.transsnet.downloader.viewmodel.h0;
import com.transsnet.downloader.viewmodel.i0;
import com.transsnet.downloader.viewmodel.j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class HistoricalPlayRecordViewModel
extends a {
    private final androidx.lifecycle.b0 b;
    private final androidx.lifecycle.b0 c;
    private final Lazy d;
    private final androidx.lifecycle.b0 e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;
    private String m;
    private int n;
    private int o;

    public HistoricalPlayRecordViewModel() {
        Object object = new androidx.lifecycle.b0();
        this.b = object;
        object = new androidx.lifecycle.b0();
        this.c = object;
        object = new b0();
        this.d = object = LazyKt.b((Function0)object);
        this.e = object = new androidx.lifecycle.b0();
        object = new c0();
        this.f = object = LazyKt.b((Function0)object);
        object = new d0();
        this.g = object = LazyKt.b((Function0)object);
        object = new e0();
        this.h = object = LazyKt.b((Function0)object);
        object = new f0();
        this.i = object = LazyKt.b((Function0)object);
        object = new g0();
        this.j = object = LazyKt.b((Function0)object);
        object = new h0();
        this.k = object = LazyKt.b((Function0)object);
        object = new i0();
        this.l = object = LazyKt.b((Function0)object);
        this.m = "lastFormatTime";
        this.o = 10;
    }

    static /* synthetic */ List A(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, List list2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        return historicalPlayRecordViewModel.z(list2, bl);
    }

    /*
     * Unable to fully structure code
     */
    private final Object D(AudioBean var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$deleteAudioRecord$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (HistoricalPlayRecordViewModel$deleteAudioRecord$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new HistoricalPlayRecordViewModel$deleteAudioRecord$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (AudioBean)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = this.H();
            if (var2_2 != null) {
                var4_4.L$0 = var1_1;
                var4_4.label = var7_7;
                if ((var2_2 = var2_2.b((AudioBean)var1_1, (Continuation)var4_4)) == var8_8) {
                    return var8_8;
                }
            }
        }
        var2_2 = a0.a;
        var1_1 = var1_1.getTitle();
        var4_4 = new StringBuilder();
        var4_4.append("delete --- ");
        var4_4.append((String)var1_1);
        var4_4.append(" ---audio recording");
        var1_1 = var4_4.toString();
        var2_2.t((String)var1_1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object E(VideoDetailPlayBean var1_1, Continuation var2_2) {
        block8: {
            block9: {
                block5: {
                    block6: {
                        block7: {
                            var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$deleteShortTVRecord$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (HistoricalPlayRecordViewModel$deleteShortTVRecord$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new HistoricalPlayRecordViewModel$deleteShortTVRecord$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block5;
                            if (var6_6 == var9_9) break block6;
                            if (var6_6 != var7_7) break block7;
                            ResultKt.b(var2_2);
                            break block8;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var2_2);
                    break block9;
                }
                ResultKt.b(var2_2);
                var2_2 = this.Q();
                var1_1 = var1_1.getSubjectId();
                var4_4.label = var9_9;
                var2_2 = var2_2.e((String)var1_1, var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = (ShortTVPlayBean)var2_2;
            if (var2_2 != null) {
                var1_1 = this.Q();
                var4_4.label = var7_7;
                if ((var1_1 = var1_1.j((ShortTVPlayBean)var2_2, var4_4)) == var8_8) {
                    return var8_8;
                }
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object F(VideoDetailPlayBean var1_1, Continuation var2_2) {
        block8: {
            block9: {
                block5: {
                    block6: {
                        block7: {
                            var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$deleteStreamRecord$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (HistoricalPlayRecordViewModel$deleteStreamRecord$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new HistoricalPlayRecordViewModel$deleteStreamRecord$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block5;
                            if (var6_6 == var9_9) break block6;
                            if (var6_6 != var7_7) break block7;
                            var1_1 = (Iterator)var4_4.L$1;
                            var10_10 = (VideoDetailPlayBean)var4_4.L$0;
                            ResultKt.b(var2_2);
                            break block8;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = (VideoDetailPlayBean)var4_4.L$0;
                    ResultKt.b(var2_2);
                    break block9;
                }
                ResultKt.b(var2_2);
                var2_2 = this.V();
                var10_10 = var1_1.getSubjectId();
                var4_4.L$0 = var1_1;
                var4_4.label = var9_9;
                var2_2 = var2_2.j((String)var10_10, (Continuation)var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = (List)var2_2;
            if (var2_2 == null) {
                var2_2 = new ArrayList();
            }
            var2_2 = var2_2.iterator();
            var10_10 = var1_1;
            var1_1 = var2_2;
        }
        while (var11_11 = var1_1.hasNext()) {
            var2_2 = (VideoDetailPlayBean)var1_1.next();
            var12_12 = this.V();
            var4_4.L$0 = var10_10;
            var4_4.L$1 = var1_1;
            var4_4.label = var7_7;
            if ((var2_2 = var12_12.h((VideoDetailPlayBean)var2_2, (Continuation)var4_4)) != var8_8) continue;
            return var8_8;
        }
        var1_1 = a0.a;
        var2_2 = var10_10.getSubjectId();
        var4_4 = new StringBuilder();
        var4_4.append("delete --- ");
        var4_4.append((String)var2_2);
        var4_4.append(" --- video recording --> success");
        var2_2 = var4_4.toString();
        var1_1.t((String)var2_2);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object G(DownloadBean var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$deleteVideoRecord$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (HistoricalPlayRecordViewModel$deleteVideoRecord$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new HistoricalPlayRecordViewModel$deleteVideoRecord$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (DownloadBean)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var1_1.setRead(var7_7);
            var9_9 = 0L;
            var1_1.setLastPlayTimeStamp(var9_9);
            var1_1.setReadProgress(var9_9);
            var2_2 = DownloadEsHelper.m.a();
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var2_2 = var2_2.b0((DownloadBean)var1_1, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = a0.a;
        var1_1 = var1_1.getName();
        var4_4 = new StringBuilder();
        var4_4.append("delete --- ");
        var4_4.append((String)var1_1);
        var4_4.append(" --- video recording --> success");
        var1_1 = var4_4.toString();
        var2_2.t((String)var1_1);
        return Unit.a;
    }

    private final jj.a H() {
        return (jj.a)this.g.getValue();
    }

    private final IAudioApi K() {
        return (IAudioApi)this.k.getValue();
    }

    private final IFloatingApi L() {
        return (IFloatingApi)this.l.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final Object O(List var1_1, Continuation var2_2) {
        block9: {
            block10: {
                block11: {
                    var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1;
                    if (!var3_3) ** GOTO lbl-1000
                    var4_4 = var2_2;
                    var4_4 = (HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1)var2_2;
                    var5_5 = var4_4.label;
                    var6_6 = -1 << -1;
                    var7_7 = var5_5 & var6_6;
                    if (var7_7 != 0) {
                        var4_4.label = var5_5 -= var6_6;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_4 = new HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1(this, (Continuation)var2_2);
                    }
                    var2_2 = var4_4.result;
                    var8_8 = IntrinsicsKt.f();
                    var6_6 = var4_4.label;
                    var7_7 = 2;
                    var9_9 = 1;
                    if (var6_6 == 0) break block9;
                    if (var6_6 == var9_9) break block10;
                    if (var6_6 != var7_7) break block11;
                    var1_1 = (DownloadBean)var4_4.L$3;
                    var10_10 = (Iterator)var4_4.L$2;
                    var11_11 = (List)var4_4.L$1;
                    var12_12 = (List)var4_4.L$0;
                    ResultKt.b(var2_2);
                    ** GOTO lbl107
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            var1_1 = (j0)var4_4.L$3;
            var10_10 = (Iterator)var4_4.L$2;
            var11_11 = (List)var4_4.L$1;
            var12_12 = (List)var4_4.L$0;
            ResultKt.b(var2_2);
            ** GOTO lbl86
        }
        ResultKt.b(var2_2);
        var2_2 = a0.a;
        var6_6 = (int)var2_2.a();
        if (var6_6 == 0) {
            return Unit.a;
        }
        this.d().clear();
        var13_13 = System.currentTimeMillis();
        var2_2.t("\u5f00\u59cb\u83b7\u53d6\u7ad9\u5916\u89c6\u9891 ");
        var10_10 = var2_2.n();
        var15_14 = new ArrayList();
        var16_15 = var10_10.size();
        var17_16 = System.currentTimeMillis() - var13_13;
        var11_11 = new StringBuilder();
        var11_11.append("getOutsideVideoDownloadList --> videos = ");
        var11_11.append(var16_15);
        var12_12 = " --- consume = ";
        var11_11.append((String)var12_12);
        var11_11.append(var17_16);
        var11_11 = var11_11.toString();
        var2_2.t((String)var11_11);
        var2_2 = ((Iterable)var10_10).iterator();
        var10_10 = var15_14;
        block0: while (var19_17 = var2_2.hasNext()) {
            var20_18 = var11_11 = var2_2.next();
            var20_18 = (j0)var11_11;
            var11_11 = DownloadEsHelper.m.a();
            var12_12 = var20_18.e();
            if (var12_12 == null) {
                var12_12 = "";
            }
            var4_4.L$0 = var1_1;
            var4_4.L$1 = var10_10;
            var4_4.L$2 = var2_2;
            var4_4.L$3 = var20_18;
            var4_4.label = var9_9;
            var21_19 = false;
            var15_14 = null;
            var22_20 = 2;
            if ((var11_11 = DownloadEsHelper.F((DownloadEsHelper)var11_11, (String)var12_12, false, (Continuation)var4_4, var22_20, null)) == var8_8) {
                return var8_8;
            }
            var12_12 = var1_1;
            var1_1 = var20_18;
            var23_21 = var10_10;
            var10_10 = var2_2;
            var2_2 = var11_11;
            var11_11 = var23_21;
lbl86:
            // 2 sources

            var2_2 = (DownloadBean)var2_2;
            if (var2_2 != null && !(var21_19 = TextUtils.isEmpty((CharSequence)(var15_14 = var2_2.getCover())))) {
                var1_1 = this.c((DownloadBean)var2_2);
                var12_12.add(var1_1);
                var11_11.add(var1_1);
lbl93:
                // 2 sources

                while (true) {
                    var2_2 = var10_10;
                    var10_10 = var11_11;
                    var1_1 = var12_12;
                    continue block0;
                    break;
                }
            }
            var1_1 = this.b((j0)var1_1);
            var2_2 = DownloadEsHelper.m.a();
            var4_4.L$0 = var12_12;
            var4_4.L$1 = var11_11;
            var4_4.L$2 = var10_10;
            var4_4.L$3 = var1_1;
            var4_4.label = var7_7;
            if ((var2_2 = var2_2.T((DownloadBean)var1_1, (Continuation)var4_4)) == var8_8) {
                return var8_8;
            }
lbl107:
            // 3 sources

            var1_1 = this.c((DownloadBean)var1_1);
            var12_12.add(var1_1);
            var11_11.add(var1_1);
            ** continue;
        }
        var1_1 = a0.a;
        var24_22 = this.d().size();
        var4_4 = new StringBuilder();
        var4_4.append("\u9700\u8981\u52a0\u8f7d\u7684\u5c01\u9762 coverVideoList = ");
        var4_4.append(var24_22);
        var2_2 = var4_4.toString();
        var1_1.t((String)var2_2);
        return Unit.a;
    }

    private final ShortTVPlayDao Q() {
        return (ShortTVPlayDao)this.h.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final Object R(List var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 0;
        var9_9 = 1;
        if (var6_6 == 0) ** GOTO lbl29
        if (var6_6 == var9_9) {
            var1_1 /* !! */  = (List)var4_4.L$1;
            var4_4 = (List)var4_4.L$0;
            ResultKt.b(var2_2);
            var10_10 = var2_2;
            var2_2 = var1_1 /* !! */ ;
            var1_1 /* !! */  = var4_4;
            var4_4 = var10_10;
        } else {
            var1_1 /* !! */  = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1 /* !! */ ;
lbl29:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = new ArrayList();
            var11_11 = DownloadEsHelper.m.a();
            var4_4.L$0 = var1_1 /* !! */ ;
            var4_4.L$1 = var2_2;
            var4_4.label = var9_9;
            var4_4 = DownloadEsHelper.O(var11_11, false, var4_4, var9_9, null);
            if (var4_4 == var8_8) {
                return var8_8;
            }
        }
        var4_4 = (List)var4_4;
        if (var4_4 != null) {
            var4_4 = var4_4.iterator();
            while ((var5_5 = (int)var4_4.hasNext()) != 0) {
                var8_8 = (DownloadBean)var4_4.next();
                var8_8 = this.c((DownloadBean)var8_8);
                var2_2.add(var8_8);
            }
        }
        if (var1_1 /* !! */  != null) {
            var4_4 = var2_2;
            var4_4 = (Collection)var2_2;
            var12_12 = var1_1 /* !! */ .addAll(var4_4);
            Boxing.a(var12_12);
        }
        var1_1 /* !! */  = HistoricalPlayRecordViewModel.A(this, (List)var2_2, false, 2, null);
        this.T().n(var1_1 /* !! */ );
        return Unit.a;
    }

    private final UGCVideoDetailPlayDao U() {
        return (UGCVideoDetailPlayDao)this.j.getValue();
    }

    private final VideoDetailPlayDao V() {
        return (VideoDetailPlayDao)this.i.getValue();
    }

    public static /* synthetic */ void X(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = true;
        }
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        historicalPlayRecordViewModel.W(bl, bl2);
    }

    private final Object Z(HistoricalPlayRecordBean object, Continuation object2) {
        int n8;
        Object object3 = ((HistoricalPlayRecordBean)object).getUgcVideo();
        if (object3 != null) {
            object3 = this.U();
            object = ((HistoricalPlayRecordBean)object).getUgcVideo();
            Intrinsics.e(object);
            object = ((UGCVideoDetailPlayBean)object).getUgcVideoId();
            object = object3.j((String)object, (Continuation)object2);
            object2 = IntrinsicsKt.f();
            if (object == object2) {
                return object;
            }
            return Unit.a;
        }
        int n9 = ((HistoricalPlayRecordBean)object).getType();
        if (n9 != (n8 = 1) ? (n9 != (n8 = 7) ? (n9 != (n8 = 8) ? (object = ((HistoricalPlayRecordBean)object).getVideo()) != null && (object = this.G((DownloadBean)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f()) : (object = ((HistoricalPlayRecordBean)object).getStreamVideo()) != null && (object = this.E((VideoDetailPlayBean)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) : (object = ((HistoricalPlayRecordBean)object).getStreamVideo()) != null && (object = this.F((VideoDetailPlayBean)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) : (object = ((HistoricalPlayRecordBean)object).getAudio()) != null && (object = this.D((AudioBean)object, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    private static final IAudioApi a0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi b0() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void d0(HistoricalPlayRecordBean object, FragmentActivity fragmentActivity) {
        if ((object = ((HistoricalPlayRecordBean)object).getAudio()) != null) {
            int n8;
            int n9;
            Object object2 = this.K();
            WeakReference<FragmentActivity> weakReference = null;
            if (object2 != null) {
                n9 = object2.b((AudioBean)object);
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n9 != 0) {
                object2 = this.K();
                if (object2 == null || (n9 = object2.f()) != (n8 = 1)) {
                    n8 = 0;
                }
                if (n8 != 0) {
                    object = this.K();
                    if (object != null) {
                        object.stop();
                    }
                    return;
                }
            }
            if ((object2 = this.K()) != null) {
                n8 = 2;
                IAudioApi$a.a((IAudioApi)object2, (AudioBean)object, false, n8, null);
            }
            if ((object2 = this.L()) != null) {
                weakReference = new WeakReference<FragmentActivity>(fragmentActivity);
                object2.a(weakReference, (AudioBean)object);
            }
        }
    }

    public static /* synthetic */ ShortTVPlayDao e() {
        return HistoricalPlayRecordViewModel.j0();
    }

    private final void e0(VideoDetailPlayBean object, FragmentActivity fragmentActivity, String object2) {
        int n8;
        Object object3;
        DownloadManagerApi downloadManagerApi = null;
        if (object != null) {
            object3 = ((VideoDetailPlayBean)object).getDownloadFilePath();
        } else {
            n8 = 0;
            object3 = null;
        }
        Object object4 = a0.a;
        boolean bl = ((a0)object4).o((String)object3);
        if (object3 != null && (n8 = object3.length()) != 0 && bl) {
            if (fragmentActivity != null) {
                downloadManagerApi = DownloadManagerApi.j.a();
                object = ((VideoDetailPlayBean)object).getId();
                downloadManagerApi.t0(fragmentActivity, (String)object, (String)object2);
            }
        } else if (fragmentActivity != null) {
            object2 = TheRouter.c("/movie/detail");
            if (object != null && (object3 = ((VideoDetailPlayBean)object).getSubjectType()) != null) {
                n8 = (Integer)object3;
            } else {
                object3 = SubjectType.MOVIE;
                n8 = ((SubjectType)((Object)object3)).getValue();
            }
            object4 = "subject_type";
            object2 = ((Navigator)object2).F((String)object4, n8);
            object = object != null ? ((VideoDetailPlayBean)object).getSubjectId() : null;
            object = ((Navigator)object2).K("id", (String)object);
            object2 = HistoricalPlayRecordViewModel.class.getSimpleName();
            object3 = "module_name";
            object = ((Navigator)object).K((String)object3, (String)object2);
            int n9 = 2;
            Navigator.x((Navigator)object, fragmentActivity, null, n9, null);
        }
    }

    public static /* synthetic */ IFloatingApi f() {
        return HistoricalPlayRecordViewModel.b0();
    }

    private final void f0(HistoricalPlayRecordBean object, FragmentActivity fragmentActivity, String object2) {
        if (fragmentActivity != null) {
            object2 = TheRouter.c("/movie/detail");
            int n8 = SubjectType.MUSIC.getValue();
            object2 = ((Navigator)object2).F("subject_type", n8);
            Object object3 = ((HistoricalPlayRecordBean)object).getStreamVideo();
            if (object3 == null || (object3 = ((VideoDetailPlayBean)object3).getSubjectId()) == null) {
                if ((object = ((HistoricalPlayRecordBean)object).getVideo()) != null) {
                    object3 = ((DownloadBean)object).getSubjectId();
                } else {
                    n8 = 0;
                    object3 = null;
                }
            }
            object = ((Navigator)object2).K("id", (String)object3);
            int n9 = 2;
            Navigator.x((Navigator)object, fragmentActivity, null, n9, null);
        }
    }

    public static /* synthetic */ jj.a g() {
        return HistoricalPlayRecordViewModel.y();
    }

    private final void g0(HistoricalPlayRecordBean object, FragmentActivity fragmentActivity, String object2) {
        if ((object = ((HistoricalPlayRecordBean)object).getVideo()) != null && fragmentActivity != null) {
            boolean bl = ((DownloadBean)object).isShotTV();
            if (bl) {
                object2 = TheRouter.c(ls.a.a.b());
                String string2 = ((DownloadBean)object).getSubjectId();
                object2 = ((Navigator)object2).K("id", string2);
                int n8 = ((DownloadBean)object).getEp();
                object2 = ((Navigator)object2).F("ep", n8);
                string2 = ((DownloadBean)object).getOps();
                object2 = ((Navigator)object2).K("ops", string2);
                long l8 = ((DownloadBean)object).getReadProgress();
                object = ((Navigator)object2).G("ms", l8);
                int n9 = 2;
                bl = false;
                Object var10_9 = null;
                Navigator.x((Navigator)object, fragmentActivity, null, n9, null);
            } else {
                DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
                downloadManagerApi.s0(fragmentActivity, (DownloadBean)object, (String)object2);
            }
        }
    }

    public static /* synthetic */ VideoDetailPlayDao h() {
        return HistoricalPlayRecordViewModel.m0();
    }

    private static final kotlinx.coroutines.flow.y0 h0() {
        return j1.a(-1);
    }

    public static /* synthetic */ androidx.lifecycle.b0 i() {
        return HistoricalPlayRecordViewModel.k0();
    }

    public static /* synthetic */ kotlinx.coroutines.flow.y0 j() {
        return HistoricalPlayRecordViewModel.h0();
    }

    private static final ShortTVPlayDao j0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).x1();
    }

    public static /* synthetic */ IAudioApi k() {
        return HistoricalPlayRecordViewModel.a0();
    }

    private static final androidx.lifecycle.b0 k0() {
        androidx.lifecycle.b0 b02 = new androidx.lifecycle.b0();
        return b02;
    }

    public static /* synthetic */ UGCVideoDetailPlayDao l() {
        return HistoricalPlayRecordViewModel.l0();
    }

    private static final UGCVideoDetailPlayDao l0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public static final /* synthetic */ List m(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, List list2, boolean bl) {
        return historicalPlayRecordViewModel.z(list2, bl);
    }

    private static final VideoDetailPlayDao m0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static final /* synthetic */ Object n(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, AudioBean audioBean, Continuation continuation) {
        return historicalPlayRecordViewModel.D(audioBean, continuation);
    }

    public static final /* synthetic */ Object o(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        return historicalPlayRecordViewModel.E(videoDetailPlayBean, continuation);
    }

    public static final /* synthetic */ Object p(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        return historicalPlayRecordViewModel.F(videoDetailPlayBean, continuation);
    }

    public static final /* synthetic */ Object q(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, DownloadBean downloadBean, Continuation continuation) {
        return historicalPlayRecordViewModel.G(downloadBean, continuation);
    }

    public static final /* synthetic */ int r(HistoricalPlayRecordViewModel historicalPlayRecordViewModel) {
        return historicalPlayRecordViewModel.o;
    }

    public static final /* synthetic */ Object s(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, List list2, Continuation continuation) {
        return historicalPlayRecordViewModel.O(list2, continuation);
    }

    public static final /* synthetic */ ShortTVPlayDao t(HistoricalPlayRecordViewModel historicalPlayRecordViewModel) {
        return historicalPlayRecordViewModel.Q();
    }

    public static final /* synthetic */ Object u(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, List list2, Continuation continuation) {
        return historicalPlayRecordViewModel.R(list2, continuation);
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao v(HistoricalPlayRecordViewModel historicalPlayRecordViewModel) {
        return historicalPlayRecordViewModel.U();
    }

    public static final /* synthetic */ VideoDetailPlayDao w(HistoricalPlayRecordViewModel historicalPlayRecordViewModel) {
        return historicalPlayRecordViewModel.V();
    }

    public static final /* synthetic */ Object x(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, HistoricalPlayRecordBean historicalPlayRecordBean, Continuation continuation) {
        return historicalPlayRecordViewModel.Z(historicalPlayRecordBean, continuation);
    }

    private static final jj.a y() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).o1();
        } else {
            object = null;
        }
        return object;
    }

    private final List z(List arrayList, boolean bl) {
        Object[] objectArray;
        Object object;
        Object object2;
        int n8 = 16;
        int n9 = 1061158912;
        float f9 = 0.75f;
        int n10 = 1;
        Object object3 = new LinkedHashMap(n8, f9, n10 != 0);
        arrayList = ((Iterable)arrayList).iterator();
        while ((n8 = (int)(arrayList.hasNext() ? 1 : 0)) != 0) {
            object2 = (HistoricalPlayRecordBean)arrayList.next();
            object = ((HistoricalPlayRecordBean)object2).getOriginalFormatTime();
            n9 = object3.containsKey(object) ? 1 : 0;
            if (n9 != 0) {
                object = ((HistoricalPlayRecordBean)object2).getOriginalFormatTime();
                if ((object = (List)object3.get(object)) == null) continue;
                object.add(object2);
                continue;
            }
            object = ((HistoricalPlayRecordBean)object2).getOriginalFormatTime();
            if (object == null) {
                object = "";
            }
            objectArray = new HistoricalPlayRecordBean[n10];
            objectArray[0] = object2;
            object2 = CollectionsKt.q(objectArray);
            object3.put(object, object2);
        }
        arrayList = new ArrayList<Object>();
        object3 = object3.entrySet().iterator();
        object2 = "lastFormatTime";
        while ((n9 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
            boolean bl2;
            Object object4;
            Object object5;
            boolean bl3;
            object = (Map.Entry)object3.next();
            objectArray = null;
            if (bl && !(bl3 = TextUtils.equals((CharSequence)(object5 = ((HistoricalPlayRecordBean)((List)object.getValue()).get(0)).getFormatTime()), (CharSequence)object2))) {
                object2 = ((HistoricalPlayRecordBean)((List)object.getValue()).get(0)).getFormatTime();
                object4 = ((HistoricalPlayRecordBean)((List)object.getValue()).get(0)).getFormatTime();
                object5 = new HistoricalPlayRecordMultipleEntity(n10, null, (String)object4, null);
                arrayList.add(object5);
            }
            object5 = new ArrayList();
            object4 = ((Iterable)object.getValue()).iterator();
            while (bl2 = object4.hasNext()) {
                HistoricalPlayRecordBean historicalPlayRecordBean = (HistoricalPlayRecordBean)object4.next();
                String string2 = ((HistoricalPlayRecordBean)((List)object.getValue()).get(0)).getFormatTime();
                int n11 = 2;
                HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = new HistoricalPlayRecordMultipleEntity(n11, historicalPlayRecordBean, string2, null);
                object5.add(historicalPlayRecordMultipleEntity);
            }
            arrayList.addAll((Collection<Object>)object5);
        }
        return arrayList;
    }

    public final void B(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, Function0 function0) {
        Intrinsics.h(function0, "callback");
        n0 n02 = u0.a(this);
        HistoricalPlayRecordViewModel$delete$2 historicalPlayRecordViewModel$delete$2 = new HistoricalPlayRecordViewModel$delete$2(historicalPlayRecordMultipleEntity, this, function0, null);
        kotlinx.coroutines.i.d(n02, null, null, historicalPlayRecordViewModel$delete$2, 3, null);
    }

    public final void C(Function0 function0) {
        Intrinsics.h(function0, "callback");
        n0 n02 = u0.a(this);
        HistoricalPlayRecordViewModel$deleteAll$2 historicalPlayRecordViewModel$deleteAll$2 = new HistoricalPlayRecordViewModel$deleteAll$2(this, function0, null);
        kotlinx.coroutines.i.d(n02, null, null, historicalPlayRecordViewModel$deleteAll$2, 3, null);
    }

    public final androidx.lifecycle.b0 I() {
        return this.b;
    }

    public final androidx.lifecycle.b0 J() {
        return this.c;
    }

    public final int M() {
        return this.n;
    }

    public final void N() {
        n0 n02 = u0.a(this);
        kotlinx.coroutines.i0 i02 = y0.b();
        HistoricalPlayRecordViewModel$getOutsideLocalFileList$1 historicalPlayRecordViewModel$getOutsideLocalFileList$1 = new HistoricalPlayRecordViewModel$getOutsideLocalFileList$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, historicalPlayRecordViewModel$getOutsideLocalFileList$1, 2, null);
    }

    public final kotlinx.coroutines.flow.y0 P() {
        return (kotlinx.coroutines.flow.y0)this.f.getValue();
    }

    public final void S() {
        n0 n02 = u0.a(this);
        kotlinx.coroutines.i0 i02 = y0.b();
        HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1 historicalPlayRecordViewModel$getTransferReceivedVideoDataList$1 = new HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, historicalPlayRecordViewModel$getTransferReceivedVideoDataList$1, 2, null);
    }

    public final androidx.lifecycle.b0 T() {
        return (androidx.lifecycle.b0)this.d.getValue();
    }

    public final void W(boolean bl, boolean bl2) {
        n0 n02 = u0.a(this);
        kotlinx.coroutines.i0 i02 = y0.b();
        HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1 historicalPlayRecordViewModel$getVideoPlayHistoricalList$1 = new HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(bl2, this, bl, null);
        kotlinx.coroutines.i.d(n02, i02, null, historicalPlayRecordViewModel$getVideoPlayHistoricalList$1, 2, null);
    }

    public final void Y() {
        n0 n02 = u0.a(this);
        kotlinx.coroutines.i0 i02 = y0.b();
        HistoricalPlayRecordViewModel$loadVideoCover$1 historicalPlayRecordViewModel$loadVideoCover$1 = new HistoricalPlayRecordViewModel$loadVideoCover$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, historicalPlayRecordViewModel$loadVideoCover$1, 2, null);
    }

    public final void c0(HistoricalPlayRecordMultipleEntity object, FragmentActivity fragmentActivity, String string2) {
        int n8;
        int n9;
        if (object != null && (n9 = ((HistoricalPlayRecordMultipleEntity)object).getType()) != (n8 = 1) && (object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) != null) {
            n9 = ((HistoricalPlayRecordBean)object).getType();
            if (n9 != n8) {
                n8 = 2;
                if (n9 != n8 && n9 != (n8 = 3) && n9 != (n8 = 5)) {
                    n8 = 6;
                    if (n9 != n8) {
                        n8 = 7;
                        if (n9 == n8) {
                            object = ((HistoricalPlayRecordBean)object).getStreamVideo();
                            this.e0((VideoDetailPlayBean)object, fragmentActivity, string2);
                        }
                    } else {
                        this.f0((HistoricalPlayRecordBean)object, fragmentActivity, string2);
                    }
                } else {
                    this.g0((HistoricalPlayRecordBean)object, fragmentActivity, string2);
                }
            } else {
                this.d0((HistoricalPlayRecordBean)object, fragmentActivity);
            }
        }
    }

    public final void i0(int n8) {
        this.n = n8;
    }
}

