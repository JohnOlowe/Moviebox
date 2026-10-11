package com.transsion.player.orplayer;

import android.content.Context;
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
import androidx.collection.s;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.UrlSource;
import com.blankj.utilcode.util.o;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import oo.d;

/* compiled from: source */
public final class w implements g {
    private static final b K = new b((DefaultConstructorMarker) null);
    private long A = -1;
    private long B;
    private boolean C;
    /* access modifiers changed from: private */
    public final AtomicBoolean D = new AtomicBoolean(false);
    private Handler E;
    /* access modifiers changed from: private */
    public TextureView F;
    /* access modifiers changed from: private */
    public SurfaceView G;
    /* access modifiers changed from: private */
    public Surface H;
    private final g I = new g(this);
    private final h J = new h(this);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f57347a = "ORPlayerImpl";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public AliPlayer f57348b;

    /* renamed from: c  reason: collision with root package name */
    private c f57349c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public f f57350d;

    /* renamed from: e  reason: collision with root package name */
    private e f57351e;

    /* renamed from: f  reason: collision with root package name */
    private String f57352f = "";
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ao.e f57353g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f57354h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f57355i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57356j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f57357k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f57358l;

    /* renamed from: m  reason: collision with root package name */
    private Double f57359m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public CopyOnWriteArrayList f57360n = new CopyOnWriteArrayList();

    /* renamed from: o  reason: collision with root package name */
    private Context f57361o;

    /* renamed from: p  reason: collision with root package name */
    private long f57362p;

    /* renamed from: q  reason: collision with root package name */
    private int f57363q;

    /* renamed from: r  reason: collision with root package name */
    private int f57364r;

    /* renamed from: s  reason: collision with root package name */
    private long f57365s = 50000;

    /* renamed from: t  reason: collision with root package name */
    private final long f57366t = 500;

    /* renamed from: u  reason: collision with root package name */
    private long f57367u;

    /* renamed from: v  reason: collision with root package name */
    private long f57368v;

    /* renamed from: w  reason: collision with root package name */
    private long f57369w = -1;

    /* renamed from: x  reason: collision with root package name */
    private long f57370x = -1;

    /* renamed from: y  reason: collision with root package name */
    private long f57371y;

    /* renamed from: z  reason: collision with root package name */
    private final CopyOnWriteArrayList f57372z = new CopyOnWriteArrayList();

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final long f57373a;

        /* renamed from: b  reason: collision with root package name */
        private final long f57374b;

        /* renamed from: c  reason: collision with root package name */
        private final Double f57375c;

        public a(long j11, long j12, Double d11) {
            this.f57373a = j11;
            this.f57374b = j12;
            this.f57375c = d11;
        }

        public final long a() {
            return this.f57374b;
        }

        public final long b() {
            return this.f57373a;
        }

        public final Double c() {
            return this.f57375c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f57373a == aVar.f57373a && this.f57374b == aVar.f57374b && Intrinsics.c(this.f57375c, aVar.f57375c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int a11 = ((s.a(this.f57373a) * 31) + s.a(this.f57374b)) * 31;
            Double d11 = this.f57375c;
            if (d11 == null) {
                i11 = 0;
            } else {
                i11 = d11.hashCode();
            }
            return a11 + i11;
        }

        public String toString() {
            long j11 = this.f57373a;
            long j12 = this.f57374b;
            Double d11 = this.f57375c;
            return "BandwidthStats(downloadBytes=" + j11 + ", consumedBytesEstimated=" + j12 + ", redundancyRate=" + d11 + ")";
        }
    }

    /* compiled from: source */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: source */
    private static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final long f57376a;

        /* renamed from: b  reason: collision with root package name */
        private final long f57377b;

        public c(long j11, long j12) {
            this.f57376a = j11;
            this.f57377b = j12;
        }

        public final long a() {
            return this.f57377b;
        }

        public final long b() {
            return this.f57376a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f57376a == cVar.f57376a && this.f57377b == cVar.f57377b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (s.a(this.f57376a) * 31) + s.a(this.f57377b);
        }

        public String toString() {
            long j11 = this.f57376a;
            long j12 = this.f57377b;
            return "WatchRange(startMs=" + j11 + ", endMs=" + j12 + ")";
        }
    }

    /* compiled from: source */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57378a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f57379b;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0032 */
        static {
            /*
                com.aliyun.player.nativeclass.TrackInfo$Type[] r0 = com.aliyun.player.nativeclass.TrackInfo.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.aliyun.player.nativeclass.TrackInfo$Type r2 = com.aliyun.player.nativeclass.TrackInfo.Type.TYPE_VIDEO     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.aliyun.player.nativeclass.TrackInfo$Type r3 = com.aliyun.player.nativeclass.TrackInfo.Type.TYPE_AUDIO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f57378a = r0
                com.transsion.player.enum.ScaleMode[] r0 = com.transsion.player.p008enum.ScaleMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.enum.ScaleMode r3 = com.transsion.player.p008enum.ScaleMode.SCALE_ASPECT_FILL     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.transsion.player.enum.ScaleMode r1 = com.transsion.player.p008enum.ScaleMode.SCALE_TO_FILL     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                com.transsion.player.enum.ScaleMode r1 = com.transsion.player.p008enum.ScaleMode.SCALE_ASPECT_FIT     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                f57379b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.orplayer.w.d.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class e implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f57380a;

        e(w wVar) {
            this.f57380a = wVar;
        }

        public boolean isMute() {
            AliPlayer s11 = this.f57380a.f57348b;
            if (s11 != null) {
                return s11.isMute();
            }
            return false;
        }

        public void pause() {
            AliPlayer s11 = this.f57380a.f57348b;
            if (s11 != null) {
                s11.pause();
            }
        }

        public void play() {
            AliPlayer s11 = this.f57380a.f57348b;
            if (s11 != null) {
                s11.start();
            }
        }

        public void setVolume(float f11) {
            AliPlayer s11 = this.f57380a.f57348b;
            if (s11 != null) {
                s11.setVolume(f11);
            }
        }
    }

    /* compiled from: source */
    public static final class f implements IPlayer.OnLoadingStatusListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f57381a;

        f(w wVar) {
            this.f57381a = wVar;
        }

        public void onLoadingBegin() {
            if (!this.f57381a.D.get()) {
                String unused = this.f57381a.f57347a;
                this.f57381a.f57355i = true;
                f v11 = this.f57381a.f57350d;
                if (v11 != null) {
                    v11.onLoadingBegin(this.f57381a.f57353g);
                }
                CopyOnWriteArrayList<f> t11 = this.f57381a.f57360n;
                w wVar = this.f57381a;
                for (f onLoadingBegin : t11) {
                    onLoadingBegin.onLoadingBegin(wVar.f57353g);
                }
            }
        }

        public void onLoadingEnd() {
            if (!this.f57381a.D.get()) {
                String unused = this.f57381a.f57347a;
                this.f57381a.f57355i = false;
                f v11 = this.f57381a.f57350d;
                if (v11 != null) {
                    v11.onLoadingEnd(this.f57381a.f57353g);
                }
                CopyOnWriteArrayList<f> t11 = this.f57381a.f57360n;
                w wVar = this.f57381a;
                for (f onLoadingEnd : t11) {
                    onLoadingEnd.onLoadingEnd(wVar.f57353g);
                }
            }
        }

        public void onLoadingProgress(int i11, float f11) {
            String unused = this.f57381a.f57347a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onLoadingProgress percent:");
            sb2.append(i11);
            sb2.append(",netSpeed:");
            sb2.append(f11);
        }
    }

    /* compiled from: source */
    public static final class g implements SurfaceHolder.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f57382a;

        g(w wVar) {
            this.f57382a = wVar;
        }

        /* access modifiers changed from: private */
        public static final Unit d(SurfaceHolder surfaceHolder, w wVar) {
            SurfaceHolder surfaceHolder2;
            SurfaceView w11 = wVar.G;
            if (w11 != null) {
                surfaceHolder2 = w11.getHolder();
            } else {
                surfaceHolder2 = null;
            }
            if (surfaceHolder != surfaceHolder2 || wVar.D.get()) {
                return Unit.f74408a;
            }
            AliPlayer s11 = wVar.f57348b;
            if (s11 != null) {
                s11.surfaceChanged();
            }
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit e(SurfaceHolder surfaceHolder, w wVar) {
            SurfaceHolder surfaceHolder2;
            AliPlayer s11;
            SurfaceView w11 = wVar.G;
            Surface surface = null;
            if (w11 != null) {
                surfaceHolder2 = w11.getHolder();
            } else {
                surfaceHolder2 = null;
            }
            if (surfaceHolder != surfaceHolder2 || wVar.D.get()) {
                return Unit.f74408a;
            }
            Surface surface2 = surfaceHolder.getSurface();
            if (surface2.isValid()) {
                surface = surface2;
            }
            if (!(surface == null || (s11 = wVar.f57348b) == null)) {
                s11.setSurface(surface);
            }
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit f(SurfaceHolder surfaceHolder, w wVar) {
            SurfaceHolder surfaceHolder2;
            SurfaceView w11 = wVar.G;
            if (w11 != null) {
                surfaceHolder2 = w11.getHolder();
            } else {
                surfaceHolder2 = null;
            }
            if (surfaceHolder != surfaceHolder2 || wVar.D.get()) {
                return Unit.f74408a;
            }
            AliPlayer s11 = wVar.f57348b;
            if (s11 != null) {
                s11.setSurface((Surface) null);
            }
            return Unit.f74408a;
        }

        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
            Intrinsics.h(surfaceHolder, "holder");
            w wVar = this.f57382a;
            wVar.a0(new z(surfaceHolder, wVar));
        }

        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Intrinsics.h(surfaceHolder, "holder");
            w wVar = this.f57382a;
            wVar.a0(new x(surfaceHolder, wVar));
        }

        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.h(surfaceHolder, "holder");
            w wVar = this.f57382a;
            wVar.c0(new y(surfaceHolder, wVar));
        }
    }

    /* compiled from: source */
    public static final class h implements TextureView.SurfaceTextureListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f57383a;

        h(w wVar) {
            this.f57383a = wVar;
        }

        /* access modifiers changed from: private */
        public static final Unit d(TextureView textureView, w wVar, SurfaceTexture surfaceTexture) {
            if (textureView == null || textureView != wVar.F || textureView.getSurfaceTexture() != surfaceTexture || wVar.D.get()) {
                return Unit.f74408a;
            }
            Surface surface = new Surface(surfaceTexture);
            if (surface.isValid()) {
                wVar.I();
                wVar.H = surface;
                AliPlayer s11 = wVar.f57348b;
                if (s11 != null) {
                    s11.setSurface(surface);
                }
            } else {
                surface.release();
            }
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit e(TextureView textureView, w wVar) {
            if (textureView == null || textureView != wVar.F || wVar.D.get()) {
                return Unit.f74408a;
            }
            AliPlayer s11 = wVar.f57348b;
            if (s11 != null) {
                s11.setSurface((Surface) null);
            }
            Surface y10 = wVar.H;
            if (y10 != null) {
                y10.release();
            }
            wVar.H = null;
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit f(TextureView textureView, w wVar, SurfaceTexture surfaceTexture) {
            if (textureView == null || textureView != wVar.F || textureView.getSurfaceTexture() != surfaceTexture || wVar.D.get()) {
                return Unit.f74408a;
            }
            AliPlayer s11 = wVar.f57348b;
            if (s11 != null) {
                s11.surfaceChanged();
            }
            return Unit.f74408a;
        }

        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            Intrinsics.h(surfaceTexture, "surfaceTexture");
            TextureView z10 = this.f57383a.F;
            w wVar = this.f57383a;
            wVar.a0(new b0(z10, wVar, surfaceTexture));
        }

        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Intrinsics.h(surfaceTexture, "surfaceTexture");
            TextureView z10 = this.f57383a.F;
            w wVar = this.f57383a;
            wVar.a0(new c0(z10, wVar));
            return false;
        }

        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            Intrinsics.h(surfaceTexture, "surfaceTexture");
            TextureView z10 = this.f57383a.F;
            w wVar = this.f57383a;
            wVar.a0(new a0(z10, wVar, surfaceTexture));
        }

        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            Intrinsics.h(surfaceTexture, "surfaceTexture");
        }
    }

    public w(Context context, bo.d dVar) {
        String str;
        boolean z10;
        bo.d dVar2;
        Intrinsics.h(context, "context");
        this.f57361o = context;
        AliPlayer createAliPlayer = AliPlayerFactory.createAliPlayer(context);
        if (dVar != null) {
            str = dVar.o();
        } else {
            str = null;
        }
        createAliPlayer.setTraceId(str);
        boolean z11 = true;
        if (dVar != null) {
            z10 = dVar.e();
        } else {
            z10 = true;
        }
        createAliPlayer.enableHardwareDecoder(z10);
        this.f57348b = createAliPlayer;
        if (dVar == null || dVar.i()) {
            N();
        }
        if (dVar == null) {
            dVar2 = bo.b.f50376a.a();
        } else {
            dVar2 = dVar;
        }
        setPlayerConfig(dVar2);
        P(dVar != null ? dVar.j() : z11);
    }

    private final void F() {
        SurfaceHolder holder;
        SurfaceView surfaceView = this.G;
        if (!(surfaceView == null || (holder = surfaceView.getHolder()) == null)) {
            holder.removeCallback(this.I);
        }
        this.G = null;
        TextureView textureView = this.F;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.J) {
                textureView = null;
            }
            if (textureView != null) {
                textureView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) null);
            }
        }
        this.F = null;
    }

    /* access modifiers changed from: private */
    public static final Unit G(w wVar) {
        wVar.I();
        wVar.F();
        return Unit.f74408a;
    }

    private final void H(long j11) {
        long j12 = this.A;
        if (j12 >= 0) {
            long g11 = RangesKt.g(j11, j12);
            long j13 = this.A;
            if (g11 > j13) {
                this.f57372z.add(new c(j13, g11));
            }
            this.A = -1;
        }
    }

    /* access modifiers changed from: private */
    public final void I() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setSurface((Surface) null);
        }
        Surface surface = this.H;
        if (surface != null) {
            surface.release();
        }
        this.H = null;
    }

    private final long K() {
        int f11 = RangesKt.f(this.f57363q, 0) + RangesKt.f(this.f57364r, 0);
        if (f11 > 0) {
            return (long) f11;
        }
        return 800000;
    }

    private final boolean L(PlayError playError) {
        Integer errorCode;
        Integer errorCode2 = playError.getErrorCode();
        if ((errorCode2 == null || errorCode2.intValue() != 537133057) && ((errorCode = playError.getErrorCode()) == null || errorCode.intValue() != 537133058)) {
            return false;
        }
        if (this.C) {
            oo.e.f62915a.a(this.f57347a, "aliyun 已经切过软解，还是出错不再处理", true);
            return false;
        }
        oo.e.f62915a.c(this.f57347a, "aliyun onError -- 解码失败，强制切到软解", true);
        f fVar = this.f57350d;
        if (fVar != null) {
            fVar.onAliyunDecodeErrorChangeSoftwareDecoder(this.f57353g);
        }
        for (f onAliyunDecodeErrorChangeSoftwareDecoder : this.f57360n) {
            onAliyunDecodeErrorChangeSoftwareDecoder.onAliyunDecodeErrorChangeSoftwareDecoder(this.f57353g);
        }
        ao.e eVar = this.f57353g;
        this.C = true;
        a0(new m(this, eVar));
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit M(w wVar, ao.e eVar) {
        if (wVar.D.get()) {
            return Unit.f74408a;
        }
        wVar.stop();
        wVar.reset();
        AliPlayer aliPlayer = wVar.f57348b;
        if (aliPlayer != null) {
            aliPlayer.enableHardwareDecoder(false);
        }
        if (eVar != null) {
            wVar.setDataSource(eVar);
            wVar.C = true;
            wVar.prepare();
        }
        return Unit.f74408a;
    }

    private final void N() {
        this.f57349c = new c(new e(this), new h(this));
    }

    /* access modifiers changed from: private */
    public static final Unit O(w wVar, boolean z10) {
        f fVar = wVar.f57350d;
        if (fVar != null) {
            fVar.onFocusChange(z10);
        }
        for (f onFocusChange : wVar.f57360n) {
            onFocusChange.onFocusChange(z10);
        }
        return Unit.f74408a;
    }

    private final void P(boolean z10) {
        boolean z11;
        bo.b bVar = bo.b.f50376a;
        bo.d a11 = bVar.a();
        if (!bVar.c() || !z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        g0(a11, z11);
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setOnRenderingStartListener(new p(this));
        }
        AliPlayer aliPlayer2 = this.f57348b;
        if (aliPlayer2 != null) {
            aliPlayer2.setOnVideoSizeChangedListener(new q(this));
        }
        AliPlayer aliPlayer3 = this.f57348b;
        if (aliPlayer3 != null) {
            aliPlayer3.setOnErrorListener(new r(this));
        }
        AliPlayer aliPlayer4 = this.f57348b;
        if (aliPlayer4 != null) {
            aliPlayer4.setOnLoadingStatusListener(new f(this));
        }
        AliPlayer aliPlayer5 = this.f57348b;
        if (aliPlayer5 != null) {
            aliPlayer5.setOnPreparedListener(new s(this));
        }
        AliPlayer aliPlayer6 = this.f57348b;
        if (aliPlayer6 != null) {
            aliPlayer6.setOnInfoListener(new t(this));
        }
        AliPlayer aliPlayer7 = this.f57348b;
        if (aliPlayer7 != null) {
            aliPlayer7.setOnStateChangedListener(new u(this));
        }
        AliPlayer aliPlayer8 = this.f57348b;
        if (aliPlayer8 != null) {
            aliPlayer8.setOnSeekCompleteListener(new v(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void Q(w wVar, ErrorInfo errorInfo) {
        if (!wVar.D.get()) {
            ErrorCode code = errorInfo.getCode();
            String msg = errorInfo.getMsg();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onError code:");
            sb2.append(code);
            sb2.append(",msg:");
            sb2.append(msg);
            PlayError playError = new PlayError(Integer.valueOf(errorInfo.getCode().getValue()), errorInfo.getMsg());
            if (!wVar.L(playError)) {
                f fVar = wVar.f57350d;
                if (fVar != null) {
                    fVar.onPlayError(playError, wVar.f57353g);
                }
                for (f onPlayError : wVar.f57360n) {
                    onPlayError.onPlayError(playError, wVar.f57353g);
                }
                if (errorInfo.getCode() == ErrorCode.ERROR_DECODE_AUDIO) {
                    wVar.prepare();
                    wVar.play();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void R(w wVar) {
        if (!wVar.D.get()) {
            wVar.f57358l = true;
            if (!wVar.C || wVar.f57362p <= 0) {
                f fVar = wVar.f57350d;
                if (fVar != null) {
                    fVar.onPrepare(wVar.f57353g);
                }
                for (f onPrepare : wVar.f57360n) {
                    onPrepare.onPrepare(wVar.f57353g);
                }
                return;
            }
            oo.e.f62915a.a(wVar.f57347a, "aliyun onPrepare 内部的解码切换，已有播放进度，直接播放", true);
            wVar.seekTo(wVar.f57362p);
            wVar.play();
        }
    }

    /* access modifiers changed from: private */
    public static final void S(w wVar, InfoBean infoBean) {
        if (!wVar.D.get()) {
            long extraValue = infoBean.getExtraValue();
            if (infoBean.getCode() == InfoCode.CurrentPosition) {
                wVar.f57362p = extraValue;
                wVar.B = extraValue;
                wVar.e0();
                f fVar = wVar.f57350d;
                if (fVar != null) {
                    fVar.onProgress(extraValue, wVar.f57353g);
                }
                for (f onProgress : wVar.f57360n) {
                    onProgress.onProgress(extraValue, wVar.f57353g);
                }
            }
            if (infoBean.getCode() == InfoCode.LoopingStart) {
                f fVar2 = wVar.f57350d;
                if (fVar2 != null) {
                    fVar2.onLoopingStart();
                }
                for (f onLoopingStart : wVar.f57360n) {
                    onLoopingStart.onLoopingStart();
                }
            }
            if (infoBean.getCode() == InfoCode.BufferedPosition) {
                wVar.f57367u = extraValue;
                wVar.f57368v = SystemClock.elapsedRealtime();
                f fVar3 = wVar.f57350d;
                if (fVar3 != null) {
                    fVar3.onBufferedPosition(extraValue, wVar.f57353g);
                }
                for (f onBufferedPosition : wVar.f57360n) {
                    onBufferedPosition.onBufferedPosition(extraValue, wVar.f57353g);
                }
            }
            if (infoBean.getCode() == InfoCode.SwitchToSoftwareVideoDecoder) {
                oo.e.f62915a.e(wVar.f57347a, "aliyun 硬解失败，自动切换到软件", true);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void T(w wVar, int i11) {
        boolean z10;
        if (!wVar.D.get()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setOnStateChangedListener status:");
            sb2.append(i11);
            boolean z11 = false;
            if (i11 == 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            wVar.f57354h = z10;
            f fVar = wVar.f57350d;
            if (fVar != null) {
                fVar.onIsPlayingChanged(z10);
            }
            for (f onIsPlayingChanged : wVar.f57360n) {
                onIsPlayingChanged.onIsPlayingChanged(wVar.f57354h);
            }
            if (i11 == 6) {
                z11 = true;
            }
            wVar.f57357k = z11;
            c cVar = wVar.f57349c;
            if (cVar != null) {
                cVar.f(wVar.f57354h);
            }
            if (i11 == 3) {
                wVar.k0(wVar.f57362p);
                f fVar2 = wVar.f57350d;
                if (fVar2 != null) {
                    fVar2.onVideoStart(wVar.f57353g);
                }
                for (f onVideoStart : wVar.f57360n) {
                    onVideoStart.onVideoStart(wVar.f57353g);
                }
            } else if (i11 == 4) {
                wVar.H(wVar.f57362p);
                wVar.e0();
                f fVar3 = wVar.f57350d;
                if (fVar3 != null) {
                    fVar3.onVideoPause(wVar.f57353g);
                }
                for (f onVideoPause : wVar.f57360n) {
                    onVideoPause.onVideoPause(wVar.f57353g);
                }
            } else if (i11 == 5) {
                wVar.H(wVar.f57362p);
                wVar.e0();
                wVar.Y("stopped");
            } else if (i11 == 6) {
                wVar.H(wVar.f57362p);
                wVar.e0();
                wVar.Y(MediaItem.MUSIC_FLOAT_STATE_COMPLETION);
                f fVar4 = wVar.f57350d;
                if (fVar4 != null) {
                    fVar4.onCompletion(wVar.f57353g);
                }
                for (f onCompletion : wVar.f57360n) {
                    onCompletion.onCompletion(wVar.f57353g);
                }
            } else if (i11 == 7) {
                wVar.H(wVar.f57362p);
                wVar.e0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U(w wVar) {
        if (!wVar.D.get()) {
            f fVar = wVar.f57350d;
            if (fVar != null) {
                fVar.setOnSeekCompleteListener();
            }
            for (f onSeekCompleteListener : wVar.f57360n) {
                onSeekCompleteListener.setOnSeekCompleteListener();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void V(w wVar) {
        MediaInfo mediaInfo;
        List<TrackInfo> trackInfos;
        int i11;
        if (!wVar.D.get()) {
            AliPlayer aliPlayer = wVar.f57348b;
            if (!(aliPlayer == null || (mediaInfo = aliPlayer.getMediaInfo()) == null || (trackInfos = mediaInfo.getTrackInfos()) == null)) {
                for (TrackInfo trackInfo : trackInfos) {
                    oo.e eVar = oo.e.f62915a;
                    String str = wVar.f57347a;
                    String j11 = o.j(trackInfo);
                    eVar.a(str, "setOnInfoListener onRenderFirstFrame " + j11, true);
                    TrackInfo.Type type = trackInfo.mType;
                    if (type == null) {
                        i11 = -1;
                    } else {
                        i11 = d.f57378a[type.ordinal()];
                    }
                    if (i11 == 1) {
                        int i12 = trackInfo.videoBitrate;
                        wVar.f57363q = i12;
                        f fVar = wVar.f57350d;
                        if (fVar != null) {
                            fVar.onTracksVideoBitrateChange(i12);
                        }
                        for (f onTracksVideoBitrateChange : wVar.f57360n) {
                            onTracksVideoBitrateChange.onTracksVideoBitrateChange(wVar.f57363q);
                        }
                    } else if (i11 == 2) {
                        int i13 = trackInfo.videoBitrate;
                        wVar.f57364r = i13;
                        f fVar2 = wVar.f57350d;
                        if (fVar2 != null) {
                            fVar2.onTracksAudioBitrateChange(i13);
                        }
                        for (f onTracksAudioBitrateChange : wVar.f57360n) {
                            onTracksAudioBitrateChange.onTracksAudioBitrateChange(wVar.f57364r);
                        }
                    }
                }
            }
            int i14 = wVar.f57363q;
            int i15 = wVar.f57364r;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setOnInfoListener onRenderFirstFrame，videoBitrate:");
            sb2.append(i14);
            sb2.append(", audioBitrate:");
            sb2.append(i15);
            f fVar3 = wVar.f57350d;
            if (fVar3 != null) {
                fVar3.onRenderFirstFrame();
            }
            for (f onRenderFirstFrame : wVar.f57360n) {
                onRenderFirstFrame.onRenderFirstFrame();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W(w wVar, int i11, int i12) {
        if (!wVar.D.get()) {
            f fVar = wVar.f57350d;
            if (fVar != null) {
                fVar.onVideoSizeChanged(i11, i12);
            }
            for (f onVideoSizeChanged : wVar.f57360n) {
                onVideoSizeChanged.onVideoSizeChanged(i11, i12);
            }
        }
    }

    private final void X() {
        boolean z10;
        long j11;
        boolean z11;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long g11 = RangesKt.g(this.f57362p, 0);
        if (elapsedRealtime - this.f57368v <= 2000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            j11 = RangesKt.g(this.f57367u, g11);
        } else {
            j11 = g11;
        }
        long g12 = RangesKt.g(j11 - g11, 0);
        double k11 = RangesKt.k((((double) g12) * 100.0d) / ((double) this.f57365s), 0.0d, 100.0d);
        this.f57359m = Double.valueOf(k11);
        if (g12 >= this.f57365s - this.f57366t) {
            z11 = true;
        } else {
            z11 = false;
        }
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(k11)}, 1));
        Intrinsics.g(format, "format(...)");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("aliyun-buffer-pool scene=release, current=");
        sb2.append(g11);
        sb2.append(", bufferedPosition=");
        sb2.append(j11);
        sb2.append(", bufferedMs=");
        sb2.append(g12);
        sb2.append(", poolPercent=");
        sb2.append(format);
        sb2.append(", isPoolFull=");
        sb2.append(z11);
        sb2.append(", bufferedFresh=");
        sb2.append(z10);
    }

    private final void Y(String str) {
        String str2;
        a J2 = J();
        Double c11 = J2.c();
        if (c11 != null) {
            double doubleValue = c11.doubleValue();
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            str2 = String.format("%.4f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1));
            Intrinsics.g(str2, "format(...)");
        } else {
            str2 = "null";
        }
        long b11 = J2.b();
        long a11 = J2.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("aliyun-bw scene=");
        sb2.append(str);
        sb2.append(", downloadBytes=");
        sb2.append(b11);
        sb2.append(", consumedEstimated=");
        sb2.append(a11);
        sb2.append(", redundancyRate=");
        sb2.append(str2);
    }

    private final void Z() {
        this.f57369w = -1;
        this.f57370x = -1;
        this.f57371y = 0;
        this.f57372z.clear();
        this.A = -1;
        this.B = 0;
    }

    /* access modifiers changed from: private */
    public final void a0(Function0 function0) {
        Handler handler = this.E;
        if (handler == null || Intrinsics.c(Thread.currentThread(), handler.getLooper().getThread())) {
            function0.invoke();
        } else {
            handler.post(new k(function0));
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public final void c0(Function0 function0) {
        Handler handler = this.E;
        if (handler == null || Intrinsics.c(Thread.currentThread(), handler.getLooper().getThread())) {
            function0.invoke();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new l(function0, countDownLatch))) {
            oo.e.f62915a.c(this.f57347a, "Surface detach post failed", true);
            return;
        }
        try {
            if (!countDownLatch.await(500, TimeUnit.MILLISECONDS)) {
                oo.e.f62915a.c(this.f57347a, "Surface detach timeout", true);
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            oo.e.f62915a.c(this.f57347a, "Surface detach interrupted", true);
        }
    }

    /* access modifiers changed from: private */
    public static final void d0(Function0 function0, CountDownLatch countDownLatch) {
        try {
            function0.invoke();
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void e0() {
        long uidRxBytes = TrafficStats.getUidRxBytes(this.f57361o.getApplicationInfo().uid);
        if (uidRxBytes > 0 && uidRxBytes != -1) {
            if (this.f57369w < 0) {
                this.f57369w = uidRxBytes;
                this.f57370x = uidRxBytes;
                return;
            }
            long j11 = this.f57370x;
            if (j11 >= 0 && uidRxBytes >= j11) {
                this.f57371y += uidRxBytes - j11;
            }
            this.f57370x = uidRxBytes;
        }
    }

    private final void g0(bo.d dVar, boolean z10) {
        String str;
        CacheConfig cacheConfig = new CacheConfig();
        cacheConfig.mEnable = z10;
        cacheConfig.mMaxDurationS = 120;
        File externalCacheDir = this.f57361o.getExternalCacheDir();
        if (externalCacheDir != null) {
            str = externalCacheDir.getAbsolutePath();
        } else {
            str = null;
        }
        String str2 = str + File.separator + "video_cache";
        cacheConfig.mDir = str2;
        cacheConfig.mMaxSizeMB = dVar.a();
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setCacheConfig(cacheConfig);
        }
        try {
            Result.Companion companion = Result.Companion;
            AliPlayerGlobalSettings.enableLocalCache(z10, 0, str2);
            AliPlayerGlobalSettings.setCacheUrlHashCallback(new j());
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final String h0(String str) {
        try {
            URI uri = new URI(str);
            d.a aVar = oo.d.f62913a;
            String uri2 = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), (String) null, uri.getFragment()).toString();
            Intrinsics.g(uri2, "toString(...)");
            return aVar.a(uri2);
        } catch (Exception unused) {
            d.a aVar2 = oo.d.f62913a;
            if (str == null) {
                str = "";
            }
            return aVar2.a(str);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i0(SurfaceHolder surfaceHolder, w wVar) {
        SurfaceHolder surfaceHolder2;
        AliPlayer aliPlayer;
        SurfaceView surfaceView = wVar.G;
        Surface surface = null;
        if (surfaceView != null) {
            surfaceHolder2 = surfaceView.getHolder();
        } else {
            surfaceHolder2 = null;
        }
        if (surfaceHolder != surfaceHolder2 || wVar.D.get()) {
            return Unit.f74408a;
        }
        Surface surface2 = surfaceHolder.getSurface();
        if (surface2.isValid()) {
            surface = surface2;
        }
        if (!(surface == null || (aliPlayer = wVar.f57348b) == null)) {
            aliPlayer.setSurface(surface);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j0(TextureView textureView, w wVar, SurfaceTexture surfaceTexture) {
        if (textureView != wVar.F || wVar.D.get()) {
            return Unit.f74408a;
        }
        Surface surface = new Surface(surfaceTexture);
        if (surface.isValid()) {
            Surface surface2 = wVar.H;
            if (surface2 != null) {
                surface2.release();
            }
            wVar.H = surface;
            AliPlayer aliPlayer = wVar.f57348b;
            if (aliPlayer != null) {
                aliPlayer.setSurface(surface);
            }
        } else {
            surface.release();
        }
        return Unit.f74408a;
    }

    private final void k0(long j11) {
        if (this.A < 0) {
            this.A = RangesKt.g(j11, 0);
        }
    }

    private final void l0(boolean z10) {
        Handler handler;
        if (z10) {
            Thread currentThread = Thread.currentThread();
            if (currentThread instanceof HandlerThread) {
                handler = new Handler(((HandlerThread) currentThread).getLooper());
            } else {
                handler = new Handler(Looper.getMainLooper());
            }
            this.E = handler;
        }
    }

    private final long m0() {
        long j11 = 0;
        for (c cVar : this.f57372z) {
            j11 += RangesKt.g(cVar.a() - cVar.b(), 0);
        }
        long j12 = this.A;
        if (j12 < 0) {
            return j11;
        }
        long j13 = this.B;
        if (j13 > j12) {
            return j11 + (j13 - j12);
        }
        return j11;
    }

    public final a J() {
        Double d11;
        long m02 = (long) ((((double) m0()) / 1000.0d) * (((double) K()) / 8.0d));
        if (m02 <= 0) {
            d11 = null;
        } else {
            long j11 = this.f57371y;
            d11 = Double.valueOf(((double) (j11 - m02)) / ((double) j11));
        }
        if (d11 != null && d11.doubleValue() < 0.0d) {
            d11 = Double.valueOf(0.0d);
        }
        return new a(this.f57371y, m02, d11);
    }

    public boolean addDataSource(ao.e eVar) {
        return g.b.a(this, eVar);
    }

    public void addPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.f57360n.contains(fVar)) {
            this.f57360n.add(fVar);
        }
    }

    public void changeTrackSelection(mo.d dVar, int i11) {
        g.b.c(this, dVar, i11);
    }

    public void clearScreen() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.clearScreen();
        }
    }

    public void clearSurfaceOnly() {
        a0(new o(this));
    }

    public ao.e currentMediaSource() {
        return this.f57353g;
    }

    public void enableHardwareDecoder(boolean z10) {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.enableHardwareDecoder(z10);
        }
    }

    public final void f0(e eVar) {
        this.f57351e = eVar;
    }

    public Pair getBitrate() {
        return new Pair(Integer.valueOf(this.f57363q), Integer.valueOf(this.f57364r));
    }

    public long getCurrentPosition() {
        return this.f57362p;
    }

    public mo.c getCurrentTracks() {
        return g.b.h(this);
    }

    public mo.b getCurrentVideoFormat() {
        return g.b.i(this);
    }

    public Object getDownloadBitrate() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return aliPlayer.getOption(IPlayer.Option.DownloadBitrate);
        }
        return null;
    }

    public long getDuration() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return aliPlayer.getDuration();
        }
        return 0;
    }

    public int getVideoHeight() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return aliPlayer.getVideoHeight();
        }
        return g.b.k(this);
    }

    public int getVideoWidth() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return aliPlayer.getVideoWidth();
        }
        return g.b.l(this);
    }

    public Float getVolume() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return Float.valueOf(aliPlayer.getVolume());
        }
        return null;
    }

    public boolean isComplete() {
        return this.f57357k;
    }

    public boolean isLoading() {
        return this.f57355i;
    }

    public boolean isMute() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            return aliPlayer.isMute();
        }
        return false;
    }

    public boolean isPlaying() {
        return this.f57354h;
    }

    public boolean isPrepared() {
        return this.f57358l;
    }

    public void pause() {
        c cVar = this.f57349c;
        if (cVar != null) {
            cVar.g(true);
        }
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.pause();
        }
        c cVar2 = this.f57349c;
        if (cVar2 != null) {
            cVar2.b();
        }
    }

    public void play() {
        f fVar = this.f57350d;
        if (fVar != null) {
            fVar.initPlayer();
        }
        for (f initPlayer : this.f57360n) {
            initPlayer.initPlayer();
        }
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.start();
        }
        c cVar = this.f57349c;
        if (cVar != null) {
            cVar.g(false);
        }
        c cVar2 = this.f57349c;
        if (cVar2 != null) {
            cVar2.e();
        }
    }

    public void prepare() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.prepare();
        }
        this.f57356j = false;
    }

    public void release(String str) {
        g.b.o(this, str);
    }

    public boolean removeDataSource(ao.e eVar) {
        return g.b.p(this, eVar);
    }

    public void removePlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f57360n.remove(fVar);
    }

    public boolean requestForce() {
        return g.b.r(this);
    }

    public void reset() {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.stop();
        }
        AliPlayer aliPlayer2 = this.f57348b;
        if (aliPlayer2 != null) {
            aliPlayer2.reset();
        }
        AliPlayer aliPlayer3 = this.f57348b;
        if (aliPlayer3 != null) {
            aliPlayer3.clearScreen();
        }
        c cVar = this.f57349c;
        if (cVar != null) {
            cVar.b();
        }
        if (!this.f57356j) {
            f fVar = this.f57350d;
            if (fVar != null) {
                fVar.onPlayerReset();
            }
            for (f onPlayerReset : this.f57360n) {
                onPlayerReset.onPlayerReset();
            }
        }
        this.f57356j = true;
        this.f57358l = false;
        this.C = false;
    }

    public void seekTo(String str, long j11) {
        g.b.s(this, str, j11);
    }

    public void setDataSource(ao.e eVar) {
        Intrinsics.h(eVar, "mediaSource");
        Z();
        this.f57367u = 0;
        this.f57368v = 0;
        UrlSource urlSource = new UrlSource();
        String k11 = eVar.k();
        this.f57352f = k11;
        this.f57353g = eVar;
        urlSource.setUri(k11);
        f fVar = this.f57350d;
        if (fVar != null) {
            fVar.onSetDataSource();
        }
        for (f onSetDataSource : this.f57360n) {
            onSetDataSource.onSetDataSource();
        }
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setDataSource(urlSource);
        }
        this.f57358l = false;
        this.C = false;
    }

    public void setLooping(boolean z10) {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setLoop(z10);
        }
    }

    public void setMute(boolean z10) {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setMute(z10);
        }
    }

    public void setPlayerConfig(bo.d dVar) {
        PlayerConfig playerConfig;
        Intrinsics.h(dVar, "vodConfig");
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            playerConfig = aliPlayer.getConfig();
        } else {
            playerConfig = null;
        }
        Intrinsics.f(playerConfig, "null cannot be cast to non-null type com.aliyun.player.nativeclass.PlayerConfig");
        playerConfig.mClearFrameWhenStop = dVar.b();
        playerConfig.mEnableLocalCache = dVar.j();
        playerConfig.mPositionTimerIntervalMs = dVar.k();
        playerConfig.mMaxBufferDuration = dVar.g();
        playerConfig.mHighBufferDuration = dVar.f();
        playerConfig.mStartBufferDuration = dVar.n();
        playerConfig.mNetworkRetryCount = dVar.m();
        playerConfig.mNetworkTimeout = dVar.h();
        playerConfig.mDisableAudio = dVar.c();
        playerConfig.mDisableVideo = dVar.d();
        int g11 = dVar.g();
        Integer valueOf = Integer.valueOf(g11);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Aliplayer config:");
        sb2.append(valueOf);
        if (g11 > 0) {
            playerConfig.mMaxBufferDuration = g11;
        }
        AliPlayer aliPlayer2 = this.f57348b;
        if (aliPlayer2 != null) {
            aliPlayer2.setConfig(playerConfig);
        }
        this.f57365s = RangesKt.g((long) dVar.g(), 1);
    }

    public void setPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f57350d = fVar;
    }

    public void setScaleMode(ScaleMode scaleMode) {
        Intrinsics.h(scaleMode, "scaleMode");
        int i11 = d.f57379b[scaleMode.ordinal()];
        if (i11 == 1) {
            AliPlayer aliPlayer = this.f57348b;
            if (aliPlayer != null) {
                aliPlayer.setScaleMode(IPlayer.ScaleMode.SCALE_ASPECT_FILL);
            }
        } else if (i11 == 2) {
            AliPlayer aliPlayer2 = this.f57348b;
            if (aliPlayer2 != null) {
                aliPlayer2.setScaleMode(IPlayer.ScaleMode.SCALE_TO_FILL);
            }
        } else if (i11 == 3) {
            AliPlayer aliPlayer3 = this.f57348b;
            if (aliPlayer3 != null) {
                aliPlayer3.setScaleMode(IPlayer.ScaleMode.SCALE_ASPECT_FIT);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void setSpeed(float f11) {
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setSpeed(f11);
        }
    }

    public void setSurfaceView(SurfaceView surfaceView) {
        boolean z10;
        SurfaceHolder holder;
        I();
        F();
        this.G = surfaceView;
        if (surfaceView != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        l0(z10);
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.addCallback(this.I);
            a0(new n(holder, this));
        }
    }

    public void setTextureView(TextureView textureView) {
        boolean z10;
        SurfaceTexture surfaceTexture;
        I();
        F();
        this.F = textureView;
        if (textureView != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        l0(z10);
        if (textureView != null) {
            textureView.setSurfaceTextureListener(this.J);
        }
        if (textureView != null && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
            a0(new i(textureView, this, surfaceTexture));
        }
    }

    public void setVolume(float f11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setVolume   volume:");
        sb2.append(f11);
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setVolume(RangesKt.l(f11, 0.0f, 2.0f));
        }
    }

    public void stop() {
        this.f57352f = "";
        c cVar = this.f57349c;
        if (cVar != null) {
            cVar.g(true);
        }
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.stop();
        }
        c cVar2 = this.f57349c;
        if (cVar2 != null) {
            cVar2.b();
        }
        this.C = false;
    }

    public void release() {
        if (this.D.compareAndSet(false, true)) {
            f fVar = this.f57350d;
            ArrayList<f> arrayList = new ArrayList<>(this.f57360n);
            this.f57350d = null;
            this.f57360n.clear();
            long g11 = RangesKt.g(this.B, this.f57362p);
            this.f57362p = g11;
            this.B = g11;
            X();
            a J2 = J();
            e eVar = this.f57351e;
            if (eVar != null) {
                eVar.a(J2.c(), J2.b(), J2.a(), this.f57359m);
            }
            this.f57352f = "";
            H(this.f57362p);
            e0();
            Y("release");
            F();
            I();
            AliPlayer aliPlayer = this.f57348b;
            if (aliPlayer != null) {
                aliPlayer.setOnRenderingStartListener((IPlayer.OnRenderingStartListener) null);
            }
            AliPlayer aliPlayer2 = this.f57348b;
            if (aliPlayer2 != null) {
                aliPlayer2.setOnVideoSizeChangedListener((IPlayer.OnVideoSizeChangedListener) null);
            }
            AliPlayer aliPlayer3 = this.f57348b;
            if (aliPlayer3 != null) {
                aliPlayer3.setOnErrorListener((IPlayer.OnErrorListener) null);
            }
            AliPlayer aliPlayer4 = this.f57348b;
            if (aliPlayer4 != null) {
                aliPlayer4.setOnLoadingStatusListener((IPlayer.OnLoadingStatusListener) null);
            }
            AliPlayer aliPlayer5 = this.f57348b;
            if (aliPlayer5 != null) {
                aliPlayer5.setOnPreparedListener((IPlayer.OnPreparedListener) null);
            }
            AliPlayer aliPlayer6 = this.f57348b;
            if (aliPlayer6 != null) {
                aliPlayer6.setOnInfoListener((IPlayer.OnInfoListener) null);
            }
            AliPlayer aliPlayer7 = this.f57348b;
            if (aliPlayer7 != null) {
                aliPlayer7.setOnStateChangedListener((IPlayer.OnStateChangedListener) null);
            }
            AliPlayer aliPlayer8 = this.f57348b;
            if (aliPlayer8 != null) {
                aliPlayer8.setOnSeekCompleteListener((IPlayer.OnSeekCompleteListener) null);
            }
            AliPlayer aliPlayer9 = this.f57348b;
            if (aliPlayer9 != null) {
                aliPlayer9.release();
            }
            this.f57348b = null;
            if (fVar != null) {
                f.a.u(fVar, (ao.e) null, 1, (Object) null);
            }
            for (f u11 : arrayList) {
                f.a.u(u11, (ao.e) null, 1, (Object) null);
            }
            c cVar = this.f57349c;
            if (cVar != null) {
                cVar.b();
            }
            this.f57358l = false;
            this.C = false;
        }
    }

    public void seekTo(long j11) {
        H(this.f57362p);
        AliPlayer aliPlayer = this.f57348b;
        if (aliPlayer != null) {
            aliPlayer.setMaxAccurateSeekDelta(150000);
        }
        AliPlayer aliPlayer2 = this.f57348b;
        if (aliPlayer2 != null) {
            aliPlayer2.seekTo(j11, IPlayer.SeekMode.Accurate);
        }
        if (this.f57354h) {
            k0(j11);
        }
    }

    public void setAutoPlay(boolean z10) {
    }

    public void setVipResolution(boolean z10, int i11) {
    }
}
