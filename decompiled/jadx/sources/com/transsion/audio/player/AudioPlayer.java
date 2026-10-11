package com.transsion.audio.player;

import android.text.TextUtils;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.audio.view.d;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class AudioPlayer {

    /* renamed from: i  reason: collision with root package name */
    public static final a f52190i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final Lazy f52191j = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new b());

    /* renamed from: a  reason: collision with root package name */
    private long f52192a = 1;

    /* renamed from: b  reason: collision with root package name */
    private g f52193b;

    /* renamed from: c  reason: collision with root package name */
    private a f52194c;

    /* renamed from: d  reason: collision with root package name */
    private long f52195d;

    /* renamed from: e  reason: collision with root package name */
    private AudioBean f52196e;

    /* renamed from: f  reason: collision with root package name */
    private AudioBean f52197f;

    /* renamed from: g  reason: collision with root package name */
    private List f52198g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private String f52199h = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AudioPlayer a() {
            return (AudioPlayer) AudioPlayer.f52191j.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final void A(boolean z10) {
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onIsPlayingChanged(z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void B(e eVar) {
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onLoadingBegin(eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.c();
        }
    }

    /* access modifiers changed from: private */
    public final void C(e eVar) {
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onLoadingEnd(eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* access modifiers changed from: private */
    public final void D(int i11, float f11, e eVar) {
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onLoadingProgress(i11, f11, eVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void E(e eVar) {
        AudioBean audioBean = this.f52196e;
        if (audioBean == null || audioBean.getStatus() != 6) {
            d.k().q(4);
            n(4);
            for (f fVar : this.f52198g) {
                if (fVar != null) {
                    fVar.onVideoPause(eVar);
                }
            }
            a aVar = this.f52194c;
            if (aVar != null) {
                aVar.h();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void F(e eVar) {
        d.k().q(3);
        n(3);
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onVideoStart(eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.i();
        }
    }

    /* access modifiers changed from: private */
    public final void H(PlayError playError, e eVar) {
        n(7);
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onPlayError(playError, eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.e(playError);
        }
    }

    /* access modifiers changed from: private */
    public final void I(e eVar) {
        n(0);
        d.k().q(0);
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onPlayerRelease(eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.b();
        }
        this.f52194c = null;
    }

    /* access modifiers changed from: private */
    public final void M(long j11, e eVar) {
        String str;
        d.k().p(Long.valueOf(j11), Long.valueOf(this.f52192a));
        AudioBean audioBean = this.f52196e;
        if (audioBean != null) {
            audioBean.setReadProcess(Long.valueOf(j11));
        }
        if (System.currentTimeMillis() - this.f52195d > 1000) {
            for (f fVar : this.f52198g) {
                if (fVar != null) {
                    fVar.onProgress(j11, eVar);
                }
            }
            AudioBean audioBean2 = this.f52196e;
            if (audioBean2 != null) {
                HistoryListManager.f52262e.b().w(audioBean2);
            }
            this.f52195d = System.currentTimeMillis();
            String str2 = this.f52199h;
            AudioBean audioBean3 = this.f52196e;
            String str3 = null;
            if (audioBean3 != null) {
                str = audioBean3.getAudioUrl();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str2, str)) {
                AudioBean audioBean4 = this.f52196e;
                if (audioBean4 != null) {
                    str3 = audioBean4.getAudioUrl();
                }
                this.f52199h = str3;
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.f(j11);
        }
    }

    private final void n(int i11) {
        int i12;
        Integer num;
        AudioBean audioBean = this.f52196e;
        if (audioBean != null) {
            i12 = audioBean.getStatus();
        } else {
            i12 = 1;
        }
        switch (i11) {
            case 2:
            case 3:
                i12 = 3;
                break;
            case 4:
            case 5:
                i12 = 4;
                break;
            case 6:
                i12 = 6;
                break;
            case 7:
                i12 = 7;
                break;
        }
        AudioBean audioBean2 = this.f52196e;
        if (audioBean2 == null || audioBean2.getStatus() != 6 || i12 < 4) {
            AudioBean audioBean3 = this.f52196e;
            if (audioBean3 != null) {
                audioBean3.setStatus(i12);
            }
            AudioBean audioBean4 = this.f52196e;
            if (audioBean4 != null) {
                HistoryListManager.f52262e.b().k(audioBean4);
            }
            a.C0299a aVar = lg.a.f27369a;
            AudioBean audioBean5 = this.f52196e;
            String str = null;
            if (audioBean5 != null) {
                num = Integer.valueOf(audioBean5.getStatus());
            } else {
                num = null;
            }
            AudioBean audioBean6 = this.f52196e;
            if (audioBean6 != null) {
                str = audioBean6.getTitle();
            }
            a.C0299a.f(aVar, "audio_log", "onStateChanged " + num + " ..title.. " + str, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void o(e eVar) {
        n(6);
        d.k().q(6);
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onCompletion(eVar);
            }
        }
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.b();
        }
        this.f52194c = null;
    }

    private final void w() {
        l lVar = new l(Utils.a());
        this.f52193b = lVar;
        lVar.setPlayerListener(new AudioPlayer$initPlayer$1(this));
    }

    /* access modifiers changed from: private */
    public static final AudioPlayer x() {
        return new AudioPlayer();
    }

    public final void G() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.pause();
        }
    }

    public final boolean J() {
        g gVar = this.f52193b;
        if (gVar != null) {
            return gVar.isPlaying();
        }
        return false;
    }

    public final void K() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.prepare();
        }
    }

    public final void L(AudioBean audioBean) {
        Intrinsics.h(audioBean, MimeTypes.BASE_TYPE_AUDIO);
        if (this.f52193b == null) {
            w();
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "audio_log", "AudioPlayer --> prepare --> " + audioBean, false, 4, (Object) null);
        this.f52197f = audioBean;
        a aVar2 = this.f52194c;
        if (aVar2 != null) {
            if (aVar2 != null) {
                aVar2.b();
            }
            this.f52194c = null;
        }
        this.f52194c = new a(audioBean);
        String url = audioBean.getUrl();
        if (url != null) {
            g gVar = this.f52193b;
            if (gVar != null) {
                gVar.stop();
            }
            g gVar2 = this.f52193b;
            if (gVar2 != null) {
                gVar2.setDataSource(new e(url, url, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
            }
            g gVar3 = this.f52193b;
            if (gVar3 != null) {
                gVar3.prepare();
            }
        }
        for (f fVar : this.f52198g) {
            if (fVar != null) {
                fVar.onPrepare(new e(audioBean.getAudioUrl(), audioBean.getAudioUrl(), 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
            }
        }
    }

    public final void N() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.release();
        }
        this.f52193b = null;
        this.f52196e = null;
        a aVar = this.f52194c;
        if (aVar != null) {
            aVar.b();
        }
        this.f52194c = null;
    }

    public final void O(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f52198g.remove(fVar);
    }

    public final void P(long j11) {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.seekTo(j11);
        }
    }

    public final void Q(long j11) {
        this.f52192a = j11;
    }

    public final void R(AudioBean audioBean) {
        this.f52196e = audioBean;
    }

    public final void S() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.play();
        }
    }

    public final void T() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.stop();
        }
    }

    public final void m(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f52198g.add(fVar);
    }

    public final boolean p() {
        if (this.f52193b == null) {
            return true;
        }
        return false;
    }

    public final void q() {
        g gVar = this.f52193b;
        if (gVar != null) {
            gVar.stop();
        }
        N();
    }

    public final a r() {
        return this.f52194c;
    }

    public final long s() {
        return this.f52192a;
    }

    public final AudioBean t() {
        return this.f52196e;
    }

    public final AudioBean u() {
        return this.f52197f;
    }

    public final g v() {
        return this.f52193b;
    }

    public final boolean y(AudioBean audioBean) {
        String str;
        Intrinsics.h(audioBean, MimeTypes.BASE_TYPE_AUDIO);
        String audioUrl = audioBean.getAudioUrl();
        AudioBean audioBean2 = this.f52196e;
        if (audioBean2 != null) {
            str = audioBean2.getAudioUrl();
        } else {
            str = null;
        }
        return TextUtils.equals(audioUrl, str);
    }

    public final boolean z(String str) {
        String str2;
        Intrinsics.h(str, "audioUrl");
        AudioBean audioBean = this.f52196e;
        if (audioBean != null) {
            str2 = audioBean.getAudioUrl();
        } else {
            str2 = null;
        }
        return TextUtils.equals(str, str2);
    }
}
