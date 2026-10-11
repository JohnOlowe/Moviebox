/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.app.Activity;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$enterScene$1;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.scene.d;
import di.a;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.b;
import oi.b$a;

public abstract class AbsBiddingInterceptHiSavanaAdManager
extends x
implements b {
    private a d;
    private String e;
    private Map f;
    private AtomicBoolean g;
    private AdditionalInfo h;

    public AbsBiddingInterceptHiSavanaAdManager() {
        AtomicBoolean atomicBoolean;
        this.g = atomicBoolean = new AtomicBoolean(false);
    }

    public static final /* synthetic */ boolean a(AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, List list2) {
        return absBiddingInterceptHiSavanaAdManager.k(list2);
    }

    private final boolean k(List object) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean n(String object) {
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    block3: {
                        try {
                            object2 = Result.Companion;
                            object2 = com.transsion.ad.scene.d.a;
                            object = ((d)object2).b((String)object);
                            if (object == null || (object = ((JsonObject)object).get((String)(object2 = "preload"))) == null) break block3;
                            bl = ((JsonElement)object).getAsBoolean();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    object = null;
                }
                object = bl;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = Boolean.FALSE;
        return (Boolean)object;
    }

    private final Integer t() {
        Integer n8;
        int n9;
        int n10 = this.f();
        if (n10 != (n9 = 3)) {
            int n11 = 4;
            if (n10 != n11) {
                n10 = 0;
                n8 = null;
            } else {
                n8 = n9;
            }
        } else {
            n10 = 5;
            n8 = n10;
        }
        return n8;
    }

    public final void b() {
        boolean bl;
        boolean bl2;
        ce.b b9 = this.e();
        if (b9 != null && (bl2 = b9.hasAd()) == (bl = true)) {
            return;
        }
        this.l();
    }

    public final void c(a a9) {
        TAdditionalListener tAdditionalListener = this.d;
        if (tAdditionalListener == null) {
            return;
        }
        boolean bl = Intrinsics.c(tAdditionalListener, a9);
        if (bl) {
            bl = false;
            a9 = null;
            this.p(null);
            int n8 = 4;
            int n9 = 3;
            String string2 = "destroy() --> \u79fb\u9664\u76d1\u542c";
            tAdditionalListener = this;
            b$a.c(this, n9, string2, null, false, n8, null);
        }
    }

    public final void d(String string2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.c());
        AbsBiddingInterceptHiSavanaAdManager$enterScene$1 absBiddingInterceptHiSavanaAdManager$enterScene$1 = new AbsBiddingInterceptHiSavanaAdManager$enterScene$1(this, string2, null);
        i.d(n02, null, null, absBiddingInterceptHiSavanaAdManager$enterScene$1, 3, null);
    }

    public abstract ce.b e();

    public abstract int f();

    public final AdditionalInfo g() {
        int n8;
        int n9;
        Object object = this.e();
        Double d9 = null;
        if (object != null && (n9 = ((ce.b)object).hasAd()) == 0 && (n9 = this.f()) != (n8 = 5)) {
            return null;
        }
        object = this.t();
        if (object != null) {
            n9 = ((Number)object).intValue();
            AdditionalInfo additionalInfo = this.h;
            if (additionalInfo != null) {
                ce.b b9 = this.e();
                if (b9 != null) {
                    double d10 = b9.getTopPrice(n9);
                    d9 = d10;
                }
                additionalInfo.setEcpm(d9);
            }
        }
        return this.h;
    }

    public String getClassTag() {
        return b$a.a(this);
    }

    public String getSceneId() {
        return "";
    }

    public final a h() {
        return this.d;
    }

    public final String i() {
        return this.e;
    }

    public final Boolean j() {
        Object object = this.e();
        if (object != null) {
            boolean bl = ((ce.b)object).hasAd();
            object = bl;
        } else {
            boolean bl = false;
            object = null;
        }
        return object;
    }

    public final void l() {
        int n8;
        int n9;
        Object object = HiSavanaAdManager.a;
        boolean n92 = ((HiSavanaAdManager)object).i();
        int n10 = 103;
        if (!n92 && (n9 = this.f()) != (n8 = 5)) {
            object = this.d;
            if (object != null) {
                String string4 = "\u5e7f\u544aSDK\u6ca1\u6709\u521d\u59cb\u5316";
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n10, string4);
                AdditionalInfo additionalInfo = new AdditionalInfo();
                ((TAdditionalListener)object).onLoadFailure(tAdErrorCode, additionalInfo);
            }
            return;
        }
        object = this.g;
        boolean bl = ((AtomicBoolean)object).get();
        if (bl) {
            object = this.d;
            if (object != null) {
                String string2 = "\u5f53\u524d\u6b63\u5728\u5c55\u793aHi\u5e7f\u544a";
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n10, string2);
                AdditionalInfo additionalInfo = new AdditionalInfo();
                ((TAdditionalListener)object).onLoadFailure(tAdErrorCode, additionalInfo);
            }
            return;
        }
        object = this.e();
        if (object == null) {
            object = this.d;
            if (object != null) {
                String string3 = "getAdInstance() == null";
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n10, string3);
                AdditionalInfo additionalInfo = new AdditionalInfo();
                ((TAdditionalListener)object).onLoadFailure(tAdErrorCode, additionalInfo);
            }
            return;
        }
        object = this.e();
        if (object != null) {
            ((ce.b)object).loadAd();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final Object m(String var1_1, Map var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1;
        if (var4_4 == 0) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1(this, (Continuation)var3_3);
        }
        var3_3 = var5_5.result;
        var9_9 = IntrinsicsKt.f();
        var7_7 = var5_5.label;
        var8_8 = 0;
        var10_10 = 1;
        if (var7_7 == 0) ** GOTO lbl26
        if (var7_7 == var10_10) {
            var2_2 = var1_1 = var5_5.L$1;
            var2_2 = (Map)var1_1;
            var1_1 = (String)var5_5.L$0;
            ResultKt.b(var3_3);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl26:
            // 1 sources

            ResultKt.b(var3_3);
            var11_11 = this.n((String)var1_1);
            if (var11_11 == 0) {
                var2_2 = this.getClassTag();
                var3_3 = new StringBuilder();
                var3_3.append((String)var2_2);
                var3_3.append(" --> sceneId = ");
                var3_3.append((String)var1_1);
                var3_3.append(" --> \u9884\u8bf7\u6c42\u5f00\u5173\u5173\u95ed");
                var1_1 = var3_3.toString();
                var2_2 = this.getLogTag();
                this.onLog(3, (String)var1_1, (String)var2_2, false);
                return Unit.a;
            }
            var3_3 = HiSavanaAdManager.a;
            var11_11 = var3_3.i();
            if (var11_11 == 0) {
                return Unit.a;
            }
            var3_3 = SceneInterceptManager.a;
            var5_5.L$0 = var1_1;
            var5_5.L$1 = var2_2;
            var5_5.label = var10_10;
            if ((var3_3 = var3_3.a((String)var1_1, var5_5)) == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (Boolean)((Pair)var3_3).getFirst();
        var11_11 = var3_3.booleanValue();
        if (var11_11 != 0) {
            return Unit.a;
        }
        var3_3 = c.a;
        var4_4 = 2;
        var6_6 = 0;
        var9_9 = null;
        var11_11 = c.b((c)var3_3, (String)var1_1, false, var4_4, null);
        if (var11_11 != 0) {
            return Unit.a;
        }
        var3_3 = this.e();
        if (var3_3 != null && (var11_11 = var3_3.hasAd()) == var10_10) {
            return Unit.a;
        }
        var12_12 = o0.a(y0.b());
        var13_13 = new AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2((String)var1_1, (Map)var2_2, this, null);
        i.d(var12_12, null, null, var13_13, 3, null);
        return Unit.a;
    }

    public abstract void o();

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        a a9 = this.d;
        if (a9 != null) {
            a9.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onClosed(int n8) {
        super.onClosed(n8);
        this.g.set(false);
        a a9 = this.d;
        if (a9 != null) {
            a9.onClosed(n8);
        }
        this.d = null;
        this.o();
        n8 = this.f();
        int n9 = 5;
        if (n8 == n9) {
            return;
        }
        this.l();
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        this.g.set(false);
        a a9 = this.d;
        if (a9 != null) {
            a9.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        this.h = additionalInfo;
        a a9 = this.d;
        if (a9 != null) {
            a9.onLoadSuccess(additionalInfo);
        }
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }

    public void onRewarded() {
        super.onRewarded();
        a a9 = this.d;
        if (a9 != null) {
            a9.onRewarded();
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        Object object = this.g;
        boolean bl = true;
        ((AtomicBoolean)object).set(bl);
        object = this.d;
        if (object != null) {
            ((TAdditionalListener)object).onShow(tAdNativeInfo, additionalInfo);
        }
        this.h = null;
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        this.g.set(false);
        a a9 = this.d;
        if (a9 != null) {
            a9.onShowError(tAdErrorCode, additionalInfo);
        }
    }

    public final AbsBiddingInterceptHiSavanaAdManager p(a a9) {
        this.d = a9;
        return this;
    }

    public final void q(String string2) {
        this.e = string2;
    }

    public abstract void r(Activity var1, String var2, Integer var3, Map var4);

    public final void s(Activity object, Integer object2, String object3) {
        int n8;
        int n9;
        Object object4 = "sceneId";
        Intrinsics.h(object3, (String)object4);
        int n92 = 103;
        if (object == null) {
            object = this.d;
            if (object != null) {
                object2 = new TAdErrorCode(n92, "activity is null");
                object3 = new AdditionalInfo();
                ((TAdditionalListener)object).onShowError((TAdErrorCode)object2, (AdditionalInfo)object3);
            }
            return;
        }
        Object object5 = this.g;
        boolean n10 = ((AtomicBoolean)object5).get();
        if (n10) {
            object = this.d;
            if (object != null) {
                object2 = new TAdErrorCode(n92, "\u5f53\u524d\u6b63\u5728\u5c55\u793aHi\u5e7f\u544a");
                object3 = new AdditionalInfo();
                ((TAdditionalListener)object).onShowError((TAdErrorCode)object2, (AdditionalInfo)object3);
            }
            return;
        }
        int n11 = this.f();
        if (n11 == (n9 = 5)) {
            object4 = this.f;
            this.r((Activity)object, (String)object3, (Integer)object2, (Map)object4);
            return;
        }
        object5 = this.e();
        if (object5 != null && (n8 = ((ce.b)object5).hasAd()) == (n9 = 1)) {
            object4 = this.f;
            this.r((Activity)object, (String)object3, (Integer)object2, (Map)object4);
        } else {
            object = this.d;
            if (object != null) {
                object2 = new TAdErrorCode(n92, "\u5f53\u524d\u8fd8\u6ca1\u6709\u5e7f\u544a");
                object3 = new AdditionalInfo();
                ((TAdditionalListener)object).onShowError((TAdErrorCode)object2, (AdditionalInfo)object3);
            }
            object = null;
            this.p(null);
            this.l();
        }
    }
}

