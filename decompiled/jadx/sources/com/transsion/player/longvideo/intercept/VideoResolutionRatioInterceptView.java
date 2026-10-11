package com.transsion.player.longvideo.intercept;

import android.app.Application;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.util.d;
import go.a;
import ho.q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ti.n;

@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0005*\u0001;\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u00107R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "", "g", "()V", "i", "genre", "setGenre", "(Ljava/lang/String;)V", "Lcom/transsion/baselib/db/video/PlaybackRecordTable;", "bean", "setVideoDetailPlayBean", "(Lcom/transsion/baselib/db/video/PlaybackRecordTable;)V", "Lgo/a;", "(Lgo/a;)V", "Lcom/transsion/player/longvideo/intercept/d;", "callback", "setPlaybackCallback", "(Lcom/transsion/player/longvideo/intercept/d;)V", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "playbackManager", "setPlaybackManager", "(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "a", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "rewardedAdManager", "b", "Ljava/lang/String;", "c", "Lcom/transsion/player/longvideo/intercept/d;", "Lho/q;", "d", "Lho/q;", "getBinding", "()Lho/q;", "binding", "Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "e", "Lkotlin/Lazy;", "getPlaybackRecordDao", "()Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "playbackRecordDao", "f", "Lcom/transsion/baselib/db/video/PlaybackRecordTable;", "videoDetailPlayBean", "Lgo/a;", "h", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "traceId", "com/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1", "j", "Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;", "rewardInterceptListener", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoResolutionRatioInterceptView extends FrameLayout {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BiddingVideoManager f56986a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f56987b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public d f56988c;

    /* renamed from: d  reason: collision with root package name */
    private final q f56989d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f56990e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public PlaybackRecordTable f56991f;

    /* renamed from: g  reason: collision with root package name */
    private a f56992g;

    /* renamed from: h  reason: collision with root package name */
    private PlaybackInterceptionManager f56993h;

    /* renamed from: i  reason: collision with root package name */
    private String f56994i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final VideoResolutionRatioInterceptView$rewardInterceptListener$1 f56995j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoResolutionRatioInterceptView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View view) {
        String str;
        String str2;
        String o11;
        f fVar = f.f52521a;
        a aVar = videoResolutionRatioInterceptView.f56992g;
        if (aVar == null || (str = aVar.i()) == null) {
            str = "";
        }
        String str3 = videoResolutionRatioInterceptView.f56994i;
        a aVar2 = videoResolutionRatioInterceptView.f56992g;
        if (aVar2 == null || (o11 = aVar2.o()) == null) {
            str2 = "";
        } else {
            str2 = o11;
        }
        fVar.f(str, "player/hd_preview_expire", str3, str2, 0);
        PlaybackInterceptionManager playbackInterceptionManager = videoResolutionRatioInterceptView.f56993h;
        if (playbackInterceptionManager != null) {
            PlaybackInterceptionManager.X(playbackInterceptionManager, true, "player/hd_preview_expire", videoResolutionRatioInterceptView.f56994i, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void f(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, View view) {
        d.a(2000, new s0(videoResolutionRatioInterceptView));
    }

    /* access modifiers changed from: private */
    public final void g() {
        BiddingVideoManager biddingVideoManager = this.f56986a;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        this.f56986a = null;
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao) this.f56990e.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit h(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        videoResolutionRatioInterceptView.i();
        return Unit.f74408a;
    }

    private final void i() {
        AppCompatActivity appCompatActivity;
        setVisibility(0);
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new VideoResolutionRatioInterceptView$loadRewardedAd$1$1(this, appCompatActivity, (Continuation<? super VideoResolutionRatioInterceptView$loadRewardedAd$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final PlaybackRecordDao j() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).v1();
    }

    public final q getBinding() {
        return this.f56989d;
    }

    public final void setGenre(String str) {
        this.f56987b = str;
    }

    public final void setPlaybackCallback(d dVar) {
        this.f56988c = dVar;
    }

    public final void setPlaybackManager(PlaybackInterceptionManager playbackInterceptionManager) {
        this.f56993h = playbackInterceptionManager;
    }

    public final void setVideoDetailPlayBean(PlaybackRecordTable playbackRecordTable) {
        this.f56991f = playbackRecordTable;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoResolutionRatioInterceptView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    public final void setVideoDetailPlayBean(a aVar) {
        String str;
        String str2;
        String o11;
        this.f56992g = aVar;
        this.f56994i = n.f63665a.b();
        f fVar = f.f52521a;
        if (aVar == null || (str = aVar.i()) == null) {
            str = "";
        }
        String str3 = this.f56994i;
        if (aVar == null || (o11 = aVar.o()) == null) {
            str2 = "";
        } else {
            str2 = o11;
        }
        fVar.h(str, "player/hd_preview_expire", str3, str2, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoResolutionRatioInterceptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        q c11 = q.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f56989d = c11;
        this.f56990e = LazyKt.b(new p0());
        this.f56994i = "";
        this.f56995j = new VideoResolutionRatioInterceptView$rewardInterceptListener$1(context, this);
        c11.f61863b.setOnClickListener(new q0(this));
        c11.f61866e.setOnClickListener(new r0(this));
    }
}
