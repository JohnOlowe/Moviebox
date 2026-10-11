package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import ao.e;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.strategy.r;
import com.transsion.player.config.RenderType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.p008enum.ScaleMode;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;
import oi.b;
import ti.q;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001dH&¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b(\u0010%J\u0015\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u0004\u0018\u000103¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u0004\u0018\u000109¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010D¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\n¢\u0006\u0004\bJ\u0010\fJ\r\u0010K\u001a\u00020\n¢\u0006\u0004\bK\u0010\fJ\u0015\u0010L\u001a\u00020\n2\u0006\u0010L\u001a\u00020\u001d¢\u0006\u0004\bL\u0010 J\u0015\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u001d¢\u0006\u0004\bN\u0010 J\r\u0010O\u001a\u00020\n¢\u0006\u0004\bO\u0010\fJ\u0019\u0010Q\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010-H\u0004¢\u0006\u0004\bQ\u00100J\r\u0010R\u001a\u00020\n¢\u0006\u0004\bR\u0010\fJ\r\u0010S\u001a\u00020\n¢\u0006\u0004\bS\u0010\fR\u0018\u0010V\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010`R\u0018\u0010c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010bR\u0016\u0010f\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010gR\u0014\u0010k\u001a\u00020h8\u0002X\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010M\u001a\u00020l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010r\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010eR\u0016\u0010L\u001a\u00020l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010nR\u0016\u0010v\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/transsion/ad/bidding/base/AbsBiddingBuyOutView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/ad/strategy/r$a;", "Loi/b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "d", "()V", "", "displayTimestamp", "e", "(J)V", "Lcom/transsion/ad/monopoly/model/AdMaterialList;", "adMaterialList", "i", "(Lcom/transsion/ad/monopoly/model/AdMaterialList;)V", "g", "Landroid/widget/ImageView;", "imageView", "setVolumeImage", "(Landroid/widget/ImageView;)V", "Lcom/transsion/player/orplayer/g;", "getOrPlayer", "()Lcom/transsion/player/orplayer/g;", "", "isVisible", "onVisibilityChanged", "(Z)V", "Landroid/view/View;", "getVisibilityView", "()Landroid/view/View;", "getMediaContainer", "()Landroid/widget/FrameLayout;", "isShowVolumeIcon", "()Z", "getVolumeContainer", "Landroid/widget/ImageView$ScaleType;", "scaleType", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "", "sceneId", "setSceneId", "(Ljava/lang/String;)V", "getSceneId", "()Ljava/lang/String;", "Ldi/a;", "listener", "setListener", "(Ldi/a;)V", "getListener", "()Ldi/a;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "setEcpmObject", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "Lcom/transsion/ad/monopoly/model/AdPlans;", "getAdPlans", "()Lcom/transsion/ad/monopoly/model/AdPlans;", "getMaxEcpmObject", "()Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "getAdMaterialList", "()Lcom/transsion/ad/monopoly/model/AdMaterialList;", "Lcom/transsion/ad/ps/model/RecommendInfo;", "recommendInfo", "setRecommendInfo", "(Lcom/transsion/ad/ps/model/RecommendInfo;)V", "getRecommendInfo", "()Lcom/transsion/ad/ps/model/RecommendInfo;", "destroy", "reset", "isReportAdDisplay", "isAdMaterialShow", "setAdMaterialShow", "onAdClick", "errorMsg", "f", "addSession", "showMedia", "a", "Ljava/lang/String;", "mSceneId", "b", "Ldi/a;", "mListener", "c", "Lcom/transsion/ad/monopoly/model/AdPlans;", "mAdPlans", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Lcom/transsion/ad/monopoly/model/AdMaterialList;", "mAdMaterialList", "Lcom/transsion/ad/ps/model/RecommendInfo;", "mRecommendInfo", "Lcom/transsion/player/orplayer/g;", "mOrPlayer", "h", "Z", "mIsMute", "Landroid/widget/ImageView;", "Landroid/view/TextureView;", "j", "Landroid/view/TextureView;", "textureView", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "l", "Landroid/widget/ImageView$ScaleType;", "m", "isInScreen", "n", "o", "J", "showTimestamp", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class AbsBiddingBuyOutView extends FrameLayout implements r.a, oi.b {

    /* renamed from: a  reason: collision with root package name */
    private String f51192a;

    /* renamed from: b  reason: collision with root package name */
    private di.a f51193b;

    /* renamed from: c  reason: collision with root package name */
    private AdPlans f51194c;

    /* renamed from: d  reason: collision with root package name */
    private BiddingIntermediateMaterialBean f51195d;

    /* renamed from: e  reason: collision with root package name */
    private AdMaterialList f51196e;

    /* renamed from: f  reason: collision with root package name */
    private RecommendInfo f51197f;

    /* renamed from: g  reason: collision with root package name */
    private g f51198g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f51199h;

    /* renamed from: i  reason: collision with root package name */
    private final ImageView f51200i;

    /* renamed from: j  reason: collision with root package name */
    private final TextureView f51201j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public AtomicBoolean f51202k;

    /* renamed from: l  reason: collision with root package name */
    private ImageView.ScaleType f51203l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f51204m;

    /* renamed from: n  reason: collision with root package name */
    private AtomicBoolean f51205n;

    /* renamed from: o  reason: collision with root package name */
    private long f51206o;

    /* compiled from: source */
    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbsBiddingBuyOutView f51207a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f51208b;

        a(AbsBiddingBuyOutView absBiddingBuyOutView, g gVar) {
            this.f51207a = absBiddingBuyOutView;
            this.f51208b = gVar;
        }

        public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
            f.a.a(this, z10, i11, i12, dVar);
        }

        public void initPlayer() {
            f.a.b(this);
        }

        public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
            f.a.c(this, eVar);
        }

        public void onBufferedPosition(long j11, e eVar) {
            f.a.d(this, j11, eVar);
        }

        public void onCompletion(e eVar) {
            f.a.e(this, eVar);
        }

        public void onFocusChange(boolean z10) {
            f.a.g(this, z10);
        }

        public void onIsPlayingChanged(boolean z10) {
            f.a.h(this, z10);
        }

        public void onLoadingBegin(e eVar) {
            f.a.i(this, eVar);
        }

        public void onLoadingEnd(e eVar) {
            f.a.k(this, eVar);
        }

        public void onLoadingProgress(int i11, float f11, e eVar) {
            f.a.m(this, i11, f11, eVar);
        }

        public void onLoopingStart() {
            f.a.o(this);
        }

        public void onMediaItemTransition(String str) {
            f.a.p(this, str);
        }

        public void onPlayError(PlayError playError, e eVar) {
            Intrinsics.h(playError, "errorInfo");
            f.a.q(this, playError, eVar);
            this.f51207a.f(playError.getErrorMessage());
        }

        public void onPlayerRelease(e eVar) {
            f.a.t(this, eVar);
        }

        public void onPlayerReset() {
            f.a.v(this);
        }

        public void onPrepare(e eVar) {
            f.a.w(this, eVar);
            this.f51208b.play();
        }

        public void onProgress(long j11, e eVar) {
            f.a.y(this, j11, eVar);
        }

        public void onRenderFirstFrame() {
            f.a.A(this);
            this.f51207a.f51202k.set(true);
        }

        public void onSetDataSource() {
            f.a.B(this);
        }

        public void onTracksAudioBitrateChange(int i11) {
            f.a.C(this, i11);
        }

        public void onTracksChange(c cVar) {
            f.a.D(this, cVar);
        }

        public void onTracksVideoBitrateChange(int i11) {
            f.a.E(this, i11);
        }

        public void onVideoPause(e eVar) {
            f.a.F(this, eVar);
        }

        public void onVideoSizeChanged(int i11, int i12) {
            f.a.H(this, i11, i12);
        }

        public void onVideoStart(e eVar) {
            f.a.I(this, eVar);
        }

        public void setOnSeekCompleteListener() {
            f.a.K(this);
        }
    }

    /* compiled from: source */
    public static final class b implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbsBiddingBuyOutView f51209a;

        b(AbsBiddingBuyOutView absBiddingBuyOutView) {
            this.f51209a = absBiddingBuyOutView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(target, "target");
            Intrinsics.h(dataSource, "dataSource");
            if (drawable instanceof GifDrawable) {
                ((GifDrawable) drawable).start();
            }
            this.f51209a.f51202k.set(true);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            String str;
            Intrinsics.h(target, "target");
            AbsBiddingBuyOutView absBiddingBuyOutView = this.f51209a;
            if (glideException != null) {
                str = glideException.getMessage();
            } else {
                str = null;
            }
            absBiddingBuyOutView.f("图片加载失败 -->" + str);
            return false;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsBiddingBuyOutView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit c(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        Intrinsics.h(view, "it");
        absBiddingBuyOutView.onAdClick();
        return Unit.f74408a;
    }

    private final void d() {
        di.a listener;
        di.a listener2;
        if (!(getAdPlans() == null || (listener2 = getListener()) == null)) {
            listener2.c(this.f51195d);
        }
        RecommendInfo recommendInfo = getRecommendInfo();
        if (recommendInfo != null && (listener = getListener()) != null) {
            listener.t(recommendInfo);
        }
    }

    private final void e(long j11) {
        di.a listener;
        di.a listener2;
        if (!(getAdPlans() == null || (listener2 = getListener()) == null)) {
            listener2.d(this.f51195d, j11);
        }
        RecommendInfo recommendInfo = getRecommendInfo();
        if (recommendInfo != null && (listener = getListener()) != null) {
            listener.s(recommendInfo, j11);
        }
    }

    private final void g(AdMaterialList adMaterialList) {
        String str;
        String str2;
        String str3;
        MbAdVideo video;
        String path;
        MbAdVideo video2;
        String path2;
        String str4;
        String str5;
        MbAdVideo video3;
        String url;
        MbAdVideo video4;
        String url2;
        MbAdVideo video5;
        FrameLayout mediaContainer = getMediaContainer();
        if (mediaContainer != null) {
            g orPlayer = getOrPlayer();
            if (orPlayer != null) {
                orPlayer.release();
            }
            mediaContainer.removeAllViews();
            this.f51199h = true;
            q qVar = q.f63668a;
            qVar.a(this.f51201j);
            mediaContainer.addView(this.f51201j);
            if (isShowVolumeIcon()) {
                new FrameLayout.LayoutParams(-1, -1).gravity = 17;
                this.f51200i.setTag("adVolumeImage");
                this.f51200i.setOnClickListener(new t(this));
                setVolumeImage(this.f51200i);
                qVar.a(this.f51200i);
                FrameLayout volumeContainer = getVolumeContainer();
                if (volumeContainer != null) {
                    volumeContainer.addView(this.f51200i);
                }
            }
            Context context = mediaContainer.getContext();
            Intrinsics.g(context, "getContext(...)");
            g a11 = new g.a(context).b(new bo.d((RenderType) null, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, (String) null, 94207, (DefaultConstructorMarker) null)).a();
            a11.setMute(true);
            a11.setTextureView(this.f51201j);
            a11.setScaleMode(ScaleMode.SCALE_ASPECT_FILL);
            a11.setLooping(true);
            a11.setPlayerListener(new a(this, a11));
            this.f51198g = a11;
            if (adMaterialList == null || (video5 = adMaterialList.getVideo()) == null) {
                str = null;
            } else {
                str = video5.getPath();
            }
            if (TextUtils.isEmpty(str)) {
                g gVar = this.f51198g;
                if (gVar != null) {
                    if (adMaterialList == null || (video4 = adMaterialList.getVideo()) == null || (url2 = video4.getUrl()) == null) {
                        str4 = "";
                    } else {
                        str4 = url2;
                    }
                    if (adMaterialList == null || (video3 = adMaterialList.getVideo()) == null || (url = video3.getUrl()) == null) {
                        str5 = "";
                    } else {
                        str5 = url;
                    }
                    gVar.setDataSource(new e(str4, str5, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
                }
            } else {
                g gVar2 = this.f51198g;
                if (gVar2 != null) {
                    if (adMaterialList == null || (video2 = adMaterialList.getVideo()) == null || (path2 = video2.getPath()) == null) {
                        str2 = "";
                    } else {
                        str2 = path2;
                    }
                    if (adMaterialList == null || (video = adMaterialList.getVideo()) == null || (path = video.getPath()) == null) {
                        str3 = "";
                    } else {
                        str3 = path;
                    }
                    gVar2.setDataSource(new e(str2, str3, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
                }
            }
            g gVar3 = this.f51198g;
            if (gVar3 != null) {
                gVar3.prepare();
                return;
            }
            return;
        }
        b.a.c(this, 6, "playVideo() --> getMediaContainer() == null", (String) null, false, 12, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void h(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        b.a.c(absBiddingBuyOutView, 3, "playVideo() --> 点击了音频按钮", (String) null, false, 4, (Object) null);
        boolean z10 = !absBiddingBuyOutView.f51199h;
        absBiddingBuyOutView.f51199h = z10;
        g gVar = absBiddingBuyOutView.f51198g;
        if (gVar != null) {
            gVar.setMute(z10);
        }
        absBiddingBuyOutView.setVolumeImage(absBiddingBuyOutView.f51200i);
    }

    private final void i(AdMaterialList adMaterialList) {
        Activity activity;
        String str;
        Object obj;
        MbAdImage image;
        MbAdImage image2;
        FrameLayout mediaContainer = getMediaContainer();
        if (mediaContainer != null) {
            Context context = mediaContainer.getContext();
            String str2 = null;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || (!activity.isFinishing() && !activity.isDestroyed())) {
                mediaContainer.removeAllViews();
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(this.f51203l);
                if (adMaterialList == null || (image2 = adMaterialList.getImage()) == null) {
                    str = null;
                } else {
                    str = image2.getPath();
                }
                if (adMaterialList == null || (image = adMaterialList.getImage()) == null) {
                    obj = null;
                } else {
                    obj = image.getUrl();
                }
                if (str != null) {
                    if (new File(str).exists()) {
                        str2 = str;
                    }
                    if (str2 != null) {
                        obj = new File(str2);
                    }
                }
                try {
                    Intrinsics.e(Glide.with((View) mediaContainer).load(obj).listener(new b(this)).into(imageView));
                } catch (IllegalArgumentException e11) {
                    f("加载图片失败 --> " + e11.getMessage());
                }
                mediaContainer.addView(imageView);
            }
        }
    }

    private final void setVolumeImage(ImageView imageView) {
        if (this.f51199h) {
            imageView.setImageResource(R$mipmap.ad_volumeoff);
        } else {
            imageView.setImageResource(R$mipmap.ad_volumeon);
        }
    }

    public final void addSession() {
        r.f51598a.g(this);
    }

    public final void destroy() {
        this.f51205n.set(false);
        reset();
        r.f51598a.n(this);
    }

    /* access modifiers changed from: protected */
    public final void f(String str) {
        di.a listener;
        if (getAdPlans() != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.f51195d;
            if (biddingIntermediateMaterialBean != null) {
                biddingIntermediateMaterialBean.setErrorMsg(str);
            }
            di.a listener2 = getListener();
            if (listener2 != null) {
                listener2.p(this.f51195d);
            }
        }
        RecommendInfo recommendInfo = getRecommendInfo();
        if (recommendInfo != null && (listener = getListener()) != null) {
            listener.u(recommendInfo);
        }
    }

    public final AdMaterialList getAdMaterialList() {
        return this.f51196e;
    }

    public final AdPlans getAdPlans() {
        return this.f51194c;
    }

    public String getClassTag() {
        return b.a.a(this);
    }

    public final di.a getListener() {
        return this.f51193b;
    }

    public abstract /* synthetic */ String getLogTag();

    public final BiddingIntermediateMaterialBean getMaxEcpmObject() {
        return this.f51195d;
    }

    public abstract FrameLayout getMediaContainer();

    /* access modifiers changed from: protected */
    public final g getOrPlayer() {
        return this.f51198g;
    }

    public final RecommendInfo getRecommendInfo() {
        return this.f51197f;
    }

    public String getSceneId() {
        return this.f51192a;
    }

    public double getVisibilityThreshold() {
        return r.a.C0659a.a(this);
    }

    public View getVisibilityView() {
        return getMediaContainer();
    }

    public FrameLayout getVolumeContainer() {
        return null;
    }

    public final void isReportAdDisplay(boolean z10) {
        this.f51205n.set(z10);
    }

    public abstract boolean isShowVolumeIcon();

    public final void onAdClick() {
        di.a listener;
        di.a listener2;
        if (!(getAdPlans() == null || (listener2 = getListener()) == null)) {
            listener2.a(this.f51195d);
        }
        RecommendInfo recommendInfo = getRecommendInfo();
        if (recommendInfo != null && (listener = getListener()) != null) {
            listener.r(recommendInfo);
        }
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }

    public void onVisibilityChanged(boolean z10) {
        g orPlayer;
        di.a listener;
        if (!this.f51204m && z10 && (listener = getListener()) != null) {
            listener.f(this.f51195d);
        }
        this.f51204m = z10;
        if (z10) {
            if (this.f51206o == 0) {
                this.f51206o = SystemClock.elapsedRealtime();
            }
            if (!this.f51205n.get() && this.f51202k.get()) {
                this.f51205n.set(true);
                d();
            }
            g orPlayer2 = getOrPlayer();
            if (orPlayer2 != null && !orPlayer2.isPlaying() && (orPlayer = getOrPlayer()) != null) {
                orPlayer.play();
                return;
            }
            return;
        }
        if (this.f51206o > 0) {
            e(SystemClock.elapsedRealtime() - this.f51206o);
        }
        this.f51206o = 0;
        g orPlayer3 = getOrPlayer();
        if (orPlayer3 != null) {
            orPlayer3.pause();
        }
    }

    public final void reset() {
        if (this.f51206o > 0) {
            e(SystemClock.elapsedRealtime() - this.f51206o);
        }
        setListener((di.a) null);
        removeAllViews();
        g gVar = this.f51198g;
        if (gVar != null) {
            gVar.release();
        }
    }

    public final void setAdMaterialShow(boolean z10) {
        this.f51202k.set(z10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.ad.monopoly.model.AdMaterialList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setEcpmObject(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r3) {
        /*
            r2 = this;
            r2.f51195d = r3
            r0 = 0
            if (r3 == 0) goto L_0x000a
            com.transsion.ad.monopoly.model.AdPlans r3 = r3.getPlans()
            goto L_0x000b
        L_0x000a:
            r3 = r0
        L_0x000b:
            r2.f51194c = r3
            if (r3 == 0) goto L_0x0032
            java.util.List r3 = r3.getAdMaterialList()
            if (r3 == 0) goto L_0x0032
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r1 = 1
            r3 = r3 ^ r1
            if (r3 != r1) goto L_0x0032
            com.transsion.ad.monopoly.model.AdPlans r3 = r2.f51194c
            if (r3 == 0) goto L_0x0030
            java.util.List r3 = r3.getAdMaterialList()
            if (r3 == 0) goto L_0x0030
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)
            r0 = r3
            com.transsion.ad.monopoly.model.AdMaterialList r0 = (com.transsion.ad.monopoly.model.AdMaterialList) r0
        L_0x0030:
            r2.f51196e = r0
        L_0x0032:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsBiddingBuyOutView.setEcpmObject(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean):void");
    }

    public final void setListener(di.a aVar) {
        this.f51193b = aVar;
    }

    public final void setRecommendInfo(RecommendInfo recommendInfo) {
        this.f51197f = recommendInfo;
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.h(scaleType, "scaleType");
        this.f51203l = scaleType;
    }

    public final void setSceneId(String str) {
        this.f51192a = str;
    }

    public final void showMedia() {
        String str;
        if (getAdMaterialList() != null) {
            AdMaterialList adMaterialList = getAdMaterialList();
            if (adMaterialList != null) {
                str = adMaterialList.getType();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, AdMaterialList.NON_AD_TYPE_TEXT)) {
                i(getAdMaterialList());
            } else {
                g(getAdMaterialList());
            }
            addSession();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbsBiddingBuyOutView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AbsBiddingBuyOutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f51199h = true;
        this.f51200i = new ImageView(getContext());
        this.f51201j = new TextureView(getContext());
        this.f51202k = new AtomicBoolean(false);
        this.f51203l = ImageView.ScaleType.FIT_CENTER;
        setOnClickListener(new ti.g(0, new s(this), 1, (DefaultConstructorMarker) null));
        this.f51205n = new AtomicBoolean(false);
    }
}
