package com.transsion.ad.hi;

import android.app.Application;
import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.cloud.hisavana.net.CommonOkHttpClient;
import com.hisavana.mediation.config.TAdManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import zg.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.hi.HiSavanaAdManager$initHiAdSdk$2", f = "HiSavanaAdManager.kt", l = {124}, m = "invokeSuspend")
/* compiled from: source */
final class HiSavanaAdManager$initHiAdSdk$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $adTestDevice;
    final /* synthetic */ String $hisavanaAppId;
    final /* synthetic */ boolean $isDebug;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HiSavanaAdManager$initHiAdSdk$2(String str, boolean z10, boolean z11, Continuation<? super HiSavanaAdManager$initHiAdSdk$2> continuation) {
        super(2, continuation);
        this.$hisavanaAppId = str;
        this.$isDebug = z10;
        this.$adTestDevice = z11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HiSavanaAdManager$initHiAdSdk$2(this.$hisavanaAppId, this.$isDebug, this.$adTestDevice, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Dispatcher dispatcher;
        Context applicationContext;
        boolean z10;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            String str = this.$hisavanaAppId;
            boolean z11 = this.$isDebug;
            boolean z12 = this.$adTestDevice;
            Result.Companion companion = Result.Companion;
            OkHttpClient g11 = c.f2522e.a().g();
            if (g11 != null) {
                dispatcher = g11.dispatcher();
            } else {
                dispatcher = null;
            }
            CommonOkHttpClient.r(dispatcher);
            Application a11 = Utils.a();
            if (!(a11 == null || (applicationContext = a11.getApplicationContext()) == null)) {
                TAdManager.AdConfigBuilder debug = new TAdManager.AdConfigBuilder().setAppId(str).setAppIconId(com.blankj.utilcode.util.c.a()).setDebug(z11);
                if (!z11 || !z12) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                TAdManager.init(applicationContext, debug.testDevice(z10).setMuteVideo(true).build());
            }
            HiSavanaAdManager hiSavanaAdManager = HiSavanaAdManager.f51475a;
            this.label = 1;
            if (hiSavanaAdManager.j(this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            r102.printStackTrace();
            HiSavanaAdManager.f51476b.set(false);
            HiSavanaAdManager.f51477c.set(false);
            a.c(a.f62864a, HiSavanaAdManager.f51475a.f() + " --> initHiAdSdk() --> 初始化异常，已重置状态 --> it = " + r102, 6, false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HiSavanaAdManager$initHiAdSdk$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
