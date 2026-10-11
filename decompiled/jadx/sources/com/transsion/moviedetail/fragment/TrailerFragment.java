package com.transsion.moviedetail.fragment;

import android.graphics.drawable.BitmapDrawable;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import ao.e;
import bo.d;
import cn.u;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.config.RenderType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$string;
import com.transsion.room.api.IAudioApi;
import ej.f;
import java.io.Serializable;
import java.util.LinkedHashMap;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001IB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0006J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0006J\u0019\u0010.\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b0\u0010/J\u0019\u00101\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b1\u0010/J\u0019\u00102\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b2\u0010/J!\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b6\u0010/J\u000f\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u0010\u0006J!\u00108\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b8\u00105J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0006J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0006J\u000f\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010\u0006J!\u0010>\u001a\u00020\u00072\u0006\u0010=\u001a\u00020<2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010\u0006J\u001f\u0010E\u001a\u00020\u00072\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u0006R\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010QR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020Z8\u0002XD¢\u0006\u0006\n\u0004\b[\u0010\\R\u001d\u0010c\u001a\u0004\u0018\u00010^8BX\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0002¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0002¢\u0006\f\n\u0004\bj\u0010`\u001a\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010MR\u0016\u0010q\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010MR\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020Z0r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010TR\u0014\u0010{\u001a\u00020x8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R\u0016\u0010\u0001\u001a\u00020x8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0001\u0010z¨\u0006\u0001"}, d2 = {"Lcom/transsion/moviedetail/fragment/TrailerFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/u;", "Lcom/transsion/player/orplayer/f;", "Lnh/n;", "<init>", "()V", "", "z0", "x0", "y0", "r0", "Lcom/transsion/moviedetailapi/bean/Trailer;", "trailer", "B0", "(Lcom/transsion/moviedetailapi/bean/Trailer;)V", "Lcom/transsion/moviedetailapi/bean/Cover;", "cover", "D0", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "t0", "", "type", "F0", "(I)V", "A0", "", "delay", "G0", "(J)V", "I0", "n0", "C0", "Landroid/view/LayoutInflater;", "inflater", "q0", "(Landroid/view/LayoutInflater;)Lcn/u;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "onVideoStart", "onVideoPause", "onLoadingBegin", "progress", "onBufferedPosition", "(JLao/e;)V", "onLoadingEnd", "onRenderFirstFrame", "onProgress", "onPause", "onResume", "onDestroy", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onStart", "Lcom/transsion/moviedetailapi/bean/PreVideoAddress;", "a", "Lcom/transsion/moviedetailapi/bean/PreVideoAddress;", "videoAddress", "b", "J", "duration", "", "c", "Z", "formUserSeek", "d", "I", "playState", "e", "isShowFirstFrame", "f", "Lcom/transsion/moviedetailapi/bean/Trailer;", "", "g", "Ljava/lang/String;", "TAG", "Lcom/transsion/room/api/IAudioApi;", "h", "Lkotlin/Lazy;", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Landroid/os/Handler;", "i", "o0", "()Landroid/os/Handler;", "loadingHandler", "Lcom/transsion/player/orplayer/g;", "j", "p0", "()Lcom/transsion/player/orplayer/g;", "mOrPlayer", "k", "bufferPosition", "l", "currentPosition", "", "m", "[Ljava/lang/String;", "loadingDot", "n", "loadingDotIndex", "Ljava/lang/Runnable;", "o", "Ljava/lang/Runnable;", "loadingRunnable", "p", "Lcom/transsion/player/orplayer/PlayError;", "q", "Landroid/view/View;", "errorLayout", "r", "showErrorRunnable", "s", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrailerFragment extends BaseFragment<u> implements f, n {

    /* renamed from: s  reason: collision with root package name */
    public static final a f56022s = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private PreVideoAddress f56023a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public long f56024b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f56025c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f56026d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f56027e;

    /* renamed from: f  reason: collision with root package name */
    private Trailer f56028f;

    /* renamed from: g  reason: collision with root package name */
    private final String f56029g = "TrailerFragment";

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f56030h = LazyKt.b(new y2());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56031i = LazyKt.b(new z2());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f56032j = LazyKt.b(new a3(this));

    /* renamed from: k  reason: collision with root package name */
    private long f56033k;

    /* renamed from: l  reason: collision with root package name */
    private long f56034l;

    /* renamed from: m  reason: collision with root package name */
    private String[] f56035m = {".", "..", "..."};

    /* renamed from: n  reason: collision with root package name */
    private int f56036n;

    /* renamed from: o  reason: collision with root package name */
    private final Runnable f56037o = new b3(this);

    /* renamed from: p  reason: collision with root package name */
    private PlayError f56038p;

    /* renamed from: q  reason: collision with root package name */
    private View f56039q;

    /* renamed from: r  reason: collision with root package name */
    private final Runnable f56040r = new c3(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements v {

        /* renamed from: a  reason: collision with root package name */
        private long f56041a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TrailerFragment f56042b;

        b(TrailerFragment trailerFragment) {
            this.f56042b = trailerFragment;
        }

        public void a(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f56042b.f56025c = false;
            this.f56042b.p0().seekTo((this.f56041a * this.f56042b.f56024b) / ((long) 100));
            if (!this.f56042b.p0().isPlaying()) {
                this.f56042b.p0().play();
            }
        }

        public void b(SecondariesSeekBar secondariesSeekBar, long j11, boolean z10) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            if (z10) {
                this.f56041a = j11;
            }
        }

        public void c(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f56042b.f56025c = true;
        }
    }

    /* compiled from: source */
    public static final class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private long f56043a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TrailerFragment f56044b;

        c(TrailerFragment trailerFragment) {
            this.f56044b = trailerFragment;
        }

        public void onClick(View view) {
            if (this.f56044b.f56026d == 10) {
                long currentTimeMillis = System.currentTimeMillis();
                long j11 = this.f56043a;
                if (j11 == 0 || currentTimeMillis - j11 > 500) {
                    this.f56043a = currentTimeMillis;
                    return;
                }
                this.f56043a = 0;
                this.f56044b.x0();
                return;
            }
            this.f56044b.z0();
        }
    }

    private final void A0() {
        a.C0299a.f(lg.a.f27369a, this.f56029g, "video error，reload~~", false, 4, (Object) null);
        this.f56033k = 0;
        p0().stop();
        p0().reset();
        p0().prepare();
        p0().seekTo(this.f56034l);
        I0();
    }

    private final void B0(Trailer trailer) {
        long j11;
        String url;
        TextView textView;
        Integer duration;
        SecondariesSeekBar secondariesSeekBar;
        D0(trailer.getCover());
        this.f56023a = trailer.getVideoAddress();
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (secondariesSeekBar = uVar.f50928l) == null)) {
            secondariesSeekBar.setMax(100);
        }
        PreVideoAddress preVideoAddress = this.f56023a;
        if (preVideoAddress == null || (duration = preVideoAddress.getDuration()) == null) {
            j11 = 0;
        } else {
            j11 = (long) (duration.intValue() * 1000);
        }
        this.f56024b = j11;
        if (j11 > 0) {
            String str = "00:00/" + com.transsion.postdetail.util.n.d(j11);
            u uVar2 = (u) getMViewBinding();
            if (!(uVar2 == null || (textView = uVar2.f50929m) == null)) {
                textView.setText(str);
            }
        }
        PreVideoAddress preVideoAddress2 = this.f56023a;
        if (preVideoAddress2 != null && (url = preVideoAddress2.getUrl()) != null) {
            p0().setDataSource(new e(url, url, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
        }
    }

    private final void C0() {
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (shapeableImageView2 = uVar.f50921e) == null)) {
            jg.c.k(shapeableImageView2);
        }
        u uVar2 = (u) getMViewBinding();
        if (uVar2 != null && (shapeableImageView = uVar2.f50920d) != null) {
            jg.c.k(shapeableImageView);
        }
    }

    private final void D0(Cover cover) {
        u uVar;
        String str;
        if (cover != null && (uVar = (u) getMViewBinding()) != null) {
            int f11 = com.transsion.core.utils.e.f();
            f.a aVar = ej.f.f61182a;
            String url = cover.getUrl();
            if (url == null) {
                url = "";
            }
            String e11 = f.a.e(aVar, url, f11, false, false, 12, (Object) null);
            String thumbnail = cover.getThumbnail();
            if (thumbnail == null) {
                str = "";
            } else {
                str = thumbnail;
            }
            com.transsion.base.image.blurhash.e.d(com.transsion.base.image.blurhash.e.f52292a, str, 0, 0, new e3(uVar), 6, (Object) null);
            Glide.with(requireContext()).load(e11).into((ImageView) uVar.f50921e);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E0(u uVar, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "it");
        uVar.f50920d.setImageDrawable(bitmapDrawable);
        return Unit.f74408a;
    }

    private final void F0(int i11) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        Group group;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        View view;
        ViewStub viewStub;
        if (this.f56039q == null) {
            u uVar = (u) getMViewBinding();
            if (uVar == null || (viewStub = uVar.f50930n) == null) {
                view = null;
            } else {
                view = viewStub.inflate();
            }
            this.f56039q = view;
        }
        if (i11 == 1) {
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_timeout), "getString(...)");
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_timeout_reload), "getString(...)");
            this.f56026d = -1;
        } else {
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_load_failed), "getString(...)");
            Intrinsics.g(Utils.a().getString(R$string.turn_on_network), "getString(...)");
            this.f56026d = 22;
        }
        p0().pause();
        u uVar2 = (u) getMViewBinding();
        if (!(uVar2 == null || (shapeableImageView2 = uVar2.f50920d) == null)) {
            jg.c.k(shapeableImageView2);
        }
        u uVar3 = (u) getMViewBinding();
        if (!(uVar3 == null || (shapeableImageView = uVar3.f50921e) == null)) {
            jg.c.g(shapeableImageView);
        }
        u uVar4 = (u) getMViewBinding();
        if (!(uVar4 == null || (group = uVar4.f50918b) == null)) {
            jg.c.g(group);
        }
        View view2 = this.f56039q;
        if (view2 != null) {
            jg.c.k(view2);
        }
        View view3 = this.f56039q;
        if (view3 != null) {
            view3.setTag(Integer.valueOf(i11));
        }
        u uVar5 = (u) getMViewBinding();
        if (!(uVar5 == null || (appCompatImageView2 = uVar5.f50927k) == null)) {
            appCompatImageView2.setImageResource(R$drawable.post_icon_play);
        }
        u uVar6 = (u) getMViewBinding();
        if (uVar6 != null && (appCompatImageView = uVar6.f50927k) != null) {
            appCompatImageView.setKeepScreenOn(false);
        }
    }

    private final void G0(long j11) {
        o0().removeCallbacks(this.f56040r);
        o0().postDelayed(this.f56040r, j11);
    }

    /* access modifiers changed from: private */
    public static final void H0(TrailerFragment trailerFragment) {
        trailerFragment.F0(0);
    }

    private final void I0() {
        AppCompatImageView appCompatImageView;
        Group group;
        AppCompatImageView appCompatImageView2;
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.pause();
        }
        this.f56026d = 10;
        this.f56038p = null;
        p0().play();
        View view = this.f56039q;
        if (view != null) {
            jg.c.g(view);
        }
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (appCompatImageView2 = uVar.f50922f) == null)) {
            jg.c.g(appCompatImageView2);
        }
        u uVar2 = (u) getMViewBinding();
        if (!(uVar2 == null || (group = uVar2.f50919c) == null)) {
            jg.c.k(group);
        }
        u uVar3 = (u) getMViewBinding();
        if (!(uVar3 == null || (appCompatImageView = uVar3.f50927k) == null)) {
            appCompatImageView.setImageResource(R$drawable.post_icon_pause);
        }
        o0().removeCallbacks(this.f56040r);
        Trailer trailer = this.f56028f;
        if (trailer == null || trailer.getSubjectType() != SubjectType.MUSIC.getValue()) {
            n0();
        } else {
            C0();
        }
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f56030h.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    private final void n0() {
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        if (this.f56027e) {
            Trailer trailer = this.f56028f;
            if (trailer == null || trailer.getSubjectType() != SubjectType.MUSIC.getValue()) {
                u uVar = (u) getMViewBinding();
                if (!(uVar == null || (shapeableImageView2 = uVar.f50921e) == null)) {
                    jg.c.g(shapeableImageView2);
                }
                u uVar2 = (u) getMViewBinding();
                if (uVar2 != null && (shapeableImageView = uVar2.f50920d) != null) {
                    jg.c.g(shapeableImageView);
                }
            }
        }
    }

    private final Handler o0() {
        return (Handler) this.f56031i.getValue();
    }

    /* access modifiers changed from: private */
    public final g p0() {
        return (g) this.f56032j.getValue();
    }

    private final void r0() {
        SecondariesSeekBar secondariesSeekBar;
        u uVar = (u) getMViewBinding();
        if (uVar != null && (secondariesSeekBar = uVar.f50928l) != null) {
            secondariesSeekBar.setOnSeekBarChangeListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(TrailerFragment trailerFragment, View view) {
        trailerFragment.z0();
    }

    private final void t0() {
        o0().postDelayed(this.f56037o, 1000);
    }

    /* access modifiers changed from: private */
    public static final Handler u0() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    /* access modifiers changed from: private */
    public static final void v0(TrailerFragment trailerFragment) {
        TextView textView;
        int i11 = trailerFragment.f56036n;
        if (i11 >= 2) {
            trailerFragment.f56036n = 0;
        } else {
            trailerFragment.f56036n = i11 + 1;
        }
        u uVar = (u) trailerFragment.getMViewBinding();
        if (!(uVar == null || (textView = uVar.f50925i) == null)) {
            String string = Utils.a().getString(R$string.play_loading);
            String str = trailerFragment.f56035m[trailerFragment.f56036n];
            textView.setText(string + str);
        }
        trailerFragment.t0();
    }

    /* access modifiers changed from: private */
    public static final g w0(TrailerFragment trailerFragment) {
        TextureView textureView;
        g s11 = l0.f2391a.s();
        d dVar = r1;
        d dVar2 = new d((RenderType) null, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, (String) null, 126975, (DefaultConstructorMarker) null);
        s11.setPlayerConfig(dVar);
        u uVar = (u) trailerFragment.getMViewBinding();
        if (uVar != null) {
            textureView = uVar.f50924h;
        } else {
            textureView = null;
        }
        s11.setTextureView(textureView);
        s11.setLooping(false);
        s11.setPlayerListener(trailerFragment);
        return s11;
    }

    /* access modifiers changed from: private */
    public final void x0() {
        this.f56026d = 20;
        p0().pause();
    }

    private final void y0() {
        this.f56026d = 10;
        I0();
    }

    /* access modifiers changed from: private */
    public final void z0() {
        u uVar;
        Group group;
        u uVar2;
        Group group2;
        int i11 = this.f56026d;
        if (i11 == -1) {
            A0();
        } else if (i11 == 0) {
            p0().prepare();
            p0().seekTo(0);
            y0();
            if (this.f56026d == 10 && (uVar = (u) getMViewBinding()) != null && (group = uVar.f50918b) != null) {
                jg.c.k(group);
            }
        } else if (i11 == 10) {
            x0();
        } else if (i11 == 20 || i11 == 22) {
            y0();
        } else if (i11 == 30) {
            p0().seekTo(0);
            y0();
            if (this.f56026d == 10 && (uVar2 = (u) getMViewBinding()) != null && (group2 = uVar2.f50918b) != null) {
                jg.c.k(group2);
            }
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        u uVar = (u) getMViewBinding();
        if (uVar != null) {
            d3 d3Var = new d3(this);
            uVar.f50922f.setOnClickListener(d3Var);
            uVar.f50927k.setOnClickListener(d3Var);
            uVar.f50926j.setOnClickListener(new c(this));
        }
        r0();
        m.f34545a.l(this);
    }

    public void lazyLoadData() {
        Serializable serializable;
        Bundle arguments = getArguments();
        Trailer trailer = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("trailer");
        } else {
            serializable = null;
        }
        Trailer trailer2 = (Trailer) serializable;
        if (trailer2 != null) {
            B0(trailer2);
            if (NetworkType.NETWORK_WIFI == m.f34545a.d() && trailer2.getSubjectType() < SubjectType.AUDIO.getValue()) {
                z0();
            }
            trailer = trailer2;
        }
        this.f56028f = trailer;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        SecondariesSeekBar secondariesSeekBar;
        f.a.d(this, j11, eVar);
        if (this.f56033k < j11) {
            this.f56033k = j11;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(0, Integer.valueOf((int) ((j11 * ((long) 100)) / this.f56024b)));
            u uVar = (u) getMViewBinding();
            if (uVar != null && (secondariesSeekBar = uVar.f50928l) != null) {
                secondariesSeekBar.setSecondariesProgress(linkedHashMap);
            }
        }
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
        u uVar = (u) getMViewBinding();
        if (uVar != null) {
            this.f56034l = 0;
            this.f56026d = 30;
            AppCompatImageView appCompatImageView = uVar.f50922f;
            Intrinsics.g(appCompatImageView, "ivPlay");
            jg.c.k(appCompatImageView);
            uVar.f50927k.setImageResource(R$drawable.post_icon_play);
            Group group = uVar.f50919c;
            Intrinsics.g(group, "groupProgress");
            jg.c.g(group);
            ShapeableImageView shapeableImageView = uVar.f50921e;
            Intrinsics.g(shapeableImageView, "ivMovieCover");
            jg.c.k(shapeableImageView);
            ShapeableImageView shapeableImageView2 = uVar.f50920d;
            Intrinsics.g(shapeableImageView2, "ivMovieBlurCover");
            jg.c.k(shapeableImageView2);
            a.C0299a.f(lg.a.f27369a, this.f56029g, "onCompletion", false, 4, (Object) null);
        }
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onDestroy() {
        super.onDestroy();
        o0().removeCallbacks(this.f56037o);
        m.f34545a.m(this);
    }

    public void onDisconnected() {
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onDisconnected~~", false, 4, (Object) null);
        if (this.f56026d == 10 && !p0().isPlaying()) {
            G0(500);
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        Group group;
        f.a.i(this, eVar);
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onLoadingBegin", false, 4, (Object) null);
        if (m.f34545a.e()) {
            u uVar = (u) getMViewBinding();
            if (!(uVar == null || (group = uVar.f50918b) == null)) {
                jg.c.k(group);
            }
            o0().post(this.f56037o);
            View view = this.f56039q;
            if (view != null) {
                jg.c.g(view);
                return;
            }
            return;
        }
        G0(1000);
    }

    public void onLoadingEnd(e eVar) {
        Group group;
        f.a.k(this, eVar);
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (group = uVar.f50918b) == null)) {
            jg.c.g(group);
        }
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onLoadingEnd", false, 4, (Object) null);
        View view = this.f56039q;
        if (view != null) {
            jg.c.g(view);
        }
        o0().removeCallbacks(this.f56037o);
        o0().removeCallbacks(this.f56040r);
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

    public void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            p0().release();
        } else if (this.f56026d == 10) {
            this.f56026d = 21;
            p0().pause();
        }
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.start();
        }
    }

    public void onPlayError(PlayError playError, e eVar) {
        String str;
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        Integer errorCode = playError.getErrorCode();
        if (errorCode != null && errorCode.intValue() == 537067524) {
            if (m.f34545a.e()) {
                F0(1);
            } else {
                G0(500);
            }
        }
        this.f56038p = playError;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f56029g;
        Integer errorCode2 = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        aVar.i("i_media", str2 + " --> IPlayerListener --> onPlayError()  errorCode:" + errorCode2 + " errorMessage:" + errorMessage + " url:" + str + " --> 预告片播放失败了", true);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, e eVar) {
        SecondariesSeekBar secondariesSeekBar;
        TextView textView;
        f.a.y(this, j11, eVar);
        if (!this.f56025c) {
            this.f56034l = j11;
            if (this.f56024b <= 0) {
                this.f56024b = p0().getDuration();
            }
            String str = com.transsion.postdetail.util.n.d(j11) + "/" + com.transsion.postdetail.util.n.d(this.f56024b);
            u uVar = (u) getMViewBinding();
            if (!(uVar == null || (textView = uVar.f50929m) == null)) {
                textView.setText(str);
            }
            u uVar2 = (u) getMViewBinding();
            if (uVar2 != null && (secondariesSeekBar = uVar2.f50928l) != null) {
                secondariesSeekBar.setProgress((j11 * ((long) 100)) / this.f56024b);
            }
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
        this.f56027e = true;
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onRenderFirstFrame", false, 4, (Object) null);
        n0();
    }

    public void onResume() {
        String str;
        super.onResume();
        PreVideoAddress preVideoAddress = this.f56023a;
        if (preVideoAddress != null) {
            str = preVideoAddress.getUrl();
        } else {
            str = null;
        }
        if (str != null) {
            if (p0().requestForce()) {
                p0().prepare();
                p0().seekTo(this.f56034l);
            }
            if (this.f56026d == 21) {
                this.f56026d = 10;
                p0().play();
                IAudioApi mAudioApi = getMAudioApi();
                if (mAudioApi != null) {
                    mAudioApi.pause();
                }
            }
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStart() {
        super.onStart();
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onStart~~", false, 4, (Object) null);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        f.a.F(this, eVar);
        u uVar = (u) getMViewBinding();
        if (!(uVar == null || (appCompatImageView2 = uVar.f50927k) == null)) {
            appCompatImageView2.setImageResource(R$drawable.post_icon_play);
        }
        u uVar2 = (u) getMViewBinding();
        if (!(uVar2 == null || (appCompatImageView = uVar2.f50927k) == null)) {
            appCompatImageView.setKeepScreenOn(false);
        }
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onVideoPause", false, 4, (Object) null);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
        u uVar = (u) getMViewBinding();
        if (uVar != null) {
            Group group = uVar.f50918b;
            Intrinsics.g(group, "groupLoading");
            jg.c.g(group);
            uVar.f50927k.setImageResource(R$drawable.post_icon_pause);
            uVar.f50927k.setKeepScreenOn(true);
            n0();
            a.C0299a.f(lg.a.f27369a, this.f56029g, "onVideoStart", false, 4, (Object) null);
        }
    }

    /* renamed from: q0 */
    public u getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        u c11 = u.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        int i11;
        Integer errorCode;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        a.C0299a.f(lg.a.f27369a, this.f56029g, "onConnected~~", false, 4, (Object) null);
        View view = this.f56039q;
        if (view != null && view.getVisibility() == 0 && (i11 = this.f56026d) != 20 && i11 != 21) {
            View view2 = this.f56039q;
            boolean z10 = true;
            if (!(view2 != null ? Intrinsics.c(view2.getTag(), 1) : false)) {
                PlayError playError = this.f56038p;
                if (playError == null || (errorCode = playError.getErrorCode()) == null || errorCode.intValue() != 537067524) {
                    z10 = false;
                }
                if (!z10) {
                    I0();
                    return;
                }
            }
            A0();
        }
    }
}
