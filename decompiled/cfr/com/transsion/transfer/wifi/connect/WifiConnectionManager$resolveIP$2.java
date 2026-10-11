/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.util.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

final class WifiConnectionManager$resolveIP$2
extends SuspendLambda
implements Function2 {
    int label;

    WifiConnectionManager$resolveIP$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiConnectionManager$resolveIP$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$resolveIP$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$resolveIP$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = WifiConnectionManager.a;
            this.label = n9;
            object = WifiConnectionManager.g((WifiConnectionManager)object, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (String)object;
        object2 = "192.168";
        n8 = 0;
        n9 = 2;
        boolean bl = StringsKt.c0((CharSequence)object, (CharSequence)object2, false, n9, null);
        if (bl) {
            object2 = g.a;
            WifiConnectionManager wifiConnectionManager = WifiConnectionManager.a;
            String string2 = WifiConnectionManager.f(wifiConnectionManager);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> resolveIP(netId: Int) --> \u7edf\u7ea7\u63a5\u5165\u65b9\u6dfb\u52a0Net\u6210\u529f\uff0c\u8df3\u8f6c\u4f20\u8f93\u9875 ip = ");
            stringBuilder.append((String)object);
            string2 = stringBuilder.toString();
            g.d((g)object2, string2, false, n9, null);
            wifiConnectionManager.e((String)object);
            return Unit.a;
        }
        object2 = g.a;
        WifiConnectionManager wifiConnectionManager = WifiConnectionManager.a;
        String string3 = WifiConnectionManager.f(wifiConnectionManager);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        string3 = " --> resolveIP(netId: Int) --> result->\u8fde\u63a5P2P\u5931\u8d25 \u539f\u56e0 = P2P\u5730\u5740\u83b7\u53d6\u5f02\u5e38\uff0c\u91cd\u8bd5\u540e\u4ecd\u7136\u5f02\u5e38 ip = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        g.d((g)object2, (String)object, false, n9, null);
        int n10 = 2002;
        wifiConnectionManager.b(n10);
        return Unit.a;
    }
}

