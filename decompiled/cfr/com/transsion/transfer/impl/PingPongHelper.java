/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.b0$b;
import com.transsion.transfer.impl.PingPongHelper$a;
import com.transsion.transfer.impl.PingPongHelper$task$1;
import com.transsion.transfer.impl.j;
import java.util.AbstractCollection;
import java.util.Stack;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;

public final class PingPongHelper {
    private final String a;
    private final boolean b;
    private final b0 c;
    private final PingPongHelper$a d;
    private final Stack e;
    private boolean f;
    private int g;
    private final int h;
    private final Timer i;
    private final PingPongHelper$task$1 j;

    public PingPongHelper(String object, boolean bl, b0 b02, PingPongHelper$a pingPongHelper$a) {
        Intrinsics.h(object, "remoteIP");
        Intrinsics.h(b02, "socket");
        Intrinsics.h(pingPongHelper$a, "pingPongListener");
        this.a = object;
        this.b = bl;
        this.c = b02;
        this.d = pingPongHelper$a;
        object = new Stack();
        this.e = object;
        this.h = 2;
        object = new j(this);
        b02.G((b0$b)object);
        this.i = object = new Timer();
        this.j = object = new PingPongHelper$task$1(this);
    }

    public static /* synthetic */ void a(PingPongHelper pingPongHelper, String string2) {
        PingPongHelper.b(pingPongHelper, string2);
    }

    private static final void b(PingPongHelper pingPongHelper, String string2) {
        pingPongHelper.g = 0;
        ((AbstractCollection)pingPongHelper.e).remove(string2);
    }

    public static final /* synthetic */ int c(PingPongHelper pingPongHelper) {
        return pingPongHelper.g;
    }

    public static final /* synthetic */ int d(PingPongHelper pingPongHelper) {
        return pingPongHelper.h;
    }

    public static final /* synthetic */ String e(PingPongHelper pingPongHelper) {
        return pingPongHelper.m();
    }

    public static final /* synthetic */ Stack f(PingPongHelper pingPongHelper) {
        return pingPongHelper.e;
    }

    public static final /* synthetic */ PingPongHelper$a g(PingPongHelper pingPongHelper) {
        return pingPongHelper.d;
    }

    public static final /* synthetic */ String h(PingPongHelper pingPongHelper) {
        return pingPongHelper.a;
    }

    public static final /* synthetic */ b0 i(PingPongHelper pingPongHelper) {
        return pingPongHelper.c;
    }

    public static final /* synthetic */ boolean j(PingPongHelper pingPongHelper) {
        return pingPongHelper.f;
    }

    public static final /* synthetic */ void k(PingPongHelper pingPongHelper, int n8) {
        pingPongHelper.g = n8;
    }

    public static final /* synthetic */ void l(PingPongHelper pingPongHelper, boolean bl) {
        pingPongHelper.f = bl;
    }

    private final String m() {
        boolean bl = this.b;
        String string2 = bl ? "server" : "client";
        long l8 = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("-");
        stringBuilder.append(l8);
        return stringBuilder.toString();
    }

    public final void n() {
        Timer timer = this.i;
        PingPongHelper$task$1 pingPongHelper$task$1 = this.j;
        timer.schedule((TimerTask)pingPongHelper$task$1, 0L, 2000L);
    }

    public final void o() {
        this.f = true;
        this.j.cancel();
        this.i.cancel();
    }
}

