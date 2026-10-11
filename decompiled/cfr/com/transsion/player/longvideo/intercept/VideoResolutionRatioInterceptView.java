/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Application;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.helper.f;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView$loadRewardedAd$1$1;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView$rewardInterceptListener$1;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.p0;
import com.transsion.player.longvideo.intercept.q0;
import com.transsion.player.longvideo.intercept.r0;
import com.transsion.player.longvideo.intercept.s0;
import go.a;
import ho.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import ti.n;

public final class VideoResolutionRatioInterceptView
extends FrameLayout {
    private BiddingVideoManager a;
    private String b;
    private d c;
    private final q d;
    private final Lazy e;
    private PlaybackRecordTable f;
    private a g;
    private PlaybackInterceptionManager h;
    private String i;
    private final VideoResolutionRatioInterceptView$rewardInterceptListener$1 j;

    public VideoResolutionRatioInterceptView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public VideoResolutionRatioInterceptView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = q.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object2, "inflate(...)");
        this.d = object2;
        Object object3 = new p0();
        this.e = object3 = LazyKt.b((Function0)object3);
        this.i = "";
        this.j = object3 = new VideoResolutionRatioInterceptView$rewardInterceptListener$1((Context)object, this);
        object = ((q)object2).b;
        object3 = new q0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = ((q)object2).e;
        object2 = new r0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public /* synthetic */ VideoResolutionRatioInterceptView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ PlaybackRecordDao a() {
        return VideoResolutionRatioInterceptView.j();
    }

    public static final /* synthetic */ void access$destroy(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        videoResolutionRatioInterceptView.g();
    }

    public static final /* synthetic */ d access$getCallback$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.c;
    }

    public static final /* synthetic */ String access$getClassTag(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.getClassTag();
    }

    public static final /* synthetic */ String access$getGenre$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.b;
    }

    public static final /* synthetic */ PlaybackRecordDao access$getPlaybackRecordDao(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.getPlaybackRecordDao();
    }

    public static final /* synthetic */ VideoResolutionRatioInterceptView$rewardInterceptListener$1 access$getRewardInterceptListener$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.j;
    }

    public static final /* synthetic */ BiddingVideoManager access$getRewardedAdManager$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.a;
    }

    public static final /* synthetic */ PlaybackRecordTable access$getVideoDetailPlayBean$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return videoResolutionRatioInterceptView.f;
    }

    public static final /* synthetic */ void access$setRewardedAdManager$p(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, BiddingVideoManager biddingVideoManager) {
        videoResolutionRatioInterceptView.a = biddingVideoManager;
    }

    public static /* synthetic */ void b(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View view) {
        VideoResolutionRatioInterceptView.e(videoResolutionRatioInterceptView, view);
    }

    public static /* synthetic */ Unit c(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        return VideoResolutionRatioInterceptView.h(videoResolutionRatioInterceptView);
    }

    public static /* synthetic */ void d(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View view) {
        VideoResolutionRatioInterceptView.f(videoResolutionRatioInterceptView, view);
    }

    private static final void e(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View object) {
        f f9 = com.transsion.baselib.helper.f.a;
        object = videoResolutionRatioInterceptView.g;
        Object object2 = "";
        if (object == null || (object = ((a)object).i()) == null) {
            object = object2;
        }
        String string2 = videoResolutionRatioInterceptView.i;
        Object object3 = videoResolutionRatioInterceptView.g;
        Object object4 = object3 != null && (object3 = ((a)object3).o()) != null ? object3 : object2;
        object3 = "player/hd_preview_expire";
        object2 = object;
        f9.f((String)object, (String)object3, string2, (String)object4, 0);
        PlaybackInterceptionManager playbackInterceptionManager = videoResolutionRatioInterceptView.h;
        if (playbackInterceptionManager != null) {
            String string3 = videoResolutionRatioInterceptView.i;
            int n8 = 8;
            boolean bl = true;
            String string4 = "player/hd_preview_expire";
            PlaybackInterceptionManager.X(playbackInterceptionManager, bl, string4, string3, false, n8, null);
        }
    }

    private static final void f(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View object) {
        object = new s0(videoResolutionRatioInterceptView);
        com.transsion.baseui.util.d.a(2000L, (Function0)object);
    }

    private final void g() {
        BiddingVideoManager biddingVideoManager = this.a;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.a = null;
    }

    private final String getClassTag() {
        String string2 = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao)this.e.getValue();
    }

    private static final Unit h(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        videoResolutionRatioInterceptView.i();
        return Unit.a;
    }

    private final void i() {
        this.setVisibility(0);
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)((Object)context));
            VideoResolutionRatioInterceptView$loadRewardedAd$1$1 videoResolutionRatioInterceptView$loadRewardedAd$1$1 = new VideoResolutionRatioInterceptView$loadRewardedAd$1$1(this, (AppCompatActivity)context, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, videoResolutionRatioInterceptView$loadRewardedAd$1$1, n8, null);
        }
    }

    private static final PlaybackRecordDao j() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).v1();
    }

    public final q getBinding() {
        return this.d;
    }

    public final void setGenre(String string2) {
        this.b = string2;
    }

    public final void setPlaybackCallback(d d9) {
        this.c = d9;
    }

    public final void setPlaybackManager(PlaybackInterceptionManager playbackInterceptionManager) {
        this.h = playbackInterceptionManager;
    }

    public final void setVideoDetailPlayBean(PlaybackRecordTable playbackRecordTable) {
        this.f = playbackRecordTable;
    }

    public final void setVideoDetailPlayBean(a object) {
        String string2;
        String string3;
        this.g = object;
        this.i = string3 = n.a.b();
        f f9 = com.transsion.baselib.helper.f.a;
        string3 = "";
        if (object == null || (string2 = ((a)object).i()) == null) {
            string2 = string3;
        }
        String string4 = this.i;
        Object object2 = object != null && (object = ((a)object).o()) != null ? object : string3;
        f9.h(string2, "player/hd_preview_expire", string4, (String)object2, 0);
    }
}

