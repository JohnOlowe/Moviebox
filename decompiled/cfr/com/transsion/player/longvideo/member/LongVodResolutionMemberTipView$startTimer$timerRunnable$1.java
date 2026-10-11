/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1;
import kotlinx.coroutines.i;

public final class LongVodResolutionMemberTipView$startTimer$timerRunnable$1
implements Runnable {
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    LongVodResolutionMemberTipView$startTimer$timerRunnable$1(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        this.this$0 = longVodResolutionMemberTipView;
    }

    public void run() {
        long l8;
        long l9;
        long l10;
        long l11;
        Object object = this.this$0;
        int n8 = LongVodResolutionMemberTipView.access$isShowing$p((LongVodResolutionMemberTipView)object);
        if (n8 != 0) {
            object = this.this$0;
            l11 = LongVodResolutionMemberTipView.access$getCurrentTimestep$p((LongVodResolutionMemberTipView)object);
            int n9 = 100;
            long l12 = n9;
            LongVodResolutionMemberTipView.access$setCurrentTimestep$p((LongVodResolutionMemberTipView)object, l11 += l12);
        }
        if ((n8 = (l10 = (l9 = LongVodResolutionMemberTipView.access$getCurrentTimestep$p((LongVodResolutionMemberTipView)(object = this.this$0))) - (l8 = 5000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) >= 0) {
            LifecycleCoroutineScope lifecycleCoroutineScope;
            this.this$0.destroy();
            this.this$0.setVisibility(8);
            object = this.this$0.getContext();
            boolean bl = object instanceof AppCompatActivity;
            if (bl) {
                object = (AppCompatActivity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
                object = this.this$0;
                LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1 longVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1 = new LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1((LongVodResolutionMemberTipView)object, null);
                int n10 = 3;
                i.d(lifecycleCoroutineScope, null, null, longVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1, n10, null);
            }
        } else {
            object = LongVodResolutionMemberTipView.access$getHandler$p(this.this$0);
            l11 = 100;
            ((Handler)object).postDelayed(this, l11);
        }
    }
}

