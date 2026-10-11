/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.bidding.base.AbsAdBidding$a;
import com.transsion.ad.bidding.base.AbsAdBidding$bidding$1;
import com.transsion.ad.bidding.base.AbsAdBidding$fetchH5LinkIfH5Ad$2;
import com.transsion.ad.bidding.base.AbsAdBidding$generalBidding$1;
import com.transsion.ad.bidding.base.AbsAdBidding$getBiddingPlan$1;
import com.transsion.ad.bidding.base.AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$compareBy$1;
import com.transsion.ad.bidding.base.AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1;
import com.transsion.ad.bidding.base.AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$compareByDescending$1;
import com.transsion.ad.bidding.base.AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1;
import com.transsion.ad.bidding.base.AbsAdBidding$hiAdPlanDeduplication$$inlined$sortByDescending$1;
import com.transsion.ad.bidding.base.AbsAdBidding$innerLoadAd$2;
import com.transsion.ad.bidding.base.AbsAdBidding$loadAd$1;
import com.transsion.ad.bidding.base.AbsAdBidding$onLoadFailure$1;
import com.transsion.ad.bidding.base.AbsAdBidding$onLoadSuccess$1;
import com.transsion.ad.bidding.base.AbsAdBidding$startAdActivity$1;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.a;
import com.transsion.ad.bidding.base.b;
import com.transsion.ad.bidding.base.c;
import com.transsion.ad.bidding.base.d;
import com.transsion.ad.bidding.base.e;
import com.transsion.ad.bidding.base.f;
import com.transsion.ad.bidding.base.g;
import com.transsion.ad.bidding.base.h;
import com.transsion.ad.bidding.base.i;
import com.transsion.ad.bidding.base.j;
import com.transsion.ad.bidding.base.v;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import com.transsion.ad.bidding.interstitial.l;
import com.transsion.ad.bidding.interstitial.l$a;
import com.transsion.ad.bidding.splash.a$a;
import com.transsion.ad.bidding.video.q;
import com.transsion.ad.bidding.video.q$a;
import com.transsion.ad.monopoly.intercept.NonAdShowedTimesManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.ps.attribution.AttributionProduceManager;
import com.transsion.ad.ps.distribute.PsDbManager;
import com.transsion.ad.ps.distribute.PsOfferProvider;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.report.BiddingStateEnum;
import com.transsion.ad.scene.AdSceneDisplayLimitManager;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.ad.strategy.AdUrlParameterManager;
import com.transsion.ad.strategy.t;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j0$a;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z;
import pi.b$a;
import ti.n;

public abstract class AbsAdBidding
extends di.a
implements oi.b {
    private String d;
    private String e;
    private Map f;
    private di.a g;
    private Context h;
    private Integer i;
    private AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum j;
    private int k;
    private final AtomicBoolean l;
    private String m;
    private final Handler n;
    private final AtomicBoolean o;
    private List p;
    private BiddingIntermediateMaterialBean q;
    private final Handler r;
    private final j0 s;
    private final z t;
    private final n0 u;

    public AbsAdBidding() {
        int n8;
        this.k = n8 = 1;
        Object object = new AtomicBoolean(false);
        this.l = object;
        this.m = "";
        Looper looper = Looper.getMainLooper();
        this.n = object = new Handler(looper);
        this.o = object = new AtomicBoolean(false);
        Object object2 = Looper.getMainLooper();
        this.r = object = new Handler((Looper)object2);
        object = j0.k1;
        this.s = object2 = new AbsAdBidding$a((j0$a)object, this);
        Object object3 = l2.b(null, n8, null);
        this.t = object3;
        object = y0.b();
        this.u = object3 = o0.a(object3.plus((CoroutineContext)object).plus((CoroutineContext)object2));
    }

    public static /* synthetic */ void A(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.I0(absAdBidding, biddingIntermediateMaterialBean);
    }

    private static final void A0(AbsAdBidding a9, TAdErrorCode tAdErrorCode) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.i(tAdErrorCode);
        }
    }

    public static /* synthetic */ void B(AbsAdBidding absAdBidding, List list2) {
        AbsAdBidding.B0(absAdBidding, list2);
    }

    private static final void B0(AbsAdBidding a9, List list2) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.k(list2);
        }
    }

    public static /* synthetic */ void C(String string2) {
        AbsAdBidding.z0(string2);
    }

    private static final void C0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.j(biddingIntermediateMaterialBean);
        }
    }

    public static /* synthetic */ void D(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long l8) {
        AbsAdBidding.y0(absAdBidding, biddingIntermediateMaterialBean, l8);
    }

    private final void D0(int n8, List object) {
        boolean n9 = this.l.get();
        Object object2 = new StringBuilder();
        Object object3 = "onBiddingTime() --> isLoading = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(n9);
        String string2 = ((StringBuilder)object2).toString();
        int n10 = 12;
        int n11 = 0;
        int n12 = 3;
        String string3 = null;
        int n13 = 0;
        Object object4 = this;
        oi.b$a.c(this, n12, string2, null, false, n10, null);
        Object object5 = this.l;
        boolean bl = ((AtomicBoolean)object5).get();
        if (!bl) {
            return;
        }
        int n14 = object.size();
        object2 = new StringBuilder();
        object3 = "onBiddingTime() --> before callback size = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(n14);
        string2 = ((StringBuilder)object2).toString();
        n10 = 12;
        n11 = 0;
        n12 = 3;
        string3 = null;
        n13 = 0;
        oi.b$a.c(this, n12, string2, null, false, n10, null);
        int n15 = 1;
        int n16 = 1102;
        if (n8 == n15) {
            Object object6 = this.l0((List)object);
            if (object6 == null) {
                int n17 = object.size();
                object5 = new StringBuilder();
                object3 = "\u7ade\u4ef7\u5931\u8d25 --> maxEcpmObject == null --> biddingPlanList?.size = ";
                ((StringBuilder)object5).append((String)object3);
                ((StringBuilder)object5).append(n17);
                object = ((StringBuilder)object5).toString();
                object6 = new TAdErrorCode(n16, (String)object);
                this.i((TAdErrorCode)object6);
            } else {
                object5 = new ArrayList();
                object = ((Iterable)object).iterator();
                while (true) {
                    n16 = object.hasNext() ? 1 : 0;
                    boolean bl2 = false;
                    object3 = null;
                    if (n16 == 0) break;
                    object2 = ((BiddingIntermediateMaterialBean)object.next()).getEcpm();
                    if (object2 != null) {
                        object3 = ((Double)object2).toString();
                    }
                    object5.add(object3);
                }
                object = ((BiddingIntermediateMaterialBean)object6).getEcpm();
                object2 = ((BiddingIntermediateMaterialBean)object6).getPlans();
                if (object2 != null) {
                    object2 = ((AdPlans)object2).getId();
                } else {
                    n16 = 0;
                    object2 = null;
                }
                object4 = ((BiddingIntermediateMaterialBean)object6).getPlans();
                if (object4 != null) {
                    object3 = ((AdPlans)object4).getName();
                }
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("onBiddingLoad() --> \u7ade\u4ef7\u5b8c\u6210 --> ecpmList = ");
                ((StringBuilder)object4).append(object5);
                object5 = " --> ecpm = ";
                ((StringBuilder)object4).append((String)object5);
                ((StringBuilder)object4).append(object);
                ((StringBuilder)object4).append(" --> plans?.id = ");
                ((StringBuilder)object4).append((String)object2);
                object = " --> plans?.name = ";
                ((StringBuilder)object4).append((String)object);
                ((StringBuilder)object4).append((String)object3);
                string3 = ((StringBuilder)object4).toString();
                n11 = 4;
                int n18 = 3;
                n13 = 0;
                n10 = 0;
                AbsAdBidding absAdBidding = this;
                oi.b$a.c(this, n18, string3, null, false, n11, null);
                this.j((BiddingIntermediateMaterialBean)object6);
            }
        } else {
            object5 = this.m0(n8, (List)object);
            boolean bl3 = object5.isEmpty();
            if (bl3) {
                int n19 = object.size();
                object5 = new StringBuilder();
                object3 = "\u7ade\u4ef7\u5931\u8d25 --> maxEcpmBiddingPlanList == null --> biddingPlanList?.size = ";
                ((StringBuilder)object5).append((String)object3);
                ((StringBuilder)object5).append(n19);
                object = ((StringBuilder)object5).toString();
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n16, (String)object);
                this.i(tAdErrorCode);
            } else {
                int n20 = object5.size();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("onBiddingLoad() --> \u7ade\u4ef7\u5b8c\u6210 --> fetchCount = ");
                ((StringBuilder)object2).append(n8);
                String string4 = " --> maxEcpmObject.size = ";
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append(n20);
                String string5 = ((StringBuilder)object2).toString();
                n13 = 4;
                n10 = 0;
                int n21 = 3;
                boolean bl4 = false;
                string2 = null;
                string3 = null;
                object3 = this;
                oi.b$a.c(this, n21, string5, null, false, n13, null);
                this.k((List)object5);
            }
        }
    }

    public static /* synthetic */ void E(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.E0(absAdBidding, biddingIntermediateMaterialBean);
    }

    private static final void E0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.l(biddingIntermediateMaterialBean);
        }
    }

    public static /* synthetic */ void F(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.H0(absAdBidding, biddingIntermediateMaterialBean);
    }

    private static final void F0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.m(biddingIntermediateMaterialBean);
        }
    }

    public static /* synthetic */ void G(AbsAdBidding absAdBidding, TAdErrorCode tAdErrorCode) {
        AbsAdBidding.A0(absAdBidding, tAdErrorCode);
    }

    private static final void G0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.n(biddingIntermediateMaterialBean);
        }
    }

    public static final /* synthetic */ Object H(AbsAdBidding absAdBidding, List list2, int n8, Continuation continuation) {
        return absAdBidding.T(list2, n8, continuation);
    }

    private static final void H0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.o(biddingIntermediateMaterialBean);
        }
    }

    public static final /* synthetic */ Object I(AbsAdBidding absAdBidding, String string2, Continuation continuation) {
        return absAdBidding.Y(string2, continuation);
    }

    private static final void I0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.p(biddingIntermediateMaterialBean);
        }
    }

    public static final /* synthetic */ List J(AbsAdBidding absAdBidding) {
        return absAdBidding.p;
    }

    public static final /* synthetic */ Object K(AbsAdBidding absAdBidding, List list2, int n8, Continuation continuation) {
        return absAdBidding.d0(list2, n8, continuation);
    }

    public static final /* synthetic */ n0 L(AbsAdBidding absAdBidding) {
        return absAdBidding.u;
    }

    public static final /* synthetic */ long M(AbsAdBidding absAdBidding) {
        return absAdBidding.e0();
    }

    public static final /* synthetic */ AtomicBoolean N(AbsAdBidding absAdBidding) {
        return absAdBidding.o;
    }

    public static final /* synthetic */ Handler O(AbsAdBidding absAdBidding) {
        return absAdBidding.n;
    }

    public static final /* synthetic */ boolean P(AbsAdBidding absAdBidding, List list2) {
        return absAdBidding.q0(list2);
    }

    public static final /* synthetic */ void Q(AbsAdBidding absAdBidding, List list2) {
        absAdBidding.p = list2;
    }

    public static final /* synthetic */ void R(AbsAdBidding absAdBidding, int n8) {
        absAdBidding.k = n8;
    }

    public static /* synthetic */ void R0(AbsAdBidding object, Activity activity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 4) != 0) {
                bl = true;
            }
            ((AbsAdBidding)object).Q0(activity, biddingIntermediateMaterialBean, bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAdActivity");
        throw object;
    }

    /*
     * Unable to fully structure code
     */
    private final Object T(List var1_1, int var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof AbsAdBidding$bidding$1;
        if (!var4_4) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (AbsAdBidding$bidding$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new AbsAdBidding$bidding$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 1;
        if (var7_7 == 0) ** GOTO lbl23
        if (var7_7 == var8_8) {
            var2_2 = var5_5.I$0;
            ResultKt.b(var3_3);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var3_3);
            var10_10 = 12;
            var11_11 = 3;
            var12_12 = "bidding() --> \u6267\u884c\u7ade\u4ef7\u73af\u8282";
            var13_13 = this;
            oi.b$a.c(this, var11_11, var12_12, null, false, var10_10, null);
            var5_5.I$0 = var2_2;
            var5_5.label = var8_8;
            var3_3 = this.d0((List)var1_1, var2_2, (Continuation)var5_5);
            if (var3_3 == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (List)var3_3;
        var14_14 = var3_3.size();
        var5_5 = new StringBuilder();
        var5_5.append("bidding() --> \u7ade\u4ef7\u7ed3\u679c biddingPlanList size = ");
        var5_5.append(var14_14);
        var13_13 = var5_5.toString();
        oi.b$a.c(this, 3, (String)var13_13, null, false, 12, null);
        this.D0(var2_2, (List)var3_3);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object Y(String var1_1, Continuation var2_2) {
        block11: {
            block10: {
                block8: {
                    block9: {
                        var3_3 = var2_2 instanceof AbsAdBidding$generalBidding$1;
                        if (!var3_3) ** GOTO lbl-1000
                        var4_4 = var2_2;
                        var4_4 = (AbsAdBidding$generalBidding$1)var2_2;
                        var5_5 = var4_4.label;
                        var6_6 = -1 << -1;
                        var7_7 = var5_5 & var6_6;
                        if (var7_7 != 0) {
                            var4_4.label = var5_5 -= var6_6;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var4_4 = new AbsAdBidding$generalBidding$1(this, (Continuation)var2_2);
                        }
                        var2_2 = var4_4.result;
                        var8_8 = IntrinsicsKt.f();
                        var6_6 = var4_4.label;
                        var7_7 = 1;
                        if (var6_6 == 0) break block8;
                        if (var6_6 != var7_7) break block9;
                        ResultKt.b(var2_2);
                        break block10;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var2_2);
                var2_2 = this.o;
                var6_6 = 0;
                var9_9 = null;
                var10_10 = var2_2.compareAndSet(false, (boolean)var7_7);
                if (!var10_10) {
                    var2_2 = new StringBuilder();
                    var2_2.append("generalBidding() --> \u5df2\u7ecf\u5904\u7406\u8fc7\uff0c\u5ffd\u7565\u672c\u6b21\u8c03\u7528 --> ");
                    var2_2.append((String)var1_1);
                    var11_11 = var2_2.toString();
                    var8_8 = this;
                    oi.b$a.c(this, 3, var11_11, null, false, 12, null);
                    return Unit.a;
                }
                var2_2 = this.getSceneId();
                var10_10 = TextUtils.isEmpty((CharSequence)var2_2);
                if (var10_10) {
                    var2_2 = new StringBuilder();
                    var2_2.append("generalBidding() --> \u573a\u666f\u5df2\u7ecf\u88ab\u56de\u6536\uff0c\u4e0d\u6267\u884c\u7ade\u4ef7\u903b\u8f91 --> ");
                    var2_2.append((String)var1_1);
                    var11_12 = var2_2.toString();
                    var8_8 = this;
                    oi.b$a.c(this, 6, var11_12, null, false, 12, null);
                    return Unit.a;
                }
                var2_2 = this.p;
                if (var2_2 != null && (var10_10 = (var2_2 = (Collection)var2_2).isEmpty() ^ var7_7) == var7_7) {
                    var2_2 = this.n;
                    var6_6 = 0;
                    var9_9 = null;
                    var2_2.removeCallbacksAndMessages(null);
                    var2_2 = new StringBuilder();
                    var12_13 = "generalBidding() --> \u5e7f\u544a\u5df2\u7ecf\u51c6\u5907\u597d\uff0c\u5f00\u59cb\u7ade\u4ef7 ---> ";
                    var2_2.append(var12_13);
                    var2_2.append((String)var1_1);
                    var13_14 = var2_2.toString();
                    var14_15 = 12;
                    var15_16 = 3;
                    oi.b$a.c(this, var15_16, var13_14, null, false, var14_15, null);
                    var1_1 = this.p;
                    if (var1_1 != null) {
                        var1_1 = (Collection)var1_1;
                        var9_9 = CollectionsKt.U0((Collection)var1_1);
                    }
                    var16_17 = this.k;
                    var4_4.label = var7_7;
                    var1_1 = this.T(var9_9, var16_17, var4_4);
                    if (var1_1 == var8_8) {
                        return var8_8;
                    } else {
                        ** GOTO lbl77
                    }
                }
                break block11;
            }
            var1_1 = this.p;
            if (var1_1 != null) {
                var1_1.clear();
            }
        }
        return Unit.a;
    }

    private final AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum Z() {
        return this.j;
    }

    static /* synthetic */ Object c0(AbsAdBidding absAdBidding, Continuation continuation) {
        AdPlansStorageManager adPlansStorageManager = AdPlansStorageManager.a;
        String string2 = absAdBidding.getSceneId();
        Map map2 = absAdBidding.g0();
        String string3 = absAdBidding.getLogTag();
        AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray = new AdPlanSourceManager$AdPlanEnum[]{};
        return adPlansStorageManager.h(string2, map2, string3, adPlanSourceManager$AdPlanEnumArray, continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object d0(List var1_1, int var2_2, Continuation var3_3) {
        block20: {
            block21: {
                block22: {
                    var4_4 = this;
                    var5_5 = var3_3;
                    var6_6 = var3_3 instanceof AbsAdBidding$getBiddingPlan$1;
                    if (var6_6 != 0) {
                        var7_7 = var3_3;
                        var7_7 = (AbsAdBidding$getBiddingPlan$1)var3_3;
                        var8_8 = var7_7.label;
                        var9_9 = -1 << -1;
                        var10_10 = var8_8 & var9_9;
                        if (var10_10 != 0) {
                            var7_7.label = var8_8 -= var9_9;
lbl12:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
                        }
                    }
                    var7_7 = new AbsAdBidding$getBiddingPlan$1(var4_4, (Continuation)var5_5);
                    ** while (true)
                    var11_11 = var7_7;
                    var5_5 = var7_7.result;
                    var12_12 = IntrinsicsKt.f();
                    var6_6 = var7_7.label;
                    var13_13 = 1;
                    var14_14 = 1.4E-45f;
                    var15_15 = 2;
                    var16_16 = 0;
                    var17_17 = 0.0f;
                    var18_18 = null;
                    if (var6_6 == 0) break block20;
                    if (var6_6 == var13_13) break block21;
                    if (var6_6 != var15_15) break block22;
                    var6_6 = var7_7.I$0;
                    var19_19 = (AdPlans)var7_7.L$2;
                    var20_20 = (Iterator)var7_7.L$1;
                    var21_21 = (List)var7_7.L$0;
                    ResultKt.b(var5_5);
                    var22_22 = var19_19;
                    var23_23 = var20_20;
                    var24_24 = var21_21;
                    var25_25 = var7_7;
                    var26_26 = var6_6;
                    ** GOTO lbl195
                }
                var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var5_5;
            }
            var6_6 = var7_7.I$0;
            var19_19 = (AdPlans)var7_7.L$2;
            var20_20 = (Iterator)var7_7.L$1;
            var21_21 = (List)var7_7.L$0;
            ResultKt.b(var5_5);
            var27_27 = var19_19;
            var24_24 = var21_21;
            var28_28 = var7_7;
            var16_16 = var13_13;
            var17_17 = var14_14;
            var26_26 = var6_6;
            var23_23 = var20_20;
            ** GOTO lbl331
        }
        ResultKt.b(var5_5);
        var29_29 = new ArrayList();
        var22_22 = this.s0(var1_1);
        var30_30 = var22_22.size();
        var7_7 = new StringBuilder();
        var7_7.append("getBiddingPlan() --> \u8fc7\u6ee4\u7ed3\u679csize = ");
        var7_7.append((int)var30_30);
        var19_19 = var7_7.toString();
        var31_31 = 12;
        var24_24 = null;
        var6_6 = 3;
        var9_9 = 0;
        var20_20 = null;
        var10_10 = 0;
        var21_21 = null;
        var5_5 = this;
        oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
        var5_5 = ((Iterable)var22_22).iterator();
        var27_27 = var11_11;
        var22_22 = var29_29;
        var26_26 = var2_2;
        var29_29 = var5_5;
        while (var30_30 = (boolean)var29_29.hasNext()) {
            block19: {
                block25: {
                    block28: {
                        block26: {
                            block27: {
                                block23: {
                                    block24: {
                                        var24_24 = var5_5 = var29_29.next();
                                        var24_24 = (AdPlans)var5_5;
                                        var5_5 = var24_24.getAdSource();
                                        var7_7 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue();
                                        var6_6 = (int)Intrinsics.c(var5_5, var7_7);
                                        var8_8 = 0;
                                        var19_19 = null;
                                        if (var6_6 == 0) break block23;
                                        var5_5 = com.transsion.ad.scene.c.a;
                                        var7_7 = this.getSceneId();
                                        var30_30 = com.transsion.ad.scene.c.b((com.transsion.ad.scene.c)var5_5, (String)var7_7, false, var15_15, null);
                                        if (var30_30) break block24;
                                        var5_5 = com.transsion.ad.scene.a.a;
                                        var7_7 = this.getSceneId();
                                        var6_6 = (int)TextUtils.isEmpty((CharSequence)(var7_7 = var5_5.h((String)var7_7)));
                                        if (var6_6 != 0 && (var30_30 = TextUtils.isEmpty((CharSequence)(var5_5 = var5_5.i((String)(var7_7 = this.getSceneId())))))) {
                                            var31_31 = 4;
                                            var24_24 = null;
                                            var6_6 = 5;
                                            var19_19 = "hiSavanaPlacementId is empty";
                                            var9_9 = 0;
                                            var20_20 = null;
                                            var10_10 = 0;
                                            var21_21 = null;
                                            var5_5 = this;
                                            oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
lbl109:
                                            // 3 sources

                                            while (true) {
                                                var32_32 = 0;
                                                var16_16 = var13_13;
                                                var17_17 = var14_14;
                                                break block19;
                                                break;
                                            }
                                        }
                                        var4_4.S((List)var22_22, (AdPlans)var24_24, var26_26);
                                        ** GOTO lbl109
                                    }
                                    var31_31 = 4;
                                    var24_24 = null;
                                    var6_6 = 5;
                                    var19_19 = "\u7a0b\u5e8f\u5316\u5e7f\u544a\u573a\u666f\u5173\u95ed";
                                    var9_9 = 0;
                                    var20_20 = null;
                                    var10_10 = 0;
                                    var21_21 = null;
                                    var5_5 = this;
                                    oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                                    ** continue;
                                }
                                var7_7 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS_REFERRAL.getValue();
                                var6_6 = (int)Intrinsics.c(var5_5, var7_7);
                                if (var6_6 != 0 || (var6_6 = (int)Intrinsics.c(var5_5, var7_7 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_PS.getValue())) != 0) break block25;
                                var7_7 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue();
                                var30_30 = Intrinsics.c(var5_5, var7_7);
                                if (!var30_30) break block26;
                                var5_5 = com.transsion.ad.scene.c.a;
                                var7_7 = this.getSceneId();
                                var30_30 = com.transsion.ad.scene.c.d((com.transsion.ad.scene.c)var5_5, (String)var7_7, false, var15_15, null);
                                if (var30_30) break block27;
                                var5_5 = this.getSceneId();
                                var7_7 = new StringBuilder();
                                var7_7.append((String)var5_5);
                                var7_7.append(" H5 \u573a\u666f\u5df2\u6253\u5f00");
                                var19_19 = var7_7.toString();
                                var31_31 = 12;
                                var6_6 = 3;
                                var9_9 = 0;
                                var20_20 = null;
                                var10_10 = 0;
                                var21_21 = null;
                                var5_5 = this;
                                var23_23 = var24_24;
                                var24_24 = null;
                                oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                                var5_5 = AdPlanUtil.a.a((AdPlans)var23_23);
                                if (var5_5 != null && (var5_5 = var5_5.getH5Link()) != null) lbl-1000:
                                // 2 sources

                                {
                                    while (true) {
                                        continue;
                                        break;
                                    }
                                }
                                var5_5 = "";
                                ** continue;
                                var24_24 = var5_5;
                                var5_5 = this.getSceneId();
                                var7_7 = new StringBuilder();
                                var7_7.append((String)var5_5);
                                var7_7.append(" H5 \u573a\u666f url = ");
                                var7_7.append((String)var24_24);
                                var19_19 = var7_7.toString();
                                var31_31 = 12;
                                var6_6 = 3;
                                var9_9 = 0;
                                var20_20 = null;
                                var10_10 = 0;
                                var21_21 = null;
                                var5_5 = this;
                                var18_18 = var24_24;
                                var24_24 = null;
                                oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                                var5_5 = TWebViewAdCacheManager.a;
                                var27_27.L$0 = var22_22;
                                var27_27.L$1 = var29_29;
                                var27_27.L$2 = var23_23;
                                var27_27.I$0 = var26_26;
                                var27_27.label = var15_15;
                                var5_5 = var5_5.j((String)var18_18, (Continuation)var27_27);
                                if (var5_5 == var12_12) {
                                    return var12_12;
                                }
                                var24_24 = var22_22;
                                var25_25 = var27_27;
                                var22_22 = var23_23;
                                var23_23 = var29_29;
lbl195:
                                // 2 sources

                                var5_5 = (Boolean)var5_5;
                                var30_30 = var5_5.booleanValue();
                                if (var30_30) {
                                    var29_29 = var22_22.getBidEcpmCent();
                                    var33_33 = this.getSceneId();
                                    var34_34 = Boxing.a(false);
                                    var35_35 = 1656;
                                    var36_36 = 0;
                                    var27_27 = null;
                                    var37_37 = null;
                                    var38_38 = null;
                                    var39_39 = 107;
                                    var18_18 = var5_5;
                                    var5_5 = new BiddingIntermediateMaterialBean((Double)var29_29, (AdPlans)var22_22, null, null, null, null, null, var34_34, (String)var33_33, null, null, var39_39, var35_35, null);
                                    var24_24.add(var5_5);
                                    var5_5 = this.getSceneId();
                                    var7_7 = new StringBuilder();
                                    var7_7.append((String)var5_5);
                                    var7_7.append(" H5\u5e7f\u544a\u51c6\u5907\u597d\u4e86");
                                    var19_19 = var7_7.toString();
                                    var31_31 = 4;
                                    var16_16 = 0;
                                    var17_17 = 0.0f;
                                    var18_18 = null;
                                    var6_6 = 5;
                                    var9_9 = 0;
                                    var20_20 = null;
                                    var10_10 = 0;
                                    var21_21 = null;
                                    var5_5 = this;
                                    var22_22 = var24_24;
                                    var24_24 = null;
                                    oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                                } else {
                                    var22_22 = var24_24;
                                    var5_5 = this.getSceneId();
                                    var7_7 = new StringBuilder();
                                    var7_7.append((String)var5_5);
                                    var7_7.append(" H5\u5e7f\u544a\u6ca1\u51c6\u5907\u597d");
                                    var19_19 = var7_7.toString();
                                    var31_31 = 4;
                                    var24_24 = null;
                                    var6_6 = 5;
                                    var9_9 = 0;
                                    var20_20 = null;
                                    var10_10 = 0;
                                    var21_21 = null;
                                    var5_5 = this;
                                    oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                                }
                                var29_29 = var23_23;
                                var27_27 = var25_25;
lbl251:
                                // 4 sources

                                while (true) {
                                    var16_16 = 1;
                                    var17_17 = 1.4E-45f;
                                    var32_32 = 0;
                                    break block19;
                                    break;
                                }
                            }
                            var5_5 = this.getSceneId();
                            var7_7 = new StringBuilder();
                            var7_7.append((String)var5_5);
                            var7_7.append(" H5 \u5e7f\u544a\u573a\u666f\u5173\u95ed");
                            var19_19 = var7_7.toString();
                            var31_31 = 4;
                            var24_24 = null;
                            var6_6 = 5;
                            var9_9 = 0;
                            var20_20 = null;
                            var10_10 = 0;
                            var21_21 = null;
                            var5_5 = this;
                            oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                            ** GOTO lbl251
                        }
                        var23_23 = var24_24;
                        var5_5 = com.transsion.ad.scene.c.a;
                        var7_7 = this.getSceneId();
                        var9_9 = 0;
                        var20_20 = null;
                        var30_30 = com.transsion.ad.scene.c.d((com.transsion.ad.scene.c)var5_5, (String)var7_7, false, var15_15, null);
                        if (var30_30) break block28;
                        var37_37 = var24_24.getBidEcpmCent();
                        var40_40 = this.getSceneId();
                        var41_41 = Boxing.a(false);
                        var32_32 = 1656;
                        var34_34 = null;
                        var33_33 = null;
                        var38_38 = null;
                        var36_36 = 0;
                        var25_25 = null;
                        var42_42 = 102;
                        var5_5 = new BiddingIntermediateMaterialBean(var37_37, (AdPlans)var24_24, null, null, null, null, null, var41_41, var40_40, null, null, var42_42, var32_32, null);
                        var30_30 = var22_22.add(var5_5);
                        Boxing.a(var30_30);
                        ** GOTO lbl251
                    }
                    var31_31 = 4;
                    var24_24 = null;
                    var6_6 = 5;
                    var19_19 = "\u5305\u65ad\u5e7f\u544a\u573a\u666f\u5173\u95ed";
                    var9_9 = 0;
                    var20_20 = null;
                    var10_10 = 0;
                    var21_21 = null;
                    var5_5 = this;
                    oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                    ** continue;
                }
                var23_23 = var24_24;
                var5_5 = com.transsion.ad.scene.c.a;
                var7_7 = this.getSceneId();
                var9_9 = 0;
                var20_20 = null;
                var30_30 = com.transsion.ad.scene.c.d((com.transsion.ad.scene.c)var5_5, (String)var7_7, false, var15_15, null);
                if (!var30_30) {
                    var5_5 = PsOfferProvider.a;
                    var27_27.L$0 = var22_22;
                    var27_27.L$1 = var29_29;
                    var27_27.L$2 = var24_24;
                    var27_27.I$0 = var26_26;
                    var16_16 = 1;
                    var17_17 = 1.4E-45f;
                    var27_27.label = var16_16;
                    if ((var5_5 = var5_5.e((AdPlans)var24_24, (Continuation)var27_27)) == var12_12) {
                        return var12_12;
                    }
                    var24_24 = var22_22;
                    var28_28 = var27_27;
                    var27_27 = var23_23;
                    var23_23 = var29_29;
lbl331:
                    // 2 sources

                    var5_5 = (Boolean)var5_5;
                    var30_30 = var5_5.booleanValue();
                    if (var30_30) {
                        var22_22 = var27_27.getBidEcpmCent();
                        var38_38 = this.getSceneId();
                        var32_32 = 0;
                        var33_33 = Boxing.a(false);
                        var36_36 = 1656;
                        var25_25 = null;
                        var37_37 = null;
                        var34_34 = null;
                        var39_39 = 0;
                        var41_41 = null;
                        var35_35 = 102;
                        var29_29 = var5_5;
                        var5_5 = new BiddingIntermediateMaterialBean((Double)var22_22, (AdPlans)var27_27, null, null, null, null, null, (Boolean)var33_33, var38_38, null, null, var35_35, var36_36, null);
                        var30_30 = var24_24.add(var5_5);
                        Boxing.a(var30_30);
                        var22_22 = var24_24;
                    } else {
                        var32_32 = 0;
                        var5_5 = var27_27.getName();
                        var7_7 = new StringBuilder();
                        var7_7.append("PS Offer \u83b7\u53d6\u5931\u8d25\uff0cname = ");
                        var7_7.append((String)var5_5);
                        var19_19 = var7_7.toString();
                        var31_31 = 4;
                        var29_29 = null;
                        var6_6 = 5;
                        var9_9 = 0;
                        var20_20 = null;
                        var10_10 = 0;
                        var21_21 = null;
                        var5_5 = this;
                        var22_22 = var24_24;
                        var24_24 = null;
                        oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                    }
                    var29_29 = var23_23;
                    var27_27 = var28_28;
                } else {
                    var16_16 = 1;
                    var17_17 = 1.4E-45f;
                    var32_32 = 0;
                    var31_31 = 4;
                    var24_24 = null;
                    var6_6 = 5;
                    var19_19 = "\u5305\u65ad\u5e7f\u544a\u573a\u666f\u5173\u95ed";
                    var9_9 = 0;
                    var20_20 = null;
                    var10_10 = 0;
                    var21_21 = null;
                    var5_5 = this;
                    oi.b$a.c(this, var6_6, (String)var19_19, null, false, var31_31, null);
                }
            }
            var13_13 = var16_16;
            var14_14 = var17_17;
            var16_16 = 0;
            var18_18 = null;
            var17_17 = 0.0f;
        }
        return var22_22;
    }

    private final long e0() {
        long l8;
        int n8;
        Object object = com.transsion.ad.scene.c.a;
        String string2 = this.getSceneId();
        int n9 = com.transsion.ad.scene.c.b((com.transsion.ad.scene.c)object, string2, false, n8 = 2, null);
        if (n9 == 0 && (n9 = this.r0()) == 0) {
            object = com.transsion.ad.scene.a.a;
            string2 = this.getSceneId();
            n9 = com.transsion.ad.scene.a.c((com.transsion.ad.scene.a)object, string2, 0, n8, null);
            l8 = n9;
            long l9 = 1000L;
            l8 *= l9;
        } else {
            l8 = 0L;
        }
        return l8;
    }

    private final BiddingIntermediateMaterialBean l0(List iterable) {
        boolean bl;
        Object object = iterable;
        object = iterable;
        if (object != null && !(bl = object.isEmpty())) {
            iterable = iterable;
            object = new AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$compareBy$1();
            AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1 absAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1 = new AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1((Comparator)object);
            return (BiddingIntermediateMaterialBean)CollectionsKt.x0(iterable, absAdBidding$getMaxEcpmBiddingPlan$$inlined$thenBy$1);
        }
        object = this;
        oi.b$a.c(this, 5, "getMaxEcpmBiddingPlan() --> biddingList.isNullOrEmpty() == true", null, false, 4, null);
        return null;
    }

    private final List m0(int n8, List iterable) {
        boolean bl;
        Object object = iterable;
        object = iterable;
        if (object != null && !(bl = object.isEmpty()) && n8 > 0) {
            iterable = iterable;
            object = new AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$compareByDescending$1();
            AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1 absAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1 = new AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1((Comparator)object);
            return CollectionsKt.U0(CollectionsKt.K0(CollectionsKt.I0(iterable, absAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1), n8));
        }
        ArrayList arrayList = new ArrayList();
        return arrayList;
    }

    private final boolean q0(List object) {
        boolean bl;
        block4: {
            Object object2;
            boolean bl2;
            block3: {
                object = (Iterable)object;
                bl2 = object instanceof Collection;
                bl = false;
                if (!bl2) break block3;
                object2 = object;
                object2 = (Collection)object;
                bl2 = object2.isEmpty();
                if (bl2) break block4;
            }
            object = object.iterator();
            while (bl2 = object.hasNext()) {
                AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.a;
                object2 = (AdPlans)object.next();
                bl2 = adPlanSourceManager.e((AdPlans)object2);
                if (!bl2) continue;
                bl = true;
                break;
            }
        }
        return bl;
    }

    private final List s0(List iterator) {
        Object object;
        boolean bl;
        int n8;
        Object object2;
        boolean bl2;
        if (iterator == null) {
            iterator = new ArrayList();
            return iterator;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object3 = new ArrayList();
        ArrayList<AdPlans> arrayList2 = new ArrayList<AdPlans>();
        iterator = ((Iterable)((Object)iterator)).iterator();
        while (bl2 = iterator.hasNext()) {
            String string2;
            object2 = (AdPlans)iterator.next();
            String string3 = ((AdPlans)object2).getAdSource();
            boolean bl3 = Intrinsics.c(string3, string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue());
            if (bl3) {
                object3.add(object2);
                continue;
            }
            string2 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_H5.getValue();
            boolean bl4 = Intrinsics.c(string3, string2);
            if (bl4) {
                arrayList2.add((AdPlans)object2);
                continue;
            }
            arrayList.add(object2);
        }
        int n9 = object3.isEmpty();
        bl2 = false;
        object2 = null;
        double d9 = 0.0;
        if (n9 == 0) {
            iterator = object3.iterator();
            n8 = iterator.hasNext();
            if (n8 == 0) {
                n8 = 0;
                object3 = null;
            } else {
                object3 = iterator.next();
                bl = iterator.hasNext();
                if (bl) {
                    boolean bl5;
                    object = object3;
                    object = ((AdPlans)object3).getBidEcpmCent();
                    double d10 = object != null ? (Double)object : d9;
                    do {
                        Object e9 = iterator.next();
                        Object object4 = e9;
                        object4 = ((AdPlans)e9).getBidEcpmCent();
                        double d11 = object4 != null ? (Double)object4 : d9;
                        int n10 = Double.compare(d10, d11);
                        if (n10 >= 0) continue;
                        object3 = e9;
                        d10 = d11;
                    } while (bl5 = iterator.hasNext());
                }
            }
            object3 = (AdPlans)object3;
            if (object3 != null) {
                arrayList.add(object3);
            }
        }
        if ((n9 = arrayList2.isEmpty()) == 0) {
            iterator = arrayList2.iterator();
            n8 = iterator.hasNext();
            if (n8 != 0) {
                object2 = iterator.next();
                n8 = iterator.hasNext() ? 1 : 0;
                if (n8 != 0) {
                    object3 = object2;
                    object3 = ((AdPlans)object2).getBidEcpmCent();
                    double d12 = object3 != null ? (Double)object3 : d9;
                    do {
                        Object object5 = object = iterator.next();
                        object5 = ((AdPlans)object).getBidEcpmCent();
                        double d13 = object5 != null ? (Double)object5 : d9;
                        int n11 = Double.compare(d12, d13);
                        if (n11 >= 0) continue;
                        object2 = object;
                        d12 = d13;
                    } while (bl = iterator.hasNext());
                }
            }
            if (object2 != null) {
                arrayList.add(object2);
            }
        }
        if ((n9 = arrayList.size()) > (n8 = 1)) {
            iterator = new AbsAdBidding$hiAdPlanDeduplication$$inlined$sortByDescending$1();
            CollectionsKt.A(arrayList, (Comparator)((Object)iterator));
        }
        return arrayList;
    }

    private final Object t0(boolean bl, int n8, Continuation continuation) {
        Object object;
        AbsAdBidding$innerLoadAd$2 absAdBidding$innerLoadAd$2;
        i0 i02 = y0.b();
        Object object2 = kotlinx.coroutines.i.g(i02, absAdBidding$innerLoadAd$2 = new AbsAdBidding$innerLoadAd$2(this, bl, n8, null), continuation);
        if (object2 == (object = IntrinsicsKt.f())) {
            return object2;
        }
        return Unit.a;
    }

    public static /* synthetic */ Object w0(AbsAdBidding object, int n8, boolean bl, Continuation continuation, int n9, Object object2) {
        if (object2 == null) {
            int n10 = n9 & 1;
            if (n10 != 0) {
                n8 = 1;
            }
            if ((n9 &= 2) != 0) {
                bl = false;
            }
            return ((AbsAdBidding)object).v0(n8, bl, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAd");
        throw object;
    }

    public static /* synthetic */ void x(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.C0(absAdBidding, biddingIntermediateMaterialBean);
    }

    public static /* synthetic */ void y(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.G0(absAdBidding, biddingIntermediateMaterialBean);
    }

    private static final void y0(AbsAdBidding a9, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long l8) {
        if ((a9 = ((AbsAdBidding)a9).j0()) != null) {
            a9.d(biddingIntermediateMaterialBean, l8);
        }
    }

    public static /* synthetic */ void z(AbsAdBidding absAdBidding, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AbsAdBidding.F0(absAdBidding, biddingIntermediateMaterialBean);
    }

    private static final void z0(String string2) {
        Object object = MBAd.a.c();
        if (object != null && (object = ((MBAd$a)object).e()) != null) {
            object.b(string2);
        }
    }

    public final AbsAdBidding J0(AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum) {
        this.j = adOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
        return this;
    }

    public final AbsAdBidding K0(Integer n8) {
        this.i = n8;
        return this;
    }

    public final AbsAdBidding L0(Context context) {
        Intrinsics.h(context, "context");
        this.h = context;
        return this;
    }

    public final AbsAdBidding M0(Map map2) {
        this.f = map2;
        return this;
    }

    public final AbsAdBidding N0(di.a a9) {
        this.g = a9;
        return this;
    }

    public final AbsAdBidding O0(String string2) {
        this.d = string2;
        return this;
    }

    public final AbsAdBidding P0(String string2) {
        this.e = string2;
        return this;
    }

    public final void Q0(Activity object, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, boolean bl) {
        int n8;
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Object object2 = v.a;
        boolean bl2 = ((v)object2).b();
        if (bl2) {
            if (biddingIntermediateMaterialBean != null) {
                object = "\u5f53\u524d\u5df2\u7ecf\u6709Activity\u5728\u5c55\u793a\u5e7f\u544a\u4e86\uff0c\u8bf7\u52ff\u91cd\u590d\u5c55\u793a\u5e7f\u544a!";
                biddingIntermediateMaterialBean.setErrorMsg((String)object);
            }
            this.p(biddingIntermediateMaterialBean);
            return;
        }
        ((v)object2).d();
        boolean bl3 = object instanceof AppCompatActivity;
        if (bl3) {
            object2 = object;
            object2 = (AppCompatActivity)object;
        } else {
            bl3 = false;
            object2 = null;
        }
        if (object2 == null || (lifecycleCoroutineScope = androidx.lifecycle.v.a((u)object2)) == null || (object = kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, (Function2)(object2 = new AbsAdBidding$startAdActivity$1(biddingIntermediateMaterialBean, (Activity)object, this, bl, null)), n8 = 3, null)) == null) {
            if (biddingIntermediateMaterialBean != null) {
                object = "activity is empty";
                biddingIntermediateMaterialBean.setErrorMsg((String)object);
            }
            this.p(biddingIntermediateMaterialBean);
            object = Unit.a;
        }
    }

    public abstract void S(List var1, AdPlans var2, int var3);

    public boolean U() {
        return false;
    }

    public void V() {
        Object object = this.t;
        int n8 = 1;
        t1$a.b((t1)object, null, n8, null);
        object = com.transsion.ad.bidding.splash.a.n;
        String string2 = this.getSceneId();
        object = ((a$a)object).a(string2);
        if (object != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).c(this);
        }
        object = com.transsion.ad.bidding.interstitial.l.j;
        string2 = this.getSceneId();
        if ((object = ((l$a)object).b(string2)) != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).c(this);
        }
        object = com.transsion.ad.bidding.video.q.j;
        string2 = this.getSceneId();
        if ((object = ((q$a)object).b(string2)) != null) {
            ((AbsBiddingInterceptHiSavanaAdManager)object).c(this);
        }
        if ((object = this.h0()) != null) {
            ((AbsBiddingBuyOutGemini)object).b();
        }
        this.N0(null);
        this.M0(null);
        this.h = null;
        object = this.p;
        if (object != null) {
            object.clear();
        }
        this.n.removeCallbacksAndMessages(null);
        this.q = null;
        oi.b$a.c(this, 3, "destroy() --> \u8d44\u6e90\u56de\u6536", null, false, 4, null);
    }

    public final int W(BiddingIntermediateMaterialBean parcelable) {
        AdPlanSourceManager adPlanSourceManager;
        boolean bl;
        int n8 = 102;
        if (parcelable != null && (bl = (adPlanSourceManager = AdPlanSourceManager.a).c((AdPlans)(parcelable = parcelable.getPlans())))) {
            n8 = 107;
        }
        return n8;
    }

    public final Object X(Continuation continuation) {
        i0 i02 = y0.b();
        AbsAdBidding$fetchH5LinkIfH5Ad$2 absAdBidding$fetchH5LinkIfH5Ad$2 = new AbsAdBidding$fetchH5LinkIfH5Ad$2(this, null);
        return kotlinx.coroutines.i.g(i02, absAdBidding$fetchH5LinkIfH5Ad$2, continuation);
    }

    public void a(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        int bl;
        Object object;
        Object object2;
        super.a(biddingIntermediateMaterialBean);
        Object object3 = ri.c.a;
        Object object4 = this.p0();
        Object object5 = this.getSceneId();
        AdPlans adPlans2 = null;
        object2 = biddingIntermediateMaterialBean != null && (object2 = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object2).getId() : null;
        int n8 = this.W(biddingIntermediateMaterialBean);
        Object object6 = n8;
        Object object7 = AdPlanUtil.a;
        if (biddingIntermediateMaterialBean != null) {
            object = biddingIntermediateMaterialBean.getPlans();
        } else {
            bl = 0;
            object = null;
        }
        object = ((AdPlanUtil)object7).a((AdPlans)object);
        if (object != null) {
            object = ((AdMaterialList)object).getId();
        } else {
            bl = 0;
            object = null;
        }
        int bl2 = this.a0();
        b$a b$a = pi.b.a;
        Parcelable parcelable = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getPlans() : null;
        boolean bl3 = b$a.a((AdPlans)parcelable);
        parcelable = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getPlans() : null;
        parcelable = ((AdPlanUtil)object7).c((AdPlans)parcelable);
        Object object8 = biddingIntermediateMaterialBean != null && (object7 = biddingIntermediateMaterialBean.getPlans()) != null ? (object7 = ((AdPlans)object7).getBidEcpmCent()) : null;
        Object object9 = biddingIntermediateMaterialBean != null && (object7 = biddingIntermediateMaterialBean.getPlans()) != null ? (object7 = ((AdPlans)object7).getEcpmCent()) : null;
        String string2 = this.o0();
        Object object10 = biddingIntermediateMaterialBean != null && (object7 = biddingIntermediateMaterialBean.getPlans()) != null ? (object7 = ((AdPlans)object7).getAdSource()) : null;
        int n9 = 128;
        object7 = object;
        bl = bl2;
        boolean bl4 = bl3;
        bl3 = false;
        b$a = null;
        ri.c.b((ri.c)object3, (String)object4, object5, (String)object2, (Integer)object6, (String)object, bl, bl4, null, (RecommendInfo)parcelable, (Double)object8, (Long)object9, string2, (String)object10, n9, null);
        object3 = com.transsion.ad.strategy.b.a;
        object4 = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getPlans() : null;
        object5 = this.Z();
        object2 = this.getLogTag();
        object6 = this.getSceneId();
        ((com.transsion.ad.strategy.b)object3).j((AdPlans)object4, (AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum)((Object)object5), (String)object2, (String)object6);
        object3 = PsDbManager.a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans2 = biddingIntermediateMaterialBean.getPlans();
        }
        object4 = adPlans2;
        ((PsDbManager)object3).k(adPlans2);
        this.l(biddingIntermediateMaterialBean);
    }

    public abstract int a0();

    public void b(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.b(biddingIntermediateMaterialBean);
        this.m(biddingIntermediateMaterialBean);
    }

    public Object b0(Continuation continuation) {
        return AbsAdBidding.c0(this, continuation);
    }

    public void c(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        boolean bl;
        AdPlans adPlans2;
        Object object;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        super.c(biddingIntermediateMaterialBean);
        if (biddingIntermediateMaterialBean != null) {
            object = Boolean.TRUE;
            biddingIntermediateMaterialBean.setExpend((Boolean)object);
        }
        object = AttributionProduceManager.c;
        AdPlans adPlans3 = null;
        Object object2 = biddingIntermediateMaterialBean2 != null ? biddingIntermediateMaterialBean.getPlans() : null;
        ((AttributionProduceManager)object).m((AdPlans)object2);
        ri.c c9 = ri.c.a;
        String string2 = this.p0();
        String string3 = this.getSceneId();
        Object object3 = biddingIntermediateMaterialBean2 != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? (object = ((AdPlans)object).getId()) : null;
        int n8 = this.W(biddingIntermediateMaterialBean);
        Integer n9 = n8;
        object = AdPlanUtil.a;
        object2 = biddingIntermediateMaterialBean2 != null ? biddingIntermediateMaterialBean.getPlans() : null;
        object2 = ((AdPlanUtil)object).a((AdPlans)object2);
        Object object4 = object2 != null ? (object2 = ((AdMaterialList)object2).getId()) : null;
        int n10 = this.a0();
        object2 = pi.b.a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans2 = biddingIntermediateMaterialBean.getPlans();
        } else {
            bl = false;
            adPlans2 = null;
        }
        bl = ((b$a)object2).a(adPlans2);
        object2 = biddingIntermediateMaterialBean2 != null ? biddingIntermediateMaterialBean.getPlans() : null;
        RecommendInfo recommendInfo = ((AdPlanUtil)object).c((AdPlans)object2);
        Object object5 = biddingIntermediateMaterialBean2 != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? (object = ((AdPlans)object).getBidEcpmCent()) : null;
        Object object6 = biddingIntermediateMaterialBean2 != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? (object = ((AdPlans)object).getEcpmCent()) : null;
        String string4 = this.o0();
        Object object7 = biddingIntermediateMaterialBean2 != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? (object = ((AdPlans)object).getAdSource()) : null;
        int n11 = 128;
        ri.c.h(c9, string2, string3, (String)object3, n9, (String)object4, n10, bl, null, recommendInfo, (Double)object5, (Long)object6, string4, (String)object7, n11, null);
        object = PsDbManager.a;
        if (biddingIntermediateMaterialBean2 != null) {
            adPlans3 = biddingIntermediateMaterialBean.getPlans();
        }
        ((PsDbManager)object).l(adPlans3);
        this.n(biddingIntermediateMaterialBean);
    }

    public void d(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, long l8) {
        Object object;
        Object object2;
        AbsAdBidding absAdBidding = this;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        long l9 = l8;
        super.d(biddingIntermediateMaterialBean, l8);
        object2 = biddingIntermediateMaterialBean != null && (object2 = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object2).getName() : null;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("onBiddingBuyOutDisplayTimestamp() --> name = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> displayTimestamp = ");
        ((StringBuilder)object3).append(l9);
        Object object4 = ((StringBuilder)object3).toString();
        int n8 = 5;
        int n9 = 0;
        object3 = null;
        h h9 = null;
        object2 = this;
        oi.b$a.c(this, 0, (String)object4, null, false, n8, null);
        object2 = ri.c.a;
        String string2 = this.p0();
        String string3 = this.getSceneId();
        Object object5 = biddingIntermediateMaterialBean2 != null && (object3 = biddingIntermediateMaterialBean.getPlans()) != null ? (object3 = ((AdPlans)object3).getId()) : null;
        object3 = AdPlanUtil.a;
        object4 = biddingIntermediateMaterialBean2 != null ? biddingIntermediateMaterialBean.getPlans() : null;
        object3 = ((AdPlanUtil)object3).a((AdPlans)object4);
        Object object6 = object3 != null ? (object3 = ((AdMaterialList)object3).getId()) : null;
        int n10 = this.a0();
        object3 = pi.b.a;
        object4 = biddingIntermediateMaterialBean2 != null ? biddingIntermediateMaterialBean.getPlans() : null;
        boolean bl = ((b$a)object3).a((AdPlans)object4);
        String string4 = this.o0();
        if (biddingIntermediateMaterialBean2 != null) {
            n9 = biddingIntermediateMaterialBean.getAdSource();
            object = object3 = Integer.valueOf(n9).toString();
        } else {
            object = null;
        }
        Object object7 = biddingIntermediateMaterialBean2 != null && (object3 = biddingIntermediateMaterialBean.getPlans()) != null ? (object3 = ((AdPlans)object3).getAdSource()) : null;
        long l10 = l9;
        l9 = l8;
        ((ri.c)object2).d(string2, string3, (String)object5, l8, (String)object6, n10, bl, string4, (String)object, (String)object7);
        object4 = absAdBidding.r;
        h9 = new h(absAdBidding, biddingIntermediateMaterialBean2, l10);
        ((Handler)object4).post(h9);
    }

    public void f(BiddingIntermediateMaterialBean object) {
        boolean bl;
        boolean bl2;
        Object object2;
        super.f((BiddingIntermediateMaterialBean)object);
        if (object != null && (object2 = ((BiddingIntermediateMaterialBean)object).getPlans()) != null) {
            bl2 = ((AdPlans)object2).getH5LinkPreload();
        } else {
            bl2 = false;
            object2 = null;
        }
        Object object3 = AdPlanUtil.a;
        String string2 = null;
        if (object != null) {
            object = ((BiddingIntermediateMaterialBean)object).getPlans();
        } else {
            bl = false;
            object = null;
        }
        object = ((AdPlanUtil)object3).a((AdPlans)object);
        if (object != null) {
            string2 = ((AdMaterialList)object).getH5Link();
        }
        if (bl2 && !(bl = TextUtils.isEmpty(string2))) {
            object = AdUrlParameterManager.a;
            if (string2 == null) {
                string2 = "";
            }
            object = ((AdUrlParameterManager)object).b(string2, "on Ad show");
            object2 = this.r;
            object3 = new c((String)object);
            ((Handler)object2).post((Runnable)object3);
        }
    }

    public final Context f0() {
        return this.h;
    }

    public void g(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.g(biddingIntermediateMaterialBean);
        this.o(biddingIntermediateMaterialBean);
    }

    public final Map g0() {
        Map map2 = this.f;
        if (map2 == null) {
            map2 = MapsKt.h();
        }
        return map2;
    }

    public String getClassTag() {
        return oi.b$a.a(this);
    }

    public String getSceneId() {
        String string2 = this.d;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public void h(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.h(tAdErrorCode, biddingIntermediateMaterialBean);
        this.p(biddingIntermediateMaterialBean);
    }

    public abstract AbsBiddingBuyOutGemini h0();

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        Object object = tAdErrorCode != null ? tAdErrorCode.getErrorMessage() : null;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onBiddingError() --> errorMessage = ");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        oi.b$a.c(this, 6, string2, null, false, 12, null);
        this.l.set(false);
        object = this.r;
        object2 = new e(this, tAdErrorCode);
        ((Handler)object).post((Runnable)object2);
    }

    public final Integer i0() {
        return this.i;
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AdPlans adPlans2;
        Object object;
        Object object2;
        Integer n8;
        int n9;
        super.j(biddingIntermediateMaterialBean);
        this.q = biddingIntermediateMaterialBean;
        Object object3 = ri.c.a;
        Object object4 = this.p0();
        String string2 = this.getSceneId();
        Object object5 = null;
        if (biddingIntermediateMaterialBean != null) {
            n9 = biddingIntermediateMaterialBean.getAdSource();
            n8 = n9;
        } else {
            n9 = 0;
            n8 = null;
        }
        int n10 = this.a0();
        Object object6 = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getEcpm() : null;
        object2 = biddingIntermediateMaterialBean != null && (object2 = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object2).getId() : null;
        object = biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object).getName() : null;
        Object object7 = new StringBuilder();
        Object object8 = "\u7ade\u4ef7\u6210\u529f --> ecpm = ";
        ((StringBuilder)object7).append((String)object8);
        ((StringBuilder)object7).append(object6);
        ((StringBuilder)object7).append(" -- plans?.id = ");
        ((StringBuilder)object7).append((String)object2);
        ((StringBuilder)object7).append(" -- plans?.name = ");
        ((StringBuilder)object7).append((String)object);
        object6 = ((StringBuilder)object7).toString();
        object2 = BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS;
        object = biddingIntermediateMaterialBean != null ? biddingIntermediateMaterialBean.getEcpm() : null;
        object = String.valueOf(object);
        object7 = biddingIntermediateMaterialBean != null && (object7 = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object7).getId() : null;
        object7 = String.valueOf(object7);
        object8 = biddingIntermediateMaterialBean != null && (object8 = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object8).getName() : null;
        object8 = String.valueOf(object8);
        String string3 = this.o0();
        if (biddingIntermediateMaterialBean != null && (adPlans2 = biddingIntermediateMaterialBean.getPlans()) != null) {
            object5 = adPlans2.getAdSource();
        }
        adPlans2 = object5;
        object5 = n8;
        n9 = n10;
        ((ri.c)object3).e((String)object4, string2, n8, n10, (BiddingStateEnum)((Object)object2), (String)object6, null, (String)object, (String)object7, (String)object8, string3, (String)((Object)adPlans2));
        this.l.set(false);
        object3 = this.r;
        object4 = new b(this, biddingIntermediateMaterialBean);
        ((Handler)object3).post((Runnable)object4);
    }

    public final di.a j0() {
        return this.g;
    }

    public void k(List list2) {
        Object object;
        Object object2;
        AbsAdBidding absAdBidding = this;
        List list3 = list2;
        super.k(list2);
        if (list2 != null) {
            boolean bl;
            object2 = list2;
            object2 = ((Iterable)list2).iterator();
            while (bl = object2.hasNext()) {
                object = (BiddingIntermediateMaterialBean)object2.next();
                String string2 = this.o0();
                ((BiddingIntermediateMaterialBean)object).setSceneSubId(string2);
                string2 = this.getSceneId();
                ((BiddingIntermediateMaterialBean)object).setSceneId(string2);
                ri.c c9 = ri.c.a;
                String string3 = this.p0();
                String string4 = this.getSceneId();
                int n8 = ((BiddingIntermediateMaterialBean)object).getAdSource();
                int n9 = this.a0();
                Object object3 = ((BiddingIntermediateMaterialBean)object).getEcpm();
                Object object4 = ((BiddingIntermediateMaterialBean)object).getPlans();
                Object object5 = null;
                object4 = object4 != null ? ((AdPlans)object4).getId() : null;
                Object object6 = ((BiddingIntermediateMaterialBean)object).getPlans();
                object6 = object6 != null ? ((AdPlans)object6).getName() : null;
                CharSequence charSequence = new StringBuilder();
                String string5 = "\u7ade\u4ef7\u6210\u529f --> ecpm = ";
                charSequence.append(string5);
                charSequence.append(object3);
                charSequence.append(" -- plans?.id = ");
                charSequence.append((String)object4);
                charSequence.append(" -- plans?.name = ");
                charSequence.append((String)object6);
                object6 = charSequence.toString();
                object4 = BiddingStateEnum.BIDDING_REPORT_BIDDING_SUCCESS;
                charSequence = String.valueOf(((BiddingIntermediateMaterialBean)object).getEcpm());
                object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
                object3 = object3 != null ? ((AdPlans)object3).getId() : null;
                string5 = String.valueOf(object3);
                object3 = ((BiddingIntermediateMaterialBean)object).getPlans();
                object3 = object3 != null ? ((AdPlans)object3).getName() : null;
                String string6 = String.valueOf(object3);
                String string7 = this.o0();
                object = ((BiddingIntermediateMaterialBean)object).getPlans();
                Object object7 = object != null ? (object = ((AdPlans)object).getAdSource()) : null;
                object3 = n8;
                bl = false;
                object = null;
                object5 = object6;
                object6 = null;
                c9.e(string3, string4, (Integer)object3, n9, (BiddingStateEnum)((Object)object4), (String)object5, null, (String)charSequence, string5, string6, string7, (String)object7);
            }
        }
        absAdBidding.l.set(false);
        object2 = absAdBidding.r;
        object = new j(absAdBidding, list3);
        ((Handler)object2).post((Runnable)object);
    }

    public final Handler k0() {
        return this.r;
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object;
        object = biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object).getName() : null;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onBiddingWrapperAdClick() --> name = ");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        oi.b$a.c(this, 0, string2, null, false, 5, null);
        object = this.r;
        object2 = new g(this, biddingIntermediateMaterialBean);
        ((Handler)object).post((Runnable)object2);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object;
        object = biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object).getName() : null;
        Object object2 = new StringBuilder();
        String string2 = "onBiddingWrapperAdClose() --> name = ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        int n8 = 5;
        oi.b$a.c(this, 0, string3, null, false, n8, null);
        object = v.a;
        int n9 = this.a0();
        n9 = ((v)object).a(n9) ? 1 : 0;
        if (n9 != 0) {
            ((v)object).c();
        }
        object = this.r;
        object2 = new a(this, biddingIntermediateMaterialBean);
        ((Handler)object).post((Runnable)object2);
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object;
        Object object2 = null;
        object = biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object).getName() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onBiddingWrapperAdDisplay() --> name = ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        String string3 = stringBuilder.toString();
        int n8 = 5;
        oi.b$a.c(this, 0, string3, null, false, n8, null);
        object = NonAdShowedTimesManager.a;
        if (biddingIntermediateMaterialBean != null) {
            object2 = biddingIntermediateMaterialBean.getPlans();
        }
        ((NonAdShowedTimesManager)object).c((AdPlans)object2);
        object2 = AdSceneDisplayLimitManager.a;
        object = this.getSceneId();
        ((AdSceneDisplayLimitManager)object2).b((String)object);
        object2 = this.r;
        object = new f(this, biddingIntermediateMaterialBean);
        ((Handler)object2).post((Runnable)object);
    }

    public final BiddingIntermediateMaterialBean n0() {
        return this.q;
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object;
        object = biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null ? ((AdPlans)object).getName() : null;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onBiddingWrapperAdRewarded() --> name = ");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        oi.b$a.c(this, 0, string2, null, false, 5, null);
        object = this.r;
        object2 = new d(this, biddingIntermediateMaterialBean);
        ((Handler)object).post((Runnable)object2);
    }

    protected final String o0() {
        return this.e;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Object object = "additionalInfo";
        Intrinsics.h(additionalInfo, (String)object);
        super.onClick(tAdNativeInfo, additionalInfo);
        int n8 = this.a0();
        int n9 = 2;
        String string2 = null;
        if (n8 == n9) {
            String string3;
            object = this.n0();
            if (object != null && (object = ((BiddingIntermediateMaterialBean)object).getNativeInfo()) != null) {
                object = ((TAdNativeInfo)object).getAdId();
            } else {
                n8 = 0;
                object = null;
            }
            if (tAdNativeInfo != null) {
                string3 = tAdNativeInfo.getAdId();
            } else {
                n9 = 0;
                string3 = null;
            }
            n8 = TextUtils.equals((CharSequence)object, string3) ? 1 : 0;
            if (n8 == 0) {
                return;
            }
        }
        ri.c c9 = ri.c.a;
        String string4 = this.p0();
        String string5 = this.getSceneId();
        object = this.n0();
        Object object2 = object != null && (object = ((BiddingIntermediateMaterialBean)object).getPlans()) != null ? (object = ((AdPlans)object).getId()) : null;
        Integer n10 = additionalInfo.getSource();
        String string6 = additionalInfo.getCodeSeatId();
        int n11 = this.a0();
        object = this.n0();
        Object object3 = object != null ? (object = ((BiddingIntermediateMaterialBean)object).getEcpm()) : null;
        String string7 = this.o0();
        object = this.n0();
        if (object != null && (object = ((BiddingIntermediateMaterialBean)object).getPlans()) != null) {
            string2 = ((AdPlans)object).getAdSource();
        }
        ri.c.b(c9, string4, string5, (String)object2, n10, string6, n11, false, null, null, (Double)object3, null, string7, string2, 128, null);
        object = this.n0();
        this.l((BiddingIntermediateMaterialBean)object);
    }

    public void onClosed(int n8) {
        super.onClosed(n8);
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.n0();
        this.m(biddingIntermediateMaterialBean);
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        n0 n02 = this.u;
        AbsAdBidding$onLoadFailure$1 absAdBidding$onLoadFailure$1 = new AbsAdBidding$onLoadFailure$1(this, additionalInfo, tAdErrorCode, null);
        kotlinx.coroutines.i.d(n02, null, null, absAdBidding$onLoadFailure$1, 3, null);
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        n0 n02 = this.u;
        AbsAdBidding$onLoadSuccess$1 absAdBidding$onLoadSuccess$1 = new AbsAdBidding$onLoadSuccess$1(this, additionalInfo, null);
        kotlinx.coroutines.i.d(n02, null, null, absAdBidding$onLoadSuccess$1, 3, null);
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        oi.b$a.b(this, n8, string2, string3, bl);
    }

    public void onRewarded() {
        super.onRewarded();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.n0();
        this.o(biddingIntermediateMaterialBean);
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Object object = "additionalInfo";
        Intrinsics.h(additionalInfo, (String)object);
        super.onShow(tAdNativeInfo, additionalInfo);
        int n8 = this.a0();
        int n9 = 2;
        String string2 = null;
        if (n8 == n9) {
            String string3;
            object = this.n0();
            if (object != null && (object = ((BiddingIntermediateMaterialBean)object).getNativeInfo()) != null) {
                object = ((TAdNativeInfo)object).getAdId();
            } else {
                n8 = 0;
                object = null;
            }
            if (tAdNativeInfo != null) {
                string3 = tAdNativeInfo.getAdId();
            } else {
                n9 = 0;
                string3 = null;
            }
            n8 = TextUtils.equals((CharSequence)object, string3) ? 1 : 0;
            if (n8 == 0) {
                return;
            }
        }
        ri.c c9 = ri.c.a;
        String string4 = this.p0();
        String string5 = this.getSceneId();
        object = this.n0();
        Object object2 = object != null && (object = ((BiddingIntermediateMaterialBean)object).getPlans()) != null ? (object = ((AdPlans)object).getId()) : null;
        Integer n10 = additionalInfo.getSource();
        String string6 = additionalInfo.getCodeSeatId();
        int n11 = this.a0();
        object = this.n0();
        Object object3 = object != null ? (object = ((BiddingIntermediateMaterialBean)object).getEcpm()) : null;
        String string7 = this.o0();
        object = this.n0();
        if (object != null && (object = ((BiddingIntermediateMaterialBean)object).getPlans()) != null) {
            string2 = ((AdPlans)object).getAdSource();
        }
        ri.c.h(c9, string4, string5, (String)object2, n10, string6, n11, false, null, null, (Double)object3, null, string7, string2, 128, null);
        object = this.n0();
        this.n((BiddingIntermediateMaterialBean)object);
    }

    public void onShowError(TAdErrorCode object, AdditionalInfo object2) {
        CharSequence charSequence = "additionalInfo";
        Intrinsics.h(object2, (String)charSequence);
        super.onShowError((TAdErrorCode)object, (AdditionalInfo)object2);
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        object2 = ((AdditionalInfo)object2).getPlacementId();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("onShowError() --> errorMessage = ");
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(" --> placementId = ");
        ((StringBuilder)charSequence).append((String)object2);
        String string2 = ((StringBuilder)charSequence).toString();
        oi.b$a.c(this, 6, string2, null, false, 12, null);
        object = this.n0();
        this.p((BiddingIntermediateMaterialBean)object);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        int n8;
        Object object;
        Object object2 = null;
        if (biddingIntermediateMaterialBean != null && (object = biddingIntermediateMaterialBean.getPlans()) != null) {
            object = ((AdPlans)object).getName();
        } else {
            n8 = 0;
            object = null;
        }
        if (biddingIntermediateMaterialBean != null) {
            object2 = biddingIntermediateMaterialBean.getErrorMsg();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingWrapperAdShowError() --> name = ");
        stringBuilder.append((String)object);
        object = " --> msg = ";
        stringBuilder.append((String)object);
        stringBuilder.append((String)object2);
        String string2 = stringBuilder.toString();
        int n9 = 13;
        oi.b$a.c(this, 0, string2, null, false, n9, null);
        object2 = v.a;
        n8 = this.a0();
        n8 = ((v)object2).a(n8) ? 1 : 0;
        if (n8 != 0) {
            ((v)object2).c();
        }
        object2 = this.r;
        object = new i(this, biddingIntermediateMaterialBean);
        ((Handler)object2).post((Runnable)object);
    }

    protected final String p0() {
        return this.m;
    }

    public abstract boolean r0();

    protected final boolean u0(AdPlans object) {
        double d9;
        double d10;
        double d11;
        boolean bl;
        Double d12 = object != null ? ((AdPlans)object).getBidEcpmCent() : null;
        if (d12 != null && (bl = (d11 = (d10 = (object = ((AdPlans)object).getBidEcpmCent()) != null ? (Double)object : d9) - (d9 = 0.0)) == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1))) {
            bl = false;
            object = null;
        } else {
            bl = true;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public final Object v0(int var1_1, boolean var2_2, Continuation var3_3) {
        block14: {
            block15: {
                block11: {
                    block12: {
                        block13: {
                            var4_4 = this;
                            var5_5 = var1_1;
                            var6_6 = var3_3;
                            var7_7 = var3_3 instanceof AbsAdBidding$loadAd$1;
                            if (!var7_7) ** GOTO lbl-1000
                            var8_8 = var3_3;
                            var8_8 = (AbsAdBidding$loadAd$1)var3_3;
                            var9_9 = var8_8.label;
                            var10_10 = -1 << -1;
                            var11_11 = var9_9 & var10_10;
                            if (var11_11 != 0) {
                                var8_8.label = var9_9 -= var10_10;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var8_8 = new AbsAdBidding$loadAd$1(var4_4, (Continuation)var6_6);
                            }
                            var6_6 = var8_8.result;
                            var12_12 = IntrinsicsKt.f();
                            var10_10 = var8_8.label;
                            var11_11 = 2;
                            var13_13 = 1;
                            var14_14 = 1101;
                            if (var10_10 == 0) break block11;
                            if (var10_10 == var13_13) break block12;
                            if (var10_10 != var11_11) break block13;
                            ResultKt.b(var6_6);
                            break block14;
                        }
                        var15_15 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var15_15;
                    }
                    var5_5 = (int)var8_8.Z$0;
                    var10_10 = var8_8.I$0;
                    ResultKt.b(var6_6);
                    var16_24 = var5_5;
                    var5_5 = var10_10;
                    break block15;
                }
                ResultKt.b(var6_6);
                var6_6 = com.transsion.ad.strategy.t.a;
                var17_25 = var6_6.a();
                if (var17_25 != 0) {
                    var15_16 = new TAdErrorCode(var14_14, "\u9752\u5c11\u5e74\u6a21\u5f0f\uff0c\u4e0d\u5c55\u793a\u5e7f\u544a");
                    var4_4.i(var15_16);
                    return Unit.a;
                }
                if (var5_5 > var13_13 && (var17_25 = this.a0()) != var11_11) {
                    var15_17 = new TAdErrorCode(var14_14, "\u53ea\u6709Native\u7c7b\u578b\u624d\u53ef\u4ee5\u4e00\u6b21\u52a0\u8f7d\u591a\u4e2a\u5e7f\u544a");
                    var4_4.i(var15_17);
                    return Unit.a;
                }
                if (var5_5 < var13_13) {
                    var15_18 = new TAdErrorCode(var14_14, "fetchCount can not be less than 1");
                    var4_4.i(var15_18);
                    return Unit.a;
                }
                var6_6 = var4_4.l;
                var17_25 = (int)var6_6.get();
                if (var17_25 != 0) {
                    var15_19 = new TAdErrorCode(var14_14, "isLoading -- Try again when it's a little thicker");
                    var4_4.i(var15_19);
                    return Unit.a;
                }
                var4_4.l.set((boolean)var13_13);
                var6_6 = v.a;
                var10_10 = var6_6.b();
                if (var10_10 != 0 && (var17_25 = (int)var6_6.a(var10_10 = this.a0())) != 0) {
                    var15_20 = new TAdErrorCode(var14_14, "activity ad is showing");
                    var4_4.i(var15_20);
                    return Unit.a;
                }
                var4_4.m = var6_6 = ti.n.a.b();
                var18_26 = ri.c.a;
                var19_27 = this.p0();
                var20_28 = this.getSceneId();
                var21_29 = this.a0();
                var22_30 = "";
                var23_31 = this.o0();
                var24_32 = 105;
                var18_26.l((String)var19_27, var20_28, var21_29, var24_32, var22_30, (String)var23_31);
                var6_6 = SceneInterceptManager.a;
                var25_33 = this.getSceneId();
                var8_8.I$0 = var5_5;
                var16_24 = (int)var2_2;
                var8_8.Z$0 = var2_2;
                var8_8.label = var13_13;
                var6_6 = var6_6.a((String)var25_33, var8_8);
                if (var6_6 == var12_12) {
                    return var12_12;
                }
            }
            var6_6 = (Pair)var6_6;
            var25_33 = (Boolean)var6_6.getFirst();
            var10_10 = (int)var25_33.booleanValue();
            if (var10_10 != 0) {
                var19_27 = ri.c.a;
                var20_28 = var4_4.m;
                var26_34 = this.getSceneId();
                var24_32 = this.a0();
                var23_31 = var15_21 = var6_6.getSecond();
                var23_31 = (String)var15_21;
                var27_35 = this.o0();
                var19_27.k(var20_28, var26_34, var24_32, 105, (String)var23_31, var27_35);
                var6_6 = (String)var6_6.getSecond();
                var15_21 = new TAdErrorCode(var14_14, (String)var6_6);
                var4_4.i((TAdErrorCode)var15_21);
                return Unit.a;
            }
            var17_25 = (int)this.U();
            if (var17_25 != 0 && (var6_6 = this.f0()) == null) {
                var15_22 = new TAdErrorCode(var14_14, "context is null");
                var4_4.i(var15_22);
                return Unit.a;
            }
            var8_8.label = var11_11;
            var15_23 = var4_4.t0((boolean)var16_24, var5_5, var8_8);
            if (var15_23 == var12_12) {
                return var12_12;
            }
        }
        return Unit.a;
    }

    public abstract void x0(String var1);
}

