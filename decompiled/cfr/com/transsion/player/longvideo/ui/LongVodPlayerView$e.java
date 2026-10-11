/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.os.Handler;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.ui.longvideo.a$b;
import com.transsion.postdetail.layer.local.c0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class LongVodPlayerView$e
implements a$b {
    private long a;
    private float b;
    private boolean c;
    private long d;
    final /* synthetic */ LongVodPlayerView e;
    final /* synthetic */ boolean f;

    LongVodPlayerView$e(LongVodPlayerView longVodPlayerView, boolean bl) {
        this.e = longVodPlayerView;
        this.f = bl;
    }

    public void a() {
        LongVodPlayerView.access$onSingleTapClick(this.e);
    }

    public void b(float f9, float f10) {
        int n8;
        boolean bl;
        Object object;
        int n9 = this.c;
        if (n9 == 0) {
            long l8;
            this.d = l8 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.e).h.t.getProgress();
            object = this.e;
            bl = false;
            LongVodPlayerView.access$showBottomController((LongVodPlayerView)object, false);
        }
        object = this.e;
        bl = true;
        LongVodPlayerView.access$setFormUserSeek$p((LongVodPlayerView)object, bl);
        this.c = bl;
        object = LongVodPlayerView.access$getHandler$p(this.e);
        Runnable runnable2 = LongVodPlayerView.access$getRunnable$p(this.e);
        ((Handler)object).removeCallbacks(runnable2);
        n9 = this.f;
        f9 = n9 != 0 ? (f9 -= f10) : f10 - f9;
        Object object2 = LongVodPlayerView.access$getCurUiType$p(this.e);
        object = LongVodUiType.LAND;
        if (object2 == object) {
            object2 = this.e;
            n8 = LongVodPlayerView.access$getScreenHeight$p((LongVodPlayerView)object2);
        } else {
            object2 = this.e;
            n8 = LongVodPlayerView.access$getScreenWidth$p((LongVodPlayerView)object2);
        }
        object = this.e;
        float f11 = LongVodPlayerView.access$getTotalDuration$p((LongVodPlayerView)object);
        f9 *= f11;
        f10 = n8 *= 4;
        f9 /= f10;
        f10 = (float)this.d + f9;
        long l9 = (long)f10;
        long l10 = 0L;
        n9 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (n9 < 0) {
            l9 = l10;
        } else {
            object = this.e;
            l10 = LongVodPlayerView.access$getTotalDuration$p((LongVodPlayerView)object);
            long l11 = l9 - l10;
            n9 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n9 > 0) {
                LongVodPlayerView longVodPlayerView = this.e;
                l9 = LongVodPlayerView.access$getTotalDuration$p(longVodPlayerView);
            }
        }
        LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.e).h.t.setProgress(l9);
        LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.e).i.n.setProgress(l9);
        f9 = (float)l9 * 1.0f;
        f10 = LongVodPlayerView.access$getTotalDuration$p(this.e);
        this.b = f9 /= f10;
        f9 = LongVodPlayerView.access$getTotalDuration$p(this.e);
        f10 = this.b;
        this.a = l9 = (long)(f9 * f10);
        LongVodPlayerView.access$updateSeekbar(this.e, bl, l9);
    }

    public void c() {
        boolean bl = this.c;
        if (bl) {
            Object object = LongVodPlayerView.access$getPlayerControl$p(this.e);
            long l8 = this.a;
            object.seekTo(l8);
            object = LongVodPlayerView.access$getPlayerControl$p(this.e);
            bl = object.isPlaying();
            if (!bl && !(bl = LongVodPlayerView.access$isErrorShown((LongVodPlayerView)(object = this.e)))) {
                object = this.e;
                bl = LongVodPlayerView.access$isUGCAutoPauseShow((LongVodPlayerView)object);
                if (bl) {
                    object = this.e;
                    LongVodPlayerView.access$ugcPause2Play((LongVodPlayerView)object);
                } else {
                    object = LongVodPlayerView.access$getPlayerControl$p(this.e);
                    object.play();
                }
            }
            if ((object = LongVodPlayerView.access$getVideoDot$p(this.e)) != null) {
                ((c0)object).q();
            }
            object = this.e;
            l8 = 0L;
            LongVodPlayerView.access$updateSeekbar((LongVodPlayerView)object, false, l8);
            object = this.e;
            ((LongVodPlayerView)object).hideBottomController(false);
        }
        LongVodPlayerView.access$setFormUserSeek$p(this.e, false);
        this.c = false;
        LongVodPlayerView.access$endLongPress(this.e);
    }

    public void onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        AppCompatTextView appCompatTextView = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.e).h.l;
        boolean bl = appCompatTextView.isSelected();
        if (bl) {
            return;
        }
        a$a.f(lg.a.a, "LongVodPlayerView", "onDoubleTap ", false, 4, null);
        LongVodPlayerView.access$videoPauseOrPlayClick(this.e, motionEvent, true);
    }

    public void onLongPress(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        LongVodPlayerView.access$longPressSpeed(this.e);
    }
}

