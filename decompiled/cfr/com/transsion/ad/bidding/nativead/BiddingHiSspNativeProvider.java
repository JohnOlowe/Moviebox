/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.cloud.hisavana.sdk.common.bean.AdActiveInfo;
import com.cloud.hisavana.sdk.common.bean.AdImage;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.cloud.hisavana.sdk.common.constant.TaErrorCode;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$1;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$2;
import com.transsion.ad.bidding.nativead.c;
import com.transsion.ad.bidding.nativead.d;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.ps.installed.AppInstallManager;
import com.transsion.ad.scene.SceneInterceptManager;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import z6.a;

public final class BiddingHiSspNativeProvider
extends com.cloud.hisavana.sdk.api.listener.d {
    public static final BiddingHiSspNativeProvider$a h;
    private static final Lazy i;
    private AtomicBoolean b;
    private z6.d c;
    private String d;
    private final ConcurrentLinkedDeque e;
    private final ConcurrentSkipListSet f;
    private int g;

    static {
        Object object = new BiddingHiSspNativeProvider$a(null);
        h = object;
        object = new d();
        i = LazyKt.b((Function0)object);
    }

    public BiddingHiSspNativeProvider() {
        Serializable serializable;
        this.b = serializable = new AtomicBoolean(false);
        this.e = serializable;
        c c9 = new c();
        super(c9);
        this.f = serializable;
        this.g = 3;
    }

    public static /* synthetic */ int a(TaNativeInfo taNativeInfo, TaNativeInfo taNativeInfo2) {
        return BiddingHiSspNativeProvider.p(taNativeInfo, taNativeInfo2);
    }

    public static /* synthetic */ Map b() {
        return BiddingHiSspNativeProvider.o();
    }

    public static final /* synthetic */ int c(BiddingHiSspNativeProvider biddingHiSspNativeProvider) {
        return biddingHiSspNativeProvider.g;
    }

    public static final /* synthetic */ String d(BiddingHiSspNativeProvider biddingHiSspNativeProvider) {
        return biddingHiSspNativeProvider.j();
    }

    public static final /* synthetic */ Lazy e() {
        return i;
    }

    public static final /* synthetic */ String f(BiddingHiSspNativeProvider biddingHiSspNativeProvider) {
        return biddingHiSspNativeProvider.l();
    }

    public static final /* synthetic */ void g(BiddingHiSspNativeProvider biddingHiSspNativeProvider, int n8) {
        biddingHiSspNativeProvider.g = n8;
    }

    private final String j() {
        String string2 = BiddingHiSspNativeProvider.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final String l() {
        String string2 = this.d;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    private final boolean m() {
        int n8;
        ConcurrentSkipListSet concurrentSkipListSet = this.f;
        int n9 = concurrentSkipListSet.size();
        if (n9 >= (n8 = this.g)) {
            n9 = 1;
        } else {
            n9 = 0;
            concurrentSkipListSet = null;
        }
        if (n9) {
            oi.a a9 = oi.a.a;
            String string2 = this.j();
            int n10 = this.f.size();
            int n11 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> isUpperLimit() --- \u8fbe\u5230\u9608\u503c\u4e86 --> nativeInfoList.size = ");
            stringBuilder.append(n10);
            stringBuilder.append(" -- cacheUpperLimit = ");
            stringBuilder.append(n11);
            String string3 = stringBuilder.toString();
            int n12 = 4;
            string2 = "ad_n";
            n11 = 0;
            stringBuilder = null;
            oi.a.o(a9, string2, string3, 0, false, n12, null);
        }
        return n9 != 0;
    }

    private static final Map o() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return linkedHashMap;
    }

    private static final int p(TaNativeInfo object, TaNativeInfo object2) {
        double d9;
        boolean bl;
        String string2 = ((TaNativeInfo)object).getAdCreateId();
        Object object3 = ((TaNativeInfo)object2).getAdCreateId();
        int n8 = Intrinsics.c(string2, object3);
        object3 = ((TaNativeInfo)object).getImage();
        String string3 = null;
        if (object3 != null) {
            object3 = ((AdImage)object3).getImgUrl();
        } else {
            bl = false;
            object3 = null;
        }
        AdImage adImage = ((TaNativeInfo)object2).getImage();
        if (adImage != null) {
            string3 = adImage.getImgUrl();
        }
        bl = Intrinsics.c(object3, string3);
        if (n8 == 0 && !bl) {
            double d10;
            double d11 = ((TaNativeInfo)object2).getBidPrice();
            n8 = Double.compare(d11, d10 = ((TaNativeInfo)object).getBidPrice());
            if (n8 != 0) {
                return n8;
            }
            string2 = ((TaNativeInfo)object2).getAdCreateId();
            object3 = ((TaNativeInfo)object).getAdCreateId();
            string3 = "getAdCreateId(...)";
            Intrinsics.g(object3, string3);
            n8 = string2.compareTo((String)object3);
            if (n8 != 0) {
                return n8;
            }
            object2 = ((TaNativeInfo)object2).getImage().getImgUrl();
            object = ((TaNativeInfo)object).getImage().getImgUrl();
            Intrinsics.g(object, "getImgUrl(...)");
            return ((String)object2).compareTo((String)object);
        }
        double d12 = ((TaNativeInfo)object2).getBidPrice();
        int n9 = Double.compare(d12, d9 = ((TaNativeInfo)object).getBidPrice());
        if (n9 != 0) {
            return n9;
        }
        return 0;
    }

    public final void h(com.cloud.hisavana.sdk.api.listener.d d9) {
        this.e.add(d9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final List i(int n8, boolean n9) {
        Object object;
        ArrayList arrayList;
        Object object2;
        block9: {
            Throwable throwable2;
            block8: {
                Object object3;
                Object object4;
                int n10 = this.g;
                if (n8 > n10) {
                    this.g = n8;
                }
                n10 = 0;
                object2 = null;
                try {
                    boolean bl;
                    object4 = Result.Companion;
                    object4 = this.f;
                    object4 = ((ConcurrentSkipListSet)object4).iterator();
                    while (bl = object4.hasNext()) {
                        boolean bl2;
                        object3 = object4.next();
                        object3 = (TaNativeInfo)object3;
                        z6.d d9 = this.c;
                        if (d9 == null || (bl2 = d9.v((TaNativeInfo)object3))) continue;
                        ((TaNativeInfo)object3).destroy();
                        object4.remove();
                    }
                }
                catch (Throwable throwable2) {
                    break block8;
                }
                if (n9 != 0 && (n9 = ((ConcurrentSkipListSet)((Object)(arrayList = this.f))).size()) < n8) {
                    n9 = 0;
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    object4 = this.f;
                    int n11 = ((ConcurrentSkipListSet)object4).size();
                    n8 = Math.min(n8, n11);
                    object4 = null;
                    for (n11 = 0; n11 < n8; ++n11) {
                        object3 = this.f;
                        object3 = ((ConcurrentSkipListSet)object3).pollFirst();
                        if ((object3 = (TaNativeInfo)object3) == null) continue;
                        arrayList.add(object3);
                    }
                }
                object = Result.constructor-impl(arrayList);
                break block9;
            }
            arrayList = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        arrayList = Result.exceptionOrNull-impl(object);
        if (arrayList == null) {
            object2 = object;
        }
        object2 = (List)object2;
        this.n();
        return object2;
    }

    public final z6.d k() {
        return this.c;
    }

    public final void n() {
        Object object = HiSavanaAdManager.a;
        boolean bl = ((HiSavanaAdManager)object).i();
        if (!bl) {
            oi.a a9 = oi.a.a;
            object = this.j();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> loadAd() --> \u5e7f\u544aSDK\u6ca1\u6709\u521d\u59cb\u5316");
            String string2 = stringBuilder.toString();
            oi.a.o(a9, "ad_n", string2, 0, false, 4, null);
            return;
        }
        bl = this.m();
        if (bl) {
            return;
        }
        object = this.b;
        bl = ((AtomicBoolean)object).get();
        if (bl) {
            return;
        }
        object = this.b;
        int n8 = 1;
        ((AtomicBoolean)object).set(n8 != 0);
        object = this.c;
        if (object == null) {
            String string3 = this.l();
            this.c = object = new z6.d(string3);
            ((a)object).p(this);
            object = this.c;
            if (object != null) {
                n8 = this.g;
                ((z6.d)object).A(n8);
            }
            oi.a a10 = oi.a.a;
            object = this.j();
            string3 = this.l();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("============= ");
            charSequence.append((String)object);
            charSequence.append(" --> loadAd() --> mPlacementId = ");
            charSequence.append(string3);
            object = " --> create TNativeAd() ============= ";
            charSequence.append((String)object);
            String string4 = charSequence.toString();
            int n9 = 4;
            charSequence = "ad_n";
            oi.a.o(a10, (String)charSequence, string4, 0, false, n9, null);
        }
        if ((object = this.c) != null) {
            n8 = this.g;
            ((z6.d)object).A(n8);
        }
        if ((object = this.c) != null) {
            ((z6.d)object).w();
        }
    }

    public void onAdActivate(AdActiveInfo object) {
        super.onAdActivate((AdActiveInfo)object);
        AppInstallManager appInstallManager = AppInstallManager.a;
        if (object == null || (object = ((AdActiveInfo)object).getPackageName()) == null) {
            object = "ew\u6ca1\u6709\u4f20\u9012\u8fc7\u6765\u5305\u540d";
        }
        object = appInstallManager.a((String)object);
        ((AppInstalledBean)object).setSource("EW");
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        appInstallManager.e(application, (AppInstalledBean)object);
    }

    public void onAdLoaded(List collection) {
        Serializable serializable = this.b;
        ((AtomicBoolean)serializable).set(false);
        if (collection != null) {
            serializable = this.f;
            collection = collection;
            ((AbstractCollection)((Object)serializable)).addAll(collection);
        }
    }

    public void onError(TaErrorCode object) {
        this.b.set(false);
        oi.a a9 = oi.a.a;
        String string2 = this.j();
        String string3 = this.l();
        object = object != null ? ((TaErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onError() --> placementId = ");
        stringBuilder.append(string3);
        stringBuilder.append(" --> errorMessage = ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        a9.n("ad_n", (String)object, 6, false);
    }

    public void onNativeAdClick(TaNativeInfo taNativeInfo) {
        boolean bl;
        Iterator iterator = this.e.iterator();
        while (bl = iterator.hasNext()) {
            com.cloud.hisavana.sdk.api.listener.d d9 = (com.cloud.hisavana.sdk.api.listener.d)iterator.next();
            d9.onNativeAdClick(taNativeInfo);
        }
    }

    public void onNativeAdShow(TaNativeInfo taNativeInfo) {
        boolean bl;
        Iterator iterator = this.e.iterator();
        while (bl = iterator.hasNext()) {
            com.cloud.hisavana.sdk.api.listener.d d9 = (com.cloud.hisavana.sdk.api.listener.d)iterator.next();
            d9.onNativeAdShow(taNativeInfo);
        }
    }

    /*
     * Unable to fully structure code
     */
    public final Object q(String var1_1, int var2_2, Map var3_3, Continuation var4_4) {
        var5_5 = this;
        var6_6 = var1_1;
        var7_7 = var4_4;
        var8_8 = var4_4 instanceof BiddingHiSspNativeProvider$preLoadAd$1;
        if (!var8_8) ** GOTO lbl-1000
        var9_9 = var4_4;
        var9_9 = (BiddingHiSspNativeProvider$preLoadAd$1)var4_4;
        var10_10 = var9_9.label;
        var11_11 = -1 << -1;
        var12_12 = var10_10 & var11_11;
        if (var12_12 != 0) {
            var9_9.label = var10_10 -= var11_11;
        } else lbl-1000:
        // 2 sources

        {
            var9_9 = new BiddingHiSspNativeProvider$preLoadAd$1(this, (Continuation)var7_7);
        }
        var7_7 = var9_9.result;
        var13_13 = IntrinsicsKt.f();
        var11_11 = var9_9.label;
        var12_12 = 1;
        if (var11_11 == 0) ** GOTO lbl29
        if (var11_11 == var12_12) {
            var14_14 = var9_9.I$0;
            var13_13 = (Map)var9_9.L$1;
            var9_9 = (String)var9_9.L$0;
            ResultKt.b(var7_7);
            var11_11 = var14_14;
        } else {
            var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var6_6;
lbl29:
            // 1 sources

            ResultKt.b(var7_7);
            var7_7 = HiSavanaAdManager.a;
            var15_15 = var7_7.i();
            if (var15_15 == 0) {
                return Unit.a;
            }
            var7_7 = SceneInterceptManager.a;
            var9_9.L$0 = var6_6;
            var9_9.L$1 = var3_3;
            var9_9.I$0 = var2_2;
            var9_9.label = var12_12;
            if ((var7_7 = var7_7.a(var1_1, (Continuation)var9_9)) == var13_13) {
                return var13_13;
            }
            var9_9 = var6_6;
            var13_13 = var3_3;
            var11_11 = var2_2;
        }
        var7_7 = (Pair)var7_7;
        var6_6 = (Boolean)var7_7.getFirst();
        var14_14 = (int)var6_6.booleanValue();
        if (var14_14 != 0) {
            return Unit.a;
        }
        var6_6 = com.transsion.ad.scene.c.a;
        var15_15 = 2;
        var12_12 = 0;
        var16_16 = null;
        var14_14 = (int)com.transsion.ad.scene.c.b((com.transsion.ad.scene.c)var6_6, (String)var9_9, false, var15_15, null);
        if (var14_14 != 0) {
            return Unit.a;
        }
        var6_6 = var5_5.f;
        var14_14 = (int)var6_6.isEmpty();
        if (var14_14 == 0) {
            return Unit.a;
        }
        var16_16 = o0.a(y0.b());
        var6_6 = var17_17;
        var7_7 = var9_9;
        var9_9 = this;
        var17_17 = new BiddingHiSspNativeProvider$preLoadAd$2((String)var7_7, this, (Map)var13_13, var11_11, null);
        kotlinx.coroutines.i.d(var16_16, null, null, var17_17, 3, null);
        return Unit.a;
    }

    public final void r(com.cloud.hisavana.sdk.api.listener.d d9) {
        this.e.remove(d9);
    }

    public final void s(String string2) {
        this.d = string2;
    }
}

