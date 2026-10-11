/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.mbwidget.guide.a;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import lg.a$a;

public final class LongVodPlayerView$d
implements a {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$d(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void a() {
        a$a.f(lg.a.a, "VideoFloat-pip", "DeskWidget\uff0cshow stop auto pip", false, 4, null);
        LongVodPlayerView.access$updatePipParams(this.a, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDismiss() {
        Throwable throwable2;
        block3: {
            Object object;
            block2: {
                object = this.a;
                try {
                    Object object2 = Result.Companion;
                    object2 = LongVodPlayerView.access$getPlayerControl$p((LongVodPlayerView)object);
                    boolean bl = object2.isPlaying();
                    if (!bl) break block2;
                    a$a a$a = lg.a.a;
                    String string2 = "VideoFloat-pip";
                    String string3 = "DeskWidget\uff0cdismiss resume auto pip";
                    int n8 = 4;
                    a$a.f(a$a, string2, string3, false, n8, null);
                    bl = true;
                    LongVodPlayerView.access$updatePipParams((LongVodPlayerView)object, bl);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }
}

