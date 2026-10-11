/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import com.transsion.ad.MBAd$initAd$2$1$1;
import com.transsion.ad.MBAd$initAd$2$1$sdkHi$1;
import com.transsion.ad.MBAd$initAd$2$1$sdkMb$1;
import com.transsion.ad.a;
import com.transsion.ad.scene.b;
import com.transsion.ad.strategy.AdObserveNetworkState;
import com.transsion.ad.strategy.AppManager;
import com.transsion.ad.strategy.AppManager$AppEnum;
import com.transsion.ad.strategy.NationalInformationManager;
import com.transsion.ad.strategy.s;
import hi.d;
import hi.e;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y0;
import ti.h;

final class MBAd$initAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ MBAd$a $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    MBAd$initAd$2(MBAd$a mBAd$a, Continuation continuation) {
        this.$params = mBAd$a;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MBAd$a mBAd$a = this.$params;
        MBAd$initAd$2 mBAd$initAd$2 = new MBAd$initAd$2(mBAd$a, continuation);
        mBAd$initAd$2.L$0 = object;
        return mBAd$initAd$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MBAd$initAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MBAd$initAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        MBAd$a mBAd$a;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Object object6;
        Object object7;
        block23: {
            Throwable throwable2;
            oi.a a9;
            Object object8;
            Object object9;
            block19: {
                boolean bl5;
                MBAd$initAd$2 mBAd$initAd$2;
                block20: {
                    Object object10;
                    boolean bl6;
                    block21: {
                        block22: {
                            mBAd$initAd$2 = this;
                            object7 = " ================= ";
                            object6 = IntrinsicsKt.f();
                            bl4 = this.label;
                            bl6 = 4 != 0;
                            bl5 = 3 != 0;
                            bl3 = 2 != 0;
                            bl2 = true;
                            if (bl4) {
                                if (bl4 != bl2) {
                                    if (bl4 != bl3) {
                                        if (bl4 != bl5) {
                                            if (bl4 != bl6) {
                                                object7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw object7;
                                            }
                                            object6 = this.L$2;
                                            object5 = (oi.a)this.L$1;
                                            object4 = (String)this.L$0;
                                            ResultKt.b(object);
                                            object3 = object;
                                            object9 = object7;
                                            break block19;
                                        }
                                        object5 = (oi.a)this.L$2;
                                        object3 = (String)this.L$1;
                                        object8 = (r0)this.L$0;
                                        ResultKt.b(object);
                                        object9 = object7;
                                        object4 = object3;
                                        object7 = object;
                                        break block20;
                                    }
                                    object5 = (MBAd$a)this.L$1;
                                    object8 = (n0)this.L$0;
                                    ResultKt.b(object);
                                    object9 = object7;
                                    break block21;
                                }
                                object5 = (MBAd$a)this.L$1;
                                object2 = (n0)this.L$0;
                                ResultKt.b(object);
                                object9 = object7;
                                object8 = object2;
                                break block22;
                            }
                            ResultKt.b(object);
                            object5 = (n0)this.L$0;
                            mBAd$a = this.$params;
                            try {
                                int n8;
                                object10 = Result.Companion;
                                a9 = oi.a.a;
                                object10 = MBAd.a;
                                object10 = MBAd.b((MBAd)object10);
                                String string2 = c.e();
                                int n9 = c.f();
                                String string3 = c.h();
                                e e9 = e.a;
                                int n10 = e9.a();
                                Object object11 = s.a;
                                bl6 = ((s)object11).c();
                                object11 = CacheIpPool.a;
                                object3 = ((CacheIpPool)object11).l();
                                object11 = b.a;
                                bl3 = ((b)object11).l();
                                bl = ((b)object11).i();
                                object2 = NationalInformationManager.a;
                                object9 = object7;
                                object7 = ((NationalInformationManager)object2).e();
                                Object object12 = object6;
                                object6 = mBAd$a.m();
                                object = object2;
                                object2 = new StringBuilder();
                                ((StringBuilder)object2).append((String)object10);
                                object10 = " --> initAd() --> monopoly\u5e7f\u544aSDK \u5f00\u59cb\u521d\u59cb\u5316 \n--> SDK_VERSION = 4.3.3_2 \n--> \u5f53\u524d\u5305\u540d = ";
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append(string2);
                                object10 = " \n--> \u5f53\u524d\u5bbf\u4e3b\u7248\u672c\u53f7 = ";
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append(n9);
                                object10 = " \n--> \u5f53\u524d\u5bbf\u4e3b\u7248\u672c\u540d = ";
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append(string3);
                                object10 = " \n--> \u5f53\u524d\u662f\u5426\u662f\u4f1a\u5458 = ";
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append(n10 != 0);
                                object10 = " \n --> \u5f53\u524d\u662f\u5426\u662f\u65b0\u7528\u6237 = ";
                                ((StringBuilder)object2).append((String)object10);
                                ((StringBuilder)object2).append(bl6);
                                object4 = "\n--> host = ";
                                ((StringBuilder)object2).append((String)object4);
                                ((StringBuilder)object2).append((String)object3);
                                object4 = "\n--> isOpenAd = ";
                                ((StringBuilder)object2).append((String)object4);
                                ((StringBuilder)object2).append(bl3);
                                object4 = "\n--> adLinkOff = ";
                                ((StringBuilder)object2).append((String)object4);
                                ((StringBuilder)object2).append(bl);
                                object4 = "\n--> currentMcc = ";
                                ((StringBuilder)object2).append((String)object4);
                                ((StringBuilder)object2).append((String)object7);
                                object7 = "\n --> AdInitParams = ";
                                ((StringBuilder)object2).append((String)object7);
                                ((StringBuilder)object2).append((String)object6);
                                string2 = ((StringBuilder)object2).toString();
                                n10 = 6;
                                object11 = null;
                                n9 = 0;
                                string3 = null;
                                oi.a.c(a9, string2, 0, false, n10, null);
                                object7 = AppManager.a;
                                object6 = mBAd$a.d();
                                ((AppManager)object7).b((AppManager$AppEnum)((Object)object6));
                                object7 = d.a;
                                object6 = mBAd$a.g();
                                ((d)object7).c((String)object6);
                                object7 = Utils.a();
                                object6 = "getApp(...)";
                                Intrinsics.g(object7, (String)object6);
                                this.L$0 = object5;
                                this.L$1 = mBAd$a;
                                this.label = n8 = 1;
                                object6 = object;
                                object7 = ((NationalInformationManager)object).h((Context)object7, this);
                                object6 = object12;
                                if (object7 == object12) {
                                    return object12;
                                }
                                object8 = object5;
                                object5 = mBAd$a;
                            }
                            catch (Throwable throwable2) {}
                        }
                        object7 = h.a;
                        object4 = a.a;
                        object3 = ((a)object4).b();
                        ((h)object7).b((String)object3);
                        object4 = ((a)object4).a();
                        ((h)object7).b((String)object4);
                        boolean bl7 = ((MBAd$a)object5).h();
                        if (bl7) break block21;
                        object7 = y0.c();
                        bl5 = false;
                        object3 = null;
                        object4 = new MBAd$initAd$2$1$1(null);
                        mBAd$initAd$2.L$0 = object8;
                        mBAd$initAd$2.L$1 = object5;
                        bl5 = 2 != 0;
                        mBAd$initAd$2.label = bl5;
                        if ((object7 = i.g((CoroutineContext)object7, (Function2)object4, mBAd$initAd$2)) != object6) break block21;
                        return object6;
                    }
                    object7 = object8;
                    object4 = AdObserveNetworkState.a;
                    object3 = ((MBAd$a)object5).b();
                    ((AdObserveNetworkState)object4).f((String)object3);
                    bl6 = false;
                    object4 = null;
                    object2 = new MBAd$initAd$2$1$sdkHi$1((MBAd$a)object5, null);
                    bl = 3 != 0;
                    mBAd$a = null;
                    bl5 = false;
                    object3 = null;
                    bl3 = false;
                    object8 = null;
                    object4 = object7;
                    object10 = i.b((n0)object7, null, null, (Function2)object2, bl ? 1 : 0, null);
                    bl6 = false;
                    object4 = null;
                    object2 = new MBAd$initAd$2$1$sdkMb$1((MBAd$a)object5, null);
                    bl = 3 != 0;
                    mBAd$a = null;
                    bl5 = false;
                    object3 = null;
                    bl3 = false;
                    object8 = null;
                    object4 = object7;
                    object7 = i.b((n0)object7, null, null, (Function2)object2, bl ? 1 : 0, null);
                    object5 = oi.a.a;
                    object4 = MBAd.a;
                    object4 = MBAd.b((MBAd)object4);
                    mBAd$initAd$2.L$0 = object10;
                    mBAd$initAd$2.L$1 = object4;
                    mBAd$initAd$2.L$2 = object5;
                    bl5 = 3 != 0;
                    mBAd$initAd$2.label = bl5;
                    object7 = object7.i(mBAd$initAd$2);
                    if (object7 == object6) {
                        return object6;
                    }
                    object8 = object10;
                }
                mBAd$initAd$2.L$0 = object4;
                mBAd$initAd$2.L$1 = object5;
                mBAd$initAd$2.L$2 = object7;
                bl5 = 4 != 0;
                mBAd$initAd$2.label = bl5;
                object3 = object8.i(mBAd$initAd$2);
                if (object3 == object6) {
                    return object6;
                }
                object6 = object7;
            }
            object8 = object5;
            object7 = new StringBuilder();
            object5 = object9;
            ((StringBuilder)object7).append((String)object9);
            ((StringBuilder)object7).append((String)object4);
            object4 = " --> initAd() --> ";
            ((StringBuilder)object7).append((String)object4);
            ((StringBuilder)object7).append(object6);
            object6 = " -- ";
            ((StringBuilder)object7).append((String)object6);
            ((StringBuilder)object7).append(object3);
            ((StringBuilder)object7).append((String)object9);
            object2 = ((StringBuilder)object7).toString();
            int n11 = 4;
            a9 = null;
            bl = 6 != 0;
            mBAd$a = null;
            oi.a.c((oi.a)object8, (String)object2, bl ? 1 : 0, false, n11, null);
            object7 = Unit.a;
            object7 = Result.constructor-impl(object7);
            break block23;
            object6 = Result.Companion;
            object7 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object7 = Result.exceptionOrNull-impl(object7);
        if (object7 == null) {
            return Unit.a;
        }
        ((Throwable)object7).printStackTrace();
        object6 = MBAd.a();
        bl4 = false;
        ((AtomicReference)object6).set(null);
        object4 = oi.a.a;
        object6 = MBAd.b(MBAd.a);
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object6);
        object6 = " --> initAd() --> \u521d\u59cb\u5316\u5f02\u5e38\uff0c\u5df2\u91cd\u7f6e\u72b6\u6001\uff0c\u53ef\u91cd\u8bd5 --> it = ";
        ((StringBuilder)object5).append((String)object6);
        ((StringBuilder)object5).append(object7);
        object3 = ((StringBuilder)object5).toString();
        bl = 4 != 0;
        mBAd$a = null;
        bl3 = 6 != 0;
        bl2 = false;
        object2 = null;
        oi.a.c((oi.a)object4, (String)object3, bl3 ? 1 : 0, false, bl ? 1 : 0, null);
        return Unit.a;
    }
}

