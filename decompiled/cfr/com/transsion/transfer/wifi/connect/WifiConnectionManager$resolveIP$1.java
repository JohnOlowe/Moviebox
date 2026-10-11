/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import android.text.TextUtils;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WifiConnectionManager$resolveIP$1
extends SuspendLambda
implements Function2 {
    int label;

    WifiConnectionManager$resolveIP$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiConnectionManager$resolveIP$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$resolveIP$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$resolveIP$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        int n10 = 2;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = g.a;
            String string2 = WifiConnectionManager.f(WifiConnectionManager.a);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> resolveIP(address: InetAddress?) --> P2P\u8fde\u63a5\u6210\u529f\u4f46ip\u4e3a\u7a7a\uff0c\u5c1d\u8bd5\u8f6e\u8be2\u83b7\u53d6\u6b63\u786eip ....");
            string2 = ((StringBuilder)object2).toString();
            g.b((g)object, string2, false, n10, null);
            object = WifiUtils.a;
            this.label = n9;
            object = ((WifiUtils)object).h(this);
            if (object == object3) {
                return object3;
            }
        }
        object = (String)object;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            long l8 = System.currentTimeMillis();
            long l9 = WifiConnectionManager.i();
            l8 -= l9;
            g g9 = g.a;
            object2 = WifiConnectionManager.a;
            String string3 = WifiConnectionManager.f((WifiConnectionManager)object2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            string3 = " --> resolveIP(address: InetAddress?) --> P2P\u8fde\u63a5\u6210\u529f\u8f6e\u8be2\u540e\u6210\u529f\u8fde\u63a5\u8017\u65f6 = ";
            stringBuilder.append(string3);
            stringBuilder.append(l8);
            stringBuilder.append(" -- P2P\u8fde\u63a5\u6210\u529f\u8f6e\u8be2\u540eip = ");
            stringBuilder.append((String)object);
            object3 = stringBuilder.toString();
            g.b(g9, (String)object3, false, n10, null);
            ((WifiConnectionManager)object2).e((String)object);
            return Unit.a;
        }
        long l10 = System.currentTimeMillis();
        long l11 = WifiConnectionManager.i();
        l10 -= l11;
        object = g.a;
        WifiConnectionManager wifiConnectionManager = WifiConnectionManager.a;
        object2 = WifiConnectionManager.f(wifiConnectionManager);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        object2 = " --> resolveIP(address: InetAddress?) --> \u8fde\u63a5P2P\u5931\u8d25, \u8017\u65f6 = ";
        stringBuilder.append((String)object2);
        stringBuilder.append(l10);
        stringBuilder.append(" -- \u539f\u56e0 = P2P\u5730\u5740\u83b7\u53d6\u5f02\u5e38\uff0c\u91cd\u8bd5\u540e\u4ecd\u7136\u5f02\u5e38");
        object3 = stringBuilder.toString();
        g.b((g)object, (String)object3, false, n10, null);
        int n11 = 2002;
        wifiConnectionManager.b(n11);
        return Unit.a;
    }
}

