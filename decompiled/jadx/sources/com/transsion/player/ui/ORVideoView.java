package com.transsion.player.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.player.control.BaseVideoController;
import com.transsion.player.control.b;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PipStatus;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.d;
import oo.c;
import oo.e;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u000f2\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0010\u0010\u001c\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010$J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010$J\u000f\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010$J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010$J\u0017\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u000200H\u0016¢\u0006\u0004\b@\u00103J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u000207H\u0016¢\u0006\u0004\bB\u0010:J\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010C\u001a\u000207H\u0016¢\u0006\u0004\bD\u0010:J\u001f\u0010H\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020,H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020,H\u0016¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u000207H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u000207H\u0016¢\u0006\u0004\bQ\u0010PJ\u000f\u0010R\u001a\u000207H\u0016¢\u0006\u0004\bR\u0010PJ\u000f\u0010S\u001a\u000207H\u0016¢\u0006\u0004\bS\u0010PJ\u000f\u0010T\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u000207H\u0016¢\u0006\u0004\bW\u0010PJ\u0011\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u000207H\u0016¢\u0006\u0004\b[\u0010PJ\u000f\u0010\\\u001a\u000207H\u0016¢\u0006\u0004\b\\\u0010PJ\u001f\u0010_\u001a\u00020\u000f2\u0006\u0010]\u001a\u0002072\u0006\u0010^\u001a\u000207H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\be\u0010dJ\u000f\u0010f\u001a\u00020aH\u0016¢\u0006\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020h8\u0002XD¢\u0006\u0006\n\u0004\b\u0010\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010v\u001a\u00020q8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010sR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010yR \u0010}\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u0001\u001a\u00020~8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0018\u0010\\\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010[\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020a8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R \u0010\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u00101\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u00108\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010?\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010A\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010<\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/player/ui/ORVideoView;", "Landroid/widget/FrameLayout;", "Lcom/transsion/player/ui/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "", "a", "(Lcom/transsion/player/ui/ORPlayerView;)V", "Lcom/transsion/player/orplayer/g;", "player", "initCreatePlayer", "(Landroid/content/Context;Lcom/transsion/player/orplayer/g;)V", "Lkotlin/Function0;", "Landroid/view/ViewGroup;", "callback", "setActivityContainerCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/transsion/player/control/BaseVideoController;", "mediaController", "setVideoController", "(Lcom/transsion/player/control/BaseVideoController;)V", "Lao/e;", "data", "setMediaData", "(Lao/e;)V", "prepare", "()V", "play", "pause", "Lcom/transsion/player/orplayer/f;", "listener", "addPlayerListener", "(Lcom/transsion/player/orplayer/f;)V", "removePayerListener", "", "mills", "seekTo", "(J)V", "", "speed", "setSpeed", "(F)V", "reset", "release", "clearScreen", "", "isLoop", "setLooping", "(Z)V", "Lcom/transsion/player/enum/ScaleMode;", "scaleMode", "setScaleMode", "(Lcom/transsion/player/enum/ScaleMode;)V", "volume", "setVolume", "mute", "setMute", "enable", "enableHardwareDecoder", "Lmo/d;", "mediaTrackGroup", "index", "changeTrackSelection", "(Lmo/d;I)V", "getMediaData", "()Lao/e;", "getDuration", "()J", "getPosition", "isPlaying", "()Z", "isComplete", "isMute", "isBuffering", "getVideoWidth", "()I", "getVideoHeight", "isPrepared", "Lmo/b;", "getVideoFormat", "()Lmo/b;", "isLand", "isFullscreen", "fullscreen", "land", "changeFullscreen", "(ZZ)V", "Lcom/transsion/player/enum/PipStatus;", "pipStatus", "pipChangeFullscreen", "(Lcom/transsion/player/enum/PipStatus;)V", "setPipStatus", "getCurPipStatus", "()Lcom/transsion/player/enum/PipStatus;", "", "Ljava/lang/String;", "TAG", "b", "Lcom/transsion/player/orplayer/g;", "mPlayer", "c", "Landroid/widget/FrameLayout;", "playerRoot", "Landroid/view/View;", "d", "Landroid/view/View;", "startSpaceView", "e", "endSpaceView", "Landroid/widget/LinearLayout;", "f", "Landroid/widget/LinearLayout;", "playerContainer", "g", "Lcom/transsion/player/control/BaseVideoController;", "videoController", "Loo/c;", "h", "Loo/c;", "spaceHelper", "i", "Z", "j", "k", "Lcom/transsion/player/enum/PipStatus;", "curPipStatus", "Ljava/util/concurrent/CopyOnWriteArrayList;", "l", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "m", "F", "n", "o", "p", "q", "Lcom/transsion/player/enum/ScaleMode;", "r", "Lkotlin/jvm/functions/Function0;", "activityContainer", "LibPlayer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ORVideoView extends FrameLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    private final String f57441a;

    /* renamed from: b  reason: collision with root package name */
    private g f57442b;

    /* renamed from: c  reason: collision with root package name */
    private FrameLayout f57443c;

    /* renamed from: d  reason: collision with root package name */
    private final View f57444d;

    /* renamed from: e  reason: collision with root package name */
    private final View f57445e;

    /* renamed from: f  reason: collision with root package name */
    private LinearLayout f57446f;

    /* renamed from: g  reason: collision with root package name */
    private BaseVideoController f57447g;

    /* renamed from: h  reason: collision with root package name */
    private final c f57448h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f57449i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f57450j;

    /* renamed from: k  reason: collision with root package name */
    private PipStatus f57451k;

    /* renamed from: l  reason: collision with root package name */
    private CopyOnWriteArrayList f57452l;

    /* renamed from: m  reason: collision with root package name */
    private float f57453m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f57454n;

    /* renamed from: o  reason: collision with root package name */
    private float f57455o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f57456p;

    /* renamed from: q  reason: collision with root package name */
    private ScaleMode f57457q;

    /* renamed from: r  reason: collision with root package name */
    private Function0 f57458r;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57459a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.player.enum.PipStatus[] r0 = com.transsion.player.p008enum.PipStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.enum.PipStatus r1 = com.transsion.player.p008enum.PipStatus.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.player.enum.PipStatus r1 = com.transsion.player.p008enum.PipStatus.PIP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.player.enum.PipStatus r1 = com.transsion.player.p008enum.PipStatus.FLOAT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f57459a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.ui.ORVideoView.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ORVideoView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void a(ORPlayerView oRPlayerView) {
        addView(this.f57446f, new FrameLayout.LayoutParams(-1, -1));
        this.f57446f.setOrientation(0);
        this.f57446f.addView(this.f57444d, new LinearLayout.LayoutParams(0, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        this.f57446f.addView(this.f57443c, layoutParams);
        this.f57446f.addView(this.f57445e, new LinearLayout.LayoutParams(0, -1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        this.f57443c.addView(oRPlayerView, 0, layoutParams2);
    }

    public void addPlayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.f57452l.contains(fVar)) {
            this.f57452l.add(fVar);
        }
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.addPlayerListener(fVar);
        }
    }

    public void changeFullscreen(boolean z10, boolean z11) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        LinkedHashMap<b, Boolean> controlComponentMap;
        Function0 function0 = this.f57458r;
        if (function0 != null && (viewGroup = (ViewGroup) function0.invoke()) != null) {
            this.f57449i = z10;
            if (!z10) {
                z11 = false;
            }
            this.f57450j = z11;
            e.b(e.f62915a, this.f57441a, "changeFullscreen, isFullscreen:" + z10 + ", isLand:" + z11 + ", curPipStatus:" + this.f57451k, false, 4, (Object) null);
            ViewParent parent = this.f57446f.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f57446f);
            }
            if (z10) {
                viewGroup.addView(this.f57446f, new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(this.f57446f, 0, new FrameLayout.LayoutParams(-1, -1));
            }
            BaseVideoController baseVideoController = this.f57447g;
            if (!(baseVideoController == null || (controlComponentMap = baseVideoController.getControlComponentMap()) == null)) {
                Iterator<Map.Entry<b, Boolean>> it = controlComponentMap.entrySet().iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.c.a(it.next().getKey());
                    throw null;
                }
            }
            this.f57448h.f(this.f57450j);
        }
    }

    public void changeTrackSelection(d dVar, int i11) {
        Intrinsics.h(dVar, "mediaTrackGroup");
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.changeTrackSelection(dVar, i11);
        }
    }

    public void clearScreen() {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.clearScreen();
        }
    }

    public void enableHardwareDecoder(boolean z10) {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.enableHardwareDecoder(z10);
        }
    }

    public PipStatus getCurPipStatus() {
        return this.f57451k;
    }

    public long getDuration() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.getDuration();
        }
        return 0;
    }

    public ao.e getMediaData() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.currentMediaSource();
        }
        return null;
    }

    public long getPosition() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.getCurrentPosition();
        }
        return 0;
    }

    public mo.b getVideoFormat() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.getCurrentVideoFormat();
        }
        return null;
    }

    public int getVideoHeight() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.getVideoHeight();
        }
        return 0;
    }

    public int getVideoWidth() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.getVideoWidth();
        }
        return 0;
    }

    public final void initCreatePlayer(Context context, g gVar) {
        Intrinsics.h(context, "context");
        Intrinsics.h(gVar, "player");
        this.f57442b = gVar;
        ORPlayerView oRPlayerView = new ORPlayerView(context);
        a(oRPlayerView);
        g gVar2 = this.f57442b;
        if (gVar2 != null) {
            gVar2.setSurfaceView(oRPlayerView.getSurface());
        }
    }

    public boolean isBuffering() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.isLoading();
        }
        return false;
    }

    public boolean isComplete() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.isComplete();
        }
        return false;
    }

    public boolean isFullscreen() {
        return this.f57449i;
    }

    public boolean isLand() {
        return this.f57450j;
    }

    public boolean isMute() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.isMute();
        }
        return false;
    }

    public boolean isPlaying() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.isPlaying();
        }
        return false;
    }

    public boolean isPrepared() {
        g gVar = this.f57442b;
        if (gVar != null) {
            return gVar.isPrepared();
        }
        return false;
    }

    public void pause() {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.pause();
        }
        this.f57448h.c();
        setKeepScreenOn(false);
    }

    public void pipChangeFullscreen(PipStatus pipStatus) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        BaseVideoController baseVideoController;
        LinkedHashMap<b, Boolean> controlComponentMap;
        LinkedHashMap<b, Boolean> controlComponentMap2;
        Intrinsics.h(pipStatus, "pipStatus");
        this.f57451k = pipStatus;
        BaseVideoController baseVideoController2 = this.f57447g;
        if (!(baseVideoController2 == null || (controlComponentMap2 = baseVideoController2.getControlComponentMap()) == null)) {
            Iterator<Map.Entry<b, Boolean>> it = controlComponentMap2.entrySet().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.c.a(it.next().getKey());
                throw null;
            }
        }
        int i11 = a.f57459a[pipStatus.ordinal()];
        if (i11 == 1) {
            this.f57448h.d();
        } else if (i11 == 2 || i11 == 3) {
            this.f57448h.c();
            this.f57448h.f(false);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Function0 function0 = this.f57458r;
        if (function0 != null && (viewGroup = (ViewGroup) function0.invoke()) != null) {
            e.b(e.f62915a, this.f57441a, "pipChangeFullscreen, isLand:" + this.f57450j + ", curPipStatus:" + this.f57451k, false, 4, (Object) null);
            ViewParent parent = this.f57446f.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f57446f);
            }
            PipStatus pipStatus2 = PipStatus.PIP;
            if (pipStatus == pipStatus2) {
                viewGroup.addView(this.f57446f, new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(this.f57446f, 0, new FrameLayout.LayoutParams(-1, -1));
            }
            if (this.f57449i && pipStatus == pipStatus2 && (baseVideoController = this.f57447g) != null && (controlComponentMap = baseVideoController.getControlComponentMap()) != null) {
                Iterator<Map.Entry<b, Boolean>> it2 = controlComponentMap.entrySet().iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.session.c.a(it2.next().getKey());
                    throw null;
                }
            }
        }
    }

    public void play() {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.play();
        }
        this.f57448h.d();
        setKeepScreenOn(true);
    }

    public void prepare() {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.prepare();
        }
    }

    public void release(String str) {
        a.C0691a.a(this, str);
    }

    public void removePayerListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f57452l.remove(fVar);
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.removePlayerListener(fVar);
        }
    }

    public void reset() {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.reset();
        }
        this.f57448h.c();
        setKeepScreenOn(false);
    }

    public void seekTo(long j11) {
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.seekTo(j11);
        }
    }

    public final void setActivityContainerCallback(Function0<? extends ViewGroup> function0) {
        Intrinsics.h(function0, "callback");
        this.f57458r = function0;
    }

    public void setLooping(boolean z10) {
        this.f57454n = z10;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setLooping(z10);
        }
    }

    public void setMediaData(ao.e eVar) {
        Intrinsics.h(eVar, "data");
        e eVar2 = e.f62915a;
        String str = this.f57441a;
        String k11 = eVar.k();
        eVar2.a(str, "setMediaData, url:" + k11 + " ", true);
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setDataSource(eVar);
        }
        this.f57448h.d();
        setKeepScreenOn(true);
    }

    public void setMute(boolean z10) {
        this.f57456p = z10;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setMute(z10);
        }
    }

    public void setPipStatus(PipStatus pipStatus) {
        LinkedHashMap<b, Boolean> controlComponentMap;
        Intrinsics.h(pipStatus, "pipStatus");
        this.f57451k = pipStatus;
        BaseVideoController baseVideoController = this.f57447g;
        if (baseVideoController != null) {
            baseVideoController.onPipStatusChange(pipStatus);
        }
        BaseVideoController baseVideoController2 = this.f57447g;
        if (!(baseVideoController2 == null || (controlComponentMap = baseVideoController2.getControlComponentMap()) == null)) {
            Iterator<Map.Entry<b, Boolean>> it = controlComponentMap.entrySet().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.c.a(it.next().getKey());
                throw null;
            }
        }
        int i11 = a.f57459a[pipStatus.ordinal()];
        if (i11 == 1) {
            this.f57448h.d();
        } else if (i11 == 2) {
            this.f57448h.c();
        } else if (i11 == 3) {
            this.f57448h.c();
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void setScaleMode(ScaleMode scaleMode) {
        Intrinsics.h(scaleMode, "scaleMode");
        this.f57457q = scaleMode;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setScaleMode(scaleMode);
        }
    }

    public void setSpeed(float f11) {
        this.f57453m = f11;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setSpeed(f11);
        }
    }

    public final void setVideoController(BaseVideoController<?, ?> baseVideoController) {
        this.f57443c.removeView(this.f57447g);
        this.f57447g = baseVideoController;
        if (baseVideoController != null) {
            baseVideoController.setPayerView(this);
            this.f57443c.addView(baseVideoController, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void setVolume(float f11) {
        this.f57455o = f11;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.setVolume(f11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ORVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    public void release() {
        LinkedHashMap<b, Boolean> controlComponentMap;
        g gVar = this.f57442b;
        if (gVar != null) {
            gVar.release();
        }
        BaseVideoController baseVideoController = this.f57447g;
        if (!(baseVideoController == null || (controlComponentMap = baseVideoController.getControlComponentMap()) == null)) {
            Iterator<Map.Entry<b, Boolean>> it = controlComponentMap.entrySet().iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.c.a(it.next().getKey());
                throw null;
            }
        }
        this.f57448h.c();
        setKeepScreenOn(false);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ORVideoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f57441a = "ORVideoView-player";
        this.f57443c = new FrameLayout(getContext());
        View view = new View(getContext());
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.f57444d = view;
        View view2 = new View(getContext());
        view2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.f57445e = view2;
        this.f57446f = new LinearLayout(getContext());
        this.f57450j = true;
        this.f57451k = PipStatus.DEFAULT;
        this.f57452l = new CopyOnWriteArrayList();
        this.f57453m = 1.0f;
        this.f57455o = 1.0f;
        this.f57457q = ScaleMode.SCALE_ASPECT_FIT;
        this.f57448h = new c(view, view2);
    }
}
