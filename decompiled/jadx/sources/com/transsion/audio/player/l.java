package com.transsion.audio.player;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import ao.e;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.UrlSource;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.d;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import java.io.File;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class l implements g {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f52222a = "OrAudioPlayer";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public AliPlayer f52223b;

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.player.orplayer.c f52224c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public f f52225d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f52226e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f52227f;

    /* compiled from: source */
    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f52228a;

        a(l lVar) {
            this.f52228a = lVar;
        }

        public boolean isMute() {
            AliPlayer l11 = this.f52228a.f52223b;
            if (l11 != null) {
                return l11.isMute();
            }
            return false;
        }

        public void pause() {
            AliPlayer l11 = this.f52228a.f52223b;
            if (l11 != null) {
                l11.pause();
            }
        }

        public void play() {
            AliPlayer l11 = this.f52228a.f52223b;
            if (l11 != null) {
                l11.start();
            }
        }

        public void setVolume(float f11) {
            AliPlayer l11 = this.f52228a.f52223b;
            if (l11 != null) {
                l11.setVolume(f11);
            }
        }
    }

    /* compiled from: source */
    public static final class b implements IPlayer.OnLoadingStatusListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f52229a;

        b(l lVar) {
            this.f52229a = lVar;
        }

        public void onLoadingBegin() {
            a.C0299a.f(lg.a.f27369a, this.f52229a.f52222a, "onLoadingBegin--->", false, 4, (Object) null);
            f m11 = this.f52229a.f52225d;
            if (m11 != null) {
                f.a.j(m11, (e) null, 1, (Object) null);
            }
        }

        public void onLoadingEnd() {
            a.C0299a.f(lg.a.f27369a, this.f52229a.f52222a, "onLoadingEnd----->", false, 4, (Object) null);
            f m11 = this.f52229a.f52225d;
            if (m11 != null) {
                f.a.l(m11, (e) null, 1, (Object) null);
            }
        }

        public void onLoadingProgress(int i11, float f11) {
            a.C0299a aVar = lg.a.f27369a;
            String n11 = this.f52229a.f52222a;
            a.C0299a.f(aVar, n11, "onLoadingProgress percent:" + i11 + ",netSpeed:" + f11, false, 4, (Object) null);
            f m11 = this.f52229a.f52225d;
            if (m11 != null) {
                f.a.n(m11, i11, f11, (e) null, 4, (Object) null);
            }
        }
    }

    public l(Context context) {
        o(context);
    }

    private final void A() {
        String str;
        if (bo.b.f50376a.c()) {
            CacheConfig cacheConfig = new CacheConfig();
            cacheConfig.mEnable = true;
            cacheConfig.mMaxDurationS = 1200;
            File externalCacheDir = Utils.a().getExternalCacheDir();
            if (externalCacheDir != null) {
                str = externalCacheDir.getAbsolutePath();
            } else {
                str = null;
            }
            String str2 = File.separator;
            cacheConfig.mDir = str + str2 + "video_cache";
            cacheConfig.mMaxSizeMB = 50;
            AliPlayer aliPlayer = this.f52223b;
            if (aliPlayer != null) {
                aliPlayer.setCacheConfig(cacheConfig);
            }
        }
    }

    private final void o(Context context) {
        if (this.f52223b == null) {
            AliPlayer createAliPlayer = AliPlayerFactory.createAliPlayer(context);
            createAliPlayer.setTraceId(ih.b.f2362a.h());
            this.f52223b = createAliPlayer;
            p();
            A();
            r();
        }
    }

    private final void p() {
        this.f52224c = new com.transsion.player.orplayer.c(new a(this), new c(this));
    }

    /* access modifiers changed from: private */
    public static final Unit q(l lVar, boolean z10) {
        f fVar = lVar.f52225d;
        if (fVar != null) {
            fVar.onFocusChange(z10);
        }
        return Unit.f74408a;
    }

    private final void r() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setOnCompletionListener(new d());
        }
        AliPlayer aliPlayer2 = this.f52223b;
        if (aliPlayer2 != null) {
            aliPlayer2.setOnErrorListener(new e(this));
        }
        AliPlayer aliPlayer3 = this.f52223b;
        if (aliPlayer3 != null) {
            aliPlayer3.setOnPreparedListener(new f(this));
        }
        AliPlayer aliPlayer4 = this.f52223b;
        if (aliPlayer4 != null) {
            aliPlayer4.setOnVideoSizeChangedListener(new g(this));
        }
        AliPlayer aliPlayer5 = this.f52223b;
        if (aliPlayer5 != null) {
            aliPlayer5.setOnRenderingStartListener(new h(this));
        }
        AliPlayer aliPlayer6 = this.f52223b;
        if (aliPlayer6 != null) {
            aliPlayer6.setOnInfoListener(new i(this));
        }
        AliPlayer aliPlayer7 = this.f52223b;
        if (aliPlayer7 != null) {
            aliPlayer7.setOnLoadingStatusListener(new b(this));
        }
        AliPlayer aliPlayer8 = this.f52223b;
        if (aliPlayer8 != null) {
            aliPlayer8.setOnSeekCompleteListener(new j());
        }
        AliPlayer aliPlayer9 = this.f52223b;
        if (aliPlayer9 != null) {
            aliPlayer9.setOnTrackChangedListener(new c());
        }
        AliPlayer aliPlayer10 = this.f52223b;
        if (aliPlayer10 != null) {
            aliPlayer10.setOnStateChangedListener(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t(l lVar, ErrorInfo errorInfo) {
        a.C0299a aVar = lg.a.f27369a;
        String str = lVar.f52222a;
        ErrorCode code = errorInfo.getCode();
        String msg = errorInfo.getMsg();
        a.C0299a.f(aVar, str, "onError code:" + code + ",msg:" + msg, false, 4, (Object) null);
        PlayError playError = new PlayError(Integer.valueOf(errorInfo.getCode().getValue()), errorInfo.getMsg());
        f fVar = lVar.f52225d;
        if (fVar != null) {
            f.a.r(fVar, playError, (e) null, 2, (Object) null);
        }
        if (errorInfo.getCode() == ErrorCode.ERROR_DECODE_AUDIO) {
            lVar.prepare();
            lVar.play();
        }
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar) {
        f fVar = lVar.f52225d;
        if (fVar != null) {
            f.a.x(fVar, (e) null, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, int i11, int i12) {
        f fVar = lVar.f52225d;
        if (fVar != null) {
            fVar.onVideoSizeChanged(i11, i12);
        }
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar) {
        f fVar = lVar.f52225d;
        if (fVar != null) {
            fVar.onRenderFirstFrame();
        }
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, InfoBean infoBean) {
        if (infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            f fVar = lVar.f52225d;
            if (fVar != null) {
                f.a.z(fVar, extraValue, (e) null, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void z(l lVar, int i11) {
        boolean z10;
        f fVar;
        a.C0299a.f(lg.a.f27369a, lVar.f52222a, "setOnStateChangedListener status:" + i11, false, 4, (Object) null);
        boolean z11 = false;
        if (i11 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        lVar.f52226e = z10;
        f fVar2 = lVar.f52225d;
        if (fVar2 != null) {
            fVar2.onIsPlayingChanged(z10);
        }
        if (i11 == 6) {
            z11 = true;
        }
        lVar.f52227f = z11;
        com.transsion.player.orplayer.c cVar = lVar.f52224c;
        if (cVar != null) {
            cVar.f(lVar.f52226e);
        }
        if (i11 == 3) {
            f fVar3 = lVar.f52225d;
            if (fVar3 != null) {
                f.a.J(fVar3, (e) null, 1, (Object) null);
            }
        } else if (i11 == 4 || i11 == 5) {
            f fVar4 = lVar.f52225d;
            if (fVar4 != null) {
                f.a.G(fVar4, (e) null, 1, (Object) null);
            }
        } else if (i11 == 6 && (fVar = lVar.f52225d) != null) {
            f.a.f(fVar, (e) null, 1, (Object) null);
        }
    }

    public boolean addDataSource(e eVar) {
        return g.b.a(this, eVar);
    }

    public void addPlayerListener(f fVar) {
        g.b.b(this, fVar);
    }

    public void changeTrackSelection(mo.d dVar, int i11) {
        g.b.c(this, dVar, i11);
    }

    public void clearScreen() {
        g.b.d(this);
    }

    public void clearSurfaceOnly() {
        g.b.e(this);
    }

    public e currentMediaSource() {
        return g.b.f(this);
    }

    public void enableHardwareDecoder(boolean z10) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.enableHardwareDecoder(z10);
        }
    }

    public Pair getBitrate() {
        return new Pair(0, 0);
    }

    public long getCurrentPosition() {
        return g.b.g(this);
    }

    public mo.c getCurrentTracks() {
        return g.b.h(this);
    }

    public mo.b getCurrentVideoFormat() {
        return g.b.i(this);
    }

    public Object getDownloadBitrate() {
        return g.b.j(this);
    }

    public long getDuration() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            return aliPlayer.getDuration();
        }
        return 0;
    }

    public int getVideoHeight() {
        return g.b.k(this);
    }

    public int getVideoWidth() {
        return g.b.l(this);
    }

    public Float getVolume() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            return Float.valueOf(aliPlayer.getVolume());
        }
        return null;
    }

    public boolean isComplete() {
        return this.f52227f;
    }

    public boolean isLoading() {
        return g.b.m(this);
    }

    public boolean isMute() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            return aliPlayer.isMute();
        }
        return false;
    }

    public boolean isPlaying() {
        return this.f52226e;
    }

    public boolean isPrepared() {
        return g.b.n(this);
    }

    public void pause() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.pause();
        }
        com.transsion.player.orplayer.c cVar = this.f52224c;
        if (cVar != null) {
            cVar.g(true);
        }
        com.transsion.player.orplayer.c cVar2 = this.f52224c;
        if (cVar2 != null) {
            cVar2.b();
        }
    }

    public void play() {
        com.transsion.player.orplayer.c cVar;
        f fVar = this.f52225d;
        if (fVar != null) {
            fVar.initPlayer();
        }
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.start();
        }
        com.transsion.player.orplayer.c cVar2 = this.f52224c;
        if (cVar2 != null) {
            cVar2.g(false);
        }
        if (!isMute() && (cVar = this.f52224c) != null) {
            cVar.e();
        }
    }

    public void prepare() {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.prepare();
        }
    }

    public void release(String str) {
        g.b.o(this, str);
    }

    public boolean removeDataSource(e eVar) {
        return g.b.p(this, eVar);
    }

    public void removePlayerListener(f fVar) {
        g.b.q(this, fVar);
    }

    public boolean requestForce() {
        return g.b.r(this);
    }

    public void reset() {
        f fVar = this.f52225d;
        if (fVar != null) {
            fVar.onPlayerReset();
        }
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.reset();
        }
        com.transsion.player.orplayer.c cVar = this.f52224c;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void seekTo(String str, long j11) {
        g.b.s(this, str, j11);
    }

    public void setAutoPlay(boolean z10) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setAutoPlay(z10);
        }
    }

    public void setDataSource(e eVar) {
        Intrinsics.h(eVar, "mediaSource");
        UrlSource urlSource = new UrlSource();
        urlSource.setUri(eVar.k());
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setDataSource(urlSource);
        }
    }

    public void setLooping(boolean z10) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setLoop(z10);
        }
    }

    public void setMute(boolean z10) {
        g.b.v(this, z10);
    }

    public void setPlayerConfig(bo.d dVar) {
        g.b.w(this, dVar);
    }

    public void setPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f52225d = fVar;
    }

    public void setScaleMode(ScaleMode scaleMode) {
        g.b.x(this, scaleMode);
    }

    public void setSpeed(float f11) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f11);
        }
    }

    public void setVolume(float f11) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setVolume(f11);
        }
    }

    public void stop() {
        com.transsion.player.orplayer.c cVar;
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.stop();
        }
        com.transsion.player.orplayer.c cVar2 = this.f52224c;
        if (cVar2 != null) {
            cVar2.g(true);
        }
        if (!isMute() && (cVar = this.f52224c) != null) {
            cVar.b();
        }
    }

    public void release() {
        f fVar = this.f52225d;
        if (fVar != null) {
            f.a.u(fVar, (e) null, 1, (Object) null);
        }
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.release();
        }
        this.f52223b = null;
        com.transsion.player.orplayer.c cVar = this.f52224c;
        if (cVar != null) {
            cVar.b();
        }
        this.f52224c = null;
    }

    public void seekTo(long j11) {
        AliPlayer aliPlayer = this.f52223b;
        if (aliPlayer != null) {
            aliPlayer.setMaxAccurateSeekDelta(150000);
        }
        AliPlayer aliPlayer2 = this.f52223b;
        if (aliPlayer2 != null) {
            aliPlayer2.seekTo(j11, IPlayer.SeekMode.Accurate);
        }
    }

    /* access modifiers changed from: private */
    public static final void s() {
    }

    /* access modifiers changed from: private */
    public static final void y() {
    }

    /* compiled from: source */
    public static final class c implements IPlayer.OnTrackChangedListener {
        c() {
        }

        public void onChangedSuccess(TrackInfo trackInfo) {
        }

        public void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {
        }
    }

    public void setSurfaceView(SurfaceView surfaceView) {
    }

    public void setTextureView(TextureView textureView) {
    }

    public void setVipResolution(boolean z10, int i11) {
    }
}
