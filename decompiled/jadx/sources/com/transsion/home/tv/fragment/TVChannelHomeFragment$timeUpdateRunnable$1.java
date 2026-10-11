package com.transsion.home.tv.fragment;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/home/tv/fragment/TVChannelHomeFragment$timeUpdateRunnable$1", "Ljava/lang/Runnable;", "run", "", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TVChannelHomeFragment$timeUpdateRunnable$1 implements Runnable {
    final /* synthetic */ TVChannelHomeFragment this$0;

    TVChannelHomeFragment$timeUpdateRunnable$1(TVChannelHomeFragment tVChannelHomeFragment) {
        this.this$0 = tVChannelHomeFragment;
    }

    public void run() {
        this.this$0.Z0();
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = (long) 60000;
        this.this$0.f54704i.postDelayed(this, (((currentTimeMillis / j11) + 1) * j11) - currentTimeMillis);
    }
}
