package com.transsion.player.orplayer;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f57333a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f57334b;

    public /* synthetic */ l(Function0 function0, CountDownLatch countDownLatch) {
        this.f57333a = function0;
        this.f57334b = countDownLatch;
    }

    public final void run() {
        w.d0(this.f57333a, this.f57334b);
    }
}
