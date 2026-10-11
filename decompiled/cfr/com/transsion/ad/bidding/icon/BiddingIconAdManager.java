/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$Companion;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$combineAndRetrieveData$$inlined$compareByDescending$1;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$innerLoadAd$1;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$1;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$2;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.ad.bidding.icon.d;
import com.transsion.ad.bidding.icon.e;
import com.transsion.ad.bidding.icon.f;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.report.BiddingStateEnum;
import com.transsion.ad.scene.AdSceneDisplayLimitManager;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.scene.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import qi.b;
import ti.n;

public final class BiddingIconAdManager
extends di.a {
    public static final BiddingIconAdManager$Companion s;
    private List d;
    private List e;
    private List f;
    private String g;
    private di.a h;
    private int i;
    private AtomicBoolean j;
    private AdPlans k;
    private AdPlans l;
    private final Lazy m;
    private final Runnable n;
    private BiddingHiSavanaIconAdManager o;
    private f p;
    private final Set q;
    private String r;

    static {
        BiddingIconAdManager$Companion biddingIconAdManager$Companion;
        s = biddingIconAdManager$Companion = new BiddingIconAdManager$Companion(null);
    }

    public BiddingIconAdManager() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.d = linkedHashSet;
        linkedHashSet = new LinkedHashSet();
        this.e = linkedHashSet;
        linkedHashSet = new LinkedHashSet();
        this.f = linkedHashSet;
        super(false);
        this.j = linkedHashSet;
        linkedHashSet = new LinkedHashSet();
        linkedHashSet = LazyKt.b((Function0)((Object)linkedHashSet));
        this.m = linkedHashSet;
        linkedHashSet = new LinkedHashSet(this);
        this.n = linkedHashSet;
        this.q = linkedHashSet = new LinkedHashSet();
        this.r = "";
    }

    public static /* synthetic */ Handler A() {
        return BiddingIconAdManager.T();
    }

    public static final /* synthetic */ String B(BiddingIconAdManager biddingIconAdManager) {
        return biddingIconAdManager.getClassTag();
    }

    public static final /* synthetic */ Object C(BiddingIconAdManager biddingIconAdManager, String string2, boolean bl, List list2, Continuation continuation) {
        return biddingIconAdManager.P(string2, bl, list2, continuation);
    }

    public static final /* synthetic */ void D(BiddingIconAdManager biddingIconAdManager, di.a a9, String string2) {
        biddingIconAdManager.U(a9, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F(String string2) {
        Throwable throwable2;
        Object object;
        block31: {
            boolean bl;
            Object object2;
            CharSequence charSequence;
            CharSequence charSequence2;
            double d9;
            Object object3;
            int n8;
            int n9;
            Object object4;
            int n10;
            Object object5;
            int n11;
            Object object6;
            BiddingIconAdManager biddingIconAdManager;
            block30: {
                block29: {
                    biddingIconAdManager = this;
                    object6 = this.L();
                    object = null;
                    ((Handler)object6).removeCallbacksAndMessages(null);
                    object6 = this.j;
                    boolean bl2 = ((AtomicBoolean)object6).get();
                    if (!bl2) {
                        return;
                    }
                    object6 = this.j;
                    n11 = 0;
                    object5 = null;
                    ((AtomicBoolean)object6).set(false);
                    try {
                        object6 = Result.Companion;
                        bl2 = this.Q();
                        object6 = this.G(bl2);
                        object5 = CollectionsKt.k0((List)object6);
                        object5 = (BiddingWrapperIconBean)object5;
                        if (object5 == null) break block29;
                        n10 = ((BiddingWrapperIconBean)object5).getType();
                        object4 = n10;
                        break block30;
                    }
                    catch (Throwable throwable2) {
                        break block31;
                    }
                }
                n10 = 0;
                object4 = null;
            }
            if (object4 != null && (n9 = ((Integer)object4).intValue()) == (n8 = 2)) {
                object4 = biddingIconAdManager.k;
            } else if (object4 != null && (n10 = ((Integer)object4).intValue()) == (n9 = 1)) {
                object4 = biddingIconAdManager.l;
            } else {
                n10 = 0;
                object4 = null;
            }
            Object object7 = object6;
            object7 = (Iterable)object6;
            int n12 = 10;
            n12 = CollectionsKt.v((Iterable)object7, n12);
            ArrayList<Object> arrayList = new ArrayList<Object>(n12);
            object7 = object7.iterator();
            while ((n12 = (int)(object7.hasNext() ? 1 : 0)) != 0) {
                object3 = object7.next();
                object3 = (BiddingWrapperIconBean)object3;
                d9 = ((BiddingWrapperIconBean)object3).getEcpm();
                object3 = d9;
                arrayList.add(object3);
            }
            n9 = object6.isEmpty() ? 1 : 0;
            if (n9 != 0) {
                object7 = "\u7ade\u4ef7\u5931\u8d25 --> \u65e0\u5e7f\u544a\u6570\u636e";
            } else {
                if (object5 != null) {
                    d9 = ((BiddingWrapperIconBean)object5).getEcpm();
                    object7 = d9;
                } else {
                    n9 = 0;
                    object7 = null;
                }
                if (object4 != null) {
                    object3 = ((AdPlans)object4).getId();
                } else {
                    n12 = 0;
                    object3 = null;
                }
                charSequence2 = object4 != null ? ((AdPlans)object4).getName() : null;
                charSequence = new StringBuilder();
                object2 = "\u7ade\u4ef7\u6210\u529f --> ecpmList = ";
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(arrayList);
                object2 = " --> max item: ecpm = ";
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(object7);
                object7 = ", plans.id = ";
                ((StringBuilder)charSequence).append((String)object7);
                ((StringBuilder)charSequence).append((String)object3);
                object7 = ", plans.name = ";
                ((StringBuilder)charSequence).append((String)object7);
                ((StringBuilder)charSequence).append((String)charSequence2);
                object7 = ((StringBuilder)charSequence).toString();
            }
            object3 = ri.c.a;
            charSequence2 = this.O();
            charSequence = this.getSceneId();
            String string3 = "";
            if (charSequence == null) {
                charSequence = string3;
            }
            object2 = (bl = object6.isEmpty()) ? BiddingStateEnum.BIDDING_REPORT_BIDDING_FAIL : BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS;
            Object object8 = object2;
            String string4 = ((Object)arrayList).toString();
            if (object5 != null) {
                double d10 = ((BiddingWrapperIconBean)object5).getEcpm();
                object5 = d10;
            } else {
                n11 = 0;
                object5 = null;
            }
            String string5 = String.valueOf(object5);
            if (object4 != null) {
                object5 = ((AdPlans)object4).getId();
            } else {
                n11 = 0;
                object5 = null;
            }
            String string6 = String.valueOf(object5);
            if (object4 != null) {
                object5 = ((AdPlans)object4).getName();
            } else {
                n11 = 0;
                object5 = null;
            }
            String string7 = String.valueOf(object5);
            Object object9 = object4 != null ? (object5 = ((AdPlans)object4).getAdSource()) : null;
            n11 = 106;
            object2 = n11;
            String string8 = "";
            int n13 = 6;
            ((ri.c)object3).e((String)charSequence2, (String)charSequence, (Integer)object2, n13, (BiddingStateEnum)((Object)object8), (String)object7, string4, string5, string6, string7, string8, (String)object9);
            oi.a a9 = oi.a.a;
            object5 = this.getClassTag();
            object4 = this.getSceneId();
            n8 = biddingIconAdManager.i;
            n12 = object6.size();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append((String)object5);
            object5 = " --> sceneId = ";
            ((StringBuilder)charSequence2).append((String)object5);
            ((StringBuilder)charSequence2).append((String)object4);
            object5 = " --> onBiddingLoad() --> ";
            ((StringBuilder)charSequence2).append((String)object5);
            ((StringBuilder)charSequence2).append((String)object7);
            object5 = " --> targetNum = ";
            ((StringBuilder)charSequence2).append((String)object5);
            ((StringBuilder)charSequence2).append(n8);
            object5 = " --> data.size = ";
            ((StringBuilder)charSequence2).append((String)object5);
            ((StringBuilder)charSequence2).append(n12);
            String string9 = ((StringBuilder)charSequence2).toString();
            int n14 = 2;
            oi.a.i(a9, string9, 0, false, n14, null);
            n11 = biddingIconAdManager.i;
            if (n11 > 0) {
                object6 = (Iterable)object6;
                object6 = CollectionsKt.K0((Iterable)object6, n11);
                object6 = (Collection)object6;
                object6 = CollectionsKt.U0((Collection)object6);
            }
            if ((object5 = biddingIconAdManager.f) != null) {
                object5.clear();
            }
            if ((object5 = biddingIconAdManager.f) != null) {
                object4 = object6;
                object4 = (Collection)object6;
                object5.addAll(object4);
            }
            if ((n11 = (int)(object6.isEmpty() ? 1 : 0)) != 0) {
                object6 = biddingIconAdManager.h;
                if (object6 != null) {
                    object5 = "values is empty";
                    n10 = -1;
                    object = new TAdErrorCode(n10, (String)object5);
                    ((di.a)object6).i((TAdErrorCode)object);
                    object = Unit.a;
                }
            } else {
                object = biddingIconAdManager.h;
                if (object != null) {
                    ((di.a)object).w((List)object6);
                }
                object6 = AdSceneDisplayLimitManager.a;
                object = biddingIconAdManager.g;
                if (object == null) {
                    object = string3;
                }
                ((AdSceneDisplayLimitManager)object6).b((String)object);
                object = Unit.a;
            }
            Result.constructor-impl(object);
            return;
        }
        object = Result.Companion;
        Object object10 = ResultKt.a(throwable2);
        Result.constructor-impl(object10);
    }

    private final List G(boolean bl) {
        Object object;
        boolean bl2;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = ((Iterable)this.d).iterator();
        while (bl2 = object2.hasNext()) {
            object = (TAdNativeInfo)object2.next();
            object = this.J((TAdNativeInfo)object);
            arrayList.add(object);
        }
        object2 = ((Iterable)this.e).iterator();
        while (bl2 = object2.hasNext()) {
            object = (RecommendInfo)object2.next();
            object = this.N((RecommendInfo)object);
            arrayList.add(object);
        }
        object2 = new BiddingIconAdManager$combineAndRetrieveData$$inlined$compareByDescending$1();
        object = new BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1((Comparator)object2, bl);
        CollectionsKt.A(arrayList, (Comparator)object);
        this.d.clear();
        this.e.clear();
        return arrayList;
    }

    private static final void H(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("\u7ade\u4ef7\u65f6\u95f4\u5230");
    }

    private final BiddingWrapperIconBean J(TAdNativeInfo tAdNativeInfo) {
        double d9 = tAdNativeInfo.getEcpmPrice();
        BiddingWrapperIconBean biddingWrapperIconBean = new BiddingWrapperIconBean(2, null, tAdNativeInfo, d9, false, 16, null);
        return biddingWrapperIconBean;
    }

    private final Handler L() {
        return (Handler)this.m.getValue();
    }

    private final BiddingWrapperIconBean N(RecommendInfo recommendInfo) {
        BiddingWrapperIconBean biddingWrapperIconBean;
        Object object = this.l;
        double d9 = object != null && (object = ((AdPlans)object).getBidEcpmCent()) != null ? (Double)object : 0.0;
        object = biddingWrapperIconBean;
        biddingWrapperIconBean = new BiddingWrapperIconBean(1, recommendInfo, null, d9, false, 16, null);
        return biddingWrapperIconBean;
    }

    private final String O() {
        return this.r;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object P(String var1_1, boolean var2_2, List var3_3, Continuation var4_4) {
        block29: {
            block28: {
                block27: {
                    block25: {
                        block24: {
                            block26: {
                                var5_5 = this;
                                var6_6 = var1_1;
                                var7_7 = var4_4;
                                var8_10 = "Collection contains no element matching the predicate.";
                                var9_11 = var4_4 instanceof BiddingIconAdManager$innerLoadAd$1;
                                if (var9_11 == 0) ** GOTO lbl-1000
                                var10_12 = var4_4;
                                var10_12 = (BiddingIconAdManager$innerLoadAd$1)var4_4;
                                var11_13 = var10_12.label;
                                var12_14 = -1 << -1;
                                var13_15 = var11_13 & var12_14;
                                if (var13_15 != 0) {
                                    var10_12.label = var11_13 -= var12_14;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var10_12 = new BiddingIconAdManager$innerLoadAd$1(var5_5, (Continuation)var7_7);
                                }
                                var14_16 = var10_12;
                                var7_7 = var10_12.result;
                                var15_17 = IntrinsicsKt.f();
                                var9_11 = var10_12.label;
                                var11_13 = 1;
                                if (var9_11 == 0) break block26;
                                if (var9_11 != var11_13) {
                                    var7_7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var7_7;
                                }
                                var16_18 = var10_12.I$0;
                                ResultKt.b(var7_7);
                                break block27;
                            }
                            ResultKt.b(var7_7);
                            var7_7 = a.a;
                            var9_11 = 2;
                            var17_19 = var7_7.b((String)var6_6, var9_11);
                            var18_20 = oi.a.a;
                            var7_7 = this.getClassTag();
                            var19_21 = this.getSceneId();
                            var20_22 = new StringBuilder();
                            var20_22.append((String)var7_7);
                            var21_23 = " --> sceneId = ";
                            var20_22.append((String)var21_23);
                            var20_22.append(var19_21);
                            var7_7 = " --> loadAd() --> \u5f00\u59cb\u52a0\u8f7d\u5e7f\u544a --> biddingTime = ";
                            var20_22.append((String)var7_7);
                            var20_22.append(var17_19);
                            var22_24 = var20_22.toString();
                            var23_25 = 2;
                            var24_26 = false;
                            var25_27 = null;
                            var26_28 = false;
                            var27_29 = null;
                            var19_21 = var21_23;
                            oi.a.i((oi.a)var18_20, (String)var22_24, 0, false, var23_25, null);
                            try {
                                var7_7 = Result.Companion;
                                var7_7 = var3_3;
                                var7_7 = var3_3;
                                var7_7 = var7_7.iterator();
                                do {
                                    if ((var28_30 = var7_7.hasNext()) == 0) {
                                        var7_7 = new NoSuchElementException((String)var8_10);
                                        throw var7_7;
                                    }
                                    var18_20 = var20_22 = var7_7.next();
                                    var18_20 = (AdPlans)var20_22;
                                    var18_20 = var18_20.getAdSource();
                                    var22_24 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI;
                                } while (!(var29_31 = Intrinsics.c(var18_20, var22_24 = var22_24.getValue())));
                                var20_22 = (AdPlans)var20_22;
                                var7_7 = Result.constructor-impl(var20_22);
                                break block24;
                            }
                            catch (Throwable var7_8) {}
                            var20_22 = Result.Companion;
                            var7_7 = Result.constructor-impl(ResultKt.a(var7_8));
                        }
                        var28_30 = Result.isFailure-impl(var7_7);
                        var29_31 = false;
                        var18_20 = null;
                        if (var28_30 != 0) {
                            var23_25 = 0;
                            var7_7 = null;
                        }
                        var5_5.k = var7_7 = (AdPlans)var7_7;
                        var28_30 = 5;
                        var22_24 = null;
                        if (var7_7 != null && (var23_25 = (int)c.b((c)(var7_7 = c.a), (String)var6_6, false, var9_11, null)) == 0) {
                            var7_7 = var5_5.o;
                            if (var7_7 == null) {
                                var5_5.o = var7_7 = new BiddingHiSavanaIconAdManager();
                                var7_7.g((String)var6_6);
                                var7_7 = var5_5.o;
                                if (var7_7 != null) {
                                    var7_7.f(var5_5);
                                }
                            }
                            if ((var7_7 = var5_5.o) != null) {
                                var7_7.e();
                            }
                            if ((var7_7 = var5_5.o) != null) {
                                var7_7.c((String)var6_6);
                            }
                        } else {
                            var7_7 = oi.a.a;
                            var25_27 = this.getClassTag();
                            var27_29 = this.getSceneId();
                            var21_23 = new StringBuilder();
                            var21_23.append((String)var25_27);
                            var21_23.append(var19_21);
                            var21_23.append((String)var27_29);
                            var21_23.append(" --> innerLoadAd() --> \u7a0b\u5e8f\u5316\u5e7f\u544a\u65e0\u8ba1\u5212\u6216\u573a\u666f\u5173\u95ed");
                            var25_27 = var21_23.toString();
                            var7_7.h((String)var25_27, var28_30, false);
                        }
                        var7_7 = var3_3;
                        try {
                            var7_7 = var3_3;
                            var7_7 = var7_7.iterator();
                            do {
                                if (!(var24_26 = var7_7.hasNext())) {
                                    var7_7 = new NoSuchElementException((String)var8_10);
                                    throw var7_7;
                                }
                                var27_29 = var25_27 = var7_7.next();
                                var27_29 = (AdPlans)var25_27;
                                var27_29 = var27_29.getAdSource();
                                var21_23 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_ICON;
                            } while (!(var26_28 = Intrinsics.c(var27_29, var21_23 = var21_23.getValue())));
                            var25_27 = (AdPlans)var25_27;
                            var7_7 = Result.constructor-impl(var25_27);
                            break block25;
                        }
                        catch (Throwable var7_9) {}
                        var8_10 = Result.Companion;
                        var7_7 = Result.constructor-impl(ResultKt.a(var7_9));
                    }
                    var16_18 = (int)Result.isFailure-impl(var7_7);
                    if (var16_18 != 0) {
                        var23_25 = 0;
                        var7_7 = null;
                    }
                    var5_5.l = var7_7 = (AdPlans)var7_7;
                    if (var7_7 == null || (var23_25 = (int)c.d((c)(var7_7 = c.a), (String)var6_6, false, var9_11, null)) != 0) break block28;
                    var7_7 = var5_5.p;
                    if (var7_7 == null) {
                        var5_5.p = var7_7 = new f();
                        var7_7.C(var5_5);
                        var7_7 = var5_5.p;
                        if (var7_7 != null) {
                            var16_18 = (int)var2_2;
                            var7_7.B(var2_2);
                        }
                    }
                    if ((var8_10 = var5_5.p) == null) break block29;
                    var14_16.I$0 = var17_19;
                    var14_16.label = var11_13;
                    var9_11 = 0;
                    var10_12 = null;
                    var11_13 = 0;
                    var13_15 = 5;
                    var28_30 = 0;
                    var20_22 = null;
                    var6_6 = var1_1;
                    var7_7 = com.transsion.ad.bidding.icon.f.A((f)var8_10, 0, var1_1, null, var14_16, var13_15, null);
                    if (var7_7 == var15_17) {
                        return var15_17;
                    }
                    var16_18 = var17_19;
                }
                var17_19 = var16_18;
                break block29;
            }
            var7_7 = oi.a.a;
            var8_10 = this.getClassTag();
            var10_12 = this.getSceneId();
            var6_6 = new StringBuilder();
            var6_6.append((String)var8_10);
            var6_6.append(var19_21);
            var6_6.append((String)var10_12);
            var6_6.append(" --> innerLoadAd() --> \u5305\u65ad\u5e7f\u544a\u65e0\u8ba1\u5212\u6216\u573a\u666f\u5173\u95ed");
            var8_10 = var6_6.toString();
            var7_7.h((String)var8_10, var28_30, false);
        }
        var7_7 = this.L();
        var8_10 = var5_5.n;
        var30_32 = (long)var17_19 * 1000L;
        var7_7.postDelayed((Runnable)var8_10, var30_32);
        return Unit.a;
    }

    private final boolean Q() {
        String string2;
        Object object = com.transsion.ad.scene.d.a;
        String string3 = this.getSceneId();
        object = ((com.transsion.ad.scene.d)object).b(string3);
        string3 = "hi";
        if (object == null || (object = ((JsonObject)object).get(string2 = "priority")) == null || (object = ((JsonElement)object).getAsString()) == null) {
            object = string3;
        }
        return TextUtils.equals((CharSequence)object, string3);
    }

    public static /* synthetic */ Object S(BiddingIconAdManager biddingIconAdManager, String string2, boolean bl, int n8, di.a a9, Map map2, Continuation continuation, int n9, Object object) {
        if ((n9 &= 0x10) != 0) {
            map2 = null;
        }
        return biddingIconAdManager.R(string2, bl, n8, a9, map2, continuation);
    }

    private static final Handler T() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private final void U(di.a a9, String string2) {
        Object object = oi.a.a;
        int n8 = 4;
        int n9 = 6;
        oi.a.i((oi.a)object, string2, n9, false, n8, null);
        if (a9 != null) {
            int n10 = 1101;
            object = new TAdErrorCode(n10, string2);
            a9.i((TAdErrorCode)object);
        }
    }

    private static final void V(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("\u6570\u636e\u90fd\u56de\u6765\u4e86 --> onHiIconAdReady");
    }

    private static final void W(BiddingIconAdManager biddingIconAdManager) {
        biddingIconAdManager.F("\u6570\u636e\u90fd\u56de\u6765\u4e86 --> onPSDistributionReady");
    }

    private final String getClassTag() {
        String string2 = BiddingIconAdManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ void x(BiddingIconAdManager biddingIconAdManager) {
        BiddingIconAdManager.W(biddingIconAdManager);
    }

    public static /* synthetic */ void y(BiddingIconAdManager biddingIconAdManager) {
        BiddingIconAdManager.H(biddingIconAdManager);
    }

    public static /* synthetic */ void z(BiddingIconAdManager biddingIconAdManager) {
        BiddingIconAdManager.V(biddingIconAdManager);
    }

    public final void E(BiddingWrapperIconView biddingWrapperIconView) {
        Intrinsics.h(biddingWrapperIconView, "iconView");
        this.q.add(biddingWrapperIconView);
    }

    public final void I() {
        Object object = this.L();
        boolean bl = false;
        Object object2 = null;
        ((Handler)object).removeCallbacksAndMessages(null);
        this.h = null;
        this.d.clear();
        this.e.clear();
        object = this.p;
        if (object != null) {
            ((f)object).x();
        }
        object = ((Iterable)this.q).iterator();
        while (bl = object.hasNext()) {
            object2 = (BiddingWrapperIconView)object.next();
            ((BiddingWrapperIconView)object2).destroy();
        }
        object = this.f;
        if (object != null) {
            object.clear();
        }
        if ((object = this.o) != null) {
            ((BiddingHiSavanaIconAdManager)object).b();
        }
        object2 = oi.a.a;
        object = this.getClassTag();
        String string2 = this.getSceneId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> sceneId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> destroy() --> \u8d44\u6e90\u56de\u6536");
        string2 = stringBuilder.toString();
        oi.a.i((oi.a)object2, string2, 0, false, 2, null);
    }

    public final di.a K() {
        return this;
    }

    public final TNativeAd M() {
        Object object = this.o;
        object = object != null ? ((BiddingHiSavanaIconAdManager)object).d() : null;
        return object;
    }

    /*
     * Unable to fully structure code
     */
    public final Object R(String var1_1, boolean var2_2, int var3_3, di.a var4_4, Map var5_5, Continuation var6_6) {
        block10: {
            block11: {
                block7: {
                    block8: {
                        block9: {
                            var7_7 = this;
                            var8_8 = var1_1;
                            var9_9 = var6_6;
                            var10_10 = var6_6 instanceof BiddingIconAdManager$loadIconAd$1;
                            if (var10_10) {
                                var11_11 = var6_6;
                                var11_11 = (BiddingIconAdManager$loadIconAd$1)var6_6;
                                var12_12 = var11_11.label;
                                var13_13 = -1 << -1;
                                var14_14 = var12_12 & var13_13;
                                if (var14_14) {
                                    var11_11.label = var12_12 -= var13_13;
lbl13:
                                    // 2 sources

                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
                            }
                            var11_11 = new BiddingIconAdManager$loadIconAd$1(var7_7, (Continuation)var9_9);
                            ** while (true)
                            var15_15 = var11_11;
                            var9_9 = var11_11.result;
                            var16_16 = IntrinsicsKt.f();
                            var10_10 = var11_11.label;
                            var17_17 = 2;
                            var12_12 = 1;
                            if (!var10_10) break block7;
                            if (var10_10 == var12_12) break block8;
                            if (var10_10 != var17_17) break block9;
                            ResultKt.b(var9_9);
                            break block10;
                        }
                        var8_8 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var8_8;
                    }
                    var18_18 = var11_11.I$0;
                    var10_10 = (int)var11_11.Z$0;
                    var19_19 = (Map)var11_11.L$2;
                    var20_20 = (di.a)var11_11.L$1;
                    var21_21 = (String)var11_11.L$0;
                    ResultKt.b(var9_9);
                    var14_14 = var10_10;
                    var11_11 = var19_19;
                    var19_19 = var20_20;
                    break block11;
                }
                ResultKt.b(var9_9);
                var9_9 = SceneInterceptManager.a;
                var11_11.L$0 = var8_8;
                var11_11 = var4_4;
                var15_15.L$1 = var4_4;
                var19_19 = var5_5;
                var15_15.L$2 = var5_5;
                var14_14 = (int)var2_2;
                var15_15.Z$0 = var2_2;
                var15_15.I$0 = var3_3;
                var15_15.label = var12_12;
                var9_9 = var9_9.a((String)var8_8, var15_15);
                if (var9_9 == var16_16) {
                    return var16_16;
                }
                var21_21 = var8_8;
                var18_18 = var3_3;
                var19_19 = var4_4;
                var11_11 = var5_5;
            }
            var9_9 = (Pair)var9_9;
            var22_22 = (Boolean)var9_9.getFirst();
            var23_23 = var22_22.booleanValue();
            if (var23_23) {
                var8_8 = (String)var9_9.getSecond();
                var7_7.U((di.a)var19_19, (String)var8_8);
                return Unit.a;
            }
            var9_9 = var7_7.j;
            var24_24 = var9_9.get();
            if (var24_24) {
                return Unit.a;
            }
            var7_7.j.set((boolean)var12_12);
            var7_7.r = var9_9 = ti.n.a.b();
            var22_22 = ri.c.a;
            var25_25 = this.O();
            var26_26 = "";
            var27_27 = "";
            var28_28 = 6;
            var29_29 = 102;
            var22_22.l((String)var25_25, (String)var21_21, var28_28, var29_29, var26_26, var27_27);
            var7_7.h = var19_19;
            var7_7.g = var21_21;
            var7_7.i = var18_18;
            var22_22 = y0.b();
            var8_8 = var25_25;
            var9_9 = var21_21;
            var21_21 = null;
            var25_25 = new BiddingIconAdManager$loadIconAd$2((String)var9_9, (Map)var11_11, this, (di.a)var19_19, (boolean)var14_14, null);
            var18_18 = 0;
            var15_15.L$0 = null;
            var15_15.L$1 = null;
            var15_15.L$2 = null;
            var15_15.label = var17_17;
            var8_8 = kotlinx.coroutines.i.g((CoroutineContext)var22_22, (Function2)var25_25, var15_15);
            if (var8_8 == var16_16) {
                return var16_16;
            }
        }
        return Unit.a;
    }

    public void e(TAdErrorCode object, BiddingIntermediateMaterialBean object2) {
        super.e((TAdErrorCode)object, (BiddingIntermediateMaterialBean)object2);
        oi.a a9 = oi.a.a;
        object2 = this.getClassTag();
        String string2 = this.getSceneId();
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> sceneId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> onBiddingBuyOutError() --> errorMessage = ");
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        oi.a.i(a9, string2, 0, false, 6, null);
    }

    public final String getSceneId() {
        return this.g;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Object object;
        Object object2;
        BiddingIconAdManager biddingIconAdManager = this;
        Object object3 = tAdNativeInfo;
        Object object4 = additionalInfo;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        Object object5 = ri.c.a;
        Object object6 = this.O();
        String string2 = this.getSceneId();
        String string3 = null;
        if (tAdNativeInfo != null) {
            int n8 = tAdNativeInfo.getAdSource();
            object = object2 = Integer.valueOf(n8);
        } else {
            object = null;
        }
        object2 = biddingIconAdManager.k;
        Object object7 = object2 != null ? (object2 = ((AdPlans)object2).getAdSource()) : null;
        int n9 = 1728;
        object2 = "";
        String string4 = "";
        int n10 = 6;
        String string5 = "";
        ri.c.b((ri.c)object5, (String)object6, string2, (String)object2, (Integer)object, string4, n10, false, null, null, null, null, string5, (String)object7, n9, null);
        object5 = biddingIconAdManager.h;
        if (object5 != null) {
            ((TAdditionalListener)object5).onClick((TAdNativeInfo)object3, (AdditionalInfo)object4);
        }
        object6 = oi.a.a;
        object3 = this.getClassTag();
        object4 = this.getSceneId();
        object5 = biddingIconAdManager.k;
        if (object5 != null) {
            string3 = ((AdPlans)object5).getName();
        }
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(" --> sceneId = ");
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append(" --> onBiddingWrapperAdClick() --> name = ");
        ((StringBuilder)object5).append(string3);
        string2 = ((StringBuilder)object5).toString();
        oi.a.i((oi.a)object6, string2, 0, false, 2, null);
    }

    public void onLoadFailure(TAdErrorCode object, AdditionalInfo object2) {
        Intrinsics.h(object2, "additionalInfo");
        super.onLoadFailure((TAdErrorCode)object, (AdditionalInfo)object2);
        Object object3 = this.h;
        if (object3 != null) {
            ((TAdditionalListener)object3).onLoadFailure((TAdErrorCode)object, (AdditionalInfo)object2);
        }
        oi.a a9 = oi.a.a;
        object3 = this.getClassTag();
        String string2 = this.getSceneId();
        object2 = ((AdditionalInfo)object2).getPlacementId();
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> sceneId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> onLoadFailure() --> placementId = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> errorMessage = ");
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        oi.a.i(a9, string2, 0, false, 6, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        BiddingIconAdManager biddingIconAdManager = this;
        Object object = additionalInfo;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        object = ri.c.a;
        Object object2 = this.O();
        CharSequence charSequence = this.getSceneId();
        Object object3 = this.k;
        if (object3 == null || (object3 = ((AdPlans)object3).getId()) == null) {
            object3 = "";
        }
        Object object4 = object3;
        int n8 = 103;
        Integer n9 = n8;
        object3 = biddingIconAdManager.k;
        String string2 = null;
        Object object5 = object3 != null ? (object3 = ((AdPlans)object3).getAdSource()) : null;
        int n10 = 3776;
        String string3 = "";
        int n11 = 6;
        ri.c.h((ri.c)object, (String)object2, (String)charSequence, (String)object4, n9, string3, n11, false, null, null, null, null, null, (String)object5, n10, null);
        oi.a a9 = oi.a.a;
        object3 = this.getClassTag();
        object = this.getSceneId();
        object2 = biddingIconAdManager.k;
        if (object2 != null) {
            string2 = ((AdPlans)object2).getName();
        }
        object2 = string2;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append(" --> sceneId = ");
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(" --> onBiddingWrapperAdDisplay() --> name = ");
        ((StringBuilder)charSequence).append(string2);
        String string4 = ((StringBuilder)charSequence).toString();
        oi.a.i(a9, string4, 0, false, 2, null);
    }

    public void onShowError(TAdErrorCode object, AdditionalInfo object2) {
        Intrinsics.h(object2, "additionalInfo");
        super.onShowError((TAdErrorCode)object, (AdditionalInfo)object2);
        oi.a a9 = oi.a.a;
        object2 = this.getClassTag();
        String string2 = this.getSceneId();
        Object object3 = this.k;
        String string3 = null;
        object3 = object3 != null ? ((AdPlans)object3).getName() : null;
        if (object != null) {
            string3 = ((TAdErrorCode)object).getErrorMessage();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(" --> sceneId = ");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(" --> onIconShowError() --> name = ");
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(", errorMessage = ");
        ((StringBuilder)object).append(string3);
        object3 = ((StringBuilder)object).toString();
        oi.a.i(a9, (String)object3, 0, false, 2, null);
    }

    public void q(List object) {
        Intrinsics.h(object, "tAdNativeInfos");
        super.q((List)object);
        oi.a a9 = oi.a.a;
        Object object2 = this.getClassTag();
        String string2 = this.getSceneId();
        int n8 = object.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> sceneId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> onIconAdReady() --> tAdNativeInfos.size = ");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        int n9 = 2;
        n8 = 0;
        stringBuilder = null;
        oi.a.i(a9, string2, 0, false, n9, null);
        this.d.clear();
        object2 = this.d;
        object = (Collection)object;
        object2.addAll(object);
        object = this.e;
        boolean bl = object.isEmpty();
        if (!bl) {
            object = this.L();
            object2 = new d(this);
            ((Handler)object).post((Runnable)object2);
        }
    }

    public void r(RecommendInfo recommendInfo) {
        BiddingIconAdManager biddingIconAdManager = this;
        super.r(recommendInfo);
        Object object = ri.c.a;
        String string2 = this.O();
        Object object2 = this.getSceneId();
        Object object3 = this.l;
        String string3 = "";
        if (object3 == null || (object3 = ((AdPlans)object3).getId()) == null) {
            object3 = string3;
        }
        int bl = 102;
        Object object4 = bl;
        String string4 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue();
        int n8 = 1728;
        Object object5 = "";
        int n9 = 6;
        String string5 = "";
        ri.c.b((ri.c)object, string2, (String)object2, (String)object3, (Integer)object4, (String)object5, n9, false, null, recommendInfo, null, null, string5, string4, n8, null);
        object = com.transsion.ad.strategy.b.a;
        string2 = null;
        ((com.transsion.ad.strategy.b)object).k(null);
        object = b.a;
        object2 = this.getSceneId();
        if (object2 == null) {
            object2 = string3;
        }
        object3 = (object3 = biddingIconAdManager.l) != null ? ((AdPlans)object3).getBidEcpmCent() : null;
        boolean bl2 = true;
        object5 = recommendInfo;
        ((b)object).a(recommendInfo, bl2, (String)object2, (Double)object3);
        object = biddingIconAdManager.h;
        if (object != null) {
            ((di.a)object).r(recommendInfo);
        }
        object2 = oi.a.a;
        object = this.getClassTag();
        object3 = this.getSceneId();
        object4 = biddingIconAdManager.l;
        if (object4 != null) {
            string2 = ((AdPlans)object4).getName();
        }
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(" --> sceneId = ");
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> onBiddingWrapperAdClick() --> name = ");
        ((StringBuilder)object4).append(string2);
        object3 = ((StringBuilder)object4).toString();
        oi.a.i((oi.a)object2, (String)object3, 0, false, 2, null);
    }

    public void t(RecommendInfo recommendInfo) {
        BiddingIconAdManager biddingIconAdManager = this;
        super.t(recommendInfo);
        Object object = ri.c.a;
        Object object2 = this.O();
        Object object3 = this.getSceneId();
        Object object4 = this.l;
        if (object4 == null || (object4 = ((AdPlans)object4).getId()) == null) {
            object4 = "";
        }
        int n8 = 102;
        Object object5 = n8;
        Object object6 = biddingIconAdManager.l;
        String string2 = null;
        Object object7 = object6 != null ? (object6 = ((AdPlans)object6).getAdSource()) : null;
        int n9 = 1728;
        object6 = "";
        int n10 = 6;
        String string3 = "";
        ri.c.h((ri.c)object, (String)object2, (String)object3, (String)object4, (Integer)object5, (String)object6, n10, false, null, recommendInfo, null, null, string3, (String)object7, n9, null);
        object = biddingIconAdManager.f;
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                boolean bl2;
                object2 = (BiddingWrapperIconBean)object.next();
                object3 = ((BiddingWrapperIconBean)object2).getRecommendInfo();
                if (object3 != null) {
                    long l8 = ((RecommendInfo)object3).getId();
                    object3 = l8;
                } else {
                    bl2 = false;
                    object3 = null;
                }
                if (recommendInfo != null) {
                    long l9 = recommendInfo.getId();
                    object4 = l9;
                } else {
                    object4 = null;
                }
                if (!(bl2 = Intrinsics.c(object3, object4))) continue;
                bl2 = true;
                ((BiddingWrapperIconBean)object2).setDisplay(bl2);
            }
        }
        object4 = oi.a.a;
        object = this.getClassTag();
        object2 = this.getSceneId();
        object3 = biddingIconAdManager.l;
        if (object3 != null) {
            string2 = ((AdPlans)object3).getName();
        }
        object3 = string2;
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object);
        ((StringBuilder)object5).append(" --> sceneId = ");
        ((StringBuilder)object5).append((String)object2);
        ((StringBuilder)object5).append(" --> onBiddingWrapperAdDisplay() --> name = ");
        ((StringBuilder)object5).append(string2);
        object5 = ((StringBuilder)object5).toString();
        oi.a.i((oi.a)object4, (String)object5, 0, false, 2, null);
    }

    public void u(RecommendInfo object) {
        super.u((RecommendInfo)object);
        oi.a a9 = oi.a.a;
        object = this.getClassTag();
        String string2 = this.getSceneId();
        Object object2 = this.l;
        object2 = object2 != null ? ((AdPlans)object2).getName() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> sceneId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> onIconShowError() --> name = ");
        stringBuilder.append((String)object2);
        string2 = stringBuilder.toString();
        oi.a.i(a9, string2, 0, false, 2, null);
    }

    public void v(List object) {
        boolean bl;
        Integer n8;
        int n9;
        super.v((List)object);
        Object object2 = oi.a.a;
        String string2 = this.getClassTag();
        String string3 = this.getSceneId();
        if (object != null) {
            n9 = object.size();
            n8 = n9;
        } else {
            n9 = 0;
            n8 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onPSDistributionReady() --> mSceneId = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> data.size = ");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        int n10 = 2;
        string3 = null;
        n9 = 0;
        n8 = null;
        oi.a.i((oi.a)object2, string2, 0, false, n10, null);
        object2 = this.e;
        object2.clear();
        if (object != null) {
            object2 = this.e;
            object = (Collection)object;
            object2.addAll(object);
        }
        if (!(bl = (object = (Collection)this.d).isEmpty())) {
            object = this.L();
            object2 = new e(this);
            ((Handler)object).post((Runnable)object2);
        }
    }
}

