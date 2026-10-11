/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import android.text.TextUtils;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.MBAd$b;
import com.transsion.ad.strategy.AppManager$AppEnum;
import com.transsion.wrapperad.WrapperAdProvider$a;
import com.transsion.wrapperad.WrapperAdProvider$b;
import com.transsion.wrapperad.WrapperAdProvider$initAd$1;
import com.transsion.wrapperad.WrapperAdProvider$initAd$2;
import com.transsion.wrapperad.WrapperAdProvider$initAd$4;
import com.transsion.wrapperad.h5.H5InterstitialAdProvider;
import com.transsion.wrapperad.h5.H5VideoAdProvider;
import com.transsion.wrapperadapi.H5AdStateEnum;
import com.transsion.wrapperadapi.IWrapperAdApi;
import jy.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import org.json.JSONObject;

public final class WrapperAdProvider
implements IWrapperAdApi {
    public static final WrapperAdProvider$a a;

    static {
        WrapperAdProvider$a wrapperAdProvider$a;
        a = wrapperAdProvider$a = new WrapperAdProvider$a(null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public Object a(Continuation var1_1) {
        block9: {
            block10: {
                block11: {
                    block5: {
                        block6: {
                            block7: {
                                block8: {
                                    var2_2 = var1_1 instanceof WrapperAdProvider$initAd$1;
                                    if (!var2_2) ** GOTO lbl-1000
                                    var3_3 = var1_1;
                                    var3_3 = (WrapperAdProvider$initAd$1)var1_1;
                                    var4_4 = var3_3.label;
                                    var5_5 = -1 << -1;
                                    var6_6 = var4_4 & var5_5;
                                    if (var6_6 != 0) {
                                        var3_3.label = var4_4 -= var5_5;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var3_3 = new WrapperAdProvider$initAd$1(this, (Continuation)var1_1);
                                    }
                                    var1_1 = var3_3.result;
                                    var7_7 = IntrinsicsKt.f();
                                    var5_5 = var3_3.label;
                                    var6_6 = 0;
                                    var8_8 = 3;
                                    var9_9 = 2;
                                    var10_10 = 1;
                                    if (var5_5 == 0) break block5;
                                    if (var5_5 == var10_10) break block6;
                                    if (var5_5 == var9_9) break block7;
                                    if (var5_5 != var8_8) break block8;
                                    ResultKt.b(var1_1);
                                    break block9;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            ResultKt.b(var1_1);
                            break block10;
                        }
                        ResultKt.b(var1_1);
                        break block11;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = y0.c();
                    var11_11 = new WrapperAdProvider$initAd$2(null);
                    var3_3.label = var10_10;
                    var1_1 = i.g((CoroutineContext)var1_1, (Function2)var11_11, var3_3);
                    if (var1_1 == var7_7) {
                        return var7_7;
                    }
                }
                var1_1 = MBAd.a;
                var11_11 = new MBAd$b();
                var11_11 = var11_11.g("2301069UF9YjuO").d(false).i(false);
                var12_12 /* !! */  = AppManager$AppEnum.APP_MOVIE_BOX;
                var11_11 = var11_11.e(var12_12 /* !! */ ).h("HotStartScene").c("/wefeed-mobile-bff/ad/config");
                var12_12 /* !! */  = CacheIpPool.a.l();
                var11_11 = var11_11.b((String)var12_12 /* !! */ ).j((boolean)var10_10).k((boolean)var10_10).l((boolean)var10_10).m((boolean)var10_10);
                var13_13 = new WrapperAdProvider$b();
                var11_11 = var11_11.f(var13_13).a();
                var3_3.label = var9_9;
                var1_1 = var1_1.e((MBAd$a)var11_11, var3_3);
                if (var1_1 == var7_7) {
                    return var7_7;
                }
            }
            var1_1 = y0.c();
            var11_11 = new WrapperAdProvider$initAd$4(null);
            var3_3.label = var8_8;
            var1_1 = i.g((CoroutineContext)var1_1, (Function2)var11_11, var3_3);
            if (var1_1 == var7_7) {
                return var7_7;
            }
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(String object, a a9) {
        Object object2;
        block10: {
            Throwable throwable2;
            block9: {
                int n8;
                block8: {
                    object2 = "callback";
                    Intrinsics.h(a9, (String)object2);
                    n8 = TextUtils.isEmpty((CharSequence)object);
                    if (n8 != 0) {
                        object = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
                        a9.onAdStateCallback((String)object, "adConfig is empty");
                        return;
                    }
                    try {
                        object2 = Result.Companion;
                        if (object != null) break block8;
                        object = "{}";
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                }
                object2 = new JSONObject((String)object);
                object = "sceneId";
                int n9 = TextUtils.isEmpty((CharSequence)(object = ((JSONObject)object2).optString((String)object)));
                if (n9 != 0) {
                    object = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL;
                    object = ((H5AdStateEnum)((Object)object)).getValue();
                    object2 = "sceneId is empty";
                    a9.onAdStateCallback((String)object, (String)object2);
                    return;
                }
                String string2 = "adType";
                n8 = ((JSONObject)object2).optInt(string2);
                if (n8 != (n9 = 3)) {
                    n9 = 4;
                    if (n8 == n9) {
                        object2 = H5InterstitialAdProvider.a;
                        ((H5InterstitialAdProvider)object2).f((String)object, a9);
                    }
                } else {
                    object2 = H5VideoAdProvider.a;
                    ((H5VideoAdProvider)object2).h((String)object, a9);
                }
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block10;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
        object = ((Throwable)object).getMessage();
        a9.onAdStateCallback((String)object2, (String)object);
    }

    public Object c(Continuation object) {
        Object object2 = MBAd.a;
        String string2 = "/wefeed-mobile-bff/ad/config";
        if ((object = ((MBAd)object2).f(string2, (Continuation)object)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

