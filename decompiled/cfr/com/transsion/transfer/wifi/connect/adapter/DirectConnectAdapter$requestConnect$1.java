/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class DirectConnectAdapter$requestConnect$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DirectConnectAdapter this$0;

    DirectConnectAdapter$requestConnect$1(DirectConnectAdapter directConnectAdapter, Continuation continuation) {
        this.this$0 = directConnectAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DirectConnectAdapter directConnectAdapter = this.this$0;
        object = new DirectConnectAdapter$requestConnect$1(directConnectAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DirectConnectAdapter$requestConnect$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DirectConnectAdapter$requestConnect$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
            object2 = i.a;
            WifiP2pManager wifiP2pManager = DirectConnectAdapter.s(this.this$0);
            WifiP2pManager.Channel channel = DirectConnectAdapter.r(this.this$0);
            int n10 = 60;
            i.e((i)object2, wifiP2pManager, channel, false, false, false, false, n10, null);
            this.label = n9;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object3) {
                return object3;
            }
        }
        object = g.a;
        object3 = this.this$0.e();
        n8 = DirectConnectAdapter.q(this.this$0);
        n9 = DirectConnectAdapter.t(this.this$0);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(" --> requestConnect() --> connectRetry = ");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(" --> retryCount = ");
        ((StringBuilder)object2).append(n9);
        ((StringBuilder)object2).append(" --> delay 500");
        object3 = ((StringBuilder)object2).toString();
        g.b((g)object, (String)object3, false, 2, null);
        DirectConnectAdapter.p(this.this$0);
        return Unit.a;
    }
}

