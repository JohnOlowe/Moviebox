/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import android.net.NetworkInfo;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kv.a;

final class WifiConnectionManager$getCorrectAddNetAddress$2
extends SuspendLambda
implements Function2 {
    int I$0;
    int I$1;
    int label;

    WifiConnectionManager$getCorrectAddNetAddress$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new WifiConnectionManager$getCorrectAddNetAddress$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WifiConnectionManager$getCorrectAddNetAddress$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WifiConnectionManager$getCorrectAddNetAddress$2)object).invokeSuspend(object2);
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        String string3;
        int n8;
        Object object2;
        block8: {
            NetworkInfo.DetailedState detailedState;
            int n9;
            int n10;
            int n11;
            int n12;
            block9: {
                block6: {
                    block7: {
                        object2 = IntrinsicsKt.f();
                        n12 = this.label;
                        n11 = 1;
                        n8 = 2;
                        if (n12 == 0) break block6;
                        if (n12 == n11) break block7;
                        if (n12 != n8) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    n12 = this.I$1;
                    n10 = this.I$0;
                    ResultKt.b(object);
                    object = WifiUtils.a.i();
                    break block9;
                }
                ResultKt.b(object);
                object = WifiUtils.a.i();
                n12 = 0;
                string3 = null;
                n10 = 0;
                string2 = null;
            }
            while (n12 == 0 && n10 <= (n9 = 25) && (object == null || object != (detailedState = NetworkInfo.DetailedState.CONNECTED))) {
                NetworkInfo.DetailedState detailedState2;
                g g9 = g.a;
                String string4 = WifiConnectionManager.f(WifiConnectionManager.a);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append(" --> getCorrectAddNetAddress() --> \u7b2c");
                stringBuilder.append(n10);
                stringBuilder.append("\u6b21addNet\u8fde\u63a5 ip\u4fe1\u606f wifiStatus = ");
                stringBuilder.append(object);
                string4 = stringBuilder.toString();
                g.b(g9, string4, false, n8, null);
                if (object == null && object == (detailedState2 = NetworkInfo.DetailedState.CONNECTED)) {
                    n12 = n11;
                    continue;
                }
                this.I$0 = ++n10;
                this.I$1 = n12;
                this.label = n11;
                long l8 = 400L;
                object = u0.a(l8, this);
                if (object == object2) {
                    return object2;
                }
                object = WifiUtils.a.i();
            }
            a.a.c();
            object = WifiUtils.a;
            this.label = n8;
            object = ((WifiUtils)object).h(this);
            if (object == object2) {
                return object2;
            }
        }
        object = (String)object;
        object2 = "0.0.0.0";
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = WifiUtils.a;
            long l9 = ((WifiUtils)object).k();
            g g10 = g.a;
            string2 = WifiConnectionManager.f(WifiConnectionManager.a);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> getCorrectAddNetAddress() --> \u7ecf\u8fc7\u591a\u6b21\u83b7\u53d6\uff0cip\u4ecd\u7136\u4e3a0.0.0.0\uff0c\u6700\u540e\u518d\u83b7\u53d6\u4e00\u6b21 gateway = ");
            stringBuilder.append(l9);
            string2 = stringBuilder.toString();
            g.d(g10, string2, false, n8, null);
            return ((WifiUtils)object).t(l9);
        }
        object2 = g.a;
        string3 = WifiConnectionManager.f(WifiConnectionManager.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> getCorrectAddNetAddress() --> \u5df2\u83b7\u53d6\u5230\u6b63\u786e\u7684ip\u5730\u5740\uff0cip = ");
        stringBuilder.append((String)object);
        string3 = stringBuilder.toString();
        g.d((g)object2, string3, false, n8, null);
        return object;
    }
}

