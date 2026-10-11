/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.os.Handler;
import android.view.View;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.postdetail.layer.local.c0;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import lg.a;
import lg.a$a;

public final class LongVodPlayerView$f
implements v {
    final /* synthetic */ LongVodPlayerView a;
    final /* synthetic */ Ref$LongRef b;

    LongVodPlayerView$f(LongVodPlayerView longVodPlayerView, Ref$LongRef ref$LongRef) {
        this.a = longVodPlayerView;
        this.b = ref$LongRef;
    }

    public void a(SecondariesSeekBar object) {
        Intrinsics.h(object, "seekBar");
        Object object2 = lg.a.a;
        long l8 = this.b.element;
        object = new StringBuilder();
        ((StringBuilder)object).append("onStopTrackingTouch targetProgress:");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(" ");
        String string2 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string3 = "LongVodPlayerView";
        a$a.f((a$a)object2, string3, string2, false, n8, null);
        LongVodPlayerView.access$setFormUserSeek$p(this.a, false);
        object = LongVodPlayerView.access$getPlayerControl$p(this.a);
        object2 = this.b;
        long l9 = ((Ref$LongRef)object2).element;
        object.seekTo(l9);
        object = LongVodPlayerView.access$getPlayerControl$p(this.a);
        boolean bl = object.isPlaying();
        if (!bl && !(bl = LongVodPlayerView.access$isErrorShown((LongVodPlayerView)(object = this.a)))) {
            object = LongVodPlayerView.access$getPlayerControl$p(this.a);
            object.play();
        }
        if ((object = LongVodPlayerView.access$getVideoDot$p(this.a)) != null) {
            ((c0)object).q();
        }
        LongVodPlayerView.access$updateSeekbar(this.a, false, 0L);
        this.a.hideBottomController(false);
    }

    public void b(SecondariesSeekBar object, long l8, boolean n8) {
        Object object2 = "seekBar";
        Intrinsics.h(object, (String)object2);
        if (n8) {
            Ref$LongRef ref$LongRef;
            int n9;
            object = LongVodPlayerView.access$getReplayLayout$p(this.a);
            n8 = 1;
            if (object != null && (n9 = c.i((View)object)) == n8 && (object = LongVodPlayerView.access$getReplayLayout$p(this.a)) != null) {
                c.g((View)object);
            }
            if ((n9 = LongVodPlayerView.access$isUGCAutoPauseShow((LongVodPlayerView)(object = this.a))) != 0) {
                object = this.a;
                LongVodPlayerView.access$ugcPause2Play((LongVodPlayerView)object);
            }
            LongVodPlayerView.access$setFormUserSeek$p(this.a, n8 != 0);
            object = LongVodPlayerView.access$getHandler$p(this.a);
            object2 = LongVodPlayerView.access$getRunnable$p(this.a);
            ((Handler)object).removeCallbacks((Runnable)object2);
            object = this.a;
            long l9 = LongVodPlayerView.access$getTotalDuration$p((LongVodPlayerView)object);
            long l10 = 0L;
            n9 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
            if (n9 > 0) {
                float f9 = l8;
                l8 = LongVodPlayerView.access$getTotalDuration$p(this.a);
                float f10 = l8;
                ref$LongRef = this.b;
                LongVodPlayerView longVodPlayerView = this.a;
                float f11 = (float)LongVodPlayerView.access$getTotalDuration$p(longVodPlayerView) * (f9 /= f10);
                ref$LongRef.element = l9 = (long)f11;
            }
            object = this.a;
            ref$LongRef = this.b;
            l8 = ref$LongRef.element;
            LongVodPlayerView.access$updateSeekbar((LongVodPlayerView)object, n8 != 0, l8);
        }
    }

    public void c(SecondariesSeekBar secondariesSeekBar) {
        Intrinsics.h(secondariesSeekBar, "seekBar");
        a$a.f(lg.a.a, "LongVodPlayerView", "onStartTrackingTouch ", false, 4, null);
    }
}

