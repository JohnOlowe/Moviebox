/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.transsion.player.orplayer.w;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;

public final class l
implements Runnable {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ CountDownLatch b;

    public /* synthetic */ l(Function0 function0, CountDownLatch countDownLatch) {
        this.a = function0;
        this.b = countDownLatch;
    }

    public final void run() {
        Function0 function0 = this.a;
        CountDownLatch countDownLatch = this.b;
        w.l(function0, countDownLatch);
    }
}

