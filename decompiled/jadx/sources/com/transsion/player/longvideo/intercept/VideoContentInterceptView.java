package com.transsion.player.longvideo.intercept;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.ToastUtils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.player.longvideo.intercept.d;
import go.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "interceptionManager", "Lgo/a;", "bean", "", "onShowPremium", "(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;)V", "Lcom/transsion/baselib/db/video/PlaybackRecordTable;", "playbackRecord", "genre", "Lcom/transsion/player/longvideo/intercept/d;", "callback", "onShowResolutionRatio", "(Lcom/transsion/baselib/db/video/PlaybackRecordTable;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V", "Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;", "a", "Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;", "premiumView", "Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;", "b", "Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;", "resolutionView", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoContentInterceptView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private VideoPremiumInterceptView f56977a;

    /* renamed from: b  reason: collision with root package name */
    private VideoResolutionRatioInterceptView f56978b;

    /* compiled from: source */
    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoContentInterceptView f56979a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f56980b;

        a(VideoContentInterceptView videoContentInterceptView, d dVar) {
            this.f56979a = videoContentInterceptView;
            this.f56980b = dVar;
        }

        public void a() {
            d.a.d(this);
            ToastUtils.s("Ad not ready, please try again later", new Object[0]);
        }

        public void b() {
            d.a.b(this);
        }

        public b c() {
            return d.a.a(this);
        }

        public void d() {
            d.a.e(this);
            this.f56979a.setVisibility(8);
            d dVar = this.f56980b;
            if (dVar != null) {
                dVar.d();
            }
        }

        public void e() {
            d.a.g(this);
        }

        public void f() {
            d.a.f(this);
        }

        public void onComplete() {
            d.a.c(this);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoContentInterceptView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final String getClassTag() {
        String simpleName = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void onShowPremium(PlaybackInterceptionManager playbackInterceptionManager, go.a aVar) {
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        removeAllViews();
        setVisibility(0);
        if (this.f56977a == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f56977a = new VideoPremiumInterceptView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        }
        VideoPremiumInterceptView videoPremiumInterceptView = this.f56977a;
        if (videoPremiumInterceptView != null) {
            videoPremiumInterceptView.setInterceptionManager(playbackInterceptionManager);
        }
        VideoPremiumInterceptView videoPremiumInterceptView2 = this.f56977a;
        if (videoPremiumInterceptView2 != null) {
            videoPremiumInterceptView2.setLongVdPlayerBean(aVar);
        }
        addView(this.f56977a);
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            Context context2 = getContext();
            Intrinsics.g(context2, "getContext(...)");
            IPremiumApi.a.c(iPremiumApi, context2, "MainDialogInterstitialScene", (Function0) null, (Function0) null, (Function0) null, (Function1) null, 60, (Object) null);
        }
    }

    public final void onShowResolutionRatio(PlaybackRecordTable playbackRecordTable, String str, PlaybackInterceptionManager playbackInterceptionManager, go.a aVar, d dVar) {
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        removeAllViews();
        setVisibility(0);
        a.C0299a aVar2 = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.f(aVar2, "premium_p", classTag + " --> onShowResolutionRatio() --> 展示分辨率拦截", false, 4, (Object) null);
        if (this.f56978b == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f56978b = new VideoResolutionRatioInterceptView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        }
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView = this.f56978b;
        if (videoResolutionRatioInterceptView != null) {
            videoResolutionRatioInterceptView.setGenre(str);
        }
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView2 = this.f56978b;
        if (videoResolutionRatioInterceptView2 != null) {
            videoResolutionRatioInterceptView2.setVideoDetailPlayBean(playbackRecordTable);
        }
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView3 = this.f56978b;
        if (videoResolutionRatioInterceptView3 != null) {
            videoResolutionRatioInterceptView3.setVideoDetailPlayBean(aVar);
        }
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView4 = this.f56978b;
        if (videoResolutionRatioInterceptView4 != null) {
            videoResolutionRatioInterceptView4.setPlaybackManager(playbackInterceptionManager);
        }
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView5 = this.f56978b;
        if (videoResolutionRatioInterceptView5 != null) {
            videoResolutionRatioInterceptView5.setPlaybackCallback(new a(this, dVar));
        }
        addView(this.f56978b);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VideoContentInterceptView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VideoContentInterceptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        setOnClickListener(new m0());
    }

    /* access modifiers changed from: private */
    public static final void b(View view) {
    }
}
