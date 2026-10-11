package com.transsion.baseui.music;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.g0;
import ao.e;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.h;
import com.transsion.player.mediasession.i;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import ko.f0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import mo.c;
import mo.d;

/* compiled from: source */
public final class MusicFloatManager implements f {

    /* renamed from: h  reason: collision with root package name */
    public static final a f52649h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f52650i = 8;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final Lazy f52651j = LazyKt.b(new c());

    /* renamed from: a  reason: collision with root package name */
    private boolean f52652a = true;

    /* renamed from: b  reason: collision with root package name */
    private MediaItem f52653b;

    /* renamed from: c  reason: collision with root package name */
    private String f52654c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public CopyOnWriteArrayList f52655d = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public g f52656e;

    /* renamed from: f  reason: collision with root package name */
    private List f52657f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Map f52658g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MusicFloatManager a() {
            return (MusicFloatManager) MusicFloatManager.f52651j.getValue();
        }

        public final MusicFloatManager b() {
            return a();
        }

        private a() {
        }
    }

    public MusicFloatManager() {
        g0.f10961i.a().getLifecycle().a(a.f52674a);
        MusicReport.f52668a.c();
        this.f52658g = new LinkedHashMap();
    }

    /* access modifiers changed from: private */
    public static final MusicFloatManager c() {
        return new MusicFloatManager();
    }

    private final void j(long j11, long j12, int i11, int i12, e eVar) {
        boolean z10;
        String str;
        String str2;
        boolean z11;
        String str3;
        String str4;
        String str5;
        String str6;
        MediaItem i13;
        MediaItem i14;
        MediaItem i15;
        MediaItem i16;
        MediaItem i17;
        String str7;
        String str8;
        String str9;
        MediaItem i18;
        MediaItem i19;
        MediaItem i20;
        boolean z12;
        String str10;
        MediaItem i21;
        MediaItem i22;
        MediaItem i23;
        MediaItem i24;
        MediaItem i25;
        long j13 = j11;
        boolean z13 = false;
        if (eVar == null || (i25 = eVar.i()) == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(i25.isMusic(), Boolean.FALSE);
        }
        if (!z10) {
            Map map = this.f52658g;
            if (eVar == null || (i24 = eVar.i()) == null) {
                str = null;
            } else {
                str = i24.getMediaId();
            }
            n nVar = (n) map.get(str);
            if (eVar == null || (i23 = eVar.i()) == null) {
                str2 = null;
            } else {
                str2 = i23.getPageName();
            }
            if (!TextUtils.equals(str2, "music_float")) {
                if (eVar == null || (i22 = eVar.i()) == null) {
                    z12 = false;
                } else {
                    z12 = Intrinsics.c(i22.getInBackground(), Boolean.TRUE);
                }
                if (!z12) {
                    if (nVar != null) {
                        MusicReport.f52668a.d(nVar);
                        Map map2 = this.f52658g;
                        if (eVar == null || (i21 = eVar.i()) == null) {
                            str10 = null;
                        } else {
                            str10 = i21.getMediaId();
                        }
                        map2.put(str10, (Object) null);
                        return;
                    }
                    return;
                }
            }
            if (nVar == null) {
                if (eVar == null || (i20 = eVar.i()) == null) {
                    str7 = null;
                } else {
                    str7 = i20.getMediaId();
                }
                if (eVar == null || (i19 = eVar.i()) == null) {
                    str8 = null;
                } else {
                    str8 = i19.getOps();
                }
                if (eVar == null || (i18 = eVar.i()) == null) {
                    str9 = null;
                } else {
                    str9 = i18.getSubjectId();
                }
                nVar = new n(str7, str8, str9, 0, 0, j12, 0, 0, i11, i12);
            }
            long g11 = j13 - nVar.g();
            if (1 > g11 || g11 >= 2000) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                g11 = 0;
            }
            if (!(eVar == null || (i17 = eVar.i()) == null)) {
                z13 = Intrinsics.c(i17.getInBackground(), Boolean.TRUE);
            }
            if (z13) {
                nVar.m(nVar.c() + g11);
            } else {
                nVar.l(nVar.b() + g11);
            }
            if (eVar == null || (i16 = eVar.i()) == null) {
                str3 = null;
            } else {
                str3 = i16.getOps();
            }
            nVar.n(str3);
            nVar.r(j12);
            nVar.s(i11);
            nVar.k(i12);
            if (eVar == null || (i15 = eVar.i()) == null) {
                str4 = null;
            } else {
                str4 = i15.getSubjectId();
            }
            nVar.q(str4);
            nVar.p(j13);
            nVar.o(nVar.f() + g11);
            Map map3 = this.f52658g;
            if (eVar == null || (i14 = eVar.i()) == null) {
                str5 = null;
            } else {
                str5 = i14.getMediaId();
            }
            map3.put(str5, nVar);
            if (nVar.f() > 10000) {
                MusicReport.f52668a.d(nVar);
                Map map4 = this.f52658g;
                if (eVar == null || (i13 = eVar.i()) == null) {
                    str6 = null;
                } else {
                    str6 = i13.getMediaId();
                }
                map4.put(str6, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean m(MusicFloatManager musicFloatManager, Ref.ObjectRef objectRef, View view, MotionEvent motionEvent) {
        Intrinsics.e(motionEvent);
        if (!musicFloatManager.y((View) objectRef.element, motionEvent)) {
            ((MusicFloatView) objectRef.element).setExpand(false);
        }
        return false;
    }

    private final FrameLayout o(AppCompatActivity appCompatActivity) {
        Object obj;
        FrameLayout frameLayout;
        Window window;
        View decorView;
        FrameLayout frameLayout2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (appCompatActivity == null || (window = appCompatActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                frameLayout = null;
            } else {
                frameLayout = (FrameLayout) decorView.findViewById(16908290);
            }
            if (!(frameLayout instanceof FrameLayout)) {
                frameLayout = null;
            }
            obj = Result.m1constructorimpl(frameLayout);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) == null) {
            frameLayout2 = obj;
        }
        return frameLayout2;
    }

    /* access modifiers changed from: private */
    public final String p() {
        String simpleName = MusicFloatManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final boolean y(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i11 = iArr[0];
        if (rawX <= ((float) i11) || rawX >= ((float) (i11 + view.getWidth()))) {
            return false;
        }
        int i12 = iArr[1];
        if (rawY <= ((float) i12) || rawY >= ((float) (i12 + view.getHeight()))) {
            return false;
        }
        return true;
    }

    public final void A(boolean z10) {
        this.f52652a = z10;
    }

    public final void B(MediaItem mediaItem) {
        boolean z10;
        i iVar = i.f57297a;
        String p11 = p();
        iVar.a(p11 + " --> setMediaItem() --> musicFloatBean = " + mediaItem);
        if (mediaItem != null) {
            z10 = Intrinsics.c(mediaItem.isMusic(), Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (!z10) {
            mediaItem = null;
        }
        this.f52653b = mediaItem;
    }

    public final void C(String str) {
        this.f52654c = str;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final void i(Activity activity, MotionEvent motionEvent) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(motionEvent, NotificationCompat.CATEGORY_EVENT);
        MusicFloatView musicFloatView = (MusicFloatView) activity.findViewById(activity.hashCode());
        if (musicFloatView != null && musicFloatView.getVisibility() == 0 && this.f52652a && !y(musicFloatView, motionEvent)) {
            musicFloatView.setExpand(false);
        }
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public final void k(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.f52655d.contains(fVar)) {
            this.f52655d.add(fVar);
        }
    }

    public final void l(AppCompatActivity appCompatActivity, int i11) {
        if (appCompatActivity == null) {
            i iVar = i.f57297a;
            String p11 = p();
            iVar.a(p11 + " --> attach() --> activity == null");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = appCompatActivity.findViewById(appCompatActivity.hashCode());
        if (q() == null) {
            MusicFloatView musicFloatView = (MusicFloatView) objectRef.element;
            if (musicFloatView != null) {
                musicFloatView.setVisibility(8);
                return;
            }
            return;
        }
        MusicFloatView musicFloatView2 = (MusicFloatView) objectRef.element;
        if (musicFloatView2 != null) {
            musicFloatView2.setVisibility(0);
        }
        if (objectRef.element == null) {
            T musicFloatView3 = new MusicFloatView(appCompatActivity);
            objectRef.element = musicFloatView3;
            musicFloatView3.setId(appCompatActivity.hashCode());
            FrameLayout o11 = o(appCompatActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            if (o11 != null) {
                o11.setOnTouchListener(new b(this, objectRef));
            }
            layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
            layoutParams.bottomMargin = dk.a.b(Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            if (o11 != null) {
                o11.addView((View) objectRef.element, layoutParams);
            }
        }
        ((MusicFloatView) objectRef.element).refresh();
    }

    public final void n() {
        g s11 = s();
        if (s11 != null) {
            s11.stop();
        }
        if (s11 != null) {
            s11.release();
        }
        f52649h.b().B((MediaItem) null);
        h.f57288a.p();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
        MediaItem mediaItem = this.f52653b;
        if (mediaItem != null) {
            mediaItem.setState(MediaItem.MUSIC_FLOAT_STATE_COMPLETION);
        }
        for (f onCompletion : this.f52655d) {
            onCompletion.onCompletion(eVar);
        }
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
        String str;
        MediaItem i11;
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        i iVar = i.f57297a;
        String p11 = p();
        if (eVar == null || (i11 = eVar.i()) == null) {
            str = null;
        } else {
            str = i11.getSubjectId();
        }
        iVar.a(p11 + " --> onPlayError() --> subjectId = " + str);
        MediaItem mediaItem = this.f52653b;
        if (mediaItem != null) {
            mediaItem.setState("error");
        }
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MusicFloatManager$onPlayerRelease$1(this, eVar, (Continuation<? super MusicFloatManager$onPlayerRelease$1>) null), 3, (Object) null);
    }

    public void onPlayerReset() {
        f.a.v(this);
        i iVar = i.f57297a;
        String p11 = p();
        iVar.a(p11 + " --> onPlayerReset()");
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, e eVar) {
        long j12;
        Pair pair;
        int i11;
        int i12;
        f.a.y(this, j11, eVar);
        for (f onProgress : this.f52655d) {
            onProgress.onProgress(j11, eVar);
        }
        g s11 = s();
        if (s11 != null) {
            j12 = s11.getDuration();
        } else {
            j12 = 0;
        }
        g s12 = s();
        if (s12 != null) {
            pair = s12.getBitrate();
        } else {
            pair = null;
        }
        if (pair != null) {
            i11 = ((Number) pair.getFirst()).intValue();
        } else {
            i11 = 0;
        }
        if (pair != null) {
            i12 = ((Number) pair.getSecond()).intValue();
        } else {
            i12 = 0;
        }
        j(j11, j12, i11, i12, eVar);
        MediaItem q11 = q();
        if (q11 != null) {
            q11.setPosition(Long.valueOf(j11));
        }
        MediaItem q12 = q();
        if (q12 != null) {
            q12.setState(MediaItem.MUSIC_FLOAT_STATE_PLAY);
        }
        MediaItem q13 = q();
        if (q13 != null) {
            q13.setDuration(Long.valueOf(j12));
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onSetDataSource() {
        f.a.B(this);
        i iVar = i.f57297a;
        String p11 = p();
        iVar.a(p11 + " --> onSetDataSource()");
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
        String str;
        MediaItem i11;
        f.a.F(this, eVar);
        i iVar = i.f57297a;
        String p11 = p();
        if (eVar == null || (i11 = eVar.i()) == null) {
            str = null;
        } else {
            str = i11.getSubjectId();
        }
        iVar.a(p11 + " --> onVideoPause() --> subjectId = " + str);
        MediaItem mediaItem = this.f52653b;
        if (mediaItem != null) {
            mediaItem.setState("pause");
        }
        for (f onVideoPause : this.f52655d) {
            onVideoPause.onVideoPause(eVar);
        }
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        String str;
        MediaItem i11;
        f.a.I(this, eVar);
        i iVar = i.f57297a;
        String p11 = p();
        if (eVar == null || (i11 = eVar.i()) == null) {
            str = null;
        } else {
            str = i11.getSubjectId();
        }
        iVar.a(p11 + " --> onVideoStart() --> subjectId = " + str);
        MediaItem mediaItem = this.f52653b;
        if (mediaItem != null) {
            mediaItem.setState(MediaItem.MUSIC_FLOAT_STATE_PLAY);
        }
        for (f onVideoStart : this.f52655d) {
            onVideoStart.onVideoStart(eVar);
        }
    }

    public final MediaItem q() {
        return this.f52653b;
    }

    public final String r() {
        return this.f52654c;
    }

    public final g s() {
        if (this.f52656e == null) {
            f0 f0Var = new f0();
            f0Var.addPlayerListener(this);
            this.f52656e = f0Var;
        }
        return this.f52656e;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final String t(String str) {
        String a11 = o.f52695a.a(6);
        return str + "_" + a11;
    }

    public final void u() {
        BaseMusicFloatActivity baseMusicFloatActivity;
        f52649h.b().B((MediaItem) null);
        h.f57288a.p();
        List<Activity> a11 = com.blankj.utilcode.util.a.a();
        if (a11 != null) {
            for (Activity activity : a11) {
                if (activity instanceof BaseMusicFloatActivity) {
                    baseMusicFloatActivity = (BaseMusicFloatActivity) activity;
                } else {
                    baseMusicFloatActivity = null;
                }
                if (baseMusicFloatActivity != null) {
                    MusicFloatView musicFloatView = (MusicFloatView) baseMusicFloatActivity.findViewById(baseMusicFloatActivity.hashCode());
                    if (musicFloatView != null) {
                        musicFloatView.setVisibility(8);
                    }
                    baseMusicFloatActivity.onCloseMusicFloating();
                }
            }
        }
    }

    public final boolean v() {
        return this.f52652a;
    }

    public final List w() {
        return this.f52657f;
    }

    public final boolean x(AppCompatActivity appCompatActivity) {
        MusicFloatView musicFloatView;
        if (appCompatActivity != null) {
            musicFloatView = (MusicFloatView) appCompatActivity.findViewById(appCompatActivity.hashCode());
        } else {
            musicFloatView = null;
        }
        if (musicFloatView == null || musicFloatView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void z(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.f52655d.contains(fVar)) {
            this.f52655d.remove(fVar);
        }
    }
}
