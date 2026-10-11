/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import aq.h;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.FeedsLayoutType;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.viewmodel.TrendingUGCViewModel$a;
import com.transsion.home.viewmodel.TrendingUGCViewModel$fetchGroupInfo$1;
import com.transsion.home.viewmodel.TrendingUGCViewModel$handlerOperateData$$inlined$sortedBy$1;
import com.transsion.home.viewmodel.TrendingUGCViewModel$requestFeedsList$1;
import com.transsion.home.viewmodel.TrendingUGCViewModel$requestOperateData$1;
import com.transsion.home.viewmodel.TrendingUGCViewModel$requestOperateData$2;
import com.transsion.home.viewmodel.o;
import com.transsion.home.viewmodel.p;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
import com.transsion.home.viewmodel.q;
import com.transsion.home.viewmodel.r;
import com.transsion.home.viewmodel.s;
import com.transsion.home.viewmodel.t;
import com.transsion.home.viewmodel.u;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import ol.e;
import wj.a;
import wj.b;
import zg.c;

public final class TrendingUGCViewModel
extends androidx.lifecycle.b {
    public static final TrendingUGCViewModel$a l;
    public static final int m;
    private static TrendingUGCViewModel n;
    private String b;
    private int c;
    private boolean d;
    private List e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;

    static {
        TrendingUGCViewModel$a trendingUGCViewModel$a;
        l = trendingUGCViewModel$a = new TrendingUGCViewModel$a(null);
        m = 8;
    }

    public TrendingUGCViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = "1";
        this.c = 14;
        object = new o();
        this.f = object = LazyKt.b((Function0)object);
        object = new p();
        this.g = object = LazyKt.b((Function0)object);
        object = new q();
        this.h = object = LazyKt.b((Function0)object);
        object = new r();
        this.i = object = LazyKt.b((Function0)object);
        object = new s();
        this.j = object = LazyKt.b((Function0)object);
        object = new t();
        this.k = object = LazyKt.b((Function0)object);
    }

    private final e C() {
        return (e)this.i.getValue();
    }

    /*
     * Unable to fully structure code
     */
    private final void F(MainOperateData var1_1) {
        block51: {
            block50: {
                var2_2 = var1_1;
                if (var1_1 != null && (var3_3 = var1_1.getItems()) != null) break block50;
                var4_4 = this;
                break block51;
            }
            var4_5 = var1_1.getItems();
            var5_6 = 0;
            var6_7 = null;
            if (var4_5 == null) ** GOTO lbl-1000
            var4_5 = (Iterable)var4_5;
            var7_8 = new TrendingUGCViewModel$handlerOperateData$$inlined$sortedBy$1();
            if ((var4_5 = CollectionsKt.I0((Iterable)var4_5, (Comparator)var7_8)) != null) {
                var4_5 = CollectionsKt.U0((Collection)var4_5);
            } else lbl-1000:
            // 2 sources

            {
                var8_9 = false;
                var4_5 = null;
            }
            var2_2.setItems((List)var4_5);
            var4_5 = new ArrayList();
            var7_8 = var3_3;
            var7_8 = ((Iterable)var3_3).iterator();
            while ((var9_10 = var7_8.hasNext()) != 0) {
                var10_11 = (OperateItem)var7_8.next();
                var11_12 = var10_11.getType();
                var13_14 = Intrinsics.c(var11_12, var12_13 = PostItemType.SPORT_LIVE.getValue());
                if (var13_14 != 0) {
                    var14_15 = var10_11.getLiveList();
                    if (var14_15 != null) {
                        var14_15 = (Iterable)var14_15;
                        var11_12 = new ArrayList();
                        var14_15 = var14_15.iterator();
                        while ((var15_16 = (int)var14_15.hasNext()) != 0) {
                            var12_13 = var14_15.next();
                            var16_17 = var12_13;
                            var16_17 = ((LiveListItem)var12_13).getStatus();
                            var18_19 = Intrinsics.c(var16_17, var17_18 = "MatchEnded");
                            if (var18_19) continue;
                            var11_12.add(var12_13);
                        }
                    } else {
                        var13_14 = 0;
                        var11_12 = null;
                    }
                    if (var11_12 == null || (var19_20 = var11_12.isEmpty()) != 0) {
                        continue;
                    }
                } else {
                    var11_12 = var10_11.getType();
                    var12_13 = PostItemType.UGC_MOVIE_RANK.getValue();
                    var13_14 = Intrinsics.c(var11_12, var12_13);
                    var15_16 = 3;
                    if (var13_14 != 0) {
                        var11_12 = var10_11.getContentList();
                        if (var11_12 != null) {
                            var19_20 = var11_12.size();
                        } else {
                            var19_20 = 0;
                            var14_15 = null;
                        }
                        if (var19_20 < var15_16) {
                            continue;
                        }
                    } else {
                        var11_12 = var10_11.getType();
                        var13_14 = Intrinsics.c(var11_12, var16_17 = PostItemType.CUSTOM_DATA.getValue());
                        if (var13_14 != 0) {
                            var11_12 = var10_11.getBanner();
                            if (var11_12 != null && (var11_12 = var11_12.getBanners()) != null) {
                                var19_20 = var11_12.size();
                            } else {
                                var19_20 = 0;
                                var14_15 = null;
                            }
                            if (var19_20 < var15_16) {
                                continue;
                            }
                        } else {
                            var11_12 = var10_11.getType();
                            var13_14 = Intrinsics.c(var11_12, var12_13 = PostItemType.UGC_BANNER.getValue());
                            if (var13_14 != 0) {
                                var11_12 = var10_11.getBanner();
                                if (var11_12 != null && (var11_12 = var11_12.getBanners()) != null) {
                                    var19_20 = var11_12.size();
                                } else {
                                    var19_20 = 0;
                                    var14_15 = null;
                                }
                                if (var19_20 == 0) continue;
                            }
                        }
                    }
                }
                var4_5.add(var10_11);
            }
            var6_7 = var1_1.getGroupPos();
            if (var6_7 != null) {
                var5_6 = var6_7.intValue();
            } else {
                var5_6 = 0;
                var6_7 = null;
            }
            var20_21 = 1;
            if (var5_6 > 0) {
                aq.h.a.m((boolean)var20_21);
                var6_7 = var1_1.getGroupPos();
                if (var6_7 != null) {
                    var5_6 = var6_7.intValue();
                } else {
                    var5_6 = 0;
                    var6_7 = null;
                }
                var21_22 = var3_3.size();
                if (var5_6 >= var21_22) {
                    var11_12 = var3_3;
                    var6_7 = PostItemType.ROOM;
                    var16_17 = var6_7.getValue();
                    var22_23 = 2147483629;
                    var23_24 = 0;
                    var15_16 = 0;
                    var12_13 = null;
                    var17_18 = null;
                    var24_25 = "TrendingRoom";
                    var25_26 = null;
                    var26_27 = null;
                    var27_28 = 0;
                    var28_29 = 0;
                    var3_3 = new Iterator<T>(null, var16_17, null, null, var24_25, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var22_23, null);
                    var4_5.add(var3_3);
                } else {
                    var29_30 = var3_3;
                    var10_11 = PostItemType.ROOM;
                    var30_31 = var10_11.getValue();
                    var31_32 = 2147483629;
                    var32_33 = 0;
                    var33_34 = "TrendingRoom";
                    var3_3 = new Iterator<T>(null, var30_31, null, null, var33_34, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var31_32, null);
                    var4_5.add(var5_6, var3_3);
                }
            }
            var3_3 = new Iterator<T>();
            var4_5 = var4_5.iterator();
            while ((var5_6 = (int)var4_5.hasNext()) != 0) {
                block52: {
                    block53: {
                        var6_7 = (OperateItem)var4_5.next();
                        var10_11 = var6_7.getType();
                        var9_10 = Intrinsics.c(var10_11, var12_13 = (var11_12 = PostItemType.UGC_SUBJECT_LIST).getValue());
                        if (var9_10 == 0 || (var9_10 = Intrinsics.c(var10_11 = var6_7.getStyleTemplate(), var12_13 = "UGC_VIDEO_PORTRAIT_LINES")) == 0) break block52;
                        var10_11 = var6_7.getContentList();
                        if (var10_11 != null) {
                            var9_10 = var10_11.size();
                        } else {
                            var9_10 = 0;
                            var10_11 = null;
                        }
                        if ((var9_10 %= 2) == 0) {
                            var9_10 = var20_21;
                        } else {
                            var9_10 = 0;
                            var10_11 = null;
                        }
                        var11_12 = var6_7.getTitle();
                        if (var11_12 != null && (var13_14 = var11_12.length()) != 0) {
                            var13_14 = 0;
                            var11_12 = null;
                        } else {
                            var13_14 = var20_21;
                        }
                        if (var13_14 == 0) {
                            var17_18 = PostItemType.FEEDS_TITLE.getValue();
                            var16_17 = var6_7.getTitle();
                            var24_25 = var6_7.getDeepLink();
                            var12_13 = var11_12;
                            var23_24 = 0x7FFFFFF4;
                            var29_30 = null;
                            var25_26 = null;
                            var26_27 = null;
                            var27_28 = 0;
                            var28_29 = 0;
                            var22_23 = 0;
                            var11_12 = new OperateItem(var16_17, var17_18, null, var24_25, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var23_24, null);
                            var3_3.add((Object)var11_12);
                        }
                        if ((var11_12 = var6_7.getContentList()) == null) break block53;
                        var29_30 = ((Iterable)var11_12).iterator();
                        var13_14 = 0;
                        var11_12 = null;
                        while ((var15_16 = (int)var29_30.hasNext()) != 0) {
                            block55: {
                                block56: {
                                    block54: {
                                        var12_13 = var29_30.next();
                                        var32_33 = var13_14 + 1;
                                        if (var13_14 < 0) {
                                            CollectionsKt.u();
                                        }
                                        var12_13 = (UGCContent)var12_13;
                                        if (var13_14 != 0) break block54;
                                        var11_12 = var25_26;
                                        var16_17 = PostItemType.TRENDING_FEES_BIG.getValue();
                                        var26_27 = var12_13.getVideo();
                                        var22_23 = 1877999613;
                                        var23_24 = 0;
                                        var15_16 = 0;
                                        var12_13 = null;
                                        var17_18 = null;
                                        var24_25 = null;
                                        var14_15 = var25_26;
                                        var25_26 = null;
                                        var28_29 = 0;
                                        var11_12 = new OperateItem(null, var16_17, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var26_27, null, null, null, null, null, null, null, (OperateItem)var6_7, null, null, var22_23, null);
                                        var3_3.add((Object)var11_12);
                                        break block55;
                                    }
                                    if (var9_10 == 0) break block56;
                                    var14_15 = var6_7.getContentList();
                                    if (var14_15 != null && var13_14 == (var19_20 = var14_15.size() - var20_21)) {
                                        var19_20 = var20_21;
                                    } else {
                                        var19_20 = 0;
                                        var14_15 = null;
                                    }
                                    if (var19_20 != 0) break block55;
                                }
                                var11_12 = var14_15;
                                var16_17 = PostItemType.TRENDING_FEES_GRID.getValue();
                                var26_27 = var12_13.getVideo();
                                var22_23 = 1877999613;
                                var23_24 = 0;
                                var15_16 = 0;
                                var12_13 = null;
                                var17_18 = null;
                                var24_25 = null;
                                var25_26 = null;
                                var28_29 = 0;
                                var14_15 = new OperateItem(null, var16_17, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var26_27, null, null, null, null, null, null, null, (OperateItem)var6_7, null, null, var22_23, null);
                                var3_3.add((Object)var14_15);
                            }
                            var13_14 = var32_33;
                        }
                    }
                    var10_11 = PostItemType.TRENDING_MARGIN;
                    var33_34 = var10_11.getValue();
                    var34_35 = 0x7FFFFFFD;
                    var31_32 = 0;
                    var6_7 = new OperateItem(null, var33_34, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var34_35, null);
                    var3_3.add((Object)var6_7);
                    continue;
                }
                var10_11 = var6_7.getType();
                var9_10 = Intrinsics.c(var10_11, var14_15 = var11_12.getValue());
                if (var9_10 != 0 && (var9_10 = (int)Intrinsics.c(var10_11 = var6_7.getStyleTemplate(), var14_15 = "UGC_VIDEO_SHORT_TV")) != 0) {
                    var10_11 = PostItemType.UGC_PORTRAIT_GRID.getValue();
                    var6_7.setType((String)var10_11);
                }
                var3_3.add(var6_7);
            }
            var4_5 = this.y().f();
            if (var4_5 == null && !(var8_9 = (var4_5 = nh.m.a).e())) {
                var4_5 = this;
                var5_6 = this.x((List)var3_3);
                if (var5_6 >= 0 && var5_6 < (var20_21 = var3_3.size())) {
                    var10_11 = var7_8;
                    var11_12 = PostItemType.NO_NETWORK.getValue();
                    var28_29 = 0x7FFFFFFD;
                    var19_20 = 0;
                    var14_15 = null;
                    var15_16 = 0;
                    var12_13 = null;
                    var18_19 = false;
                    var16_17 = null;
                    var17_18 = null;
                    var24_25 = null;
                    var25_26 = null;
                    var26_27 = null;
                    var27_28 = 0;
                    var7_8 = new OperateItem(null, (String)var11_12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var28_29, null);
                    var3_3.add(var5_6, (Object)var7_8);
                }
            } else {
                var4_5 = this;
            }
            if ((var6_7 = var1_1.getTrendingTitle()) != null) {
                var14_15 = PostItemType.FEEDS_TITLE.getValue();
                var10_11 = var1_1.getTrendingTitle();
                var7_8 = var6_7;
                var27_28 = 0x7FFFFFFC;
                var28_29 = 0;
                var13_14 = 0;
                var11_12 = null;
                var15_16 = 0;
                var12_13 = null;
                var18_19 = false;
                var16_17 = null;
                var17_18 = null;
                var24_25 = null;
                var25_26 = null;
                var26_27 = null;
                var6_7 = new OperateItem((String)var10_11, (String)var14_15, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var27_28, null);
                var3_3.add((Object)var6_7);
            }
            var2_2.setItems((List)var3_3);
        }
    }

    private static final b0 G() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 H() {
        b0 b02 = new b0();
        return b02;
    }

    private final void K() {
        TrendingUGCViewModel$requestOperateData$1 trendingUGCViewModel$requestOperateData$1 = new TrendingUGCViewModel$requestOperateData$1(this, null);
        TrendingUGCViewModel$requestOperateData$2 trendingUGCViewModel$requestOperateData$2 = new TrendingUGCViewModel$requestOperateData$2(this, null);
        LaunchWithErrorHandlerKt.b(this, trendingUGCViewModel$requestOperateData$1, trendingUGCViewModel$requestOperateData$2);
    }

    private static final b0 L() {
        b0 b02 = new b0();
        return b02;
    }

    private final void M(MainOperateData object) {
        Object object2;
        if (object != null && (object2 = ((MainOperateData)object).getItems()) != null) {
            object2 = (Collection)object2;
            boolean bl = object2.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                object2 = new Gson();
                object2 = ((Gson)object2).toJson(object);
                Object object3 = com.transsion.baselib.report.launch.b.a;
                MMKV mMKV = ((com.transsion.baselib.report.launch.b)object3).b();
                String string2 = "trending_operating_version";
                object = ((MainOperateData)object).getVersion();
                mMKV.putString(string2, (String)object);
                object = ((com.transsion.baselib.report.launch.b)object3).b();
                object3 = "trending_operating_data";
                ((MMKV)object).putString((String)object3, (String)object2);
            }
        }
    }

    private static final e O() {
        return (e)zg.c.e.a().h(e.class);
    }

    private static final b0 P() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ b0 c() {
        return TrendingUGCViewModel.G();
    }

    public static /* synthetic */ b0 d() {
        return TrendingUGCViewModel.P();
    }

    public static /* synthetic */ b0 e() {
        return TrendingUGCViewModel.H();
    }

    public static /* synthetic */ Unit f(TrendingUGCViewModel trendingUGCViewModel) {
        return TrendingUGCViewModel.v(trendingUGCViewModel);
    }

    public static /* synthetic */ b0 g() {
        return TrendingUGCViewModel.L();
    }

    public static /* synthetic */ PreloadTrendingBuiltInHelper h() {
        return TrendingUGCViewModel.s();
    }

    public static /* synthetic */ e i() {
        return TrendingUGCViewModel.O();
    }

    public static final /* synthetic */ List j(TrendingUGCViewModel trendingUGCViewModel, List list2) {
        return trendingUGCViewModel.t(list2);
    }

    public static final /* synthetic */ TrendingUGCViewModel k() {
        return n;
    }

    public static final /* synthetic */ e l(TrendingUGCViewModel trendingUGCViewModel) {
        return trendingUGCViewModel.C();
    }

    public static final /* synthetic */ void m(TrendingUGCViewModel trendingUGCViewModel, MainOperateData mainOperateData) {
        trendingUGCViewModel.F(mainOperateData);
    }

    public static final /* synthetic */ void n(TrendingUGCViewModel trendingUGCViewModel, MainOperateData mainOperateData) {
        trendingUGCViewModel.M(mainOperateData);
    }

    public static final /* synthetic */ void o(TrendingUGCViewModel trendingUGCViewModel) {
        n = trendingUGCViewModel;
    }

    public static final /* synthetic */ void p(TrendingUGCViewModel trendingUGCViewModel, boolean bl) {
        trendingUGCViewModel.d = bl;
    }

    public static final /* synthetic */ void q(TrendingUGCViewModel trendingUGCViewModel, int n8) {
        trendingUGCViewModel.c = n8;
    }

    public static final /* synthetic */ void r(TrendingUGCViewModel trendingUGCViewModel, String string2) {
        trendingUGCViewModel.b = string2;
    }

    private static final PreloadTrendingBuiltInHelper s() {
        PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper = new PreloadTrendingBuiltInHelper();
        return preloadTrendingBuiltInHelper;
    }

    private final List t(List list2) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Iterator iterator = list2.iterator();
        while (bl = iterator.hasNext()) {
            int n8;
            String string2;
            boolean bl2;
            Parcelable parcelable = (TrendingRespItem)iterator.next();
            Object object = ((TrendingRespItem)parcelable).getContent();
            UGCVideo uGCVideo = null;
            if (object != null) {
                object = ((UGCContent)object).getVideo();
            } else {
                bl2 = false;
                object = null;
            }
            if (object == null) continue;
            object = ((TrendingRespItem)parcelable).getDisplayMeta();
            if (object != null) {
                object = ((DisplayMeta)object).getLayoutType();
            } else {
                bl2 = false;
                object = null;
            }
            Object object2 = FeedsLayoutType.FULL.getValue();
            bl2 = Intrinsics.c(object, object2);
            if (bl2) {
                object2 = PostItemType.TRENDING_FEES_BIG;
                string2 = ((PostItemType)((Object)object2)).getValue();
                if ((parcelable = ((TrendingRespItem)parcelable).getContent()) != null) {
                    uGCVideo = ((UGCContent)parcelable).getVideo();
                }
                n8 = 2146435069;
                object2 = object;
                object = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, uGCVideo, null, null, null, null, null, null, null, null, null, null, n8, null);
                arrayList.add(object);
                continue;
            }
            object = ((TrendingRespItem)parcelable).getDisplayMeta();
            if (object != null) {
                object = ((DisplayMeta)object).getLayoutType();
            } else {
                bl2 = false;
                object = null;
            }
            if (!(bl2 = Intrinsics.c(object, object2 = FeedsLayoutType.HALF.getValue()))) continue;
            object2 = PostItemType.TRENDING_FEES_GRID;
            string2 = ((PostItemType)((Object)object2)).getValue();
            if ((parcelable = ((TrendingRespItem)parcelable).getContent()) != null) {
                uGCVideo = ((UGCContent)parcelable).getVideo();
            }
            n8 = 2146435069;
            object2 = object;
            object = new OperateItem(null, string2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, uGCVideo, null, null, null, null, null, null, null, null, null, null, n8, null);
            arrayList.add(object);
        }
        return arrayList;
    }

    private static final Unit v(TrendingUGCViewModel object) {
        int n8;
        Object object2 = rl.e.a.b();
        String string2 = "trending_room_entrance_cache_v2";
        object2 = ((MMKV)object2).getString(string2, "");
        boolean bl = true;
        String string3 = "TrendingUGCFragment";
        if (object2 != null && (n8 = object2.length()) != 0) {
            Class<RoomEntranceResponse> clazz = RoomEntranceResponse.class;
            object2 = (RoomEntranceResponse)com.blankj.utilcode.util.o.d((String)object2, clazz);
            ((TrendingUGCViewModel)object).B().n(object2);
            object = lg.a.a;
            object2 = "fetchGroupInfo use cache";
            ((a$a)object).c(string3, (String)object2, bl);
        } else {
            object = lg.a.a;
            object2 = "fetchGroupInfo failed without cache";
            ((a$a)object).c(string3, (String)object2, bl);
        }
        return Unit.a;
    }

    private final PreloadTrendingBuiltInHelper w() {
        return (PreloadTrendingBuiltInHelper)this.k.getValue();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void A(Context var1_1) {
        block6: {
            block9: {
                Intrinsics.h(var1_1, "context");
                var2_2 = com.transsion.baselib.report.launch.b.a.b();
                var3_5 = "trending_operating_data";
                var4_6 = "";
                var2_2 = var2_2.getString(var3_5, (String)var4_6);
                if (var2_2 == null || (var5_7 = var2_2.length()) == 0) {
                    var2_2 = this.w().g(var1_1);
                }
                var6_8 = true;
                var3_5 = "PreloadTrending";
                if (var2_2 != null) {
                    block8: {
                        block7: {
                            try {
                                var7_9 = var2_2.length();
                                if (var7_9 == 0) ** break block5
                                var4_6 = MainOperateData.class;
                                var2_2 = com.blankj.utilcode.util.o.d((String)var2_2, var4_6);
                                if ((var2_2 = (MainOperateData)var2_2) == null) break block6;
                                var4_6 = lg.a.a;
                                var8_10 = var2_2.getItems();
                                if (var8_10 == null) break block7;
                                var9_12 = var8_10.size();
                                var8_10 = var9_12;
                                break block8;
                            }
                            catch (Exception var2_3) {
                                break block9;
                            }
                        }
                        var9_13 = false;
                        var8_10 = null;
                    }
                    var10_14 = new StringBuilder();
                    var11_16 = "load operating cache size=";
                    var10_14.append(var11_16);
                    var10_14.append(var8_10);
                    var8_10 = "}";
                    var10_14.append((String)var8_10);
                    var8_10 = var10_14.toString();
                    var4_6.c(var3_5, (String)var8_10, var6_8);
                    this.F((MainOperateData)var2_2);
                    var4_6 = this.y();
                    var4_6.n(var2_2);
                } else {
                    var2_2 = lg.a.a;
                    var4_6 = "preloadOperatingCache json is null";
                    var2_2.c(var3_5, (String)var4_6, var6_8);
                }
                break block6;
            }
            var4_6 = lg.a.a;
            var2_4 = var2_3.getMessage();
            var8_11 = new StringBuilder();
            var10_15 = "exception when from json ";
            var8_11.append(var10_15);
            var8_11.append(var2_4);
            var2_4 = var8_11.toString();
            var4_6.c(var3_5, var2_4, var6_8);
        }
        this.K();
    }

    public final b0 B() {
        return (b0)this.j.getValue();
    }

    public final List D() {
        return this.e;
    }

    public final b0 E() {
        return (b0)this.h.getValue();
    }

    public final void I() {
        this.b = "1";
        this.c = 14;
        this.K();
    }

    public final void J() {
        boolean bl = this.d;
        if (bl) {
            return;
        }
        this.d = bl = true;
        TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
        Object object = this.b;
        trendingRequestEntity.setPage((String)object);
        int n8 = this.c;
        trendingRequestEntity.setPerPage(n8);
        object = yg.b.a.h();
        trendingRequestEntity.setSessionId((String)object);
        object = com.transsion.baselib.report.h.a.c();
        if (object == null || (object = ((Uri)object).toString()) == null) {
            object = "";
        }
        trendingRequestEntity.setDeepLink((String)object);
        Queue queue = wj.b.a.e();
        object = new a(queue);
        trendingRequestEntity.setLatest_events((Queue)object);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        TrendingUGCViewModel$requestFeedsList$1 trendingUGCViewModel$requestFeedsList$1 = new TrendingUGCViewModel$requestFeedsList$1(trendingRequestEntity, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, trendingUGCViewModel$requestFeedsList$1, 2, null);
    }

    public final void N(List list2) {
        this.e = list2;
    }

    public final void u(boolean bl) {
        u u8 = new u(this);
        if (bl) {
            u8.invoke();
            return;
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        TrendingUGCViewModel$fetchGroupInfo$1 trendingUGCViewModel$fetchGroupInfo$1 = new TrendingUGCViewModel$fetchGroupInfo$1(this, u8, null);
        kotlinx.coroutines.i.d(n02, i02, null, trendingUGCViewModel$fetchGroupInfo$1, 2, null);
    }

    public final int x(List object) {
        int n8;
        Intrinsics.h(object, "operateItems");
        String string2 = null;
        object = (OperateItem)CollectionsKt.l0((List)object, 0);
        if (object != null) {
            object = ((OperateItem)object).getType();
        } else {
            n8 = 0;
            object = null;
        }
        string2 = PostItemType.TRENDING_FEES_GRID.getValue();
        n8 = Intrinsics.c(object, string2);
        n8 = n8 != 0 ? 2 : 1;
        return n8;
    }

    public final b0 y() {
        return (b0)this.g.getValue();
    }

    public final b0 z() {
        return (b0)this.f.getValue();
    }
}

