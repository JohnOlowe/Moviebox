/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$a;
import com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$1;
import com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider$preloadAd$2;
import com.transsion.ad.bidding.icon.a;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.scene.SceneInterceptManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.scene.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.b;
import oi.b$a;

public final class BiddingHisavanaIconProvider
implements b {
    public static final BiddingHisavanaIconProvider$a d;
    private static final Lazy e;
    private String a;
    private String b;
    private TNativeAd c;

    static {
        Object object = new BiddingHisavanaIconProvider$a(null);
        d = object;
        object = new a();
        e = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ HashMap a() {
        return BiddingHisavanaIconProvider.f();
    }

    public static final /* synthetic */ ce.b b(BiddingHisavanaIconProvider biddingHisavanaIconProvider) {
        return biddingHisavanaIconProvider.e();
    }

    public static final /* synthetic */ Lazy c() {
        return e;
    }

    public static final /* synthetic */ String d(BiddingHisavanaIconProvider biddingHisavanaIconProvider) {
        return biddingHisavanaIconProvider.a;
    }

    private final ce.b e() {
        Object object = this.c;
        if (object == null) {
            Object object2 = Utils.a();
            String string2 = this.a;
            object = new TNativeAd((Context)object2, string2);
            this.c = object;
            object = oi.a.a;
            object2 = this.getClassTag();
            string2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("============= ");
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> loadIconAd() --> mPlacementId = ");
            stringBuilder.append(string2);
            stringBuilder.append(" --> create Icon TNativeAd() =================== ");
            object2 = stringBuilder.toString();
            int n8 = 5;
            stringBuilder = null;
            String string3 = "ad_ic";
            ((oi.a)object).n(string3, (String)object2, n8, false);
        }
        return this.c;
    }

    private static final HashMap f() {
        HashMap hashMap = new HashMap();
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean h(String object) {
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

    /*
     * Unable to fully structure code
     */
    public final Object g(String var1_1, Map var2_2, Continuation var3_3) {
        var4_4 = var3_3 instanceof BiddingHisavanaIconProvider$preloadAd$1;
        if (var4_4 == 0) ** GOTO lbl-1000
        var5_5 = var3_3;
        var5_5 = (BiddingHisavanaIconProvider$preloadAd$1)var3_3;
        var6_6 = var5_5.label;
        var7_7 = -1 << -1;
        var8_8 = var6_6 & var7_7;
        if (var8_8 != 0) {
            var5_5.label = var6_6 -= var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var5_5 = new BiddingHisavanaIconProvider$preloadAd$1(this, (Continuation)var3_3);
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
            var11_11 = this.h((String)var1_1);
            if (var11_11 == 0) {
                var2_2 = this.getClassTag();
                var3_3 = new StringBuilder();
                var3_3.append((String)var2_2);
                var3_3.append(" --> sceneId = ");
                var3_3.append((String)var1_1);
                var3_3.append(" --> \u9884\u8bf7\u6c42\u5f00\u5173\u5173\u95ed");
                var1_1 = var3_3.toString();
                this.onLog(3, (String)var1_1, "ad_ic", false);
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
        var3_3 = com.transsion.ad.scene.c.a;
        var4_4 = 2;
        var6_6 = 0;
        var9_9 = null;
        var11_11 = com.transsion.ad.scene.c.b((c)var3_3, (String)var1_1, false, var4_4, null);
        if (var11_11 != 0) {
            return Unit.a;
        }
        var3_3 = this.e();
        if (var3_3 != null && (var11_11 = var3_3.hasAd()) == var10_10) {
            return Unit.a;
        }
        var12_12 = o0.a(y0.b());
        var13_13 = new BiddingHisavanaIconProvider$preloadAd$2((String)var1_1, this, (Map)var2_2, null);
        i.d(var12_12, null, null, var13_13, 3, null);
        return Unit.a;
    }

    public String getClassTag() {
        return b$a.a(this);
    }

    public String getLogTag() {
        return "ad_ic";
    }

    public String getSceneId() {
        String string2 = this.b;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public final void i(String string2) {
        this.a = string2;
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }
}

