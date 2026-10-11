/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import com.transsion.ad.strategy.AdObserveNetworkState$onConnected$1;
import com.transsion.ad.strategy.AdObserveNetworkState$onConnected$2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import nh.n;
import nh.n$a;
import oi.a;

public final class AdObserveNetworkState
implements n {
    public static final AdObserveNetworkState a;
    private static String b;
    private static AtomicBoolean c;
    private static AtomicBoolean d;
    private static boolean e;

    static {
        Object object = new AdObserveNetworkState();
        a = object;
        b = "";
        c = object = new AtomicBoolean(false);
        d = object = new AtomicBoolean(false);
    }

    private AdObserveNetworkState() {
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    public static final /* synthetic */ String b(AdObserveNetworkState adObserveNetworkState) {
        return adObserveNetworkState.e();
    }

    public static final /* synthetic */ AtomicBoolean c() {
        return c;
    }

    public static final /* synthetic */ void d(boolean bl) {
        e = bl;
    }

    private final String e() {
        String string2 = AdObserveNetworkState.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void f(String object) {
        Intrinsics.h(object, "adConfigUrl");
        b = object;
        object = d;
        Object object2 = null;
        boolean bl = true;
        boolean bl2 = ((AtomicBoolean)object).compareAndSet(false, bl);
        if (!bl2) {
            object2 = oi.a.a;
            object = this.e();
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object);
            charSequence.append(" --> registerNetworkStatusChangedListener() --> \u7f51\u7edc\u53d8\u5316\u76d1\u542c\u5df2\u6ce8\u518c\uff0c\u8df3\u8fc7");
            charSequence = charSequence.toString();
            oi.a.c((a)object2, (String)charSequence, 0, false, 6, null);
            return;
        }
        a a9 = oi.a.a;
        object = this.e();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> registerNetworkStatusChangedListener() --> \u7f51\u7edc\u53d8\u5316\u76d1\u542c success");
        String string2 = ((StringBuilder)object2).toString();
        oi.a.c(a9, string2, 0, false, 6, null);
        m.a.l(this);
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        Intrinsics.h(object2, "networkCapabilities");
        Object object3 = o0.a(y0.b());
        object = null;
        SuspendLambda suspendLambda = new AdObserveNetworkState$onConnected$1(null);
        int n8 = 3;
        String string2 = null;
        i.d((n0)object3, null, null, suspendLambda, n8, null);
        AttributionConsumeManager.c.n();
        object2 = c;
        object3 = null;
        boolean bl = true;
        boolean bl2 = ((AtomicBoolean)object2).compareAndSet(false, bl);
        if (!bl2) {
            object3 = oi.a.a;
            object = this.e();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> onConnected() --> isLoading == true");
            string2 = ((StringBuilder)object2).toString();
            oi.a.g((a)object3, null, string2, 5, false, 9, null);
            return;
        }
        bl2 = e;
        if (bl2) {
            object3 = oi.a.a;
            object = this.e();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> onConnected() --> result == true --> \u751f\u547d\u5468\u671f\u5185\u5df2\u7ecf\u8bf7\u6c42\u6210\u529f");
            string2 = ((StringBuilder)object2).toString();
            oi.a.g((a)object3, null, string2, 5, false, 9, null);
            return;
        }
        object3 = o0.a(y0.b());
        suspendLambda = new AdObserveNetworkState$onConnected$2(null);
        i.d((n0)object3, null, null, suspendLambda, 3, null);
    }

    public void onDisconnected() {
    }
}

