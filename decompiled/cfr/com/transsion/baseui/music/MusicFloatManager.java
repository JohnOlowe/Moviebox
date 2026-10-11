/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g0;
import ao.e;
import com.transsion.baseui.activity.BaseMusicFloatActivity;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.baseui.music.MusicFloatManager$onPlayerRelease$1;
import com.transsion.baseui.music.MusicFloatView;
import com.transsion.baseui.music.MusicReport;
import com.transsion.baseui.music.a;
import com.transsion.baseui.music.b;
import com.transsion.baseui.music.c;
import com.transsion.baseui.music.n;
import com.transsion.baseui.music.o;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.h;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import mo.d;

public final class MusicFloatManager
implements f {
    public static final MusicFloatManager$a h;
    public static final int i;
    private static final Lazy j;
    private boolean a = true;
    private MediaItem b;
    private String c;
    private CopyOnWriteArrayList d;
    private g e;
    private List f;
    private final Map g;

    static {
        Object object = new MusicFloatManager$a(null);
        h = object;
        i = 8;
        object = new c();
        j = LazyKt.b((Function0)object);
    }

    public MusicFloatManager() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.d = linkedHashMap;
        this.f = linkedHashMap;
        linkedHashMap = g0.i.a().getLifecycle();
        a a9 = com.transsion.baseui.music.a.a;
        ((Lifecycle)((Object)linkedHashMap)).a(a9);
        MusicReport.a.c();
        this.g = linkedHashMap = new LinkedHashMap();
    }

    public static /* synthetic */ boolean a(MusicFloatManager musicFloatManager, Ref$ObjectRef ref$ObjectRef, View view, MotionEvent motionEvent) {
        return MusicFloatManager.m(musicFloatManager, ref$ObjectRef, view, motionEvent);
    }

    public static /* synthetic */ MusicFloatManager b() {
        return MusicFloatManager.c();
    }

    private static final MusicFloatManager c() {
        MusicFloatManager musicFloatManager = new MusicFloatManager();
        return musicFloatManager;
    }

    public static final /* synthetic */ String d(MusicFloatManager musicFloatManager) {
        return musicFloatManager.p();
    }

    public static final /* synthetic */ Lazy e() {
        return j;
    }

    public static final /* synthetic */ CopyOnWriteArrayList f(MusicFloatManager musicFloatManager) {
        return musicFloatManager.d;
    }

    public static final /* synthetic */ g g(MusicFloatManager musicFloatManager) {
        return musicFloatManager.e;
    }

    public static final /* synthetic */ void h(MusicFloatManager musicFloatManager, g g9) {
        musicFloatManager.e = g9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void j(long l8, long l9, int n8, int n9, e e9) {
        Object object;
        long l10;
        int n10;
        Object object2;
        boolean bl;
        Object object3;
        boolean bl2;
        Boolean bl3;
        Object object4;
        MusicFloatManager musicFloatManager = this;
        long l11 = l8;
        int n11 = 0;
        Object object5 = null;
        if (e9 != null && (object4 = e9.i()) != null) {
            object4 = ((MediaItem)object4).isMusic();
            bl3 = Boolean.FALSE;
            bl2 = Intrinsics.c(object4, bl3);
        } else {
            bl2 = false;
            object4 = null;
        }
        if (bl2) {
            return;
        }
        object4 = musicFloatManager.g;
        bl3 = null;
        if (e9 != null && (object3 = e9.i()) != null) {
            object3 = ((MediaItem)object3).getMediaId();
        } else {
            bl = false;
            object3 = null;
        }
        object4 = (n)object4.get(object3);
        if (e9 != null && (object3 = e9.i()) != null) {
            object3 = ((MediaItem)object3).getPageName();
        } else {
            bl = false;
            object3 = null;
        }
        Object object6 = "music_float";
        bl = TextUtils.equals((CharSequence)object3, (CharSequence)object6);
        if (!bl) {
            if (e9 != null && (object3 = e9.i()) != null) {
                object3 = ((MediaItem)object3).getInBackground();
                object6 = Boolean.TRUE;
                bl = Intrinsics.c(object3, object6);
            } else {
                bl = false;
                object3 = null;
            }
            if (!bl) {
                Object object7;
                if (object4 == null) return;
                MusicReport.a.d((n)object4);
                Map map2 = musicFloatManager.g;
                object7 = e9 != null && (object7 = e9.i()) != null ? ((MediaItem)object7).getMediaId() : null;
                map2.put(object7, null);
                return;
            }
        }
        if (object4 == null) {
            object6 = e9 != null && (object3 = e9.i()) != null ? (object3 = ((MediaItem)object3).getMediaId()) : null;
            if (e9 != null && (object3 = e9.i()) != null) {
                object2 = object3 = ((MediaItem)object3).getOps();
            } else {
                n10 = 0;
                object2 = null;
            }
            Object object8 = e9 != null && (object3 = e9.i()) != null ? (object3 = ((MediaItem)object3).getSubjectId()) : null;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            object3 = object4;
            object4 = new n((String)object6, (String)object2, (String)object8, l14, l15, l9, l12, l13, n8, n9);
        }
        long l16 = ((n)object4).g();
        long l17 = 1L;
        long l18 = l17 - (l16 = l11 - l16);
        n10 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
        if (n10 <= 0 && (n10 = (int)((l10 = l16 - (l17 = 2000L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) < 0) {
            n10 = 1;
        } else {
            n10 = 0;
            object2 = null;
        }
        if (n10 == 0) {
            l16 = 0L;
        }
        if (e9 != null && (object2 = e9.i()) != null) {
            object5 = ((MediaItem)object2).getInBackground();
            object2 = Boolean.TRUE;
            n11 = Intrinsics.c(object5, object2);
        }
        if (n11 != 0) {
            l17 = ((n)object4).c() + l16;
            ((n)object4).m(l17);
        } else {
            l17 = ((n)object4).b() + l16;
            ((n)object4).l(l17);
        }
        if (e9 != null && (object5 = e9.i()) != null) {
            object5 = ((MediaItem)object5).getOps();
        } else {
            n11 = 0;
            object5 = null;
        }
        ((n)object4).n((String)object5);
        l17 = l9;
        ((n)object4).r(l9);
        n11 = n8;
        ((n)object4).s(n8);
        n11 = n9;
        ((n)object4).k(n9);
        if (e9 != null && (object5 = e9.i()) != null) {
            object5 = ((MediaItem)object5).getSubjectId();
        } else {
            n11 = 0;
            object5 = null;
        }
        ((n)object4).q((String)object5);
        ((n)object4).p(l11);
        l11 = ((n)object4).f() + l16;
        ((n)object4).o(l11);
        Map map3 = musicFloatManager.g;
        object = e9 != null && (object = e9.i()) != null ? ((MediaItem)object).getMediaId() : null;
        map3.put(object, object4);
        l11 = ((n)object4).f();
        l16 = 10000L;
        long l19 = l11 == l16 ? 0 : (l11 < l16 ? -1 : 1);
        if (l19 <= 0) return;
        MusicReport.a.d((n)object4);
        map3 = musicFloatManager.g;
        object = e9 != null && (object = e9.i()) != null ? ((MediaItem)object).getMediaId() : null;
        map3.put(object, null);
    }

    private static final boolean m(MusicFloatManager object, Ref$ObjectRef ref$ObjectRef, View view, MotionEvent motionEvent) {
        view = (View)ref$ObjectRef.element;
        Intrinsics.e(motionEvent);
        boolean bl = ((MusicFloatManager)object).y(view, motionEvent);
        view = null;
        if (!bl) {
            object = (MusicFloatView)ref$ObjectRef.element;
            ((MusicFloatView)object).setExpand(false);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final FrameLayout o(AppCompatActivity object) {
        Object object2;
        Object object3;
        block7: {
            Throwable throwable2;
            int n8;
            block6: {
                object3 = null;
                try {
                    object2 = Result.Companion;
                    if (object != null && (object = ((Activity)object).getWindow()) != null && (object = ((Window)object).getDecorView()) != null) {
                        n8 = 0x1020002;
                        object = ((View)object).findViewById(n8);
                        object = (FrameLayout)object;
                        break block6;
                    }
                    object = null;
                }
                catch (Throwable throwable2) {}
            }
            n8 = object instanceof FrameLayout;
            if (n8 == 0) {
                object = null;
            }
            object = Result.constructor-impl(object);
            break block7;
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (FrameLayout)object3;
    }

    private final String p() {
        String string2 = MusicFloatManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final boolean y(View view, MotionEvent motionEvent) {
        float f9;
        float f10;
        float f11;
        int n8 = 2;
        int[] nArray = new int[n8];
        view.getLocationOnScreen(nArray);
        float f12 = motionEvent.getRawX();
        float f13 = motionEvent.getRawY();
        boolean bl = false;
        int n9 = nArray[0];
        float f14 = n9;
        float f15 = f12 == f14 ? 0 : (f12 > f14 ? 1 : -1);
        if (f15 > 0 && (f11 = (f10 = f12 - (f9 = (float)(n9 += (f15 = (float)view.getWidth())))) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1)) < 0) {
            f11 = 1.0f;
            f12 = Float.MIN_VALUE;
            n8 = nArray[f11];
            f9 = n8;
            float f16 = f13 - f9;
            n9 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
            if (n9 > 0) {
                int n10 = view.getHeight();
                float f17 = n8 += n10;
                float f18 = f13 - f17;
                if ((n10 = (int)(f18 == 0.0f ? 0 : (f18 < 0.0f ? -1 : 1))) < 0) {
                    bl = f11;
                }
            }
        }
        return bl;
    }

    public final void A(boolean bl) {
        this.a = bl;
    }

    public final void B(MediaItem mediaItem) {
        boolean bl;
        Object object = com.transsion.player.mediasession.i.a;
        Object object2 = this.p();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> setMediaItem() --> musicFloatBean = ");
        stringBuilder.append(mediaItem);
        object2 = stringBuilder.toString();
        ((com.transsion.player.mediasession.i)object).a((String)object2);
        if (mediaItem != null) {
            object = mediaItem.isMusic();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (!bl) {
            mediaItem = null;
        }
        this.b = mediaItem;
    }

    public final void C(String string2) {
        this.c = string2;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final void i(Activity callback, MotionEvent motionEvent) {
        boolean bl;
        Intrinsics.h(callback, "activity");
        String string2 = "event";
        Intrinsics.h(motionEvent, string2);
        int n8 = callback.hashCode();
        callback = (MusicFloatView)((Activity)callback).findViewById(n8);
        if (callback == null) {
            return;
        }
        n8 = ((View)callback).getVisibility();
        if (n8 == 0 && (n8 = (int)(this.a ? 1 : 0)) != 0 && !(bl = this.y((View)callback, motionEvent))) {
            bl = false;
            motionEvent = null;
            ((MusicFloatView)callback).setExpand(false);
        }
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public final void k(f f9) {
        Intrinsics.h(f9, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.d;
        boolean bl = copyOnWriteArrayList.contains(f9);
        if (!bl) {
            copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.add(f9);
        }
    }

    public final void l(AppCompatActivity object, int n8) {
        Object object2;
        int n9;
        Object object3;
        if (object == null) {
            object = com.transsion.player.mediasession.i.a;
            String string2 = this.p();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> attach() --> activity == null");
            string2 = stringBuilder.toString();
            ((com.transsion.player.mediasession.i)object).a(string2);
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        int n10 = object.hashCode();
        ref$ObjectRef.element = object3 = ((AppCompatActivity)object).findViewById(n10);
        object3 = this.q();
        if (object3 == null) {
            object = (MusicFloatView)ref$ObjectRef.element;
            if (object != null) {
                n8 = 8;
                ((View)object).setVisibility(n8);
            }
            return;
        }
        object3 = (MusicFloatView)ref$ObjectRef.element;
        if (object3 != null) {
            n9 = 0;
            object2 = null;
            ((View)object3).setVisibility(0);
        }
        if ((object3 = ref$ObjectRef.element) == null) {
            ref$ObjectRef.element = object3 = new MusicFloatView((Context)object);
            n9 = object.hashCode();
            ((View)object3).setId(n9);
            object = this.o((AppCompatActivity)object);
            n9 = -1;
            int n11 = -2;
            object3 = new FrameLayout.LayoutParams(n9, n11);
            if (object != null) {
                object2 = new b(this, ref$ObjectRef);
                ((View)object).setOnTouchListener((View.OnTouchListener)object2);
            }
            ((FrameLayout.LayoutParams)object3).gravity = 8388691;
            ((FrameLayout.LayoutParams)object3).bottomMargin = n9 = dk.a.b(124);
            if (object != null) {
                object2 = (View)ref$ObjectRef.element;
                ((ViewGroup)object).addView((View)object2, (ViewGroup.LayoutParams)object3);
            }
        }
        ((MusicFloatView)ref$ObjectRef.element).refresh();
    }

    public final void n() {
        g g9 = this.s();
        if (g9 != null) {
            g9.stop();
        }
        if (g9 != null) {
            g9.release();
        }
        h.b().B(null);
        com.transsion.player.mediasession.h.a.p();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        boolean bl;
        Object object;
        f$a.e(this, e9);
        Object object2 = this.b;
        if (object2 != null) {
            object = "completion";
            ((MediaItem)object2).setState((String)object);
        }
        object2 = this.d.iterator();
        while (bl = object2.hasNext()) {
            object = (f)object2.next();
            object.onCompletion(e9);
        }
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError object, e object2) {
        Intrinsics.h(object, "errorInfo");
        f$a.q(this, (PlayError)object, (e)object2);
        object = com.transsion.player.mediasession.i.a;
        String string2 = this.p();
        object2 = object2 != null && (object2 = ((e)object2).i()) != null ? ((MediaItem)object2).getSubjectId() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> onPlayError() --> subjectId = ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        object2 = stringBuilder.toString();
        ((com.transsion.player.mediasession.i)object).a((String)object2);
        object = this.b;
        if (object != null) {
            object2 = "error";
            ((MediaItem)object).setState((String)object2);
        }
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
        n0 n02 = o0.a(y0.c());
        MusicFloatManager$onPlayerRelease$1 musicFloatManager$onPlayerRelease$1 = new MusicFloatManager$onPlayerRelease$1(this, e9, null);
        kotlinx.coroutines.i.d(n02, null, null, musicFloatManager$onPlayerRelease$1, 3, null);
    }

    public void onPlayerReset() {
        f$a.v(this);
        com.transsion.player.mediasession.i i8 = com.transsion.player.mediasession.i.a;
        String string2 = this.p();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onPlayerReset()");
        string2 = stringBuilder.toString();
        i8.a(string2);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e object) {
        Object object2;
        Object object3;
        int n8;
        int n9;
        int n10;
        boolean bl;
        f$a.y(this, l8, (e)object);
        Object object4 = this.d.iterator();
        while (bl = object4.hasNext()) {
            f f9 = (f)object4.next();
            f9.onProgress(l8, (e)object);
        }
        object4 = this.s();
        long l9 = object4 != null ? object4.getDuration() : 0L;
        Object object5 = this.s();
        if (object5 != null) {
            object5 = object5.getBitrate();
        } else {
            n10 = 0;
            object5 = null;
        }
        if (object5 != null) {
            int n11;
            Number number = (Number)((Pair)object5).getFirst();
            n9 = n11 = number.intValue();
        } else {
            n9 = 0;
        }
        if (object5 != null) {
            object5 = (Number)((Pair)object5).getSecond();
            n8 = n10 = ((Number)object5).intValue();
        } else {
            n8 = 0;
        }
        object5 = this;
        this.j(l8, l9, n9, n8, (e)object);
        object = this.q();
        if (object != null) {
            object3 = l8;
            ((MediaItem)object).setPosition((Long)object3);
        }
        if ((object3 = this.q()) != null) {
            object2 = "play";
            ((MediaItem)object3).setState((String)object2);
        }
        if ((object3 = this.q()) != null) {
            object2 = l9;
            ((MediaItem)object3).setDuration((Long)object2);
        }
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onSetDataSource() {
        f$a.B(this);
        com.transsion.player.mediasession.i i8 = com.transsion.player.mediasession.i.a;
        String string2 = this.p();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onSetDataSource()");
        string2 = stringBuilder.toString();
        i8.a(string2);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        boolean bl;
        Object object;
        f$a.F(this, e9);
        Iterator iterator = com.transsion.player.mediasession.i.a;
        Object object2 = this.p();
        object = e9 != null && (object = e9.i()) != null ? ((MediaItem)object).getSubjectId() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onVideoPause() --> subjectId = ");
        stringBuilder.append((String)object);
        object2 = stringBuilder.toString();
        ((com.transsion.player.mediasession.i)((Object)iterator)).a((String)object2);
        iterator = this.b;
        if (iterator != null) {
            object2 = "pause";
            ((MediaItem)((Object)iterator)).setState((String)object2);
        }
        iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            object2 = (f)iterator.next();
            object2.onVideoPause(e9);
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        boolean bl;
        Object object;
        f$a.I(this, e9);
        Iterator iterator = com.transsion.player.mediasession.i.a;
        Object object2 = this.p();
        object = e9 != null && (object = e9.i()) != null ? ((MediaItem)object).getSubjectId() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onVideoStart() --> subjectId = ");
        stringBuilder.append((String)object);
        object2 = stringBuilder.toString();
        ((com.transsion.player.mediasession.i)((Object)iterator)).a((String)object2);
        iterator = this.b;
        if (iterator != null) {
            object2 = "play";
            ((MediaItem)((Object)iterator)).setState((String)object2);
        }
        iterator = this.d.iterator();
        while (bl = iterator.hasNext()) {
            object2 = (f)iterator.next();
            object2.onVideoStart(e9);
        }
    }

    public final MediaItem q() {
        return this.b;
    }

    public final String r() {
        return this.c;
    }

    public final g s() {
        g g9 = this.e;
        if (g9 == null) {
            g9 = new f0();
            ((f0)g9).addPlayerListener(this);
            this.e = g9;
        }
        return this.e;
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final String t(String string2) {
        String string3 = o.a.a(6);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("_");
        stringBuilder.append(string3);
        return stringBuilder.toString();
    }

    public final void u() {
        h.b().B(null);
        com.transsion.player.mediasession.h.a.p();
        Object object = com.blankj.utilcode.util.a.a();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Activity activity = (Activity)object.next();
                int n8 = activity instanceof BaseMusicFloatActivity;
                if (n8 != 0) {
                    activity = (BaseMusicFloatActivity)activity;
                } else {
                    bl = false;
                    activity = null;
                }
                if (activity == null) continue;
                n8 = activity.hashCode();
                MusicFloatView musicFloatView = (MusicFloatView)((AppCompatActivity)activity).findViewById(n8);
                if (musicFloatView != null) {
                    int n9 = 8;
                    musicFloatView.setVisibility(n9);
                }
                ((BaseMusicFloatActivity)activity).onCloseMusicFloating();
            }
        }
    }

    public final boolean v() {
        return this.a;
    }

    public final List w() {
        return this.f;
    }

    public final boolean x(AppCompatActivity callback) {
        boolean bl;
        int n8;
        if (callback != null) {
            int bl2 = callback.hashCode();
            callback = (MusicFloatView)((AppCompatActivity)callback).findViewById(bl2);
        } else {
            n8 = 0;
            callback = null;
        }
        boolean bl3 = false;
        if (callback != null && (n8 = ((View)callback).getVisibility()) == 0) {
            bl = true;
        }
        return bl;
    }

    public final void z(f f9) {
        Intrinsics.h(f9, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.d;
        boolean bl = copyOnWriteArrayList.contains(f9);
        if (bl) {
            copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.remove(f9);
        }
    }
}

