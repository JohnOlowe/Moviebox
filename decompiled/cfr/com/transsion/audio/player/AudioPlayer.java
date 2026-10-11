/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import android.content.Context;
import android.text.TextUtils;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.transsion.audio.player.AudioPlayer$a;
import com.transsion.audio.player.AudioPlayer$initPlayer$1;
import com.transsion.audio.player.a;
import com.transsion.audio.player.b;
import com.transsion.audio.player.l;
import com.transsion.audio.view.d;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class AudioPlayer {
    public static final AudioPlayer$a i;
    private static final Lazy j;
    private long a = 1L;
    private g b;
    private a c;
    private long d;
    private AudioBean e;
    private AudioBean f;
    private List g;
    private String h;

    static {
        Object object;
        i = object = new AudioPlayer$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        b b9 = new b();
        j = LazyKt.a((LazyThreadSafetyMode)((Object)object), b9);
    }

    public AudioPlayer() {
        ArrayList arrayList;
        this.g = arrayList = new ArrayList();
        this.h = "";
    }

    private final void A(boolean bl) {
        boolean bl2;
        Iterator iterator = this.g.iterator();
        while (bl2 = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            if (f9 == null) continue;
            f9.onIsPlayingChanged(bl);
        }
    }

    private final void B(e object) {
        boolean bl;
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            if (f9 == null) continue;
            f9.onLoadingBegin((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).c();
        }
    }

    private final void C(e object) {
        boolean bl;
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            if (f9 == null) continue;
            f9.onLoadingEnd((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).d();
        }
    }

    private final void D(int n8, float f9, e e9) {
        boolean bl;
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            f f10 = (f)iterator.next();
            if (f10 == null) continue;
            f10.onLoadingProgress(n8, f9, e9);
        }
    }

    private final void E(e object) {
        int n8;
        int n9;
        Object object2 = this.e;
        if (object2 != null && (n9 = ((AudioBean)object2).getStatus()) == (n8 = 6)) {
            return;
        }
        object2 = com.transsion.audio.view.d.k();
        n8 = 4;
        ((d)object2).q(n8);
        this.n(n8);
        object2 = this.g.iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            f f9 = (f)object2.next();
            if (f9 == null) continue;
            f9.onVideoPause((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).h();
        }
    }

    private final void F(e object) {
        Object object2 = com.transsion.audio.view.d.k();
        int n8 = 3;
        ((d)object2).q(n8);
        this.n(n8);
        object2 = this.g.iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            f f9 = (f)object2.next();
            if (f9 == null) continue;
            f9.onVideoStart((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).i();
        }
    }

    private final void H(PlayError playError, e object) {
        boolean bl;
        int n8 = 7;
        this.n(n8);
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            f f9 = (f)iterator.next();
            if (f9 == null) continue;
            f9.onPlayError(playError, (e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).e(playError);
        }
    }

    private final void I(e object) {
        boolean bl;
        this.n(0);
        Object object2 = com.transsion.audio.view.d.k();
        ((d)object2).q(0);
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            object2 = (f)iterator.next();
            if (object2 == null) continue;
            object2.onPlayerRelease((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).b();
        }
        this.c = null;
    }

    private final void M(long l8, e object) {
        Object object2 = com.transsion.audio.view.d.k();
        Object object3 = l8;
        long l9 = this.a;
        Long l10 = l9;
        ((d)object2).p((Long)object3, l10);
        object2 = this.e;
        if (object2 != null) {
            object3 = l8;
            ((AudioBean)object2).setReadProcess((Long)object3);
        }
        long l11 = System.currentTimeMillis();
        l9 = this.d;
        long l12 = (l11 -= l9) - (l9 = 1000L);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            boolean bl;
            object2 = this.g.iterator();
            while (bl = object2.hasNext()) {
                object3 = (f)object2.next();
                if (object3 == null) continue;
                object3.onProgress(l8, (e)object);
            }
            object = this.e;
            if (object != null) {
                object2 = HistoryListManager.e.b();
                ((HistoryListManager)object2).w((AudioBean)object);
            }
            this.d = l11 = System.currentTimeMillis();
            object = this.h;
            object2 = this.e;
            bl = false;
            object3 = null;
            if (object2 != null) {
                object2 = ((AudioBean)object2).getAudioUrl();
            } else {
                l13 = 0;
                object2 = null;
            }
            boolean bl2 = TextUtils.equals((CharSequence)object, (CharSequence)object2);
            if (!bl2) {
                object = this.e;
                if (object != null) {
                    object3 = ((AudioBean)object).getAudioUrl();
                }
                this.h = object3;
            }
        }
        if ((object = this.c) != null) {
            ((a)object).f(l8);
        }
    }

    public static /* synthetic */ AudioPlayer a() {
        return AudioPlayer.x();
    }

    public static final /* synthetic */ void b(AudioPlayer audioPlayer, e e9) {
        audioPlayer.o(e9);
    }

    public static final /* synthetic */ Lazy c() {
        return j;
    }

    public static final /* synthetic */ void d(AudioPlayer audioPlayer, boolean bl) {
        audioPlayer.A(bl);
    }

    public static final /* synthetic */ void e(AudioPlayer audioPlayer, e e9) {
        audioPlayer.B(e9);
    }

    public static final /* synthetic */ void f(AudioPlayer audioPlayer, e e9) {
        audioPlayer.C(e9);
    }

    public static final /* synthetic */ void g(AudioPlayer audioPlayer, int n8, float f9, e e9) {
        audioPlayer.D(n8, f9, e9);
    }

    public static final /* synthetic */ void h(AudioPlayer audioPlayer, e e9) {
        audioPlayer.E(e9);
    }

    public static final /* synthetic */ void i(AudioPlayer audioPlayer, e e9) {
        audioPlayer.F(e9);
    }

    public static final /* synthetic */ void j(AudioPlayer audioPlayer, PlayError playError, e e9) {
        audioPlayer.H(playError, e9);
    }

    public static final /* synthetic */ void k(AudioPlayer audioPlayer, e e9) {
        audioPlayer.I(e9);
    }

    public static final /* synthetic */ void l(AudioPlayer audioPlayer, long l8, e e9) {
        audioPlayer.M(l8, e9);
    }

    private final void n(int n8) {
        Object object = this.e;
        int n9 = object != null ? ((AudioBean)object).getStatus() : 1;
        int n10 = 4;
        int n11 = 6;
        switch (n8) {
            default: {
                break;
            }
            case 7: {
                n9 = 7;
                break;
            }
            case 6: {
                n9 = n11;
                break;
            }
            case 4: 
            case 5: {
                n9 = n10;
                break;
            }
            case 2: 
            case 3: {
                n9 = 3;
            }
        }
        Serializable serializable = this.e;
        if (serializable != null && (n8 = serializable.getStatus()) == n11 && n9 >= n10) {
            return;
        }
        serializable = this.e;
        if (serializable != null) {
            serializable.setStatus(n9);
        }
        if ((serializable = this.e) != null) {
            object = HistoryListManager.e.b();
            ((HistoryListManager)object).k((AudioBean)serializable);
        }
        a$a a$a = lg.a.a;
        serializable = this.e;
        n9 = 0;
        object = null;
        if (serializable != null) {
            n8 = serializable.getStatus();
            serializable = Integer.valueOf(n8);
        } else {
            n8 = 0;
            serializable = null;
        }
        Serializable serializable2 = this.e;
        if (serializable2 != null) {
            object = ((AudioBean)serializable2).getTitle();
        }
        serializable2 = new StringBuilder();
        ((StringBuilder)serializable2).append("onStateChanged ");
        ((StringBuilder)serializable2).append(serializable);
        ((StringBuilder)serializable2).append(" ..title.. ");
        ((StringBuilder)serializable2).append((String)object);
        String string2 = ((StringBuilder)serializable2).toString();
        a$a.f(a$a, "audio_log", string2, false, 4, null);
    }

    private final void o(e object) {
        boolean bl;
        int n8 = 6;
        this.n(n8);
        Object object2 = com.transsion.audio.view.d.k();
        ((d)object2).q(n8);
        Iterator iterator = this.g.iterator();
        while (bl = iterator.hasNext()) {
            object2 = (f)iterator.next();
            if (object2 == null) continue;
            object2.onCompletion((e)object);
        }
        object = this.c;
        if (object != null) {
            ((a)object).b();
        }
        this.c = null;
    }

    private final void w() {
        Object object = Utils.a();
        l l8 = new l((Context)object);
        this.b = l8;
        object = new AudioPlayer$initPlayer$1(this);
        l8.setPlayerListener((f)object);
    }

    private static final AudioPlayer x() {
        AudioPlayer audioPlayer = new AudioPlayer();
        return audioPlayer;
    }

    public final void G() {
        g g9 = this.b;
        if (g9 != null) {
            g9.pause();
        }
    }

    public final boolean J() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isPlaying();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public final void K() {
        g g9 = this.b;
        if (g9 != null) {
            g9.prepare();
        }
    }

    public final void L(AudioBean audioBean) {
        boolean bl;
        e e9;
        int n8;
        int n9;
        Intrinsics.h(audioBean, "audio");
        Object object = this.b;
        if (object == null) {
            this.w();
        }
        Object object2 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("AudioPlayer --> prepare --> ");
        ((StringBuilder)object).append(audioBean);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        Object object3 = "audio_log";
        String string3 = null;
        a$a.f((a$a)object2, (String)object3, string2, false, n10, null);
        this.f = audioBean;
        object = this.c;
        if (object != null) {
            if (object != null) {
                ((a)object).b();
            }
            object = null;
            this.c = null;
        }
        this.c = object = new a(audioBean);
        string2 = audioBean.getUrl();
        if (string2 != null) {
            object = this.b;
            if (object != null) {
                object.stop();
            }
            if ((object = this.b) != null) {
                n9 = 28;
                n8 = 0;
                string3 = null;
                n10 = 0;
                object2 = e9;
                object3 = string2;
                e9 = new e(string2, string2, 0, null, null, n9, null);
                object.setDataSource(e9);
            }
            if ((object = this.b) != null) {
                object.prepare();
            }
        }
        object = ((Iterable)this.g).iterator();
        while (bl = object.hasNext()) {
            e e10;
            object2 = (f)object.next();
            if (object2 == null) continue;
            string2 = audioBean.getAudioUrl();
            string3 = audioBean.getAudioUrl();
            n8 = 28;
            e9 = null;
            n10 = 0;
            n9 = 0;
            object3 = e10;
            e10 = new e(string2, string3, 0, null, null, n8, null);
            object2.onPrepare(e10);
        }
    }

    public final void N() {
        g g9 = this.b;
        if (g9 != null) {
            g9.release();
        }
        g9 = null;
        this.b = null;
        this.e = null;
        a a9 = this.c;
        if (a9 != null) {
            a9.b();
        }
        this.c = null;
    }

    public final void O(f f9) {
        Intrinsics.h(f9, "listener");
        this.g.remove(f9);
    }

    public final void P(long l8) {
        g g9 = this.b;
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    public final void Q(long l8) {
        this.a = l8;
    }

    public final void R(AudioBean audioBean) {
        this.e = audioBean;
    }

    public final void S() {
        g g9 = this.b;
        if (g9 != null) {
            g9.play();
        }
    }

    public final void T() {
        g g9 = this.b;
        if (g9 != null) {
            g9.stop();
        }
    }

    public final void m(f f9) {
        Intrinsics.h(f9, "listener");
        this.g.add(f9);
    }

    public final boolean p() {
        boolean bl;
        g g9 = this.b;
        if (g9 == null) {
            bl = true;
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public final void q() {
        g g9 = this.b;
        if (g9 != null) {
            g9.stop();
        }
        this.N();
    }

    public final a r() {
        return this.c;
    }

    public final long s() {
        return this.a;
    }

    public final AudioBean t() {
        return this.e;
    }

    public final AudioBean u() {
        return this.f;
    }

    public final g v() {
        return this.b;
    }

    public final boolean y(AudioBean object) {
        Intrinsics.h(object, "audio");
        object = ((AudioBean)object).getAudioUrl();
        Object object2 = this.e;
        object2 = object2 != null ? ((AudioBean)object2).getAudioUrl() : null;
        return TextUtils.equals((CharSequence)object, (CharSequence)object2);
    }

    public final boolean z(String string2) {
        Intrinsics.h(string2, "audioUrl");
        Object object = this.e;
        object = object != null ? ((AudioBean)object).getAudioUrl() : null;
        return TextUtils.equals(string2, (CharSequence)object);
    }
}

