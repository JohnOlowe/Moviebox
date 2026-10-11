package com.transsion.transfer.impl;

import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.transfer.androidasync.http.b0;
import java.util.Stack;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class PingPongHelper {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f67749a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f67750b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f67751c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final a f67752d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Stack f67753e = new Stack();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f67754f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f67755g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final int f67756h = 2;

    /* renamed from: i  reason: collision with root package name */
    private final Timer f67757i;

    /* renamed from: j  reason: collision with root package name */
    private final PingPongHelper$task$1 f67758j;

    /* compiled from: source */
    public interface a {
        void a(String str, b0 b0Var);
    }

    public PingPongHelper(String str, boolean z10, b0 b0Var, a aVar) {
        Intrinsics.h(str, "remoteIP");
        Intrinsics.h(b0Var, "socket");
        Intrinsics.h(aVar, "pingPongListener");
        this.f67749a = str;
        this.f67750b = z10;
        this.f67751c = b0Var;
        this.f67752d = aVar;
        b0Var.G(new j(this));
        this.f67757i = new Timer();
        this.f67758j = new PingPongHelper$task$1(this);
    }

    /* access modifiers changed from: private */
    public static final void b(PingPongHelper pingPongHelper, String str) {
        pingPongHelper.f67755g = 0;
        pingPongHelper.f67753e.remove(str);
    }

    /* access modifiers changed from: private */
    public final String m() {
        String str;
        if (this.f67750b) {
            str = TmcConstants.CHANNEL_REQUEST_SERVER;
        } else {
            str = "client";
        }
        long currentTimeMillis = System.currentTimeMillis();
        return str + "-" + currentTimeMillis;
    }

    public final void n() {
        this.f67757i.schedule(this.f67758j, 0, 2000);
    }

    public final void o() {
        this.f67754f = true;
        this.f67758j.cancel();
        this.f67757i.cancel();
    }
}
