package com.transsion.moviedetail.music;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import cn.j;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.n;
import com.transsion.push.api.IPushProvider;
import ej.f;
import en.d;
import en.e;
import f.i;
import java.io.Serializable;
import java.util.LinkedHashMap;
import ko.l0;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ~2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001MB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0019\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0005J\u0019\u0010<\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b>\u0010=J!\u0010@\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bB\u0010=J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J!\u0010D\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u001f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bD\u0010AJ\u0019\u0010E\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bE\u0010=J\u0019\u0010F\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bF\u0010=J\u0019\u0010G\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bG\u0010=J!\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010QR\u0016\u0010\\\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010QR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001b\u0010l\u001a\u00020g8BX\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0014\u0010p\u001a\u00020m8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001c\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00120q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010v\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010WR\u0014\u0010x\u001a\u00020m8\u0002X\u0004¢\u0006\u0006\n\u0004\bw\u0010oR\"\u0010}\u001a\u0010\u0012\f\u0012\n z*\u0004\u0018\u00010\u00120\u00120y8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006"}, d2 = {"Lcom/transsion/moviedetail/music/MusicTrailerV2Fragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/j;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "Q0", "D0", "K0", "H0", "", "isPlay", "I0", "(Z)V", "Lcom/transsion/player/mediasession/MediaItem;", "y0", "()Lcom/transsion/player/mediasession/MediaItem;", "", "pageName", "Landroid/content/Intent;", "w0", "(Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/PendingIntent;", "z0", "()Landroid/app/PendingIntent;", "", "A0", "()I", "L0", "S0", "", "delay", "O0", "(J)V", "E0", "type", "N0", "(I)V", "v0", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "B0", "(Landroid/view/LayoutInflater;)Lcn/j;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isShowPageStateLayoutTitle", "()Z", "initViewData", "initViewModel", "initListener", "loadDefaultData", "onDestroy", "onResume", "onStop", "retryLoadData", "onDisconnected", "Lao/e;", "mediaSource", "onPrepare", "(Lao/e;)V", "onLoadingBegin", "progress", "onBufferedPosition", "(JLao/e;)V", "onLoadingEnd", "onRenderFirstFrame", "onProgress", "onVideoStart", "onVideoPause", "onCompletion", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "Lcom/transsion/moviedetailapi/bean/Trailer;", "a", "Lcom/transsion/moviedetailapi/bean/Trailer;", "trailer", "b", "J", "duration", "c", "Z", "formUserSeek", "d", "I", "playState", "e", "bufferPosition", "f", "currentPosition", "g", "Lcom/transsion/player/orplayer/PlayError;", "Landroid/view/View;", "h", "Landroid/view/View;", "errorLayout", "Lcom/transsion/player/orplayer/g;", "i", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Landroid/os/Handler;", "j", "Lkotlin/Lazy;", "x0", "()Landroid/os/Handler;", "loadingHandler", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "showErrorRunnable", "", "l", "[Ljava/lang/String;", "loadingDot", "m", "loadingDotIndex", "n", "loadingRunnable", "Landroidx/activity/result/b;", "kotlin.jvm.PlatformType", "o", "Landroidx/activity/result/b;", "requestPermissionLauncher", "p", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class MusicTrailerV2Fragment extends PageStatusFragment<j> implements f {

    /* renamed from: p  reason: collision with root package name */
    public static final a f56166p = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Trailer f56167a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public long f56168b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f56169c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f56170d;

    /* renamed from: e  reason: collision with root package name */
    private long f56171e;

    /* renamed from: f  reason: collision with root package name */
    private long f56172f;

    /* renamed from: g  reason: collision with root package name */
    private PlayError f56173g;

    /* renamed from: h  reason: collision with root package name */
    private View f56174h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public g f56175i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f56176j = LazyKt.b(new en.b());

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f56177k = new en.c(this);

    /* renamed from: l  reason: collision with root package name */
    private String[] f56178l = {".", "..", "..."};

    /* renamed from: m  reason: collision with root package name */
    private int f56179m;

    /* renamed from: n  reason: collision with root package name */
    private final Runnable f56180n = new d(this);

    /* renamed from: o  reason: collision with root package name */
    private final androidx.activity.result.b f56181o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private long f56182a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MusicTrailerV2Fragment f56183b;

        b(MusicTrailerV2Fragment musicTrailerV2Fragment) {
            this.f56183b = musicTrailerV2Fragment;
        }

        public void onClick(View view) {
            if (this.f56183b.f56170d == 10) {
                long currentTimeMillis = System.currentTimeMillis();
                long j11 = this.f56182a;
                if (j11 == 0 || currentTimeMillis - j11 > 500) {
                    this.f56182a = currentTimeMillis;
                    return;
                }
                this.f56182a = 0;
                this.f56183b.H0();
                return;
            }
            this.f56183b.K0();
        }
    }

    /* compiled from: source */
    public static final class c implements v {

        /* renamed from: a  reason: collision with root package name */
        private long f56184a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MusicTrailerV2Fragment f56185b;

        c(MusicTrailerV2Fragment musicTrailerV2Fragment) {
            this.f56185b = musicTrailerV2Fragment;
        }

        public void a(SecondariesSeekBar secondariesSeekBar) {
            Group group;
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f56185b.f56169c = false;
            j jVar = (j) this.f56185b.getMViewBinding();
            if (!(jVar == null || (group = jVar.f50804b) == null)) {
                group.setVisibility(0);
            }
            g q02 = this.f56185b.f56175i;
            if (q02 != null) {
                q02.seekTo((this.f56184a * this.f56185b.f56168b) / ((long) 100));
            }
        }

        public void b(SecondariesSeekBar secondariesSeekBar, long j11, boolean z10) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            if (z10) {
                this.f56184a = j11;
            }
        }

        public void c(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f56185b.f56169c = true;
        }
    }

    public MusicTrailerV2Fragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new i(), new e());
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f56181o = registerForActivityResult;
    }

    private final int A0() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    /* access modifiers changed from: private */
    public static final void C0(MusicTrailerV2Fragment musicTrailerV2Fragment, View view) {
        musicTrailerV2Fragment.K0();
    }

    private final void D0() {
        SecondariesSeekBar secondariesSeekBar;
        j jVar = (j) getMViewBinding();
        if (jVar != null && (secondariesSeekBar = jVar.f50813k) != null) {
            secondariesSeekBar.setOnSeekBarChangeListener(new c(this));
        }
    }

    private final void E0() {
        x0().postDelayed(this.f56180n, 1000);
    }

    /* access modifiers changed from: private */
    public static final Handler F0() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    /* access modifiers changed from: private */
    public static final void G0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        TextView textView;
        int i11 = musicTrailerV2Fragment.f56179m;
        if (i11 >= 2) {
            musicTrailerV2Fragment.f56179m = 0;
        } else {
            musicTrailerV2Fragment.f56179m = i11 + 1;
        }
        j jVar = (j) musicTrailerV2Fragment.getMViewBinding();
        if (!(jVar == null || (textView = jVar.f50810h) == null)) {
            String string = Utils.a().getString(R$string.play_loading);
            String str = musicTrailerV2Fragment.f56178l[musicTrailerV2Fragment.f56179m];
            textView.setText(string + str);
        }
        musicTrailerV2Fragment.E0();
    }

    /* access modifiers changed from: private */
    public final void H0() {
        this.f56170d = 20;
        g gVar = this.f56175i;
        if (gVar != null) {
            gVar.pause();
        }
    }

    private final void I0(boolean z10) {
        this.f56170d = 10;
        S0(z10);
    }

    static /* synthetic */ void J0(MusicTrailerV2Fragment musicTrailerV2Fragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        musicTrailerV2Fragment.I0(z10);
    }

    /* access modifiers changed from: private */
    public final void K0() {
        PreVideoAddress videoAddress;
        String url;
        int i11 = this.f56170d;
        if (i11 != -1) {
            String str = null;
            if (i11 != 0) {
                if (i11 == 10) {
                    H0();
                    return;
                } else if (i11 == 20 || i11 == 22) {
                    J0(this, false, 1, (Object) null);
                    return;
                } else if (i11 != 30) {
                    return;
                }
            }
            g gVar = this.f56175i;
            if (gVar != null) {
                Trailer trailer = this.f56167a;
                if (!(trailer == null || (videoAddress = trailer.getVideoAddress()) == null || (url = videoAddress.getUrl()) == null)) {
                    Trailer trailer2 = this.f56167a;
                    if (trailer2 != null) {
                        str = trailer2.getSubjectId();
                    }
                    gVar.setDataSource(new ao.e(str, url, 0, (PlayMimeType) null, y0(), 12, (DefaultConstructorMarker) null));
                }
                gVar.prepare();
            }
            I0(false);
            return;
        }
        L0();
    }

    private final void L0() {
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> reloadVideo() --> video error，reload~~", false, 2, (Object) null);
        this.f56171e = 0;
        g gVar = this.f56175i;
        if (gVar != null) {
            gVar.stop();
            gVar.reset();
            gVar.prepare();
        }
        g gVar2 = this.f56175i;
        if (gVar2 != null) {
            gVar2.seekTo(this.f56172f);
        }
        T0(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void M0(Boolean bool) {
        Intrinsics.h(bool, "granted");
        if (bool.booleanValue()) {
            a.C0299a.g(lg.a.f27369a, "User allow the permission.", false, 2, (Object) null);
        } else {
            a.C0299a.g(lg.a.f27369a, "User deny the permission.", false, 2, (Object) null);
        }
    }

    private final void N0(int i11) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        Group group;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        View view;
        ViewStub viewStub;
        if (this.f56174h == null) {
            j jVar = (j) getMViewBinding();
            if (jVar == null || (viewStub = jVar.f50815m) == null) {
                view = null;
            } else {
                view = viewStub.inflate();
            }
            this.f56174h = view;
        }
        if (i11 == 1) {
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_timeout), "getString(...)");
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_timeout_reload), "getString(...)");
            this.f56170d = -1;
        } else {
            Intrinsics.g(Utils.a().getString(R$string.downloading_play_load_failed), "getString(...)");
            Intrinsics.g(Utils.a().getString(R$string.turn_on_network), "getString(...)");
            this.f56170d = 22;
        }
        g gVar = this.f56175i;
        if (gVar != null) {
            gVar.pause();
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (shapeableImageView2 = jVar2.f50806d) == null)) {
            jg.c.k(shapeableImageView2);
        }
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (shapeableImageView = jVar3.f50807e) == null)) {
            jg.c.g(shapeableImageView);
        }
        j jVar4 = (j) getMViewBinding();
        if (!(jVar4 == null || (group = jVar4.f50804b) == null)) {
            jg.c.g(group);
        }
        View view2 = this.f56174h;
        if (view2 != null) {
            jg.c.k(view2);
        }
        View view3 = this.f56174h;
        if (view3 != null) {
            view3.setTag(Integer.valueOf(i11));
        }
        j jVar5 = (j) getMViewBinding();
        if (!(jVar5 == null || (appCompatImageView2 = jVar5.f50812j) == null)) {
            appCompatImageView2.setImageResource(R$drawable.post_icon_play);
        }
        j jVar6 = (j) getMViewBinding();
        if (jVar6 != null && (appCompatImageView = jVar6.f50812j) != null) {
            appCompatImageView.setKeepScreenOn(false);
        }
    }

    private final void O0(long j11) {
        x0().removeCallbacks(this.f56177k);
        x0().postDelayed(this.f56177k, j11);
    }

    /* access modifiers changed from: private */
    public static final void P0(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        musicTrailerV2Fragment.N0(0);
    }

    private final void Q0() {
        long j11;
        String str;
        ShapeableImageView shapeableImageView;
        String str2;
        Cover cover;
        Cover cover2;
        String thumbnail;
        TextView textView;
        PreVideoAddress videoAddress;
        Integer duration;
        SecondariesSeekBar secondariesSeekBar;
        if (isAdded() && getActivity() != null) {
            j jVar = (j) getMViewBinding();
            if (!(jVar == null || (secondariesSeekBar = jVar.f50813k) == null)) {
                secondariesSeekBar.setMax(100);
            }
            Trailer trailer = this.f56167a;
            if (trailer == null || (videoAddress = trailer.getVideoAddress()) == null || (duration = videoAddress.getDuration()) == null) {
                j11 = 0;
            } else {
                j11 = (long) (duration.intValue() * 1000);
            }
            this.f56168b = j11;
            if (j11 > 0) {
                String str3 = "00:00/" + n.d(j11);
                j jVar2 = (j) getMViewBinding();
                if (!(jVar2 == null || (textView = jVar2.f50814l) == null)) {
                    textView.setText(str3);
                }
            }
            Trailer trailer2 = this.f56167a;
            if (trailer2 == null || (cover2 = trailer2.getCover()) == null || (thumbnail = cover2.getThumbnail()) == null) {
                str = "";
            } else {
                str = thumbnail;
            }
            com.transsion.base.image.blurhash.e.d(com.transsion.base.image.blurhash.e.f52292a, str, 0, 0, new en.a(this), 6, (Object) null);
            j jVar3 = (j) getMViewBinding();
            if (jVar3 != null && (shapeableImageView = jVar3.f50807e) != null) {
                shapeableImageView.setVisibility(0);
                RequestManager with = Glide.with(requireContext());
                f.a aVar = ej.f.f61182a;
                Trailer trailer3 = this.f56167a;
                if (trailer3 == null || (cover = trailer3.getCover()) == null || (str2 = cover.getUrl()) == null) {
                    str2 = "";
                }
                with.load(f.a.e(aVar, str2, com.transsion.core.utils.e.f(), false, false, 12, (Object) null)).into((ImageView) shapeableImageView);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(MusicTrailerV2Fragment musicTrailerV2Fragment, BitmapDrawable bitmapDrawable) {
        ShapeableImageView shapeableImageView;
        Intrinsics.h(bitmapDrawable, "it");
        j jVar = (j) musicTrailerV2Fragment.getMViewBinding();
        if (!(jVar == null || (shapeableImageView = jVar.f50806d) == null)) {
            shapeableImageView.setImageDrawable(bitmapDrawable);
        }
        return Unit.f74408a;
    }

    private final void S0(boolean z10) {
        AppCompatImageView appCompatImageView;
        Group group;
        AppCompatImageView appCompatImageView2;
        Group group2;
        g gVar;
        this.f56170d = 10;
        this.f56173g = null;
        if (z10 && (gVar = this.f56175i) != null) {
            gVar.play();
        }
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (group2 = jVar.f50804b) == null)) {
            jg.c.k(group2);
        }
        View view = this.f56174h;
        if (view != null) {
            jg.c.g(view);
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (appCompatImageView2 = jVar2.f50808f) == null)) {
            jg.c.g(appCompatImageView2);
        }
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (group = jVar3.f50805c) == null)) {
            jg.c.k(group);
        }
        j jVar4 = (j) getMViewBinding();
        if (!(jVar4 == null || (appCompatImageView = jVar4.f50812j) == null)) {
            appCompatImageView.setImageResource(R$drawable.post_icon_pause);
        }
        x0().removeCallbacks(this.f56177k);
        Q0();
    }

    static /* synthetic */ void T0(MusicTrailerV2Fragment musicTrailerV2Fragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        musicTrailerV2Fragment.S0(z10);
    }

    private final Intent w0(String str) {
        String str2;
        Integer num;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/movie/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("id");
        sb2.append(UrlUtils.EQUAL_MARK);
        Trailer trailer = this.f56167a;
        if (trailer != null) {
            str2 = trailer.getSubjectId();
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("subject_type");
        sb2.append(UrlUtils.EQUAL_MARK);
        Trailer trailer2 = this.f56167a;
        if (trailer2 != null) {
            num = Integer.valueOf(trailer2.getSubjectType());
        } else {
            num = null;
        }
        sb2.append(num);
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(str);
        if (iPushProvider == null) {
            return null;
        }
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        if (a12 == null) {
            return null;
        }
        a12.addFlags(603979776);
        a12.setData(Uri.parse(sb2.toString()));
        return a12;
    }

    private final Handler x0() {
        return (Handler) this.f56176j.getValue();
    }

    private final MediaItem y0() {
        String str;
        String str2;
        PreVideoAddress videoAddress;
        Cover cover;
        Trailer trailer = this.f56167a;
        String str3 = null;
        if (trailer != null) {
            str = trailer.getMusicName();
        } else {
            str = null;
        }
        Trailer trailer2 = this.f56167a;
        if (trailer2 == null || (cover = trailer2.getCover()) == null) {
            str2 = null;
        } else {
            str2 = cover.getUrl();
        }
        Trailer trailer3 = this.f56167a;
        if (!(trailer3 == null || (videoAddress = trailer3.getVideoAddress()) == null)) {
            str3 = videoAddress.getUrl();
        }
        return new MediaItem(str, "", str2, (Long) null, (Long) null, (String) null, z0(), w0("media_music_float_notification"), (String) null, str3, Boolean.TRUE, (String) null, (Boolean) null, (String) null, 14648, (DefaultConstructorMarker) null);
    }

    private final PendingIntent z0() {
        return PendingIntent.getActivity(Utils.a(), 0, w0("media_notification"), A0());
    }

    /* renamed from: B0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        g gVar;
        D0();
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            en.f fVar = new en.f(this);
            jVar.f50808f.setOnClickListener(fVar);
            jVar.f50812j.setOnClickListener(fVar);
            jVar.f50811i.setOnClickListener(new b(this));
            if (NetworkType.NETWORK_WIFI == m.f34545a.d() && (gVar = this.f56175i) != null && !gVar.isPlaying()) {
                K0();
            }
        }
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        String subjectId;
        v0();
        Trailer trailer = this.f56167a;
        if (trailer != null && (subjectId = trailer.getSubjectId()) != null) {
            l0 l0Var = l0.f2391a;
            g f11 = l0Var.f(subjectId);
            if (f11 == null) {
                f11 = l0Var.s();
            } else if (f11.isPlaying()) {
                S0(false);
            }
            f11.addPlayerListener(this);
            this.f56175i = f11;
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        Q0();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        SecondariesSeekBar secondariesSeekBar;
        f.a.d(this, j11, eVar);
        if (this.f56171e < j11 && this.f56168b > 0) {
            this.f56171e = j11;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(0, Integer.valueOf((int) ((j11 * ((long) 100)) / this.f56168b)));
            j jVar = (j) getMViewBinding();
            if (jVar != null && (secondariesSeekBar = jVar.f50813k) != null) {
                secondariesSeekBar.setSecondariesProgress(linkedHashMap);
            }
        }
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onCompletion()", false, 2, (Object) null);
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            this.f56172f = 0;
            this.f56170d = 30;
            AppCompatImageView appCompatImageView = jVar.f50808f;
            Intrinsics.g(appCompatImageView, "ivPlay");
            jg.c.k(appCompatImageView);
            jVar.f50812j.setImageResource(R$drawable.post_icon_play);
            Group group = jVar.f50805c;
            Intrinsics.g(group, "groupProgress");
            jg.c.g(group);
            ShapeableImageView shapeableImageView = jVar.f50807e;
            Intrinsics.g(shapeableImageView, "ivMovieCover");
            jg.c.k(shapeableImageView);
            ShapeableImageView shapeableImageView2 = jVar.f50806d;
            Intrinsics.g(shapeableImageView2, "ivMovieBlurCover");
            jg.c.k(shapeableImageView2);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        g gVar = this.f56175i;
        if (gVar != null) {
            gVar.removePlayerListener(this);
        }
    }

    public void onDisconnected() {
        g gVar;
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onDisconnected()", false, 2, (Object) null);
        if (this.f56170d == 10 && (gVar = this.f56175i) != null && !gVar.isPlaying()) {
            O0(500);
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        Group group;
        f.a.i(this, eVar);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onLoadingBegin()", false, 2, (Object) null);
        if (m.f34545a.e()) {
            j jVar = (j) getMViewBinding();
            if (!(jVar == null || (group = jVar.f50804b) == null)) {
                jg.c.k(group);
            }
            x0().post(this.f56180n);
            View view = this.f56174h;
            if (view != null) {
                jg.c.g(view);
                return;
            }
            return;
        }
        O0(1000);
    }

    public void onLoadingEnd(ao.e eVar) {
        Group group;
        f.a.k(this, eVar);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onLoadingEnd()", false, 2, (Object) null);
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (group = jVar.f50804b) == null)) {
            jg.c.g(group);
        }
        View view = this.f56174h;
        if (view != null) {
            jg.c.g(view);
        }
        x0().removeCallbacks(this.f56180n);
        x0().removeCallbacks(this.f56177k);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        a.C0299a aVar = lg.a.f27369a;
        Integer errorCode = playError.getErrorCode();
        a.C0299a.g(aVar, "MusicTrailerV2Fragment --> onPlayError() --> errorInfo.errorCode = " + errorCode, false, 2, (Object) null);
        Integer errorCode2 = playError.getErrorCode();
        if (errorCode2 != null && errorCode2.intValue() == 537067524) {
            if (m.f34545a.e()) {
                N0(1);
            } else {
                O0(500);
            }
        }
        this.f56173g = playError;
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
        g gVar = this.f56175i;
        if (gVar != null) {
            gVar.play();
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        SecondariesSeekBar secondariesSeekBar;
        TextView textView;
        g gVar;
        Group group;
        f.a.y(this, j11, eVar);
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (group = jVar.f50804b) == null)) {
            group.setVisibility(8);
        }
        if (!this.f56169c) {
            this.f56172f = j11;
            if (this.f56168b <= 0 && (gVar = this.f56175i) != null) {
                this.f56168b = gVar.getDuration();
            }
            String str = n.d(j11) + "/" + n.d(this.f56168b);
            j jVar2 = (j) getMViewBinding();
            if (!(jVar2 == null || (textView = jVar2.f50814l) == null)) {
                textView.setText(str);
            }
            j jVar3 = (j) getMViewBinding();
            if (jVar3 != null && (secondariesSeekBar = jVar3.f50813k) != null) {
                secondariesSeekBar.setProgress((j11 * ((long) 100)) / this.f56168b);
            }
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onRenderFirstFrame()", false, 2, (Object) null);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onStop() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        super.onStop();
        Activity b11 = com.blankj.utilcode.util.a.b();
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.g(aVar, "zxb_lob --> topActivity = " + b11, false, 2, (Object) null);
        if (b11 != null) {
            String simpleName = b11.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            if (StringsKt.c0(simpleName, "LocalVideoDetailActivity", false, 2, (Object) null)) {
                this.f56170d = 0;
                j jVar = (j) getMViewBinding();
                if (!(jVar == null || (appCompatImageView2 = jVar.f50812j) == null)) {
                    appCompatImageView2.setImageResource(R$drawable.post_icon_play);
                }
                j jVar2 = (j) getMViewBinding();
                if (jVar2 != null && (appCompatImageView = jVar2.f50812j) != null) {
                    appCompatImageView.setKeepScreenOn(false);
                }
            }
        }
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

    public void onVideoPause(ao.e eVar) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        f.a.F(this, eVar);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onVideoPause()", false, 2, (Object) null);
        this.f56170d = 20;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (appCompatImageView2 = jVar.f50812j) == null)) {
            appCompatImageView2.setImageResource(R$drawable.post_icon_play);
        }
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null && (appCompatImageView = jVar2.f50812j) != null) {
            appCompatImageView.setKeepScreenOn(false);
        }
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> onVideoStart()", false, 2, (Object) null);
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            Group group = jVar.f50804b;
            Intrinsics.g(group, "groupLoading");
            jg.c.g(group);
            jVar.f50812j.setImageResource(R$drawable.post_icon_pause);
            jVar.f50812j.setKeepScreenOn(true);
            S0(false);
        }
    }

    public void receiveArguments() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("trailer");
        } else {
            serializable = null;
        }
        Trailer trailer = (Trailer) serializable;
        this.f56167a = trailer;
        com.transsion.player.mediasession.i iVar = com.transsion.player.mediasession.i.f57297a;
        iVar.a("MusicTrailerV2Fragment --> receiveArguments() --> trailer = " + trailer);
    }

    public void retryLoadData() {
        int i11;
        a.C0299a.g(lg.a.f27369a, "MusicTrailerV2Fragment --> retryLoadData()", false, 2, (Object) null);
        Q0();
        View view = this.f56174h;
        if (view != null && view.getVisibility() == 0 && (i11 = this.f56170d) != 20 && i11 != 21) {
            T0(this, false, 1, (Object) null);
        }
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void initViewModel() {
    }

    public final void v0() {
    }
}
