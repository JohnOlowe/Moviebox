/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer$OnCompletionListener;
import com.aliyun.player.IPlayer$OnErrorListener;
import com.aliyun.player.IPlayer$OnInfoListener;
import com.aliyun.player.IPlayer$OnLoadingStatusListener;
import com.aliyun.player.IPlayer$OnPreparedListener;
import com.aliyun.player.IPlayer$OnRenderingStartListener;
import com.aliyun.player.IPlayer$OnSeekCompleteListener;
import com.aliyun.player.IPlayer$OnStateChangedListener;
import com.aliyun.player.IPlayer$OnTrackChangedListener;
import com.aliyun.player.IPlayer$OnVideoSizeChangedListener;
import com.aliyun.player.IPlayer$SeekMode;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.source.UrlSource;
import com.blankj.utilcode.util.Utils;
import com.transsion.audio.player.c;
import com.transsion.audio.player.d;
import com.transsion.audio.player.e;
import com.transsion.audio.player.f;
import com.transsion.audio.player.g;
import com.transsion.audio.player.h;
import com.transsion.audio.player.i;
import com.transsion.audio.player.j;
import com.transsion.audio.player.k;
import com.transsion.audio.player.l$a;
import com.transsion.audio.player.l$b;
import com.transsion.audio.player.l$c;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g$b;
import java.io.File;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import mo.b;

public final class l
implements com.transsion.player.orplayer.g {
    private final String a;
    private AliPlayer b;
    private com.transsion.player.orplayer.c c;
    private com.transsion.player.orplayer.f d;
    private boolean e;
    private boolean f;

    public l(Context context) {
        this.a = "OrAudioPlayer";
        this.o(context);
    }

    private final void A() {
        Object object = bo.b.a;
        boolean bl = ((bo.b)object).c();
        if (bl) {
            long l8;
            int n8;
            object = new CacheConfig();
            ((CacheConfig)object).mEnable = n8 = 1;
            ((CacheConfig)object).mMaxDurationS = l8 = 1200L;
            Object object2 = ((Context)Utils.a()).getExternalCacheDir();
            if (object2 != null) {
                object2 = ((File)object2).getAbsolutePath();
            } else {
                n8 = 0;
                object2 = null;
            }
            String string2 = File.separator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(string2);
            stringBuilder.append("video_cache");
            ((CacheConfig)object).mDir = object2 = stringBuilder.toString();
            ((CacheConfig)object).mMaxSizeMB = n8 = 50;
            object2 = this.b;
            if (object2 != null) {
                object2.setCacheConfig((CacheConfig)object);
            }
        }
    }

    public static /* synthetic */ void c(l l8) {
        l.w(l8);
    }

    public static /* synthetic */ void d(l l8, int n8, int n9) {
        l.v(l8, n8, n9);
    }

    public static /* synthetic */ void e(l l8, int n8) {
        l.z(l8, n8);
    }

    public static /* synthetic */ Unit f(l l8, boolean bl) {
        return l.q(l8, bl);
    }

    public static /* synthetic */ void g() {
        l.s();
    }

    public static /* synthetic */ void h(l l8, ErrorInfo errorInfo) {
        l.t(l8, errorInfo);
    }

    public static /* synthetic */ void i(l l8, InfoBean infoBean) {
        l.x(l8, infoBean);
    }

    public static /* synthetic */ void j(l l8) {
        l.u(l8);
    }

    public static /* synthetic */ void k() {
        l.y();
    }

    public static final /* synthetic */ AliPlayer l(l l8) {
        return l8.b;
    }

    public static final /* synthetic */ com.transsion.player.orplayer.f m(l l8) {
        return l8.d;
    }

    public static final /* synthetic */ String n(l l8) {
        return l8.a;
    }

    private final void o(Context object) {
        Object object2 = this.b;
        if (object2 == null) {
            object = AliPlayerFactory.createAliPlayer((Context)object);
            object2 = ih.b.a.h();
            object.setTraceId((String)object2);
            this.b = object;
            this.p();
            this.A();
            this.r();
        }
    }

    private final void p() {
        com.transsion.player.orplayer.c c9;
        l$a l$a = new l$a(this);
        c c10 = new c(this);
        this.c = c9 = new com.transsion.player.orplayer.c(l$a, c10);
    }

    private static final Unit q(l object, boolean bl) {
        object = ((l)object).d;
        if (object != null) {
            object.onFocusChange(bl);
        }
        return Unit.a;
    }

    private final void r() {
        Object object;
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            object = new d();
            aliPlayer.setOnCompletionListener((IPlayer$OnCompletionListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new e(this);
            aliPlayer.setOnErrorListener((IPlayer$OnErrorListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new f(this);
            aliPlayer.setOnPreparedListener((IPlayer$OnPreparedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new g(this);
            aliPlayer.setOnVideoSizeChangedListener((IPlayer$OnVideoSizeChangedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new h(this);
            aliPlayer.setOnRenderingStartListener((IPlayer$OnRenderingStartListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new i(this);
            aliPlayer.setOnInfoListener((IPlayer$OnInfoListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new l$b(this);
            aliPlayer.setOnLoadingStatusListener((IPlayer$OnLoadingStatusListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new j();
            aliPlayer.setOnSeekCompleteListener((IPlayer$OnSeekCompleteListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new l$c();
            aliPlayer.setOnTrackChangedListener((IPlayer$OnTrackChangedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new k(this);
            aliPlayer.setOnStateChangedListener((IPlayer$OnStateChangedListener)object);
        }
    }

    private static final void s() {
    }

    private static final void t(l l8, ErrorInfo object) {
        Object object2 = lg.a.a;
        Object object3 = l8.a;
        Object object4 = object.getCode();
        String string2 = object.getMsg();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onError code:");
        stringBuilder.append(object4);
        stringBuilder.append(",msg:");
        stringBuilder.append(string2);
        object4 = stringBuilder.toString();
        int n8 = 4;
        string2 = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n8, null);
        int n9 = object.getCode().getValue();
        object3 = n9;
        object4 = object.getMsg();
        object2 = new PlayError((Integer)object3, (String)object4);
        object3 = l8.d;
        if (object3 != null) {
            int n10 = 2;
            string2 = null;
            f$a.r((com.transsion.player.orplayer.f)object3, (PlayError)object2, null, n10, null);
        }
        if ((object = object.getCode()) == (object2 = ErrorCode.ERROR_DECODE_AUDIO)) {
            l8.prepare();
            l8.play();
        }
    }

    private static final void u(l object) {
        object = ((l)object).d;
        if (object != null) {
            int n8 = 1;
            f$a.x((com.transsion.player.orplayer.f)object, null, n8, null);
        }
    }

    private static final void v(l object, int n8, int n9) {
        object = ((l)object).d;
        if (object != null) {
            object.onVideoSizeChanged(n8, n9);
        }
    }

    private static final void w(l object) {
        object = ((l)object).d;
        if (object != null) {
            object.onRenderFirstFrame();
        }
    }

    private static final void x(l l8, InfoBean infoBean) {
        InfoCode infoCode;
        InfoCode infoCode2 = infoBean.getCode();
        if (infoCode2 == (infoCode = InfoCode.CurrentPosition)) {
            long l9 = infoBean.getExtraValue();
            com.transsion.player.orplayer.f f9 = l8.d;
            if (f9 != null) {
                int n8 = 2;
                f$a.z(f9, l9, null, n8, null);
            }
        }
    }

    private static final void y() {
    }

    private static final void z(l object, int n8) {
        Object object2 = lg.a.a;
        String string2 = ((l)object).a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("setOnStateChangedListener status:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        int bl = 4;
        int n9 = 0;
        a$a.f((a$a)object2, string2, (String)charSequence, false, bl, null);
        int n10 = 0;
        object2 = null;
        int n11 = 1;
        int n12 = 3;
        n9 = n8 == n12 ? n11 : 0;
        ((l)object).e = n9;
        com.transsion.player.orplayer.f f9 = ((l)object).d;
        if (f9 != null) {
            f9.onIsPlayingChanged(n9 != 0);
        }
        if (n8 == (n9 = 6)) {
            n10 = n11;
        }
        ((l)object).f = n10;
        object2 = ((l)object).c;
        if (object2 != null) {
            boolean bl2 = ((l)object).e;
            ((com.transsion.player.orplayer.c)object2).f(bl2);
        }
        n10 = 0;
        object2 = null;
        if (n8 != n12) {
            n12 = 4;
            if (n8 != n12 && n8 != (n12 = 5)) {
                if (n8 == n9 && (object = ((l)object).d) != null) {
                    f$a.f((com.transsion.player.orplayer.f)object, null, n11, null);
                }
            } else {
                object = ((l)object).d;
                if (object != null) {
                    f$a.G((com.transsion.player.orplayer.f)object, null, n11, null);
                }
            }
        } else {
            object = ((l)object).d;
            if (object != null) {
                f$a.J((com.transsion.player.orplayer.f)object, null, n11, null);
            }
        }
    }

    public boolean addDataSource(ao.e e9) {
        return g$b.a(this, e9);
    }

    public void addPlayerListener(com.transsion.player.orplayer.f f9) {
        g$b.b(this, f9);
    }

    public void changeTrackSelection(mo.d d9, int n8) {
        g$b.c(this, d9, n8);
    }

    public void clearScreen() {
        g$b.d(this);
    }

    public void clearSurfaceOnly() {
        g$b.e(this);
    }

    public ao.e currentMediaSource() {
        return g$b.f(this);
    }

    public void enableHardwareDecoder(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.enableHardwareDecoder(bl);
        }
    }

    public Pair getBitrate() {
        Integer n8 = 0;
        Pair pair = new Pair(n8, n8);
        return pair;
    }

    public long getCurrentPosition() {
        return g$b.g(this);
    }

    public mo.c getCurrentTracks() {
        return g$b.h(this);
    }

    public b getCurrentVideoFormat() {
        return g$b.i(this);
    }

    public Object getDownloadBitrate() {
        return g$b.j(this);
    }

    public long getDuration() {
        AliPlayer aliPlayer = this.b;
        long l8 = aliPlayer != null ? aliPlayer.getDuration() : 0L;
        return l8;
    }

    public int getVideoHeight() {
        return g$b.k(this);
    }

    public int getVideoWidth() {
        return g$b.l(this);
    }

    public Float getVolume() {
        Object object = this.b;
        if (object != null) {
            float f9 = object.getVolume();
            object = Float.valueOf(f9);
        } else {
            float f10 = 0.0f;
            object = null;
        }
        return object;
    }

    public boolean isComplete() {
        return this.f;
    }

    public boolean isLoading() {
        return g$b.m(this);
    }

    public boolean isMute() {
        boolean bl;
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            bl = aliPlayer.isMute();
        } else {
            bl = false;
            aliPlayer = null;
        }
        return bl;
    }

    public boolean isPlaying() {
        return this.e;
    }

    public boolean isPrepared() {
        return g$b.n(this);
    }

    public void pause() {
        Object object = this.b;
        if (object != null) {
            object.pause();
        }
        if ((object = this.c) != null) {
            boolean bl = true;
            ((com.transsion.player.orplayer.c)object).g(bl);
        }
        if ((object = this.c) != null) {
            ((com.transsion.player.orplayer.c)object).b();
        }
    }

    public void play() {
        boolean bl;
        Object object = this.d;
        if (object != null) {
            object.initPlayer();
        }
        if ((object = this.b) != null) {
            object.start();
        }
        if ((object = this.c) != null) {
            ((com.transsion.player.orplayer.c)object).g(false);
        }
        if (!(bl = this.isMute()) && (object = this.c) != null) {
            ((com.transsion.player.orplayer.c)object).e();
        }
    }

    public void prepare() {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.prepare();
        }
    }

    public void release() {
        Object object = this.d;
        if (object != null) {
            int n8 = 1;
            f$a.u((com.transsion.player.orplayer.f)object, null, n8, null);
        }
        if ((object = this.b) != null) {
            object.release();
        }
        this.b = null;
        object = this.c;
        if (object != null) {
            ((com.transsion.player.orplayer.c)object).b();
        }
        this.c = null;
    }

    public void release(String string2) {
        g$b.o(this, string2);
    }

    public boolean removeDataSource(ao.e e9) {
        return g$b.p(this, e9);
    }

    public void removePlayerListener(com.transsion.player.orplayer.f f9) {
        g$b.q(this, f9);
    }

    public boolean requestForce() {
        return g$b.r(this);
    }

    public void reset() {
        Object object = this.d;
        if (object != null) {
            object.onPlayerReset();
        }
        if ((object = this.b) != null) {
            object.reset();
        }
        if ((object = this.c) != null) {
            ((com.transsion.player.orplayer.c)object).b();
        }
    }

    public void seekTo(long l8) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            int n8 = 150000;
            aliPlayer.setMaxAccurateSeekDelta(n8);
        }
        if ((aliPlayer = this.b) != null) {
            IPlayer$SeekMode iPlayer$SeekMode = IPlayer$SeekMode.Accurate;
            aliPlayer.seekTo(l8, iPlayer$SeekMode);
        }
    }

    public void seekTo(String string2, long l8) {
        g$b.s(this, string2, l8);
    }

    public void setAutoPlay(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setAutoPlay(bl);
        }
    }

    public void setDataSource(ao.e object) {
        Intrinsics.h(object, "mediaSource");
        UrlSource urlSource = new UrlSource();
        object = ((ao.e)object).k();
        urlSource.setUri((String)object);
        object = this.b;
        if (object != null) {
            object.setDataSource(urlSource);
        }
    }

    public void setLooping(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setLoop(bl);
        }
    }

    public void setMute(boolean bl) {
        g$b.v(this, bl);
    }

    public void setPlayerConfig(bo.d d9) {
        g$b.w(this, d9);
    }

    public void setPlayerListener(com.transsion.player.orplayer.f f9) {
        Intrinsics.h(f9, "listener");
        this.d = f9;
    }

    public void setScaleMode(ScaleMode scaleMode) {
        g$b.x(this, scaleMode);
    }

    public void setSpeed(float f9) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f9);
        }
    }

    public void setSurfaceView(SurfaceView surfaceView) {
    }

    public void setTextureView(TextureView textureView) {
    }

    public void setVipResolution(boolean bl, int n8) {
    }

    public void setVolume(float f9) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setVolume(f9);
        }
    }

    public void stop() {
        boolean bl;
        Object object = this.b;
        if (object != null) {
            object.stop();
        }
        if ((object = this.c) != null) {
            boolean bl2 = true;
            ((com.transsion.player.orplayer.c)object).g(bl2);
        }
        if (!(bl = this.isMute()) && (object = this.c) != null) {
            ((com.transsion.player.orplayer.c)object).b();
        }
    }
}

