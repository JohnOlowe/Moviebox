/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.m;
import nh.n;
import nh.n$a;

public final class LongVodPlayerView$h
implements n {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$h(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        Intrinsics.h(object2, "networkCapabilities");
        LongVodPlayerView.access$removeError(this.a);
        object = lg.a.a;
        int n8 = 4;
        String string2 = "LongVodPlayerView";
        Object object3 = "onConnected ";
        String string3 = null;
        Object object4 = object;
        a$a.f((a$a)object, string2, (String)object3, false, n8, null);
        object2 = this.a;
        boolean bl = LongVodPlayerView.access$isPressedPause$p((LongVodPlayerView)object2);
        if (!bl && (bl = ((m)(object2 = m.a)).e()) && (bl = LongVodPlayerView.access$isPageResumed$p((LongVodPlayerView)(object2 = this.a)))) {
            bl = LongVodPlayerView.access$isPrepared$p(this.a);
            object4 = new StringBuilder();
            string2 = "onConnected, isPrepared:";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(bl);
            ((StringBuilder)object4).append(" ");
            object2 = ((StringBuilder)object4).toString();
            object4 = "LongVodPlayerView";
            boolean bl2 = true;
            ((a$a)object).c((String)object4, (String)object2, bl2);
            object2 = this.a;
            bl = LongVodPlayerView.access$isPrepared$p((LongVodPlayerView)object2);
            if (bl) {
                object2 = "onConnected play";
                ((a$a)object).c((String)object4, (String)object2, bl2);
                object = LongVodPlayerView.access$getPlayerControl$p(this.a);
                object.play();
            } else {
                object2 = LongVodPlayerView.access$getCurPlayStream$p(this.a);
                if (object2 != null) {
                    object3 = this.a;
                    string3 = "onConnected setPlayerDataSourceAdPrepare";
                    ((a$a)object).c((String)object4, string3, bl2);
                    LongVodPlayerView.access$setPlayerDataSourceAdPrepare((LongVodPlayerView)object3, (c)object2);
                }
            }
        }
        if ((object = LongVodPlayerView.access$getSubtitleHelper$p(this.a)) != null) {
            ((LongVodSubtitleHelper)object).S();
        }
    }

    public void onDisconnected() {
    }
}

