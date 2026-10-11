package com.transsion.player.longvideo.member;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/player/longvideo/member/LongVodResolutionMemberTipView$startTimer$timerRunnable$1", "Ljava/lang/Runnable;", "run", "", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LongVodResolutionMemberTipView$startTimer$timerRunnable$1 implements Runnable {
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    LongVodResolutionMemberTipView$startTimer$timerRunnable$1(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        this.this$0 = longVodResolutionMemberTipView;
    }

    public void run() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if (this.this$0.f57077e) {
            LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.this$0;
            longVodResolutionMemberTipView.f57078f = longVodResolutionMemberTipView.f57078f + ((long) 100);
        }
        if (this.this$0.f57078f >= 5000) {
            this.this$0.destroy();
            this.this$0.setVisibility(8);
            Context context = this.this$0.getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1(this.this$0, (Continuation<? super LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1>) null), 3, (Object) null);
                return;
            }
            return;
        }
        this.this$0.f57079g.postDelayed(this, 100);
    }
}
