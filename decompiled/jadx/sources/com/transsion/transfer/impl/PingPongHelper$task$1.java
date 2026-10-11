package com.transsion.transfer.impl;

import java.util.TimerTask;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/transfer/impl/PingPongHelper$task$1", "Ljava/util/TimerTask;", "run", "", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PingPongHelper$task$1 extends TimerTask {
    final /* synthetic */ PingPongHelper this$0;

    PingPongHelper$task$1(PingPongHelper pingPongHelper) {
        this.this$0 = pingPongHelper;
    }

    public void run() {
        if (this.this$0.f67755g >= this.this$0.f67756h) {
            this.this$0.f67752d.a(this.this$0.f67749a, this.this$0.f67751c);
            this.this$0.f67754f = true;
        }
        if (!this.this$0.f67754f) {
            String e11 = this.this$0.m();
            this.this$0.f67753e.push(e11);
            this.this$0.f67751c.A(e11);
            this.this$0.f67755g = this.this$0.f67755g + 1;
            if (this.this$0.f67753e.size() > this.this$0.f67756h) {
                this.this$0.f67753e.remove(0);
            }
        }
    }
}
