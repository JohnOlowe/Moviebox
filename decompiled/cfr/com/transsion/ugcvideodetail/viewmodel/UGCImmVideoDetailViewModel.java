/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.y;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchPlayInfoList$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetail$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoList$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoRecommentList$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$loadImmHistory$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$updateHistory$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.a;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import zg.c;

public final class UGCImmVideoDetailViewModel
extends UGCVideoDetailViewModel {
    public static final UGCImmVideoDetailViewModel$a d0;
    private String I;
    private String J;
    private final Lazy K;
    private final int L;
    private String M;
    private int N;
    private int O;
    private String P;
    private boolean Q;
    private boolean R;
    private float S;
    private final b0 T;
    private final b0 U;
    private final b0 V;
    private final b0 W;
    private final LiveData X;
    private final b0 Y;
    private final LiveData Z;
    private final b0 a0;
    private final b0 b0;
    private final LiveData c0;

    static {
        UGCImmVideoDetailViewModel$a uGCImmVideoDetailViewModel$a;
        d0 = uGCImmVideoDetailViewModel$a = new UGCImmVideoDetailViewModel$a(null);
    }

    public UGCImmVideoDetailViewModel() {
        int n8;
        Object object = new a();
        this.K = object = LazyKt.b((Function0)object);
        this.L = n8 = y.e();
        n8 = 1;
        this.Q = n8;
        this.R = n8;
        this.S = 1.0f;
        this.T = object = new b0();
        this.U = object = new b0();
        this.V = object = new b0();
        this.W = object = new b0();
        this.X = object;
        this.Y = object = new b0();
        this.Z = object;
        this.a0 = object = new b0();
        this.b0 = object = new b0();
        this.c0 = object;
    }

    public static final /* synthetic */ void A0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2) {
        uGCImmVideoDetailViewModel.M = string2;
    }

    public static final /* synthetic */ void B0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, int n8) {
        uGCImmVideoDetailViewModel.O = n8;
    }

    public static final /* synthetic */ void C0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, int n8) {
        uGCImmVideoDetailViewModel.N = n8;
    }

    public static final /* synthetic */ void D0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2) {
        uGCImmVideoDetailViewModel.I = string2;
    }

    private final rv.a F() {
        return (rv.a)this.K.getValue();
    }

    private final void F0(boolean bl, UGCVideoList uGCVideoList, int n8, boolean bl2, Pager pager) {
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$fetchPlayInfoList$1 uGCImmVideoDetailViewModel$fetchPlayInfoList$1 = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1(this, uGCVideoList, n8, bl, bl2, pager, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$fetchPlayInfoList$1, 3, null);
    }

    static /* synthetic */ void G0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, boolean bl, UGCVideoList uGCVideoList, int n8, boolean bl2, Pager pager, int n9, Object object) {
        int n10 = n9 & 4;
        if (n10 != 0) {
            n8 = -1;
        }
        int n11 = n8;
        n8 = n9 & 8;
        if (n8 != 0) {
            bl2 = true;
        }
        boolean bl3 = bl2;
        n8 = n9 & 0x10;
        if (n8 != 0) {
            pager = null;
        }
        uGCImmVideoDetailViewModel.F0(bl, uGCVideoList, n11, bl3, pager);
    }

    public static /* synthetic */ void Q0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, int n8, int n9, boolean bl, boolean bl2, int n10, Object object) {
        if ((n10 &= 0x10) != 0) {
            bl2 = false;
        }
        uGCImmVideoDetailViewModel.P0(string2, n8, n9, bl, bl2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object a1(UGCVideo var1_1, UGCVideoPlayInfo var2_2, Continuation var3_3) {
        block26: {
            block25: {
                var4_6 = 1;
                var5_7 = var3_3 instanceof UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1;
                if (!var5_7) ** GOTO lbl-1000
                var6_8 = var3_3;
                var6_8 = (UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1)var3_3;
                var7_9 = var6_8.label;
                var8_10 = -1 << -1;
                var9_11 = var7_9 & var8_10;
                if (var9_11 != 0) {
                    var6_8.label = var7_9 -= var8_10;
                } else lbl-1000:
                // 2 sources

                {
                    var6_8 = new UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1(this, (Continuation)var3_3);
                }
                var3_3 = var6_8.result;
                var10_12 = IntrinsicsKt.f();
                var8_10 = var6_8.label;
                if (var8_10 != 0) {
                    if (var8_10 != var4_6) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var11_13 = var6_8.I$0;
                    var2_2 = (UGCImmVideo)var6_8.L$0;
                    try {
                        ResultKt.b(var3_3);
                    }
                    catch (Throwable var3_4) {
                        break block25;
                    }
                }
                ResultKt.b(var3_3);
                var12_15 = lg.a.a;
                var13_16 = 0;
                var3_3 = null;
                if (var1_1 != null) {
                    var14_14 = var1_1.getUgcVideoId();
                } else {
                    var9_11 = 0;
                    var14_14 = null;
                }
                if (var1_1 != null) {
                    var15_17 = var1_1.videoUGCPosition();
                    var16_18 = Boxing.d(var15_17);
                } else {
                    var15_17 = 0;
                    var16_18 = null;
                }
                var17_19 = new StringBuilder();
                var18_20 = "onFirstVideoDetailSuccess id:";
                var17_19.append(var18_20);
                var17_19.append((String)var14_14);
                var17_19.append(", position:");
                var17_19.append(var16_18);
                var14_14 = var17_19.toString();
                var16_18 = new String[]{var14_14};
                var19_21 = 4;
                var14_14 = "UGCImmVideoDetailViewModel";
                var17_19 = null;
                a$a.r((a$a)var12_15, (String)var14_14, (String[])var16_18, false, var19_21, null);
                var8_10 = var1_1 != null && (var12_15 = var1_1.getBelongToCollection()) != null && (var12_15 = var12_15.getPosition()) != null ? var12_15.intValue() : -1;
                var14_14 = new UGCImmVideo((UGCVideo)var1_1, (UGCVideoPlayInfo)var2_2);
                if (var2_2 != null) {
                    var20_22 = var2_2.getDownloadStatus();
                } else {
                    var20_22 = 0;
                    var2_2 = null;
                }
                var14_14.setDownloadStatus(var20_22);
                if (var1_1 != null && (var2_2 = var1_1.getBelongToCollection()) != null) {
                    var3_3 = var2_2.getCollectionId();
                }
                if (var3_3 != null && (var20_22 = var3_3.length()) != 0) {
                    var20_22 = 0;
                    var2_2 = null;
                } else {
                    var20_22 = var4_6;
                }
                var14_14.setCollectionList((boolean)(var20_22 ^= var4_6));
                var2_2 = this.b0;
                var2_2.q(var14_14);
                if (var1_1 != null && (var2_2 = var1_1.getBelongToCollection()) != null && (var2_2 = var2_2.getCollectionId()) != null) {
                    var3_3 = var1_1.getBelongToCollection();
                    if (var3_3 != null && (var3_3 = var3_3.getVideoNum()) != null) {
                        var13_16 = var3_3.intValue();
                    } else {
                        var13_16 = 0;
                        var3_3 = null;
                    }
                    if (var13_16 <= var4_6) {
                        var3_3 = this.W;
                        var16_18 = var1_1.getBelongToCollection();
                        var15_17 = var16_18 != null && (var16_18 = var16_18.getVideoNum()) != null ? var16_18.intValue() : var4_6;
                        var16_18 = Boxing.d(var15_17);
                        var16_18 = TuplesKt.a(var2_2, var16_18);
                        var17_19 = new Pair[var4_6];
                        var17_19[0] = var16_18;
                        var16_18 = MapsKt.m(var17_19);
                        var3_3.q(var16_18);
                    }
                    try {
                        var3_3 = Result.Companion;
                        var3_3 = this.z();
                        var1_1 = var1_1.getUgcVideoId();
                        Intrinsics.e(var1_1);
                        var1_1 = new String[]{var1_1};
                        var1_1 = CollectionsKt.q(var1_1);
                        var6_8.L$0 = var14_14;
                        var6_8.I$0 = var8_10;
                        var6_8.label = var4_6;
                        var1_1 = var3_3.a((String)var2_2, (List)var1_1, (Continuation)var6_8);
                        if (var1_1 == var10_12) {
                            return var10_12;
                        }
                        var11_13 = var8_10;
                        var2_2 = var14_14;
                    }
                    catch (Throwable var3_5) {
                        var11_13 = var8_10;
                        var2_2 = var14_14;
                        break block25;
                    }
                }
                break block26;
                {
                    var3_3 = Unit.a;
                    var3_3 = Result.constructor-impl(var3_3);
                }
lbl116:
                // 2 sources

                while (true) {
                    var8_10 = var11_13;
                    var14_14 = var2_2;
                    Result.box-impl(var3_3);
                    break block26;
                    break;
                }
            }
            var6_8 = Result.Companion;
            var3_3 = Result.constructor-impl(ResultKt.a((Throwable)var3_3));
            ** while (true)
        }
        if ((var11_13 = (int)var14_14.isCollectionList()) != 0 && var8_10 > 0) {
            var1_1 = new UGCImmVideo[var4_6];
            var1_1[0] = var14_14;
            var1_1 = CollectionsKt.q(var1_1);
            this.E0((List)var1_1, (boolean)var4_6);
        }
        return Unit.a;
    }

    public static /* synthetic */ rv.a o0() {
        return UGCImmVideoDetailViewModel.x();
    }

    public static final /* synthetic */ void p0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, boolean bl, UGCVideoList uGCVideoList, int n8, boolean bl2, Pager pager) {
        uGCImmVideoDetailViewModel.F0(bl, uGCVideoList, n8, bl2, pager);
    }

    public static final /* synthetic */ Object q0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        return uGCImmVideoDetailViewModel.y(string2, continuation);
    }

    public static final /* synthetic */ int r0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.O;
    }

    public static final /* synthetic */ int s0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.N;
    }

    public static final /* synthetic */ rv.a t0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.F();
    }

    public static final /* synthetic */ String u0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.I;
    }

    public static final /* synthetic */ int v0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.L;
    }

    public static final /* synthetic */ b0 w0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.b0;
    }

    private static final rv.a x() {
        return (rv.a)c.e.a().h(rv.a.class);
    }

    public static final /* synthetic */ b0 x0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.W;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object y(String var1_1, Continuation var2_2) {
        block17: {
            block18: {
                block19: {
                    var3_3 = var1_1;
                    var4_5 = var2_2;
                    var5_6 = var2_2 instanceof UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1;
                    if (var5_6 == 0) ** GOTO lbl-1000
                    var6_7 = var2_2;
                    var6_7 = (UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1)var2_2;
                    var7_8 = var6_7.label;
                    var8_9 = -1 << -1;
                    var9_10 = var7_8 & var8_9;
                    if (var9_10 != 0) {
                        var6_7.label = var7_8 -= var8_9;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var6_7 = new UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1(this, (Continuation)var4_5);
                    }
                    var10_11 = var6_7;
                    var4_5 = var6_7.result;
                    var6_7 = IntrinsicsKt.f();
                    var8_9 = var10_11.label;
                    var11_12 = null;
                    var9_10 = 2;
                    var12_13 = 1;
                    if (var8_9 == 0) break block18;
                    if (var8_9 == var12_13) break block19;
                    if (var8_9 != var9_10) {
                        var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var3_3;
                    }
                    var3_3 = (DownloadBean)var10_11.L$0;
                    try {
                        ResultKt.b(var4_5);
                        ** GOTO lbl-1000
                    }
                    catch (Throwable var3_4) {
                        break block17;
                    }
                }
                var3_3 = (String)var10_11.L$0;
                {
                    ResultKt.b(var4_5);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var4_5);
            {
                var4_5 = DownloadEsHelper.m;
                var4_5 = var4_5.a();
                var10_11.L$0 = var3_3;
                var10_11.label = var12_13;
                var4_5 = var4_5.R((String)var3_3, var10_11);
                if (var4_5 != var6_7) ** GOTO lbl-1000
                return var6_7;
            }
lbl-1000:
            // 2 sources

            {
                var4_5 = (DownloadBean)var4_5;
                var13_14 = this.F();
                var10_11.L$0 = var4_5;
                var10_11.label = var9_10;
                var12_13 = 0;
                var14_15 = null;
                var15_16 = 2;
                var16_17 = var3_3;
                var3_3 = rv.a$a.i((rv.a)var13_14, (String)var3_3, null, var10_11, var15_16, null);
                if (var3_3 == var6_7) {
                    return var6_7;
                }
                var17_18 = var4_5;
                var4_5 = var3_3;
                var3_3 = var17_18;
            }
lbl-1000:
            // 2 sources

            {
                var4_5 = (BaseDto)var4_5;
                var6_7 = var4_5.getData();
                var6_7 = (UGCVideoPlayInfo)var6_7;
                if (var6_7 != null) {
                    if (var3_3 != null) {
                        var8_9 = var3_3.getStatus();
                    } else {
                        var8_9 = 0;
                        var13_14 = null;
                    }
                    var6_7.setDownloadStatus(var8_9);
                }
                if (var3_3 != null && (var6_7 = var3_3.getPath()) != null && (var5_6 = var6_7.length()) != 0 && (var5_6 = var3_3.getStatus()) == (var8_9 = 5)) {
                    var6_7 = var4_5.getData();
                    if ((var6_7 = (UGCVideoPlayInfo)var6_7) != null) {
                        var18_19 = "Mp4";
                        var16_17 = var3_3.getResourceId();
                        var14_15 = "";
                        var19_20 = var16_17 == null ? var14_15 : var16_17;
                        var16_17 = var3_3.getPath();
                        var20_21 = var16_17 == null ? var14_15 : var16_17;
                        var9_10 = var3_3.getResolution();
                        var21_22 = String.valueOf(var9_10);
                        var16_17 = var3_3.getSize();
                        var22_23 = String.valueOf(var16_17);
                        var16_17 = var3_3.getDuration();
                        var23_24 = String.valueOf(var16_17);
                        var24_25 = "";
                        var25_26 = "";
                        if ((var3_3 = var3_3.getSubtitleIdType()) == null) {
                            var3_3 = "ResourceId";
                        }
                        var13_14 = new UGCVideoPlayStream(var18_19, (String)var19_20, (String)var20_21, var21_22, var22_23, var23_24, var24_25, var25_26, (String)var3_3);
                        var3_3 = CollectionsKt.e(var13_14);
                        var6_7.setResources((List)var3_3);
                    }
                }
                if (!(var26_27 = Intrinsics.c(var3_3 = var4_5.getCode(), var6_7 = "0"))) {
                    return var11_12;
                }
                var3_3 = var4_5.getData();
                return var3_3 = (UGCVideoPlayInfo)var3_3;
            }
        }
        var13_14 = lg.a.a;
        var4_5 = new StringBuilder();
        var6_7 = "fetchVideoPlayInfoInternal error:";
        var4_5.append((String)var6_7);
        var4_5.append(var3_4);
        var14_15 = var4_5.toString();
        var15_16 = 4;
        var16_17 = "UGCImmVideoDetailViewModel";
        var10_11 = null;
        a$a.l((a$a)var13_14, (String)var16_17, var14_15, false, var15_16, null);
        return var11_12;
    }

    public static final /* synthetic */ b0 y0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel) {
        return uGCImmVideoDetailViewModel.Y;
    }

    public static final /* synthetic */ Object z0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, UGCVideo uGCVideo, UGCVideoPlayInfo uGCVideoPlayInfo, Continuation continuation) {
        return uGCImmVideoDetailViewModel.a1(uGCVideo, uGCVideoPlayInfo, continuation);
    }

    public final void E0(List object, boolean bl) {
        boolean bl2;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl2 = object2.isEmpty())) {
            Object object3;
            Serializable serializable;
            boolean bl3;
            object2 = (List)this.a0.f();
            if (object2 == null) {
                object2 = new ArrayList();
            }
            LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
            object2 = ((Iterable)object2).iterator();
            while (bl3 = object2.hasNext()) {
                serializable = (UGCImmVideo)object2.next();
                Object object4 = ((UGCImmVideo)serializable).getUgcVideo();
                if (object4 == null || (object4 = ((UGCVideo)object4).getUgcVideoId()) == null) continue;
                linkedHashMap.put(object4, serializable);
            }
            if (bl) {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    object3 = (UGCImmVideo)object.next();
                    object2 = ((UGCImmVideo)object3).getUgcVideo();
                    if (object2 == null || (object2 = ((UGCVideo)object2).getUgcVideoId()) == null) continue;
                    linkedHashMap.put(object2, object3);
                }
            } else {
                object = ((Iterable)CollectionsKt.U((List)object)).iterator();
                while (bl = object.hasNext()) {
                    object3 = (UGCImmVideo)object.next();
                    object2 = ((UGCImmVideo)object3).getUgcVideo();
                    if (object2 == null || (object2 = ((UGCVideo)object2).getUgcVideoId()) == null || (bl3 = ((AbstractMap)linkedHashMap).containsKey(object2))) continue;
                    serializable = new LinkedHashMap();
                    serializable.put(object2, object3);
                    ((AbstractMap)((Object)serializable)).putAll(linkedHashMap);
                    linkedHashMap.clear();
                    ((AbstractMap)linkedHashMap).putAll((Map<Object, Object>)((Object)serializable));
                }
            }
            object = this.a0;
            object3 = linkedHashMap.values();
            object2 = "<get-values>(...)";
            Intrinsics.g(object3, (String)object2);
            object3 = CollectionsKt.U0((Collection)object3);
            ((b0)object).q(object3);
        }
    }

    public final b0 H0() {
        return this.a0;
    }

    public final LiveData I0() {
        return this.c0;
    }

    public final void J0(String string2, String string3) {
        Intrinsics.h(string2, "ugcVideoId");
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getFirstVideoDetail--getFirstVideoDetail id:");
        charSequence.append(string2);
        charSequence.append(",collectionId:");
        charSequence.append(string3);
        charSequence = charSequence.toString();
        String[] stringArray = new String[]{charSequence};
        a$a.r(a$a, "UGCImmVideoDetailViewModel", stringArray, false, 4, null);
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$getFirstVideoDetail$1 uGCImmVideoDetailViewModel$getFirstVideoDetail$1 = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1(this, string2, string3, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$getFirstVideoDetail$1, 3, null);
    }

    public final void K0(String string2) {
        Intrinsics.h(string2, "subjectId");
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getFirstVideoDetailBySubject id:");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        String[] stringArray = new String[]{charSequence};
        a$a.r(a$a, "UGCImmVideoDetailViewModel", stringArray, false, 4, null);
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1 uGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1 = new UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(this, string2, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1, 3, null);
    }

    public final b0 L0() {
        return this.U;
    }

    public final b0 M0() {
        return this.V;
    }

    public final LiveData N0() {
        return this.X;
    }

    public final b0 O0() {
        return this.T;
    }

    public final void P0(String string2, int n8, int n9, boolean bl, boolean bl2) {
        Intrinsics.h(string2, "collectionId");
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$getImmVideoList$1 uGCImmVideoDetailViewModel$getImmVideoList$1 = new UGCImmVideoDetailViewModel$getImmVideoList$1(this, string2, n8, n9, bl, bl2, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$getImmVideoList$1, 3, null);
    }

    public final LiveData R0() {
        return this.Z;
    }

    public final void S0(boolean bl, String string2) {
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$getImmVideoRecommentList$1 uGCImmVideoDetailViewModel$getImmVideoRecommentList$1 = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1(bl, this, string2, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$getImmVideoRecommentList$1, 3, null);
    }

    public final void T0(String string2, String string3) {
        Intrinsics.h(string2, "ugcVideoId");
        a$a a$a = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("getLocalDataWithoutNet id:");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(",collectionId:");
        ((StringBuilder)object).append(string3);
        object = ((StringBuilder)object).toString();
        Object object2 = new String[]{object};
        a$a.r(a$a, "UGCImmVideoDetailViewModel", object2, false, 4, null);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = string2;
        object = u0.a(this);
        object2 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1(string3, this, string2, ref$ObjectRef, null);
        i.d((n0)object, null, null, (Function2)object2, 3, null);
    }

    public final boolean U0() {
        return this.Q;
    }

    public final String V0() {
        return this.J;
    }

    public final String W0() {
        return this.P;
    }

    public final float X0() {
        return this.S;
    }

    public final boolean Y0() {
        return this.R;
    }

    public final void Z0(String string2, boolean bl) {
        Intrinsics.h(string2, "ugcVideoId");
        n0 n02 = u0.a(this);
        UGCImmVideoDetailViewModel$loadImmHistory$1 uGCImmVideoDetailViewModel$loadImmHistory$1 = new UGCImmVideoDetailViewModel$loadImmHistory$1(this, string2, bl, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$loadImmHistory$1, 3, null);
    }

    public final void b1(boolean bl) {
        this.R = bl;
    }

    public final void c1(boolean bl) {
        this.Q = bl;
    }

    public final void d1(String string2) {
        this.P = string2;
    }

    public final void e1(float f9) {
        this.S = f9;
    }

    public final void f1(UGCImmVideo uGCImmVideo, long l8, long l9) {
        n0 n02 = o0.a(y0.b());
        UGCImmVideoDetailViewModel$updateHistory$1 uGCImmVideoDetailViewModel$updateHistory$1 = new UGCImmVideoDetailViewModel$updateHistory$1(uGCImmVideo, l9, l8, this, null);
        i.d(n02, null, null, uGCImmVideoDetailViewModel$updateHistory$1, 3, null);
    }
}

