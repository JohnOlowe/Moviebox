package com.transsion.transfer.wifi.connect.adapter;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.util.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class DirectConnectAdapter$connectP2P$1$1 implements WifiP2pManager.ActionListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ DirectConnectAdapter f68007a;

    DirectConnectAdapter$connectP2P$1$1(DirectConnectAdapter directConnectAdapter) {
        this.f68007a = directConnectAdapter;
    }

    public void onFailure(int i11) {
        g gVar = g.f68105a;
        String e11 = this.f68007a.e();
        g.d(gVar, e11 + " --> connectP2P() --> onFailure() --> reason = " + i11 + " --> 重试", false, 2, (Object) null);
        this.f68007a.f68000j = false;
        n0 g11 = this.f68007a.g();
        if (g11 != null) {
            t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new DirectConnectAdapter$connectP2P$1$1$onFailure$1(this.f68007a, (Continuation<? super DirectConnectAdapter$connectP2P$1$1$onFailure$1>) null), 3, (Object) null);
        }
    }

    public void onSuccess() {
        g gVar = g.f68105a;
        String e11 = this.f68007a.e();
        g.b(gVar, e11 + " --> connectP2P() --> onSuccess() --> 等待广播通知", false, 2, (Object) null);
    }
}
