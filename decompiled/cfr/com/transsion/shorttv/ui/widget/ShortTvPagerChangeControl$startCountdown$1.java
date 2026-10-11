/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.os.Handler;
import com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.internal.Ref$IntRef;

public final class ShortTvPagerChangeControl$startCountdown$1
implements Runnable {
    final /* synthetic */ Ref$IntRef $remaining;
    final /* synthetic */ ShortTvPagerChangeControl this$0;

    ShortTvPagerChangeControl$startCountdown$1(Ref$IntRef ref$IntRef, ShortTvPagerChangeControl shortTvPagerChangeControl) {
        this.$remaining = ref$IntRef;
        this.this$0 = shortTvPagerChangeControl;
    }

    public void run() {
        int bl;
        Object object = this.$remaining;
        ((Ref$IntRef)object).element = bl = ((Ref$IntRef)object).element + -1;
        object = ShortTvPagerChangeControl.h(this.this$0);
        boolean bl2 = object instanceof ShortTvVideoItemView;
        object = bl2 ? (ShortTvVideoItemView)object : null;
        Object object2 = this.$remaining;
        int n8 = ((Ref$IntRef)object2).element;
        if (n8 > 0) {
            if (object != null) {
                object2 = n8;
                ((ShortTvVideoItemView)object).updateUnlockCountdownText$shortTvLib_release((Integer)object2);
            }
            object = ShortTvPagerChangeControl.g(this.this$0);
            long l8 = 1000L;
            ((Handler)object).postDelayed(this, l8);
        } else {
            object2 = this.this$0;
            ((ShortTvPagerChangeControl)object2).b();
            if (object != null) {
                boolean bl3 = true;
                ((ShortTvVideoItemView)object).watchAdToUnlock$shortTvLib_release(bl3);
            }
        }
    }
}

