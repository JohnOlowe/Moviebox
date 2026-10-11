/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.hi;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.cloud.hisavana.net.CommonOkHttpClient;
import com.hisavana.mediation.config.TAdManager;
import com.hisavana.mediation.config.TAdManager$AdConfig;
import com.hisavana.mediation.config.TAdManager$AdConfigBuilder;
import com.transsion.ad.hi.HiSavanaAdManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import zg.c$a;

final class HiSavanaAdManager$initHiAdSdk$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $adTestDevice;
    final /* synthetic */ String $hisavanaAppId;
    final /* synthetic */ boolean $isDebug;
    int label;

    HiSavanaAdManager$initHiAdSdk$2(String string2, boolean bl, boolean bl2, Continuation continuation) {
        this.$hisavanaAppId = string2;
        this.$isDebug = bl;
        this.$adTestDevice = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$hisavanaAppId;
        boolean bl = this.$isDebug;
        boolean bl2 = this.$adTestDevice;
        object = new HiSavanaAdManager$initHiAdSdk$2(string2, bl, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HiSavanaAdManager$initHiAdSdk$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HiSavanaAdManager$initHiAdSdk$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        StringBuilder stringBuilder;
        int n8;
        TAdManager$AdConfigBuilder tAdManager$AdConfigBuilder;
        int n9;
        Throwable throwable2;
        Object object2;
        block13: {
            block12: {
                Object object3;
                boolean bl;
                boolean bl2;
                boolean bl3;
                block15: {
                    block14: {
                        object2 = IntrinsicsKt.f();
                        bl3 = this.label;
                        bl2 = true;
                        if (bl3) {
                            if (bl3 != bl2) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            try {
                                ResultKt.b(object);
                                break block12;
                            }
                            finally {
                                break block13;
                            }
                        }
                        ResultKt.b(object);
                        object = this.$hisavanaAppId;
                        bl3 = this.$isDebug;
                        bl = this.$adTestDevice;
                        try {
                            object3 = Result.Companion;
                            object3 = zg.c.e;
                            object3 = ((c$a)object3).a();
                            object3 = ((zg.c)object3).g();
                            if (object3 == null) break block14;
                        }
                        catch (Throwable throwable2) {}
                        object3 = ((OkHttpClient)object3).dispatcher();
                        break block15;
                    }
                    n9 = 0;
                    object3 = null;
                }
                CommonOkHttpClient.r((Dispatcher)object3);
                object3 = Utils.a();
                if (object3 != null && (object3 = ((Context)object3).getApplicationContext()) != null) {
                    tAdManager$AdConfigBuilder = new TAdManager$AdConfigBuilder();
                    object = tAdManager$AdConfigBuilder.setAppId((String)object);
                    n8 = c.a();
                    object = ((TAdManager$AdConfigBuilder)object).setAppIconId(n8);
                    object = ((TAdManager$AdConfigBuilder)object).setDebug(bl3);
                    if (bl3 && bl) {
                        bl3 = bl2;
                    } else {
                        bl3 = false;
                        stringBuilder = null;
                    }
                    object = ((TAdManager$AdConfigBuilder)object).testDevice(bl3);
                    object = ((TAdManager$AdConfigBuilder)object).setMuteVideo(bl2);
                    object = ((TAdManager$AdConfigBuilder)object).build();
                    TAdManager.init((Context)object3, (TAdManager$AdConfig)object);
                }
                object = HiSavanaAdManager.a;
                this.label = bl2;
                if ((object = HiSavanaAdManager.d((HiSavanaAdManager)object, this)) == object2) {
                    return object2;
                }
            }
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        ((Throwable)object).printStackTrace();
        HiSavanaAdManager.c().set(false);
        HiSavanaAdManager.b().set(false);
        a a9 = a.a;
        object2 = HiSavanaAdManager.a(HiSavanaAdManager.a);
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        object2 = " --> initHiAdSdk() --> \u521d\u59cb\u5316\u5f02\u5e38\uff0c\u5df2\u91cd\u7f6e\u72b6\u6001 --> it = ";
        stringBuilder.append((String)object2);
        stringBuilder.append(object);
        String string2 = stringBuilder.toString();
        int n10 = 4;
        n9 = 6;
        n8 = 0;
        tAdManager$AdConfigBuilder = null;
        a.c(a9, string2, n9, false, n10, null);
        return Unit.a;
    }
}

