/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$enterScene$1;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$1;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$2;
import com.transsion.ad.bidding.nativead.a;
import com.transsion.ad.bidding.nativead.b;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.scene.d;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BiddingHiSavanaNativeProvider
extends x {
    public static final BiddingHiSavanaNativeProvider$a j;
    private static final Lazy k;
    private final ConcurrentLinkedDeque d;
    private final ConcurrentSkipListSet e;
    private String f;
    private String g;
    private TNativeAd h;
    private AtomicBoolean i;

    static {
        Object object = new BiddingHiSavanaNativeProvider$a(null);
        j = object;
        object = new b();
        k = LazyKt.b((Function0)object);
    }

    public BiddingHiSavanaNativeProvider() {
        Serializable serializable;
        this.d = serializable = new Serializable();
        a a9 = new a();
        super(a9);
        this.e = serializable;
        super(false);
        this.i = serializable;
    }

    public static /* synthetic */ int a(TAdNativeInfo tAdNativeInfo, TAdNativeInfo tAdNativeInfo2) {
        return BiddingHiSavanaNativeProvider.t(tAdNativeInfo, tAdNativeInfo2);
    }

    public static /* synthetic */ Map b() {
        return BiddingHiSavanaNativeProvider.s();
    }

    public static final /* synthetic */ String c(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider) {
        return biddingHiSavanaNativeProvider.getClassTag();
    }

    public static final /* synthetic */ Lazy d() {
        return k;
    }

    public static final /* synthetic */ String e(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider) {
        return biddingHiSavanaNativeProvider.n();
    }

    public static final /* synthetic */ TNativeAd f(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider) {
        return biddingHiSavanaNativeProvider.h;
    }

    private final String getClassTag() {
        String string2 = BiddingHiSavanaNativeProvider.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void h() {
        Object object = this.h;
        if (object == null) {
            Object object2 = Utils.a();
            String string2 = this.n();
            object = new TNativeAd((Context)object2, string2);
            this.h = object;
            object2 = new TAdRequestBody$AdRequestBodyBuild();
            object2 = ((TAdRequestBody$AdRequestBodyBuild)object2).setAdditionalListener(this).build();
            ((ce.b)object).setRequestBody((TAdRequestBody)object2);
            object = oi.a.a;
            object2 = this.getClassTag();
            string2 = this.n();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("============= ");
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> loadAd() --> mPlacementId = ");
            stringBuilder.append(string2);
            stringBuilder.append(" --> create TNativeAd() =================== ");
            object2 = stringBuilder.toString();
            int n8 = 5;
            stringBuilder = null;
            String string3 = "ad_n";
            ((oi.a)object).n(string3, (String)object2, n8, false);
        }
    }

    private final TAdNativeInfo m() {
        boolean bl;
        boolean bl2;
        Object object = this.e;
        boolean bl3 = ((ConcurrentSkipListSet)object).isEmpty();
        if (bl3) {
            return null;
        }
        object = (TAdNativeInfo)this.e.pollFirst();
        if (object != null && (bl2 = object.isExpired()) == (bl = true)) {
            ((TAdNativeInfo)object).release();
            object = this.m();
        }
        return object;
    }

    private final String n() {
        String string2 = this.g;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    private final boolean p() {
        Object object = com.transsion.ad.scene.a.a;
        Object object2 = this.f;
        int n8 = ((com.transsion.ad.scene.a)object).m((String)object2);
        object2 = this.e;
        int n9 = ((ConcurrentSkipListSet)object2).size();
        if (n9 >= n8) {
            n9 = 1;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (n9) {
            oi.a a9 = oi.a.a;
            String string2 = this.getClassTag();
            int n10 = this.e.size();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> isUpperLimit() --- \u8fbe\u5230\u9608\u503c\u4e86 --> nativeInfoList.size = ");
            stringBuilder.append(n10);
            string2 = " -- cacheUpperLimit = ";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object = stringBuilder.toString();
            int n11 = 5;
            String string3 = "ad_n";
            a9.n(string3, (String)object, n11, false);
        }
        return n9 != 0;
    }

    public static /* synthetic */ void r(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "";
        }
        biddingHiSavanaNativeProvider.q(string2);
    }

    private static final Map s() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return linkedHashMap;
    }

    private static final int t(TAdNativeInfo object, TAdNativeInfo object2) {
        double d9;
        double d10 = object2.getEcpmPrice();
        int n8 = Double.compare(d10, d9 = object.getEcpmPrice());
        if (n8 == 0) {
            object = ((TAdNativeInfo)object).getAdId();
            object2 = ((TAdNativeInfo)object2).getAdId();
            String string2 = "getAdId(...)";
            Intrinsics.g(object2, string2);
            n8 = ((String)object).compareTo((String)object2);
        }
        return n8;
    }

    public static /* synthetic */ Object v(BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, String string2, Map map2, Continuation continuation, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            map2 = null;
        }
        return biddingHiSavanaNativeProvider.u(string2, map2, continuation);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean w(String object) {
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

    public final void g(di.a a9) {
        this.d.add(a9);
    }

    public final void i(String string2) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(string2, "msg");
        this.h();
        TNativeAd tNativeAd = this.h;
        if (tNativeAd != null && (bl2 = tNativeAd.hasAd()) == (bl = true)) {
            return;
        }
        this.q(string2);
    }

    public final void j(String string2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.c());
        BiddingHiSavanaNativeProvider$enterScene$1 biddingHiSavanaNativeProvider$enterScene$1 = new BiddingHiSavanaNativeProvider$enterScene$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, biddingHiSavanaNativeProvider$enterScene$1, 3, null);
    }

    public final TAdNativeInfo k() {
        Object object;
        Object object2 = this.h;
        if (object2 != null && (object2 = ((TNativeAd)object2).getNativeAdInfo()) != null) {
            object = this.e;
            object2 = (Collection)object2;
            ((AbstractCollection)object).addAll(object2);
        }
        object2 = this.m();
        boolean bl = this.p();
        if (!bl) {
            object = "\u540c\u6b65\u83b7\u53d6\u5e7f\u544a\uff0c\u7ee7\u7eed\u88c5\u586b\u7f13\u5b58\u6c60";
            this.q((String)object);
        }
        return object2;
    }

    public final TNativeAd l() {
        return this.h;
    }

    public final boolean o() {
        return this.e.isEmpty() ^ true;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        boolean bl;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        Iterator iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            di.a a9 = (di.a)iterator.next();
            a9.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        Iterator iterator = this.i;
        boolean bl = false;
        ((AtomicBoolean)((Object)iterator)).set(false);
        oi.a a9 = oi.a.a;
        iterator = this.getClassTag();
        Object object = this.n();
        String string2 = tAdErrorCode != null ? tAdErrorCode.getErrorMessage() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)((Object)iterator));
        charSequence.append(" --> onLoadFailure() --> placementId = ");
        charSequence.append((String)object);
        charSequence.append(" --> errorMessage = ");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        int n8 = 8;
        string2 = "ad_n";
        int n9 = 6;
        oi.a.o(a9, string2, (String)charSequence, n9, false, n8, null);
        iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            object = (di.a)iterator.next();
            ((TAdditionalListener)object).onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        boolean bl;
        Object object;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        Iterator iterator = this.h;
        if (iterator != null && (iterator = ((TNativeAd)((Object)iterator)).getNativeAdInfo()) != null) {
            object = this.e;
            iterator = (Collection)((Object)iterator);
            ((AbstractCollection)object).addAll(iterator);
        }
        if (!(bl = this.p())) {
            iterator = "\u7f13\u5b58\u6c60\u6ca1\u6709\u8fbe\u5230\u9608\u503c\uff0c\u7ee7\u7eed\u8bf7\u6c42";
            this.q((String)((Object)iterator));
        }
        iterator = this.i;
        boolean bl2 = false;
        object = null;
        ((AtomicBoolean)((Object)iterator)).set(false);
        iterator = this.d.iterator();
        while (bl2 = iterator.hasNext()) {
            object = (di.a)iterator.next();
            ((TAdditionalListener)object).onLoadSuccess(additionalInfo);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        boolean bl;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        Iterator iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            di.a a9 = (di.a)iterator.next();
            a9.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public final void q(String object) {
        Intrinsics.h(object, "msg");
        Object object2 = HiSavanaAdManager.a;
        boolean bl = ((HiSavanaAdManager)object2).i();
        if (!bl) {
            object2 = oi.a.a;
            String string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> loadAd(");
            stringBuilder.append((String)object);
            stringBuilder.append(") --> \u5e7f\u544aSDK\u6ca1\u6709\u521d\u59cb\u5316");
            object = stringBuilder.toString();
            ((oi.a)object2).n("ad_n", (String)object, 6, false);
            return;
        }
        object = this.i;
        boolean bl2 = ((AtomicBoolean)object).get();
        if (bl2) {
            return;
        }
        object = this.i;
        bl = true;
        ((AtomicBoolean)object).set(bl);
        this.h();
        object = this.h;
        if (object != null) {
            ((ce.b)object).loadAd();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final Object u(String var1_1, Map var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof BiddingHiSavanaNativeProvider$preLoadAd$1;
        if (var4_4 == 0) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (BiddingHiSavanaNativeProvider$preLoadAd$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new BiddingHiSavanaNativeProvider$preLoadAd$1(this, (Continuation)var3_3);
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
            var11_11 = this.w((String)var1_1);
            if (!var11_11) {
                var2_2 = oi.a.a;
                var3_3 = this.getClassTag();
                var5_5 = new StringBuilder();
                var5_5.append((String)var3_3);
                var5_5.append(" --> sceneId = ");
                var5_5.append((String)var1_1);
                var5_5.append(" --> \u9884\u8bf7\u6c42\u5f00\u5173\u5173\u95ed");
                var1_1 = var5_5.toString();
                var2_2.n("ad_n", (String)var1_1, 3, false);
                return Unit.a;
            }
            var3_3 = HiSavanaAdManager.a;
            var11_11 = var3_3.i();
            if (!var11_11) {
                return Unit.a;
            }
            var3_3 = SceneInterceptManager.a;
            var5_5.L$0 = var1_1;
            var5_5.L$1 = var2_2;
            var5_5.label = var10_10;
            if ((var3_3 = var3_3.a((String)var1_1, (Continuation)var5_5)) == var9_9) {
                return var9_9;
            }
        }
        var3_3 = (Boolean)((Pair)var3_3).getFirst();
        var11_11 = var3_3.booleanValue();
        if (var11_11) {
            return Unit.a;
        }
        var3_3 = c.a;
        var4_4 = 2;
        var6_6 = 0;
        var9_9 = null;
        var11_11 = c.b((c)var3_3, (String)var1_1, false, var4_4, null);
        if (var11_11) {
            return Unit.a;
        }
        var11_11 = this.o();
        if (var11_11) {
            return Unit.a;
        }
        var12_12 = o0.a(y0.b());
        var13_13 = new BiddingHiSavanaNativeProvider$preLoadAd$2((String)var1_1, this, (Map)var2_2, null);
        kotlinx.coroutines.i.d(var12_12, null, null, var13_13, 3, null);
        return Unit.a;
    }

    public final void x(di.a a9) {
        this.d.remove(a9);
    }

    public final void y(String string2) {
        this.g = string2;
    }

    public final void z(String string2) {
        this.f = string2;
    }
}

