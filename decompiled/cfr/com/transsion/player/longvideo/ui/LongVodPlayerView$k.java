/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import ak.g;
import ak.o;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.helper.j;
import com.transsion.player.longvideo.helper.u;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodPlayerView$k$a;
import com.transsion.player.longvideo.ui.LongVodPlayerView$k$b;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.e;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.ui.longvideo.a;
import com.transsion.postdetail.layer.local.c0;
import java.util.List;
import ko.f0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import mo.b;
import mo.c;
import mo.d;
import nh.m;

public final class LongVodPlayerView$k
implements f {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$k(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e object) {
        object = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object != null) {
            boolean bl = true;
            ((c0)object).z(bl);
        }
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e e9) {
        LongVodPlayerView.access$updatePipParams(this.a, false);
        LongVodPlayerView.access$showVideoLoading(this.a, false);
        LongVodPlayerView.access$setPauseViewStatus(this.a, false);
        long l8 = LongVodPlayerView.access$getTotalDuration$p(this.a);
        int n8 = 2;
        LongVodPlayerView longVodPlayerView = null;
        Object object = this;
        f$a.z(this, l8, null, n8, null);
        Object object2 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object2 != null) {
            ((c0)object2).i();
        }
        object2 = lg.a.a;
        object = "onCompletion";
        boolean bl = true;
        Object object3 = "LongVodPlayerView";
        ((a$a)object2).c((String)object3, (String)object, bl);
        object2 = LongVodPlayerView.access$getPlaybackInterceptionManager$p(this.a);
        if (object2 != null) {
            object = LongVodPlayerView.access$getCurBean$p(this.a);
            PlaybackInterceptAdView playbackInterceptAdView = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).p;
            longVodPlayerView = this.a;
            object3 = new LongVodPlayerView$k$a(longVodPlayerView);
            ((PlaybackInterceptionManager)object2).D(e9, (go.a)object, playbackInterceptAdView, (com.transsion.player.longvideo.intercept.d)object3);
        }
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        LongVodSubtitleHelper longVodSubtitleHelper = LongVodPlayerView.access$getSubtitleHelper$p(this.a);
        if (longVodSubtitleHelper != null) {
            longVodSubtitleHelper.e0(bl);
        }
    }

    public void onLoadingBegin(ao.e object) {
        int n8;
        LongVodPlayerView.access$setShowToolbarAlways$p(this.a, false);
        object = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object != null) {
            ((c0)object).j();
        }
        object = m.a;
        boolean n82 = ((m)object).e();
        int n9 = 1;
        if (!n82 && (object = LongVodPlayerView.access$getCurPlayStream$p(this.a)) != null && (n8 = ((go.c)object).j()) == n9) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "LongVodPlayerView";
            String string3 = "onLoadingBegin\uff0c not net----";
            a$a.f(a$a, string2, string3, false, n10, null);
            object = this.a;
            a$a = null;
            LongVodPlayerView.j2((LongVodPlayerView)object, false, n9, null);
        } else {
            LongVodPlayerView.access$removeError(this.a);
            object = this.a;
            LongVodPlayerView.access$showVideoLoading((LongVodPlayerView)object, n9 != 0);
        }
        a$a.f(lg.a.a, "LongVodPlayerView", "onLoadingBegin", false, 4, null);
    }

    public void onLoadingEnd(ao.e object) {
        object = this.a;
        LongVodPlayerView.access$setShowToolbarAlways$p((LongVodPlayerView)object, false);
        LongVodPlayerView.access$removeError(this.a);
        LongVodPlayerView.access$showVideoLoading(this.a, false);
        object = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object != null) {
            ((c0)object).k();
        }
        a$a.f(lg.a.a, "LongVodPlayerView", "onLoadingEnd", false, 4, null);
        LongVodPlayerView.access$getHandler$p(this.a).removeCallbacksAndMessages(null);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        a$a.f(lg.a.a, "LongVodPlayerView", "onLoopingStart", false, 4, null);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        Intrinsics.h(object, "errorInfo");
        LongVodPlayerView.access$resetPlayTimeout(this.a);
        object2 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object2 != null) {
            ((c0)object2).m((PlayError)object);
        }
        boolean bl = m.a.e();
        a$a a$a = lg.a.a;
        Integer n8 = ((PlayError)object).getErrorCode();
        object = ((PlayError)object).getErrorMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayError\uff0c hasNet:");
        stringBuilder.append(bl);
        stringBuilder.append(", code:");
        stringBuilder.append(n8);
        stringBuilder.append(", msg:");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        boolean bl2 = true;
        a$a.c("LongVodPlayerView", (String)object, bl2);
        object = this.a;
        LongVodPlayerView.access$showError((LongVodPlayerView)object, bl ^= bl2);
    }

    public void onPlayerRelease(ao.e object) {
        f$a.t(this, (ao.e)object);
        object = this.a;
        boolean bl = LongVodPlayerView.access$isMusic((LongVodPlayerView)object);
        if (bl) {
            object = this.a.getContext();
            boolean bl2 = object instanceof AppCompatActivity;
            if (bl2) {
                object = (AppCompatActivity)object;
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                ((Activity)object).finish();
            }
        }
    }

    public void onPlayerReset() {
        a$a.f(lg.a.a, "LongVodPlayerView", "onPlayerReset", false, 4, null);
        LongVodPlayerView.access$setShowToolbarAlways$p(this.a, false);
        LongVodPlayerView longVodPlayerView = this.a;
        long l8 = 0L;
        LongVodPlayerView.access$setTotalDuration$p(longVodPlayerView, l8);
        LongVodPlayerView.access$setPlayProgress$p(this.a, l8);
    }

    public void onPrepare(ao.e object) {
        LongVodPlayerView.access$resetPlayTimeout(this.a);
        object = this.a;
        boolean bl = true;
        LongVodPlayerView.access$setPrepared$p((LongVodPlayerView)object, bl);
        object = this.a;
        long l8 = LongVodPlayerView.access$getPlayerControl$p((LongVodPlayerView)object).getDuration();
        LongVodPlayerView.access$setTotalDuration$p((LongVodPlayerView)object, l8);
        LongVodPlayerView.access$setVideoDurationForAd(this.a);
        object = lg.a.a;
        l8 = LongVodPlayerView.access$getTotalDuration$p(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onPrepare\uff0c totalDuration:";
        stringBuilder.append(string2);
        stringBuilder.append(l8);
        String string3 = stringBuilder.toString();
        String string4 = "LongVodPlayerView";
        ((a$a)object).c(string4, string3, bl);
        object = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).i.n;
        long l9 = LongVodPlayerView.access$getTotalDuration$p(this.a);
        ((SecondariesSeekBar)object).setMax(l9);
        object = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).h.t;
        l9 = LongVodPlayerView.access$getTotalDuration$p(this.a);
        ((SecondariesSeekBar)object).setMax(l9);
        LongVodPlayerView.access$initStreamResolution(this.a);
        object = this.a;
        boolean bl2 = LongVodPlayerView.access$isPreparedInterceptPlay$p((LongVodPlayerView)object);
        bl = false;
        if (bl2) {
            object = this.a;
            LongVodPlayerView.access$setPreparedInterceptPlay$p((LongVodPlayerView)object, false);
        } else {
            object = this.a;
            bl2 = LongVodPlayerView.access$isMobilePaused$p((LongVodPlayerView)object);
            if (!bl2 && !(bl2 = LongVodPlayerView.access$isUGCPauseShowing$p((LongVodPlayerView)(object = this.a)))) {
                object = LongVodPlayerView.access$getPlayerControl$p(this.a);
                object.play();
            }
        }
        LongVodPlayerView.access$setMultipleResChangeResolution$p(this.a, false);
    }

    public void onProgress(long l8, ao.e object) {
        go.a a9;
        ho.j j8;
        Object object2;
        long l9;
        long l10;
        long l11;
        long l12;
        object = this.a;
        int n8 = LongVodPlayerView.access$isMultipleResChangeResolution$p((LongVodPlayerView)object);
        if (n8 != 0 && (n8 = (l12 = l8 - (l11 = 0L)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) == 0 && (n8 = (l10 = (l9 = LongVodPlayerView.access$getPlayProgress$p((LongVodPlayerView)(object = this.a))) - l11) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            object2 = lg.a.a;
            int n9 = 4;
            j8 = null;
            String string2 = "LongVodPlayerView";
            String string3 = "onProgress, \u6b63\u5728\u5207\u6362\u5206\u8fa8\u7387\uff0cprogress\u91cd\u7f6e\uff0c\u4e0d\u505a\u5904\u7406";
            a9 = null;
            a$a.f((a$a)object2, string2, string3, false, n9, null);
        } else {
            object = this.a;
            LongVodPlayerView.access$updateTime((LongVodPlayerView)object, l8);
        }
        object = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object != null) {
            ((c0)object).n(l8);
        }
        LongVodPlayerView.access$setPlayProgress$p(this.a, l8);
        LongVodPlayerView.access$setPressSeekProgress$p(this.a, l8);
        object = LongVodPlayerView.access$getAdHelper$p(this.a);
        if (object != null) {
            object2 = this.a;
            l11 = LongVodPlayerView.access$getTotalDuration$p((LongVodPlayerView)object2);
            ((com.transsion.player.longvideo.helper.c)object).e(l8, l11);
        }
        if ((object = LongVodPlayerView.access$getSubtitleHelper$p(this.a)) != null) {
            ((LongVodSubtitleHelper)object).X(l8);
        }
        object = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).i.n;
        l11 = LongVodPlayerView.access$getTotalDuration$p(this.a);
        ((SecondariesSeekBar)object).setMax(l11);
        object = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).h.t;
        object2 = this.a;
        l11 = LongVodPlayerView.access$getTotalDuration$p((LongVodPlayerView)object2);
        ((SecondariesSeekBar)object).setMax(l11);
        object = o.a;
        n8 = ((o)object).i() ? 1 : 0;
        if (n8 == 0) {
            object = g.a;
            ((g)object).b();
        }
        if ((object = LongVodPlayerView.access$getCurBean$p(this.a)) != null) {
            object2 = LongVodPlayerView.access$getPageName$p(this.a);
            if (object2 == null) {
                object2 = "";
            }
            ((go.a)object).y((String)object2);
        }
        if ((object2 = LongVodPlayerView.access$getPlaybackInterceptionManager$p((LongVodPlayerView)(object = this.a))) != null) {
            a9 = LongVodPlayerView.access$getCurBean$p(this.a);
            a a10 = LongVodPlayerView.access$getPlayerControl$p(this.a);
            object = this.a;
            j8 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)object);
            ((PlaybackInterceptionManager)object2).G(l8, a9, a10, j8);
        }
    }

    public void onRenderFirstFrame() {
        Object object = lg.a.a;
        Object object2 = "LongVodPlayerView";
        Object object3 = "onRenderFirstFrame";
        boolean bl = true;
        ((a$a)object).c((String)object2, (String)object3, bl);
        object = this.a;
        boolean bl2 = LongVodPlayerView.access$isPrepared$p((LongVodPlayerView)object);
        if (!bl2) {
            object = this.a;
            LongVodPlayerView.access$setPreparedInterceptPlay$p((LongVodPlayerView)object, bl);
        }
        if ((object = LongVodPlayerView.access$getVideoDot$p(this.a)) != null) {
            ((c0)object).o();
        }
        LongVodPlayerView.access$getPlayerControl$p(this.a).pause();
        object = LongVodPlayerView.access$getPlayerControl$p(this.a).getOrPlayer();
        object2 = new StringBuilder();
        object3 = "player is :";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object);
        boolean bl3 = object instanceof f0;
        if (bl3) {
            object = (f0)object;
            object2 = LongVodPlayerView.access$getBandwidthRedundancyListener$p(this.a);
            ((f0)object).h((e)object2);
        }
        if ((object = LongVodPlayerView.access$getCurBean$p(this.a)) != null) {
            object2 = LongVodPlayerView.access$getPageName$p(this.a);
            if (object2 == null) {
                object2 = "";
            }
            ((go.a)object).y((String)object2);
        }
        if ((object = LongVodPlayerView.access$getPlaybackInterceptionManager$p(this.a)) != null) {
            object2 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).p;
            object3 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).n;
            go.a a9 = LongVodPlayerView.access$getCurBean$p(this.a);
            LongVodPlayerView longVodPlayerView = this.a;
            LongVodPlayerView$k$b longVodPlayerView$k$b = new LongVodPlayerView$k$b(longVodPlayerView);
            ((PlaybackInterceptionManager)object).H((PlaybackInterceptAdView)object2, (VideoContentInterceptView)object3, a9, longVodPlayerView$k$b);
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        c0 c02 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (c02 != null) {
            c02.u(n8);
        }
    }

    public void onTracksChange(c object) {
        int n8;
        Intrinsics.h(object, "tracks");
        f$a.D(this, (c)object);
        Object object2 = LongVodPlayerView.access$getCurBean$p(this.a);
        int n9 = 1;
        if (object2 != null && (n8 = ((go.a)object2).w()) == n9) {
            return;
        }
        object2 = ((c)object).a();
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            boolean bl;
            object2 = this.a;
            n8 = LongVodPlayerView.access$isFirstSetTracks$p((LongVodPlayerView)object2);
            if (n8 == 0) {
                return;
            }
            LongVodPlayerView.access$setFirstSetTracks$p(this.a, false);
            LongVodPlayerView.access$getResolutionList$p(this.a).clear();
            Object object3 = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("onTracksChange, tracks =\n ");
            ((StringBuilder)object2).append(object);
            String string2 = ((StringBuilder)object2).toString();
            int n10 = 4;
            go.b b9 = null;
            String string3 = "LongVodPlayerView";
            int n11 = 0;
            Object object4 = null;
            a$a.f((a$a)object3, string3, string2, false, n10, null);
            object = ((c)object).a();
            object2 = this.a;
            object = object.iterator();
            while (bl = object.hasNext()) {
                int n12;
                object3 = (d)object.next();
                int n13 = object3.e();
                if (n13 != (n12 = 2)) continue;
                LongVodPlayerView.access$setDashVideoTracksGroup$p((LongVodPlayerView)object2, (d)object3);
                object3 = object3.b();
                n13 = ((b[])object3).length;
                string2 = null;
                for (n12 = 0; n12 < n13; ++n12) {
                    object4 = object3[n12];
                    List list2 = LongVodPlayerView.access$getResolutionList$p((LongVodPlayerView)object2);
                    n11 = ((b)object4).c();
                    Object object5 = new StringBuilder();
                    object5.append(n11);
                    object5.append("P");
                    object4 = object5.toString();
                    object5 = LongVodPlayerConfigType.BITRATE;
                    b9 = new go.b(false, (String)object4, (LongVodPlayerConfigType)((Object)object5));
                    list2.add(b9);
                }
            }
            object = LongVodPlayerView.access$getCurBean$p(this.a);
            object = object != null ? ((go.a)object).v() : null;
            object2 = PlayMimeType.HLS;
            if (object == object2 && (object = LongVodPlayerView.access$getVideoDot$p(this.a)) != null) {
                object2 = LongVodPlayerView.access$getResolutionList$p(this.a);
                n8 = object2.size();
                object2 = n8 > n9 ? "6" : "5";
                ((c0)object).K((String)object2);
            }
        }
    }

    public void onTracksVideoBitrateChange(int n8) {
        c0 c02 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (c02 != null) {
            c02.v(n8);
        }
    }

    public void onVideoPause(ao.e object) {
        object = this.a;
        VideoContentInterceptView videoContentInterceptView = null;
        LongVodPlayerView.access$updatePipParams((LongVodPlayerView)object, false);
        object = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object != null) {
            ((c0)object).w();
        }
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "LongVodPlayerView";
        String string3 = "onVideoPause";
        a$a.f(a$a, string2, string3, false, n8, null);
        LongVodPlayerView.access$keepScreenOn(this.a, false);
        object = LongVodPlayerView.access$getAdHelper$p(this.a);
        if (object != null) {
            ((com.transsion.player.longvideo.helper.c)object).d();
        }
        LongVodPlayerView.access$setPauseViewStatus(this.a, false);
        object = this.a;
        boolean bl = LongVodPlayerView.access$isAdShowing$p((LongVodPlayerView)object);
        if (!bl && !(bl = LongVodPlayerView.access$isRewardInterceptShowing$p((LongVodPlayerView)(object = this.a)))) {
            object = this.a;
            int n9 = 1;
            string2 = null;
            LongVodPlayerView.g2((LongVodPlayerView)object, false, n9, null);
        }
        if ((object = LongVodPlayerView.access$getPlaybackInterceptionManager$p(this.a)) != null) {
            videoContentInterceptView = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).n;
            ((PlaybackInterceptionManager)object).N(videoContentInterceptView);
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        LongVodPlayerView.access$setVideoWidth$p(this.a, n8);
        LongVodPlayerView.access$setVideoHeight$p(this.a, n9);
        j j8 = LongVodPlayerView.access$getSpaceHelper$p(this.a);
        if (j8 != null) {
            j8.b(n8, n9);
        }
    }

    public void onVideoStart(ao.e object) {
        Object object2;
        Object object3;
        Object object4 = this.a;
        boolean bl = LongVodPlayerView.access$isRewardInterceptShowing$p((LongVodPlayerView)object4);
        if (bl) {
            LongVodPlayerView.access$getPlayerControl$p(this.a).pause();
            return;
        }
        object4 = LongVodPlayerView.access$getPlaybackInterceptionManager$p(this.a);
        if (object4 != null) {
            object3 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).n;
            Intrinsics.g(object3, "playbackInterceptView");
            object2 = LongVodPlayerView.access$getPlayerControl$p(this.a);
            ((PlaybackInterceptionManager)object4).O((ao.e)object, (VideoContentInterceptView)object3, (a)object2);
        }
        object4 = this.a;
        object3 = null;
        LongVodPlayerView.access$setUGCPauseShowing$p((LongVodPlayerView)object4, false);
        object4 = LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).i.b;
        object2 = "flUGCAutoPlayGroup";
        Intrinsics.g(object4, (String)object2);
        jg.c.g((View)object4);
        object4 = this.a;
        int n8 = 1;
        LongVodPlayerView.access$updatePipParams((LongVodPlayerView)object4, n8 != 0);
        object4 = LongVodPlayerView.access$getMobileDataHelper$p(this.a);
        if (object4 != null) {
            ((u)object4).E();
        }
        LongVodPlayerView.access$setPressedPause$p(this.a, false);
        LongVodPlayerView.access$hideCoverBg(this.a);
        LongVodPlayerView.access$resetPlayTimeout(this.a);
        object4 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (object4 != null) {
            ((c0)object4).x();
        }
        a$a a$a = lg.a.a;
        int n9 = 4;
        String string2 = "LongVodPlayerView";
        String string3 = "onVideoStart";
        a$a.f(a$a, string2, string3, false, n9, null);
        this.a.hideBottomController(false);
        LongVodPlayerView.access$setPauseViewStatus(this.a, n8 != 0);
        LongVodPlayerView.access$keepScreenOn(this.a, n8 != 0);
        LongVodPlayerView.access$removeError(this.a);
        LongVodPlayerView.access$showVideoLoading(this.a, false);
        object4 = LongVodPlayerView.access$getAdHelper$p(this.a);
        if (object4 != null) {
            ((com.transsion.player.longvideo.helper.c)object4).f();
        }
        if (bl = LongVodPlayerView.access$isMobilePaused$p((LongVodPlayerView)(object4 = this.a))) {
            LongVodPlayerView.access$setMobilePaused$p(this.a, false);
            object4 = this.a;
            object3 = Utils.a();
            n8 = R$string.long_vod_load_us_cellular;
            object3 = ((Context)object3).getString(n8);
            object2 = "getString(...)";
            Intrinsics.g(object3, (String)object2);
            LongVodPlayerView.access$showToast((LongVodPlayerView)object4, (String)object3);
        }
        if ((bl = LongVodPlayerView.access$showMobileDataTips((LongVodPlayerView)(object4 = this.a))) && (object4 = LongVodPlayerView.access$getMobileDataHelper$p(this.a)) != null) {
            ((u)object4).D();
        }
        object4 = MusicFloatManager.h.b();
        object = object != null ? ((ao.e)object).i() : null;
        ((MusicFloatManager)object4).B((MediaItem)object);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

