/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.os.Handler;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;

public final class TVChannelHomeFragment$timeUpdateRunnable$1
implements Runnable {
    final /* synthetic */ TVChannelHomeFragment this$0;

    TVChannelHomeFragment$timeUpdateRunnable$1(TVChannelHomeFragment tVChannelHomeFragment) {
        this.this$0 = tVChannelHomeFragment;
    }

    public void run() {
        TVChannelHomeFragment.D0(this.this$0);
        long l8 = System.currentTimeMillis();
        Handler handler = TVChannelHomeFragment.B0(this.this$0);
        long l9 = 60000;
        long l10 = (l8 / l9 + 1L) * l9 - l8;
        handler.postDelayed(this, l10);
    }
}

