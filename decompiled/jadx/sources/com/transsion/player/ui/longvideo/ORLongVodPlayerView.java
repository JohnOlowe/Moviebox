package com.transsion.player.ui.longvideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.cloud.config.utils.XLogUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.player.ui.longvideo.a;
import eo.e;
import eo.n;
import ko.e0;
import ko.l0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.b;
import mo.c;
import mo.d;

@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0012H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u0019\u00100\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u0010)J\u0017\u00107\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020*H\u0016¢\u0006\u0004\b7\u0010,J\u0017\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u0010)J\u000f\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u0010)J\u000f\u0010>\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010)J\u000f\u0010?\u001a\u00020\u0012H\u0016¢\u0006\u0004\b?\u0010)J\u000f\u0010@\u001a\u00020\u0012H\u0016¢\u0006\u0004\b@\u0010)J\u0019\u0010@\u001a\u00020\u00122\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\b@\u0010CJ\u000f\u0010D\u001a\u00020\u0012H\u0016¢\u0006\u0004\bD\u0010)J\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020EH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u0010\u000fJ\u000f\u0010L\u001a\u00020\rH\u0016¢\u0006\u0004\bL\u0010\u000fJ\u0017\u0010N\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\rH\u0016¢\u0006\u0004\bN\u0010'J\u000f\u0010O\u001a\u00020\rH\u0016¢\u0006\u0004\bO\u0010\u000fJ\u0017\u0010R\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0011\u0010T\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00122\u0006\u0010V\u001a\u00020\rH\u0016¢\u0006\u0004\bW\u0010'J\u0017\u0010X\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\bX\u0010'J\u001b\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0YH\u0016¢\u0006\u0004\bZ\u0010[J\u0011\u0010]\u001a\u0004\u0018\u00010\\H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\rH\u0016¢\u0006\u0004\b_\u0010\u000fJ\u0011\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020EH\u0016¢\u0006\u0004\bc\u0010JJ\u0011\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010j\u001a\u00020\u00122\u0006\u0010h\u001a\u00020g2\u0006\u0010i\u001a\u00020\nH\u0016¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\u00122\u0006\u0010l\u001a\u00020PH\u0016¢\u0006\u0004\bm\u0010SJ\u0017\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010t\u001a\u00020\u00122\u0006\u0010r\u001a\u00020\r2\u0006\u0010s\u001a\u00020\nH\u0016¢\u0006\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010{R\u0016\u0010~\u001a\u00020|8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010}R\u0019\u0010\u0001\u001a\u000208\u0002@\u0002X.¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/player/ui/longvideo/ORLongVodPlayerView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/player/ui/longvideo/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "()Z", "Landroid/view/View;", "gestureView", "", "c", "(Landroid/view/View;)V", "Lbo/a;", "config", "Lcom/transsion/player/ui/ORPlayerView;", "playerView", "initLongVodPlayer", "(Lbo/a;Lcom/transsion/player/ui/ORPlayerView;)V", "Lcom/transsion/player/orplayer/g;", "orPlayer", "setExistPlayer", "(Lbo/a;Lcom/transsion/player/orplayer/g;Lcom/transsion/player/ui/ORPlayerView;)V", "getOrPlayer", "()Lcom/transsion/player/orplayer/g;", "Lcom/transsion/player/ui/longvideo/a$b;", "listener", "setGestureListener", "(Lcom/transsion/player/ui/longvideo/a$b;)V", "enable", "enableGesture", "(Z)V", "onAttachedToWindow", "()V", "Lcom/transsion/player/orplayer/f;", "addPlayerListener", "(Lcom/transsion/player/orplayer/f;)V", "removePlayerListener", "Landroid/view/SurfaceView;", "surfaceView", "setSurfaceView", "(Landroid/view/SurfaceView;)V", "Landroid/view/TextureView;", "textureView", "setTextureView", "(Landroid/view/TextureView;)V", "clearSurfaceOnly", "setPlayerListener", "Lao/e;", "mediaSource", "setDataSource", "(Lao/e;)V", "prepare", "play", "pause", "stop", "release", "", "id", "(Ljava/lang/String;)V", "reset", "", "mills", "seekTo", "(J)V", "getDuration", "()J", "isPlaying", "isComplete", "isLoop", "setLooping", "isMute", "", "volume", "setVolume", "(F)V", "getVolume", "()Ljava/lang/Float;", "isAutoPlay", "setAutoPlay", "enableHardwareDecoder", "Lkotlin/Pair;", "getBitrate", "()Lkotlin/Pair;", "", "getDownloadBitrate", "()Ljava/lang/Object;", "requestForce", "Lmo/c;", "getCurrentTracks", "()Lmo/c;", "getCurrentPosition", "Lmo/b;", "getCurrentVideoFormat", "()Lmo/b;", "Lmo/d;", "mediaTrackGroup", "index", "changeTrackSelection", "(Lmo/d;I)V", "speed", "setSpeed", "Lcom/transsion/player/enum/ScaleMode;", "scaleMode", "setScaleMode", "(Lcom/transsion/player/enum/ScaleMode;)V", "isVipSubscriber", "vipResolution", "setVipResolution", "(ZI)V", "a", "Lcom/transsion/player/ui/longvideo/a$b;", "gestureListener", "b", "Lcom/transsion/player/orplayer/g;", "Lbo/a;", "Leo/e;", "Leo/e;", "gestureControl", "Leo/n;", "e", "Leo/n;", "volumeControl", "PlayerView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ORLongVodPlayerView extends FrameLayout implements a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public a.b f57460a;

    /* renamed from: b  reason: collision with root package name */
    private g f57461b;

    /* renamed from: c  reason: collision with root package name */
    private bo.a f57462c;

    /* renamed from: d  reason: collision with root package name */
    private e f57463d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public n f57464e;

    /* compiled from: source */
    public static final class a implements e.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f57465a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f57466b;

        /* renamed from: c  reason: collision with root package name */
        private int f57467c;

        /* renamed from: d  reason: collision with root package name */
        private float f57468d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ORLongVodPlayerView f57469e;

        a(ORLongVodPlayerView oRLongVodPlayerView) {
            this.f57469e = oRLongVodPlayerView;
        }

        public void a() {
            a.b access$getGestureListener$p = this.f57469e.f57460a;
            if (access$getGestureListener$p != null) {
                access$getGestureListener$p.a();
            }
        }

        public void b(float f11, float f12) {
            a.b access$getGestureListener$p = this.f57469e.f57460a;
            if (access$getGestureListener$p != null) {
                access$getGestureListener$p.b(f11, f12);
            }
        }

        public void c(float f11, float f12) {
            n nVar = null;
            if (!this.f57466b) {
                n access$getVolumeControl$p = this.f57469e.f57464e;
                if (access$getVolumeControl$p == null) {
                    Intrinsics.z("volumeControl");
                    access$getVolumeControl$p = null;
                }
                access$getVolumeControl$p.f(false);
                n access$getVolumeControl$p2 = this.f57469e.f57464e;
                if (access$getVolumeControl$p2 == null) {
                    Intrinsics.z("volumeControl");
                    access$getVolumeControl$p2 = null;
                }
                this.f57468d = access$getVolumeControl$p2.b();
                this.f57466b = true;
            }
            float height = ((f11 - f12) * ((float) 2)) / ((float) this.f57469e.getHeight());
            n access$getVolumeControl$p3 = this.f57469e.f57464e;
            if (access$getVolumeControl$p3 == null) {
                Intrinsics.z("volumeControl");
            } else {
                nVar = access$getVolumeControl$p3;
            }
            nVar.a(this.f57468d, height);
        }

        public void d(float f11, float f12) {
            n nVar = null;
            if (!this.f57465a) {
                n access$getVolumeControl$p = this.f57469e.f57464e;
                if (access$getVolumeControl$p == null) {
                    Intrinsics.z("volumeControl");
                    access$getVolumeControl$p = null;
                }
                access$getVolumeControl$p.f(false);
                n access$getVolumeControl$p2 = this.f57469e.f57464e;
                if (access$getVolumeControl$p2 == null) {
                    Intrinsics.z("volumeControl");
                    access$getVolumeControl$p2 = null;
                }
                this.f57467c = access$getVolumeControl$p2.c();
                this.f57465a = true;
            }
            n access$getVolumeControl$p3 = this.f57469e.f57464e;
            if (access$getVolumeControl$p3 == null) {
                Intrinsics.z("volumeControl");
            } else {
                nVar = access$getVolumeControl$p3;
            }
            nVar.d(f11, f12, this.f57469e.getHeight());
        }

        public void e() {
            a.b access$getGestureListener$p = this.f57469e.f57460a;
            if (access$getGestureListener$p != null) {
                access$getGestureListener$p.c();
            }
            this.f57465a = false;
            this.f57466b = false;
        }

        public void onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a.b access$getGestureListener$p = this.f57469e.f57460a;
            if (access$getGestureListener$p != null) {
                access$getGestureListener$p.onDoubleTap(motionEvent);
            }
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a.b access$getGestureListener$p = this.f57469e.f57460a;
            if (access$getGestureListener$p != null) {
                access$getGestureListener$p.onLongPress(motionEvent);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ORLongVodPlayerView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void c(View view) {
        n.a aVar = n.f61270a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        this.f57464e = aVar.a(context, this);
        e eVar = new e(getContext(), view);
        this.f57463d = eVar;
        eVar.s(new a(this));
    }

    private final boolean d() {
        if (getChildCount() == 0) {
            return true;
        }
        return false;
    }

    public boolean addDataSource(ao.e eVar) {
        return a.C0692a.a(this, eVar);
    }

    public void addPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.addPlayerListener(fVar);
        }
    }

    public void changeTrackSelection(d dVar, int i11) {
        Intrinsics.h(dVar, "mediaTrackGroup");
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.changeTrackSelection(dVar, i11);
        }
    }

    public void clearScreen() {
        a.C0692a.b(this);
    }

    public void clearSurfaceOnly() {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.clearSurfaceOnly();
        }
    }

    public ao.e currentMediaSource() {
        return a.C0692a.c(this);
    }

    public void enableGesture(boolean z10) {
        e eVar = this.f57463d;
        if (eVar == null) {
            Intrinsics.z("gestureControl");
            eVar = null;
        }
        eVar.l(z10);
    }

    public void enableHardwareDecoder(boolean z10) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.enableHardwareDecoder(z10);
        }
    }

    public Pair<Integer, Integer> getBitrate() {
        Pair<Integer, Integer> bitrate;
        g gVar = this.f57461b;
        if (gVar == null || (bitrate = gVar.getBitrate()) == null) {
            return new Pair<>(0, 0);
        }
        return bitrate;
    }

    public long getCurrentPosition() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getCurrentPosition();
        }
        return 0;
    }

    public c getCurrentTracks() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getCurrentTracks();
        }
        return null;
    }

    public b getCurrentVideoFormat() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getCurrentVideoFormat();
        }
        return null;
    }

    public Object getDownloadBitrate() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getDownloadBitrate();
        }
        return null;
    }

    public long getDuration() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getDuration();
        }
        return 0;
    }

    public g getOrPlayer() {
        return this.f57461b;
    }

    public int getVideoHeight() {
        return a.C0692a.d(this);
    }

    public int getVideoWidth() {
        return a.C0692a.e(this);
    }

    public Float getVolume() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.getVolume();
        }
        return null;
    }

    public void initLongVodPlayer(bo.a aVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        Intrinsics.h(oRPlayerView, "playerView");
        this.f57462c = aVar;
        g s11 = l0.f2391a.s();
        s11.setSpeed(aVar.b());
        s11.setScaleMode(aVar.a());
        s11.setPlayerConfig(aVar.d());
        s11.setVolume(1.0f);
        if (aVar.c()) {
            s11.setSurfaceView(oRPlayerView.getSurface());
        } else {
            s11.setTextureView(oRPlayerView.getTextureView());
        }
        this.f57461b = s11;
        n nVar = this.f57464e;
        if (nVar == null) {
            Intrinsics.z("volumeControl");
            nVar = null;
        }
        nVar.e(this.f57461b);
        addView(oRPlayerView, 0);
    }

    public boolean isComplete() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.isComplete();
        }
        return false;
    }

    public boolean isLoading() {
        return a.C0692a.f(this);
    }

    public boolean isMute() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.isMute();
        }
        return false;
    }

    public boolean isPlaying() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.isPlaying();
        }
        return false;
    }

    public boolean isPrepared() {
        return a.C0692a.g(this);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public void pause() {
        g gVar;
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.pause();
        }
    }

    public void play() {
        g gVar;
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.play();
        }
    }

    public void prepare() {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.prepare();
        }
    }

    public void release() {
        g gVar;
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.release();
        }
        if (getChildAt(0) instanceof ORPlayerView) {
            removeViewAt(0);
        }
    }

    public boolean removeDataSource(ao.e eVar) {
        return a.C0692a.i(this, eVar);
    }

    public void removePlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.removePlayerListener(fVar);
        }
    }

    public boolean requestForce() {
        g gVar = this.f57461b;
        if (gVar != null) {
            return gVar.requestForce();
        }
        return false;
    }

    public void reset() {
        g gVar;
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.reset();
        }
    }

    public void seekTo(String str, long j11) {
        a.C0692a.j(this, str, j11);
    }

    public void seekToDefaultPosition() {
        a.C0692a.k(this);
    }

    public void setAutoPlay(boolean z10) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setAutoPlay(z10);
        }
    }

    public void setDataSource(ao.e eVar) {
        Intrinsics.h(eVar, "mediaSource");
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setDataSource(eVar);
        }
    }

    public void setErrorInterceptor(e0 e0Var) {
        a.C0692a.l(this, e0Var);
    }

    public void setExistPlayer(bo.a aVar, g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "playerView");
        this.f57461b = gVar;
        if (aVar.c()) {
            gVar.setSurfaceView(oRPlayerView.getSurface());
        } else {
            gVar.setTextureView(oRPlayerView.getTextureView());
        }
        n nVar = this.f57464e;
        if (nVar == null) {
            Intrinsics.z("volumeControl");
            nVar = null;
        }
        nVar.e(gVar);
        addView(oRPlayerView, 0);
    }

    public void setGestureListener(a.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f57460a = bVar;
    }

    public void setLooping(boolean z10) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setLooping(z10);
        }
    }

    public void setMute(boolean z10) {
        a.C0692a.m(this, z10);
    }

    public void setPlayerConfig(bo.d dVar) {
        a.C0692a.n(this, dVar);
    }

    public void setPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setPlayerListener(fVar);
        }
    }

    public void setScaleMode(ScaleMode scaleMode) {
        Intrinsics.h(scaleMode, "scaleMode");
        a.C0692a.o(this, scaleMode);
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setScaleMode(scaleMode);
        }
    }

    public void setSpeed(float f11) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setSpeed(f11);
        }
    }

    public void setSurfaceView(SurfaceView surfaceView) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setSurfaceView(surfaceView);
        }
    }

    public void setTextureView(TextureView textureView) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setTextureView(textureView);
        }
    }

    public void setVipResolution(boolean z10, int i11) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setVipResolution(z10, i11);
        }
    }

    public void setVolume(float f11) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.setVolume(f11);
        }
    }

    public void stop() {
        g gVar;
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.stop();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ORLongVodPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    public void seekTo(long j11) {
        g gVar = this.f57461b;
        if (gVar != null) {
            gVar.seekTo(j11);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ORLongVodPlayerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        c(this);
    }

    public void release(String str) {
        g gVar;
        a.C0692a.h(this, str);
        if (!d() && (gVar = this.f57461b) != null) {
            gVar.release(str);
        }
        if (getChildAt(0) instanceof ORPlayerView) {
            removeViewAt(0);
        }
    }
}
