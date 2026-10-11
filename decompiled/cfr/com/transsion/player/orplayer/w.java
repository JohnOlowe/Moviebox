/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.SurfaceTexture;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.aliyun.player.AliPlayerGlobalSettings$OnGetUrlHashCallback;
import com.aliyun.player.IPlayer$OnErrorListener;
import com.aliyun.player.IPlayer$OnInfoListener;
import com.aliyun.player.IPlayer$OnLoadingStatusListener;
import com.aliyun.player.IPlayer$OnPreparedListener;
import com.aliyun.player.IPlayer$OnRenderingStartListener;
import com.aliyun.player.IPlayer$OnSeekCompleteListener;
import com.aliyun.player.IPlayer$OnStateChangedListener;
import com.aliyun.player.IPlayer$OnVideoSizeChangedListener;
import com.aliyun.player.IPlayer$Option;
import com.aliyun.player.IPlayer$ScaleMode;
import com.aliyun.player.IPlayer$SeekMode;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.UrlSource;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.c;
import com.transsion.player.orplayer.e;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$b;
import com.transsion.player.orplayer.h;
import com.transsion.player.orplayer.i;
import com.transsion.player.orplayer.j;
import com.transsion.player.orplayer.k;
import com.transsion.player.orplayer.l;
import com.transsion.player.orplayer.m;
import com.transsion.player.orplayer.n;
import com.transsion.player.orplayer.o;
import com.transsion.player.orplayer.p;
import com.transsion.player.orplayer.q;
import com.transsion.player.orplayer.r;
import com.transsion.player.orplayer.s;
import com.transsion.player.orplayer.t;
import com.transsion.player.orplayer.u;
import com.transsion.player.orplayer.v;
import com.transsion.player.orplayer.w$a;
import com.transsion.player.orplayer.w$b;
import com.transsion.player.orplayer.w$c;
import com.transsion.player.orplayer.w$d;
import com.transsion.player.orplayer.w$e;
import com.transsion.player.orplayer.w$f;
import com.transsion.player.orplayer.w$g;
import com.transsion.player.orplayer.w$h;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import mo.b;
import mo.d;
import oo.d$a;

public final class w
implements g {
    private static final w$b K;
    private long A;
    private long B;
    private boolean C;
    private final AtomicBoolean D;
    private Handler E;
    private TextureView F;
    private SurfaceView G;
    private Surface H;
    private final w$g I;
    private final w$h J;
    private final String a;
    private AliPlayer b;
    private c c;
    private f d;
    private e e;
    private String f;
    private ao.e g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private Double m;
    private CopyOnWriteArrayList n;
    private Context o;
    private long p;
    private int q;
    private int r;
    private long s;
    private final long t;
    private long u;
    private long v;
    private long w;
    private long x;
    private long y;
    private final CopyOnWriteArrayList z;

    static {
        w$b w$b;
        K = w$b = new w$b(null);
    }

    public w(Context object, bo.d d9) {
        boolean bl;
        boolean bl2;
        CopyOnWriteArrayList copyOnWriteArrayList;
        long l8;
        Intrinsics.h(object, "context");
        this.a = "ORPlayerImpl";
        this.f = "";
        Object object2 = new CopyOnWriteArrayList();
        this.n = object2;
        this.s = 50000L;
        this.t = 500L;
        this.w = l8 = (long)-1;
        this.x = l8;
        this.z = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.A = l8;
        boolean bl3 = false;
        super(false);
        this.D = object2;
        this.I = object2 = new w$g(this);
        this.J = object2 = new w$h(this);
        this.o = object;
        object = AliPlayerFactory.createAliPlayer((Context)object);
        if (d9 != null) {
            object2 = d9.o();
        } else {
            bl2 = false;
            object2 = null;
        }
        object.setTraceId((String)object2);
        bl2 = true;
        bl3 = d9 != null ? d9.e() : bl2;
        object.enableHardwareDecoder(bl3);
        this.b = object;
        if (d9 == null || (bl = d9.i())) {
            this.N();
        }
        object = d9 == null ? bo.b.a.a() : d9;
        this.setPlayerConfig((bo.d)object);
        if (d9 != null) {
            bl2 = d9.j();
        }
        this.P(bl2);
    }

    public static final /* synthetic */ AtomicBoolean A(w w8) {
        return w8.D;
    }

    public static final /* synthetic */ void B(w w8, Function0 function0) {
        w8.a0(function0);
    }

    public static final /* synthetic */ void C(w w8, Function0 function0) {
        w8.c0(function0);
    }

    public static final /* synthetic */ void D(w w8, boolean bl) {
        w8.i = bl;
    }

    public static final /* synthetic */ void E(w w8, Surface surface) {
        w8.H = surface;
    }

    private final void F() {
        Object object;
        Object object2 = this.G;
        if (object2 != null && (object2 = ((SurfaceView)object2).getHolder()) != null) {
            object = this.I;
            object2.removeCallback((SurfaceHolder.Callback)object);
        }
        object2 = null;
        this.G = null;
        object = this.F;
        if (object != null) {
            w$h w$h;
            TextureView.SurfaceTextureListener surfaceTextureListener = ((TextureView)object).getSurfaceTextureListener();
            if (surfaceTextureListener != (w$h = this.J)) {
                object = null;
            }
            if (object != null) {
                ((TextureView)object).setSurfaceTextureListener(null);
            }
        }
        this.F = null;
    }

    private static final Unit G(w w8) {
        w8.I();
        w8.F();
        return Unit.a;
    }

    private final void H(long l8) {
        long l9 = this.A;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            return;
        }
        long l13 = (l8 = RangesKt.g(l8, l9)) - (l9 = this.A);
        l12 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l12 > 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.z;
            w$c w$c = new w$c(l9, l8);
            copyOnWriteArrayList.add(w$c);
        }
        this.A = -1;
    }

    private final void I() {
        Object object = this.b;
        if (object != null) {
            object.setSurface(null);
        }
        if ((object = this.H) != null) {
            ((Surface)object).release();
        }
        this.H = null;
    }

    private final long K() {
        int n8 = RangesKt.f(this.q, 0);
        int n9 = this.r;
        int n10 = RangesKt.f(n9, 0);
        long l8 = (n8 += n10) > 0 ? (long)n8 : 800000L;
        return l8;
    }

    private final boolean L(PlayError object) {
        int n8;
        int n9;
        int n10;
        Integer n11 = ((PlayError)object).getErrorCode();
        boolean bl = false;
        Object object2 = null;
        if (!(n11 != null && (n10 = n11.intValue()) == (n9 = 537133057) || (object = ((PlayError)object).getErrorCode()) != null && (n8 = ((Integer)object).intValue()) == (n10 = 0x20040002))) {
            return false;
        }
        n8 = this.C ? 1 : 0;
        n10 = 1;
        if (n8 != 0) {
            object = oo.e.a;
            String string2 = this.a;
            ((oo.e)object).a(string2, "aliyun \u5df2\u7ecf\u5207\u8fc7\u8f6f\u89e3\uff0c\u8fd8\u662f\u51fa\u9519\u4e0d\u518d\u5904\u7406", n10 != 0);
            return false;
        }
        object = oo.e.a;
        object2 = this.a;
        Object object3 = "aliyun onError -- \u89e3\u7801\u5931\u8d25\uff0c\u5f3a\u5236\u5207\u5230\u8f6f\u89e3";
        ((oo.e)object).c((String)object2, (String)object3, n10 != 0);
        object = this.d;
        if (object != null) {
            object2 = this.g;
            object.onAliyunDecodeErrorChangeSoftwareDecoder((ao.e)object2);
        }
        object = this.n.iterator();
        while (bl = object.hasNext()) {
            object2 = (f)object.next();
            object3 = this.g;
            object2.onAliyunDecodeErrorChangeSoftwareDecoder((ao.e)object3);
        }
        object = this.g;
        this.C = n10;
        object2 = new m(this, (ao.e)object);
        this.a0((Function0)object2);
        return n10;
    }

    private static final Unit M(w w8, ao.e e9) {
        Object object = w8.D;
        boolean bl = ((AtomicBoolean)object).get();
        if (bl) {
            return Unit.a;
        }
        w8.stop();
        w8.reset();
        object = w8.b;
        if (object != null) {
            object.enableHardwareDecoder(false);
        }
        if (e9 != null) {
            boolean bl2;
            w8.setDataSource(e9);
            w8.C = bl2 = true;
            w8.prepare();
        }
        return Unit.a;
    }

    private final void N() {
        c c9;
        w$e w$e = new w$e(this);
        h h9 = new h(this);
        this.c = c9 = new c(w$e, h9);
    }

    private static final Unit O(w object, boolean bl) {
        boolean bl2;
        f f9 = ((w)object).d;
        if (f9 != null) {
            f9.onFocusChange(bl);
        }
        object = ((w)object).n.iterator();
        while (bl2 = object.hasNext()) {
            f9 = (f)object.next();
            f9.onFocusChange(bl);
        }
        return Unit.a;
    }

    private final void P(boolean bl) {
        AliPlayer aliPlayer;
        Object object = bo.b.a;
        bo.d d9 = ((bo.b)object).a();
        boolean bl2 = ((bo.b)object).c();
        if (bl2 && bl) {
            bl = true;
        } else {
            bl = false;
            aliPlayer = null;
        }
        this.g0(d9, bl);
        aliPlayer = this.b;
        if (aliPlayer != null) {
            object = new p(this);
            aliPlayer.setOnRenderingStartListener((IPlayer$OnRenderingStartListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new q(this);
            aliPlayer.setOnVideoSizeChangedListener((IPlayer$OnVideoSizeChangedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new r(this);
            aliPlayer.setOnErrorListener((IPlayer$OnErrorListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new w$f(this);
            aliPlayer.setOnLoadingStatusListener((IPlayer$OnLoadingStatusListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new s(this);
            aliPlayer.setOnPreparedListener((IPlayer$OnPreparedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new t(this);
            aliPlayer.setOnInfoListener((IPlayer$OnInfoListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new u(this);
            aliPlayer.setOnStateChangedListener((IPlayer$OnStateChangedListener)object);
        }
        if ((aliPlayer = this.b) != null) {
            object = new v(this);
            aliPlayer.setOnSeekCompleteListener((IPlayer$OnSeekCompleteListener)object);
        }
    }

    private static final void Q(w w8, ErrorInfo object) {
        boolean bl;
        Object object2 = w8.D;
        boolean bl2 = object2.get();
        if (bl2) {
            return;
        }
        object2 = object.getCode();
        Object object3 = object.getMsg();
        Object object4 = new StringBuilder();
        Object object5 = "onError code:";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(",msg:");
        ((StringBuilder)object4).append((String)object3);
        object3 = object.getCode().getValue();
        object4 = object.getMsg();
        object2 = new PlayError((Integer)object3, (String)object4);
        boolean bl3 = w8.L((PlayError)object2);
        if (bl3) {
            return;
        }
        object3 = w8.d;
        if (object3 != null) {
            object4 = w8.g;
            object3.onPlayError((PlayError)object2, (ao.e)object4);
        }
        object3 = w8.n.iterator();
        while (bl = object3.hasNext()) {
            object4 = (f)object3.next();
            object5 = w8.g;
            object4.onPlayError((PlayError)object2, (ao.e)object5);
        }
        if ((object = object.getCode()) == (object2 = ErrorCode.ERROR_DECODE_AUDIO)) {
            w8.prepare();
            w8.play();
        }
    }

    private static final void R(w w8) {
        long l8;
        long l9;
        long l10;
        Object object = w8.D;
        boolean bl = ((AtomicBoolean)object).get();
        if (bl) {
            return;
        }
        w8.l = bl = true;
        int n8 = w8.C;
        if (n8 != 0 && (n8 = (l10 = (l9 = w8.p) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            oo.e e9 = oo.e.a;
            String string2 = w8.a;
            String string3 = "aliyun onPrepare \u5185\u90e8\u7684\u89e3\u7801\u5207\u6362\uff0c\u5df2\u6709\u64ad\u653e\u8fdb\u5ea6\uff0c\u76f4\u63a5\u64ad\u653e";
            e9.a(string2, string3, bl);
            long l11 = w8.p;
            w8.seekTo(l11);
            w8.play();
        } else {
            Object object2;
            object = w8.d;
            if (object != null) {
                object2 = w8.g;
                object.onPrepare((ao.e)object2);
            }
            object = w8.n.iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = (f)object.next();
                ao.e e10 = w8.g;
                object2.onPrepare(e10);
            }
        }
    }

    private static final void S(w object, InfoBean object2) {
        ao.e e9;
        boolean bl;
        Object object3;
        Object object4 = ((w)object).D;
        boolean bl2 = object4.get();
        if (bl2) {
            return;
        }
        long l8 = ((InfoBean)object2).getExtraValue();
        Object object5 = ((InfoBean)object2).getCode();
        if (object5 == (object3 = InfoCode.CurrentPosition)) {
            ((w)object).p = l8;
            ((w)object).B = l8;
            ((w)object).e0();
            object5 = ((w)object).d;
            if (object5 != null) {
                object3 = ((w)object).g;
                object5.onProgress(l8, (ao.e)object3);
            }
            object5 = ((w)object).n.iterator();
            while (bl = object5.hasNext()) {
                object3 = (f)object5.next();
                e9 = ((w)object).g;
                object3.onProgress(l8, e9);
            }
        }
        if ((object5 = ((InfoBean)object2).getCode()) == (object3 = InfoCode.LoopingStart)) {
            object5 = ((w)object).d;
            if (object5 != null) {
                object5.onLoopingStart();
            }
            object5 = ((w)object).n.iterator();
            while (bl = object5.hasNext()) {
                object3 = (f)object5.next();
                object3.onLoopingStart();
            }
        }
        if ((object5 = ((InfoBean)object2).getCode()) == (object3 = InfoCode.BufferedPosition)) {
            long l9;
            ((w)object).u = l8;
            ((w)object).v = l9 = SystemClock.elapsedRealtime();
            object5 = ((w)object).d;
            if (object5 != null) {
                object3 = ((w)object).g;
                object5.onBufferedPosition(l8, (ao.e)object3);
            }
            object5 = ((w)object).n.iterator();
            while (bl = object5.hasNext()) {
                object3 = (f)object5.next();
                e9 = ((w)object).g;
                object3.onBufferedPosition(l8, e9);
            }
        }
        if ((object2 = ((InfoBean)object2).getCode()) == (object4 = InfoCode.SwitchToSoftwareVideoDecoder)) {
            object2 = oo.e.a;
            object = ((w)object).a;
            object4 = "aliyun \u786c\u89e3\u5931\u8d25\uff0c\u81ea\u52a8\u5207\u6362\u5230\u8f6f\u4ef6";
            boolean bl3 = true;
            ((oo.e)object2).e((String)object, (String)object4, bl3);
        }
    }

    private static final void T(w w8, int n8) {
        block17: {
            boolean bl;
            Object object;
            Object object2;
            block13: {
                boolean bl2;
                block14: {
                    block15: {
                        boolean bl3;
                        block16: {
                            boolean bl4;
                            boolean bl5;
                            Iterator iterator;
                            int n9;
                            object2 = w8.D;
                            boolean n92 = ((AtomicBoolean)object2).get();
                            if (n92) {
                                return;
                            }
                            object2 = new StringBuilder();
                            object = "setOnStateChangedListener status:";
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append(n8);
                            boolean bl6 = false;
                            object2 = null;
                            boolean bl7 = true;
                            int n10 = 3;
                            if (n8 == n10) {
                                n9 = bl7;
                            } else {
                                n9 = false;
                                iterator = null;
                            }
                            w8.h = n9;
                            f f9 = w8.d;
                            if (f9 != null) {
                                f9.onIsPlayingChanged(n9 != 0);
                            }
                            iterator = w8.n.iterator();
                            while (bl5 = iterator.hasNext()) {
                                f9 = (f)iterator.next();
                                boolean bl8 = w8.h;
                                f9.onIsPlayingChanged(bl8);
                            }
                            n9 = 6;
                            if (n8 == n9) {
                                bl4 = bl7;
                            }
                            w8.k = bl4;
                            object2 = w8.c;
                            if (object2 != null) {
                                bl7 = w8.h;
                                ((c)object2).f(bl7);
                            }
                            if (n8 == n10) break block13;
                            int n11 = 4;
                            if (n8 == n11) break block14;
                            int n12 = 5;
                            if (n8 == n12) break block15;
                            if (n8 == n9) break block16;
                            int n13 = 7;
                            if (n8 != n13) break block17;
                            long l8 = w8.p;
                            w8.H(l8);
                            w8.e0();
                            break block17;
                        }
                        long l9 = w8.p;
                        w8.H(l9);
                        w8.e0();
                        w8.Y("completion");
                        Object object3 = w8.d;
                        if (object3 != null) {
                            object2 = w8.g;
                            object3.onCompletion((ao.e)object2);
                        }
                        object3 = w8.n.iterator();
                        while (bl3 = object3.hasNext()) {
                            object2 = (f)object3.next();
                            object = w8.g;
                            object2.onCompletion((ao.e)object);
                        }
                        break block17;
                    }
                    long l10 = w8.p;
                    w8.H(l10);
                    w8.e0();
                    String string2 = "stopped";
                    w8.Y(string2);
                    break block17;
                }
                long l11 = w8.p;
                w8.H(l11);
                w8.e0();
                Object object4 = w8.d;
                if (object4 != null) {
                    object2 = w8.g;
                    object4.onVideoPause((ao.e)object2);
                }
                object4 = w8.n.iterator();
                while (bl2 = object4.hasNext()) {
                    object2 = (f)object4.next();
                    object = w8.g;
                    object2.onVideoPause((ao.e)object);
                }
                break block17;
            }
            long l12 = w8.p;
            w8.k0(l12);
            Object object5 = w8.d;
            if (object5 != null) {
                object2 = w8.g;
                object5.onVideoStart((ao.e)object2);
            }
            object5 = w8.n.iterator();
            while (bl = object5.hasNext()) {
                object2 = (f)object5.next();
                object = w8.g;
                object2.onVideoStart((ao.e)object);
            }
        }
    }

    private static final void U(w object) {
        Object object2 = ((w)object).D;
        boolean bl = ((AtomicBoolean)object2).get();
        if (bl) {
            return;
        }
        object2 = ((w)object).d;
        if (object2 != null) {
            object2.setOnSeekCompleteListener();
        }
        object = ((w)object).n.iterator();
        while (bl = object.hasNext()) {
            object2 = (f)object.next();
            object2.setOnSeekCompleteListener();
        }
    }

    private static final void V(w object) {
        boolean bl;
        Object object2;
        Object object3;
        int n8;
        Object object4 = ((w)((Object)object)).D;
        boolean n9 = ((AtomicBoolean)object4).get();
        if (n9) {
            return;
        }
        object4 = ((w)((Object)object)).b;
        if (object4 != null && (object4 = object4.getMediaInfo()) != null && (object4 = ((MediaInfo)object4).getTrackInfos()) != null) {
            object4 = ((Iterable)object4).iterator();
            while ((n8 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                int n10;
                Object object5;
                Iterator iterator = (TrackInfo)object4.next();
                object3 = oo.e.a;
                object2 = ((w)((Object)object)).a;
                String string2 = com.blankj.utilcode.util.o.j(iterator);
                StringBuilder stringBuilder = new StringBuilder();
                String string3 = "setOnInfoListener onRenderFirstFrame ";
                stringBuilder.append(string3);
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
                int n11 = 1;
                ((oo.e)object3).a((String)object2, string2, n11 != 0);
                object3 = ((TrackInfo)((Object)iterator)).mType;
                if (object3 == null) {
                    object5 = -1;
                } else {
                    object2 = w$d.a;
                    object5 = ((Enum)object3).ordinal();
                    object5 = object2[object5];
                }
                if (object5 != n11) {
                    n10 = 2;
                    if (object5 != n10) continue;
                    ((w)((Object)object)).r = n8 = ((TrackInfo)((Object)iterator)).videoBitrate;
                    object3 = ((w)((Object)object)).d;
                    if (object3 != null) {
                        object3.onTracksAudioBitrateChange(n8);
                    }
                    iterator = ((w)((Object)object)).n.iterator();
                    while ((object5 = (Object)iterator.hasNext()) != 0) {
                        object3 = (f)iterator.next();
                        n10 = ((w)((Object)object)).r;
                        object3.onTracksAudioBitrateChange(n10);
                    }
                    continue;
                }
                ((w)((Object)object)).q = n8 = ((TrackInfo)((Object)iterator)).videoBitrate;
                object3 = ((w)((Object)object)).d;
                if (object3 != null) {
                    object3.onTracksVideoBitrateChange(n8);
                }
                iterator = ((w)((Object)object)).n.iterator();
                while ((object5 = (Object)iterator.hasNext()) != 0) {
                    object3 = (f)iterator.next();
                    n10 = ((w)((Object)object)).q;
                    object3.onTracksVideoBitrateChange(n10);
                }
            }
        }
        int n12 = ((w)((Object)object)).q;
        n8 = ((w)((Object)object)).r;
        object3 = new StringBuilder();
        object2 = "setOnInfoListener onRenderFirstFrame\uff0cvideoBitrate:";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(n12);
        ((StringBuilder)object3).append(", audioBitrate:");
        ((StringBuilder)object3).append(n8);
        object4 = ((w)((Object)object)).d;
        if (object4 != null) {
            object4.onRenderFirstFrame();
        }
        object = ((w)((Object)object)).n.iterator();
        while (bl = object.hasNext()) {
            object4 = (f)object.next();
            object4.onRenderFirstFrame();
        }
    }

    private static final void W(w object, int n8, int n9) {
        Object object2 = ((w)object).D;
        boolean bl = ((AtomicBoolean)object2).get();
        if (bl) {
            return;
        }
        object2 = ((w)object).d;
        if (object2 != null) {
            object2.onVideoSizeChanged(n8, n9);
        }
        object = ((w)object).n.iterator();
        while (bl = object.hasNext()) {
            object2 = (f)object.next();
            object2.onVideoSizeChanged(n8, n9);
        }
    }

    private final void X() {
        Double d9;
        w w8 = this;
        long l8 = SystemClock.elapsedRealtime();
        long l9 = this.p;
        long l10 = 0L;
        l9 = RangesKt.g(l9, l10);
        long l11 = this.v;
        l8 -= l11;
        l11 = 2000L;
        long l12 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        Object object = null;
        int n8 = 1;
        l12 = l12 <= 0 ? (long)n8 : (long)0;
        long l13 = l12 != false ? RangesKt.g(w8.u, l9) : l9;
        long l14 = l13 - l9;
        l10 = RangesKt.g(l14, l10);
        double d10 = (double)l10 * 100.0;
        double d11 = w8.s;
        double d12 = d10 / d11;
        double d13 = 0.0;
        double d14 = 100.0;
        d10 = RangesKt.k(d12, d13, d14);
        w8.m = d9 = Double.valueOf(d10);
        long l15 = w8.s;
        long l16 = w8.t;
        long l17 = l10 - (l15 -= l16);
        long l18 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
        if (l18 >= 0) {
            l18 = n8;
        } else {
            l18 = 0;
            d9 = null;
        }
        Double d15 = d10;
        Object[] objectArray = new Object[n8];
        objectArray[0] = d15;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%.1f", object);
        Intrinsics.g(object, "format(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("aliyun-buffer-pool scene=release, current=");
        stringBuilder.append(l9);
        stringBuilder.append(", bufferedPosition=");
        stringBuilder.append(l13);
        stringBuilder.append(", bufferedMs=");
        stringBuilder.append(l10);
        stringBuilder.append(", poolPercent=");
        stringBuilder.append((String)object);
        stringBuilder.append(", isPoolFull=");
        stringBuilder.append((boolean)l18);
        stringBuilder.append(", bufferedFresh=");
        stringBuilder.append((boolean)l12);
    }

    private final void Y(String string2) {
        Object object;
        int n8 = 1;
        Object object2 = this.J();
        Object object3 = ((w$a)object2).c();
        if (object3 != null) {
            double d9 = ((Number)object3).doubleValue();
            object3 = d9;
            Object[] objectArray = new Object[n8];
            objectArray[0] = object3;
            object = Arrays.copyOf(objectArray, n8);
            object = String.format("%.4f", object);
            object3 = "format(...)";
            Intrinsics.g(object, (String)object3);
        } else {
            object = "null";
        }
        long l8 = ((w$a)object2).b();
        long l9 = ((w$a)object2).a();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("aliyun-bw scene=");
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(", downloadBytes=");
        ((StringBuilder)object2).append(l8);
        ((StringBuilder)object2).append(", consumedEstimated=");
        ((StringBuilder)object2).append(l9);
        ((StringBuilder)object2).append(", redundancyRate=");
        ((StringBuilder)object2).append((String)object);
    }

    private final void Z() {
        long l8;
        long l9;
        this.w = l9 = (long)-1;
        this.x = l9;
        this.y = l8 = 0L;
        this.z.clear();
        this.A = l9;
        this.B = l8;
    }

    private final void a0(Function0 function0) {
        Thread thread;
        Runnable runnable2;
        boolean bl;
        Handler handler = this.E;
        if (handler != null && !(bl = Intrinsics.c(runnable2 = Thread.currentThread(), thread = handler.getLooper().getThread()))) {
            runnable2 = new k(function0);
            handler.post(runnable2);
        } else {
            function0.invoke();
        }
    }

    private static final void b0(Function0 function0) {
        function0.invoke();
    }

    public static /* synthetic */ Unit c(TextureView textureView, w w8, SurfaceTexture surfaceTexture) {
        return com.transsion.player.orplayer.w.j0(textureView, w8, surfaceTexture);
    }

    private final void c0(Function0 object) {
        Thread thread;
        Object object2;
        boolean bl;
        Object object3 = this.E;
        if (object3 != null && !(bl = Intrinsics.c(object2 = Thread.currentThread(), thread = ((Handler)object3).getLooper().getThread()))) {
            block8: {
                boolean bl2 = true;
                object2 = new CountDownLatch(bl2 ? 1 : 0);
                l l8 = new l((Function0)object, (CountDownLatch)object2);
                boolean bl3 = ((Handler)object3).post(l8);
                if (!bl3) {
                    object = oo.e.a;
                    object3 = this.a;
                    ((oo.e)object).c((String)object3, "Surface detach post failed", bl2);
                    return;
                }
                object = TimeUnit.MILLISECONDS;
                long l9 = 500L;
                bl3 = ((CountDownLatch)object2).await(l9, (TimeUnit)((Object)object));
                if (bl3) break block8;
                object = oo.e.a;
                object3 = this.a;
                object2 = "Surface detach timeout";
                try {
                    ((oo.e)object).c((String)object3, (String)object2, bl2);
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    object = oo.e.a;
                    object3 = this.a;
                    object2 = "Surface detach interrupted";
                    ((oo.e)object).c((String)object3, (String)object2, bl2);
                }
            }
            return;
        }
        object.invoke();
    }

    public static /* synthetic */ Unit d(w w8, boolean bl) {
        return com.transsion.player.orplayer.w.O(w8, bl);
    }

    private static final void d0(Function0 function0, CountDownLatch countDownLatch) {
        try {
            function0.invoke();
            return;
        }
        finally {
            countDownLatch.countDown();
        }
    }

    public static /* synthetic */ void e(w w8) {
        com.transsion.player.orplayer.w.R(w8);
    }

    private final void e0() {
        long l8;
        long l9;
        long l10;
        ApplicationInfo applicationInfo = this.o.getApplicationInfo();
        int n8 = applicationInfo.uid;
        long l11 = TrafficStats.getUidRxBytes(n8);
        long l12 = l11 - (l10 = 0L);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0 && (l13 = (l9 = l11 - (l8 = (long)-1)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) != false) {
            l8 = this.w;
            long l14 = l8 - l10;
            l13 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (l13 < 0) {
                this.w = l11;
                this.x = l11;
                return;
            }
            l8 = this.x;
            long l15 = l8 - l10;
            long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l16 >= 0 && (l16 = l11 == l8 ? 0 : (l11 < l8 ? -1 : 1)) >= 0) {
                l10 = this.y;
                l8 = l11 - l8;
                this.y = l10 += l8;
            }
            this.x = l11;
        }
    }

    public static /* synthetic */ void f(w w8, int n8, int n9) {
        com.transsion.player.orplayer.w.W(w8, n8, n9);
    }

    public static /* synthetic */ String g(String string2) {
        return com.transsion.player.orplayer.w.h0(string2);
    }

    private final void g0(bo.d object, boolean bl) {
        int n8;
        long l8;
        CacheConfig cacheConfig = new CacheConfig();
        cacheConfig.mEnable = bl;
        cacheConfig.mMaxDurationS = l8 = (long)120;
        Object object2 = this.o.getExternalCacheDir();
        object2 = object2 != null ? ((File)object2).getAbsolutePath() : null;
        String string2 = File.separator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        stringBuilder.append("video_cache");
        cacheConfig.mDir = object2 = stringBuilder.toString();
        cacheConfig.mMaxSizeMB = n8 = ((bo.d)object).a();
        object = this.b;
        if (object != null) {
            object.setCacheConfig(cacheConfig);
        }
        object = Result.Companion;
        n8 = 0;
        object = null;
        AliPlayerGlobalSettings.enableLocalCache(bl, 0, (String)object2);
        object = new j();
        AliPlayerGlobalSettings.setCacheUrlHashCallback((AliPlayerGlobalSettings$OnGetUrlHashCallback)object);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static /* synthetic */ Unit h(w w8, ao.e e9) {
        return com.transsion.player.orplayer.w.M(w8, e9);
    }

    private static final String h0(String string2) {
        URI uRI;
        Object object = new URI(string2);
        d$a d$a = oo.d.a;
        String string3 = ((URI)object).getScheme();
        String string4 = ((URI)object).getAuthority();
        String string5 = ((URI)object).getPath();
        String string6 = ((URI)object).getFragment();
        Object object2 = uRI;
        uRI = new URI(string3, string4, string5, null, string6);
        object = uRI.toString();
        object2 = "toString(...)";
        Intrinsics.g(object, (String)object2);
        try {
            string2 = d$a.a((String)object);
        }
        catch (Exception exception) {
            object = oo.d.a;
            if (string2 == null) {
                string2 = "";
            }
            string2 = ((d$a)object).a(string2);
        }
        return string2;
    }

    public static /* synthetic */ void i(w w8, ErrorInfo errorInfo) {
        com.transsion.player.orplayer.w.Q(w8, errorInfo);
    }

    private static final Unit i0(SurfaceHolder object, w w8) {
        boolean bl;
        Object object2 = w8.G;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((SurfaceView)object2).getHolder();
        } else {
            bl = false;
            object2 = null;
        }
        if (object == object2 && !(bl = ((AtomicBoolean)(object2 = w8.D)).get())) {
            bl = ((Surface)(object = object.getSurface())).isValid();
            if (bl) {
                object3 = object;
            }
            if (object3 != null && (object = w8.b) != null) {
                object.setSurface((Surface)object3);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit j(SurfaceHolder surfaceHolder, w w8) {
        return com.transsion.player.orplayer.w.i0(surfaceHolder, w8);
    }

    private static final Unit j0(TextureView object, w object2, SurfaceTexture object3) {
        boolean bl;
        TextureView textureView = ((w)object2).F;
        if (object == textureView && !(bl = ((AtomicBoolean)(object = ((w)object2).D)).get())) {
            object = new Surface((SurfaceTexture)object3);
            boolean bl2 = ((Surface)object).isValid();
            if (bl2) {
                object3 = ((w)object2).H;
                if (object3 != null) {
                    ((Surface)object3).release();
                }
                ((w)object2).H = object;
                object2 = ((w)object2).b;
                if (object2 != null) {
                    object2.setSurface((Surface)object);
                }
            } else {
                ((Surface)object).release();
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public static /* synthetic */ void k(w w8) {
        com.transsion.player.orplayer.w.U(w8);
    }

    private final void k0(long l8) {
        long l9 = this.A;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            this.A = l8 = RangesKt.g(l8, l10);
        }
    }

    public static /* synthetic */ void l(Function0 function0, CountDownLatch countDownLatch) {
        com.transsion.player.orplayer.w.d0(function0, countDownLatch);
    }

    private final void l0(boolean bl) {
        Handler handler;
        if (!bl) {
            return;
        }
        Object object = Thread.currentThread();
        boolean bl2 = object instanceof HandlerThread;
        if (bl2) {
            object = ((HandlerThread)object).getLooper();
            handler = new Handler((Looper)object);
        } else {
            object = Looper.getMainLooper();
            handler = new Handler((Looper)object);
        }
        this.E = handler;
    }

    public static /* synthetic */ void m(Function0 function0) {
        com.transsion.player.orplayer.w.b0(function0);
    }

    private final long m0() {
        long l8;
        long l9;
        long l10;
        long l11;
        boolean bl;
        long l12;
        Iterator iterator = this.z.iterator();
        long l13 = l12 = 0L;
        while (bl = iterator.hasNext()) {
            w$c w$c = (w$c)iterator.next();
            long l14 = w$c.a();
            long l15 = w$c.b();
            l11 = RangesKt.g(l14 -= l15, l12);
            l13 += l11;
        }
        l11 = this.A;
        long l16 = l11 - l12;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 >= 0 && (l10 = (l9 = (l8 = this.B) - l11) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            l13 += (l8 -= l11);
        }
        return l13;
    }

    public static /* synthetic */ Unit n(w w8) {
        return com.transsion.player.orplayer.w.G(w8);
    }

    public static /* synthetic */ void o(w w8, int n8) {
        com.transsion.player.orplayer.w.T(w8, n8);
    }

    public static /* synthetic */ void p(w w8) {
        com.transsion.player.orplayer.w.V(w8);
    }

    public static /* synthetic */ void q(w w8, InfoBean infoBean) {
        com.transsion.player.orplayer.w.S(w8, infoBean);
    }

    public static final /* synthetic */ void r(w w8) {
        w8.I();
    }

    public static final /* synthetic */ AliPlayer s(w w8) {
        return w8.b;
    }

    public static final /* synthetic */ CopyOnWriteArrayList t(w w8) {
        return w8.n;
    }

    public static final /* synthetic */ ao.e u(w w8) {
        return w8.g;
    }

    public static final /* synthetic */ f v(w w8) {
        return w8.d;
    }

    public static final /* synthetic */ SurfaceView w(w w8) {
        return w8.G;
    }

    public static final /* synthetic */ String x(w w8) {
        return w8.a;
    }

    public static final /* synthetic */ Surface y(w w8) {
        return w8.H;
    }

    public static final /* synthetic */ TextureView z(w w8) {
        return w8.F;
    }

    public final w$a J() {
        long l8;
        Object object;
        double d9 = (double)this.m0() / 1000.0;
        long l9 = this.K();
        double d10 = l9;
        double d11 = 8.0;
        long l10 = (long)(d9 * (d10 /= d11));
        long l11 = 0L;
        d9 = 0.0;
        long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        if (l12 <= 0) {
            l12 = 0;
            object = null;
        } else {
            l11 = this.y;
            l9 = l11 - l10;
            d10 = l9;
            d9 = l11;
            object = d10 /= d9;
        }
        if (object != null) {
            double d12 = (Double)object;
            l8 = 0L;
            double d13 = 0.0;
            double d14 = d12 - d13;
            double d15 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
            if (d15 < 0) {
                object = d13;
            }
        }
        Double d16 = object;
        l8 = this.y;
        object = new w$a(l8, l10, d16);
        return object;
    }

    public boolean addDataSource(ao.e e9) {
        return g$b.a(this, e9);
    }

    public void addPlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        boolean bl = copyOnWriteArrayList.contains(f9);
        if (!bl) {
            copyOnWriteArrayList = this.n;
            copyOnWriteArrayList.add(f9);
        }
    }

    public void changeTrackSelection(d d9, int n8) {
        g$b.c(this, d9, n8);
    }

    public void clearScreen() {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.clearScreen();
        }
    }

    public void clearSurfaceOnly() {
        o o8 = new o(this);
        this.a0(o8);
    }

    public ao.e currentMediaSource() {
        return this.g;
    }

    public void enableHardwareDecoder(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.enableHardwareDecoder(bl);
        }
    }

    public final void f0(e e9) {
        this.e = e9;
    }

    public Pair getBitrate() {
        Integer n8 = this.q;
        Integer n9 = this.r;
        Pair pair = new Pair(n8, n9);
        return pair;
    }

    public long getCurrentPosition() {
        return this.p;
    }

    public mo.c getCurrentTracks() {
        return g$b.h(this);
    }

    public b getCurrentVideoFormat() {
        return g$b.i(this);
    }

    public Object getDownloadBitrate() {
        Object object = this.b;
        if (object != null) {
            IPlayer$Option iPlayer$Option = IPlayer$Option.DownloadBitrate;
            object = object.getOption(iPlayer$Option);
        } else {
            object = null;
        }
        return object;
    }

    public long getDuration() {
        AliPlayer aliPlayer = this.b;
        long l8 = aliPlayer != null ? aliPlayer.getDuration() : 0L;
        return l8;
    }

    public int getVideoHeight() {
        AliPlayer aliPlayer = this.b;
        int n8 = aliPlayer != null ? aliPlayer.getVideoHeight() : g$b.k(this);
        return n8;
    }

    public int getVideoWidth() {
        AliPlayer aliPlayer = this.b;
        int n8 = aliPlayer != null ? aliPlayer.getVideoWidth() : g$b.l(this);
        return n8;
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
        return this.k;
    }

    public boolean isLoading() {
        return this.i;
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
        return this.h;
    }

    public boolean isPrepared() {
        return this.l;
    }

    public void pause() {
        Object object = this.c;
        if (object != null) {
            boolean bl = true;
            ((c)object).g(bl);
        }
        if ((object = this.b) != null) {
            object.pause();
        }
        if ((object = this.c) != null) {
            ((c)object).b();
        }
    }

    public void play() {
        f f9;
        boolean bl;
        Object object = this.d;
        if (object != null) {
            object.initPlayer();
        }
        object = this.n.iterator();
        while (bl = object.hasNext()) {
            f9 = (f)object.next();
            f9.initPlayer();
        }
        object = this.b;
        if (object != null) {
            object.start();
        }
        if ((object = this.c) != null) {
            bl = false;
            f9 = null;
            ((c)object).g(false);
        }
        if ((object = this.c) != null) {
            ((c)object).e();
        }
    }

    public void prepare() {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.prepare();
        }
        this.j = false;
    }

    public void release() {
        boolean bl;
        Object object = this.D;
        int n8 = 1;
        boolean bl2 = ((AtomicBoolean)object).compareAndSet(false, n8 != 0);
        if (!bl2) {
            return;
        }
        object = this.d;
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        Object object2 = new ArrayList(copyOnWriteArrayList);
        copyOnWriteArrayList = null;
        this.d = null;
        this.n.clear();
        long l8 = this.B;
        long l9 = this.p;
        this.p = l8 = RangesKt.g(l8, l9);
        this.B = l8;
        this.X();
        Object object3 = this.J();
        e e9 = this.e;
        if (e9 != null) {
            Double d9 = ((w$a)object3).c();
            long l10 = ((w$a)object3).b();
            long l11 = ((w$a)object3).a();
            Double d10 = this.m;
            e9.a(d9, l10, l11, d10);
        }
        this.f = "";
        l8 = this.p;
        this.H(l8);
        this.e0();
        this.Y("release");
        this.F();
        this.I();
        object3 = this.b;
        if (object3 != null) {
            object3.setOnRenderingStartListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnVideoSizeChangedListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnErrorListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnLoadingStatusListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnPreparedListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnInfoListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnStateChangedListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.setOnSeekCompleteListener(null);
        }
        if ((object3 = this.b) != null) {
            object3.release();
        }
        this.b = null;
        if (object != null) {
            f$a.u(object, null, n8, null);
        }
        object = object2.iterator();
        while (bl = object.hasNext()) {
            object2 = (f)object.next();
            f$a.u((f)object2, null, n8, null);
        }
        object = this.c;
        if (object != null) {
            ((c)object).b();
        }
        this.l = false;
        this.C = false;
    }

    public void release(String string2) {
        g$b.o(this, string2);
    }

    public boolean removeDataSource(ao.e e9) {
        return g$b.p(this, e9);
    }

    public void removePlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        this.n.remove(f9);
    }

    public boolean requestForce() {
        return g$b.r(this);
    }

    public void reset() {
        boolean bl;
        Object object = this.b;
        if (object != null) {
            object.stop();
        }
        if ((object = this.b) != null) {
            object.reset();
        }
        if ((object = this.b) != null) {
            object.clearScreen();
        }
        if ((object = this.c) != null) {
            ((c)object).b();
        }
        if (!(bl = this.j)) {
            boolean bl2;
            object = this.d;
            if (object != null) {
                object.onPlayerReset();
            }
            object = this.n.iterator();
            while (bl2 = object.hasNext()) {
                f f9 = (f)object.next();
                f9.onPlayerReset();
            }
        }
        this.j = true;
        this.l = false;
        this.C = false;
    }

    public void seekTo(long l8) {
        boolean bl;
        long l9 = this.p;
        this.H(l9);
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            int n8 = 150000;
            aliPlayer.setMaxAccurateSeekDelta(n8);
        }
        if ((aliPlayer = this.b) != null) {
            IPlayer$SeekMode iPlayer$SeekMode = IPlayer$SeekMode.Accurate;
            aliPlayer.seekTo(l8, iPlayer$SeekMode);
        }
        if (bl = this.h) {
            this.k0(l8);
        }
    }

    public void seekTo(String string2, long l8) {
        g$b.s(this, string2, l8);
    }

    public void setAutoPlay(boolean bl) {
    }

    public void setDataSource(ao.e object) {
        boolean bl;
        long l8;
        Intrinsics.h(object, "mediaSource");
        this.Z();
        this.u = l8 = 0L;
        this.v = l8;
        UrlSource urlSource = new UrlSource();
        Object object2 = ((ao.e)object).k();
        this.f = object2;
        this.g = object;
        urlSource.setUri((String)object2);
        object = this.d;
        if (object != null) {
            object.onSetDataSource();
        }
        object = this.n.iterator();
        while (bl = object.hasNext()) {
            object2 = (f)object.next();
            object2.onSetDataSource();
        }
        object = this.b;
        if (object != null) {
            object.setDataSource(urlSource);
        }
        this.l = false;
        this.C = false;
    }

    public void setLooping(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setLoop(bl);
        }
    }

    public void setMute(boolean bl) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setMute(bl);
        }
    }

    public void setPlayerConfig(bo.d d9) {
        long l8;
        int n8;
        Intrinsics.h(d9, "vodConfig");
        Object object = this.b;
        object = object != null ? object.getConfig() : null;
        Object object2 = "null cannot be cast to non-null type com.aliyun.player.nativeclass.PlayerConfig";
        Intrinsics.f(object, (String)object2);
        ((PlayerConfig)object).mClearFrameWhenStop = n8 = d9.b();
        ((PlayerConfig)object).mEnableLocalCache = n8 = d9.j();
        ((PlayerConfig)object).mPositionTimerIntervalMs = n8 = d9.k();
        ((PlayerConfig)object).mMaxBufferDuration = n8 = d9.g();
        ((PlayerConfig)object).mHighBufferDuration = n8 = d9.f();
        ((PlayerConfig)object).mStartBufferDuration = n8 = d9.n();
        ((PlayerConfig)object).mNetworkRetryCount = n8 = d9.m();
        ((PlayerConfig)object).mNetworkTimeout = n8 = d9.h();
        n8 = d9.c() ? 1 : 0;
        ((PlayerConfig)object).mDisableAudio = n8;
        n8 = d9.d() ? 1 : 0;
        ((PlayerConfig)object).mDisableVideo = n8;
        n8 = d9.g();
        Integer n9 = n8;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "Aliplayer config:";
        stringBuilder.append(string2);
        stringBuilder.append(n9);
        if (n8 > 0) {
            ((PlayerConfig)object).mMaxBufferDuration = n8;
        }
        if ((object2 = this.b) != null) {
            object2.setConfig((PlayerConfig)object);
        }
        this.s = l8 = RangesKt.g(d9.g(), 1L);
    }

    public void setPlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        this.d = f9;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setScaleMode(ScaleMode object) {
        Intrinsics.h(object, "scaleMode");
        int[] nArray = w$d.b;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) {
            object = this.b;
            if (object == null) return;
            IPlayer$ScaleMode iPlayer$ScaleMode = IPlayer$ScaleMode.SCALE_ASPECT_FILL;
            object.setScaleMode(iPlayer$ScaleMode);
            return;
        }
        n9 = 2;
        if (n8 == n9) {
            object = this.b;
            if (object == null) return;
            IPlayer$ScaleMode iPlayer$ScaleMode = IPlayer$ScaleMode.SCALE_TO_FILL;
            object.setScaleMode(iPlayer$ScaleMode);
            return;
        }
        n9 = 3;
        if (n8 == n9) {
            object = this.b;
            if (object == null) return;
            IPlayer$ScaleMode iPlayer$ScaleMode = IPlayer$ScaleMode.SCALE_ASPECT_FIT;
            object.setScaleMode(iPlayer$ScaleMode);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public void setSpeed(float f9) {
        AliPlayer aliPlayer = this.b;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f9);
        }
    }

    public void setSurfaceView(SurfaceView object) {
        Object object2;
        boolean bl;
        this.I();
        this.F();
        this.G = object;
        if (object != null) {
            bl = true;
        } else {
            bl = false;
            object2 = null;
        }
        this.l0(bl);
        if (object != null && (object = ((SurfaceView)object).getHolder()) != null) {
            object2 = this.I;
            object.addCallback((SurfaceHolder.Callback)object2);
            object2 = new n((SurfaceHolder)object, this);
            this.a0((Function0)object2);
        }
    }

    public void setTextureView(TextureView textureView) {
        Object object;
        boolean bl;
        this.I();
        this.F();
        this.F = textureView;
        if (textureView != null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        this.l0(bl);
        if (textureView != null) {
            object = this.J;
            textureView.setSurfaceTextureListener((TextureView.SurfaceTextureListener)object);
        }
        if (textureView == null) {
            return;
        }
        object = textureView.getSurfaceTexture();
        if (object == null) {
            return;
        }
        i i8 = new i(textureView, this, (SurfaceTexture)object);
        this.a0(i8);
    }

    public void setVipResolution(boolean bl, int n8) {
    }

    public void setVolume(float f9) {
        Object object = new StringBuilder();
        String string2 = "setVolume   volume:";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(f9);
        object = this.b;
        if (object != null) {
            string2 = null;
            float f10 = 2.0f;
            f9 = RangesKt.l(f9, 0.0f, f10);
            object.setVolume(f9);
        }
    }

    public void stop() {
        this.f = "";
        Object object = this.c;
        if (object != null) {
            boolean bl = true;
            ((c)object).g(bl);
        }
        if ((object = this.b) != null) {
            object.stop();
        }
        if ((object = this.c) != null) {
            ((c)object).b();
        }
        this.C = false;
    }
}

