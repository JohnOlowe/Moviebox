package com.transsion.transfer.wifi.connect;

import android.text.TextUtils;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.wifi.connect.WifiConnectionManager$resolveIP$1", f = "WifiConnectionManager.kt", l = {316}, m = "invokeSuspend")
/* compiled from: source */
final class WifiConnectionManager$resolveIP$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    WifiConnectionManager$resolveIP$1(Continuation<? super WifiConnectionManager$resolveIP$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WifiConnectionManager$resolveIP$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            g gVar = g.f68105a;
            String f12 = WifiConnectionManager.f67967a.o();
            g.b(gVar, f12 + " --> resolveIP(address: InetAddress?) --> P2P连接成功但ip为空，尝试轮询获取正确ip ....", false, 2, (Object) null);
            WifiUtils wifiUtils = WifiUtils.f68095a;
            this.label = 1;
            obj = wifiUtils.h(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis() - WifiConnectionManager.f67975i;
            g gVar2 = g.f68105a;
            WifiConnectionManager wifiConnectionManager = WifiConnectionManager.f67967a;
            String f13 = wifiConnectionManager.o();
            g.b(gVar2, f13 + " --> resolveIP(address: InetAddress?) --> P2P连接成功轮询后成功连接耗时 = " + currentTimeMillis + " -- P2P连接成功轮询后ip = " + str, false, 2, (Object) null);
            wifiConnectionManager.e(str);
        } else {
            long currentTimeMillis2 = System.currentTimeMillis() - WifiConnectionManager.f67975i;
            g gVar3 = g.f68105a;
            WifiConnectionManager wifiConnectionManager2 = WifiConnectionManager.f67967a;
            String f14 = wifiConnectionManager2.o();
            g.b(gVar3, f14 + " --> resolveIP(address: InetAddress?) --> 连接P2P失败, 耗时 = " + currentTimeMillis2 + " -- 原因 = P2P地址获取异常，重试后仍然异常", false, 2, (Object) null);
            wifiConnectionManager2.b(2002);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((WifiConnectionManager$resolveIP$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
