package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pManager;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class P2PWifiAdapter$createGroup$1$1 implements WifiP2pManager.ActionListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ P2PWifiAdapter f68027a;

    P2PWifiAdapter$createGroup$1$1(P2PWifiAdapter p2PWifiAdapter) {
        this.f68027a = p2PWifiAdapter;
    }

    public void onFailure(int i11) {
        g gVar = g.f68105a;
        String b11 = this.f68027a.b();
        String b12 = i.f68106a.b(i11);
        g.b(gVar, b11 + " --> setDeviceName() --> createGroup() --> onFailure() --> reason = " + b12 + " --> 失败重试", false, 2, (Object) null);
        this.f68027a.E();
    }

    public void onSuccess() {
        g gVar = g.f68105a;
        String b11 = this.f68027a.b();
        g.b(gVar, b11 + " --> setDeviceName() --> createGroup() --> onSuccess()", false, 2, (Object) null);
        n0 c11 = this.f68027a.c();
        if (c11 != null) {
            t1 unused = k.d(c11, (CoroutineContext) null, (CoroutineStart) null, new P2PWifiAdapter$createGroup$1$1$onSuccess$1(this.f68027a, (Continuation<? super P2PWifiAdapter$createGroup$1$1$onSuccess$1>) null), 3, (Object) null);
        }
    }
}
