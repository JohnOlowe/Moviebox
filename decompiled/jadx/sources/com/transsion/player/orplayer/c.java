package com.transsion.player.orplayer;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import oo.e;
import t1.a;

/* compiled from: source */
public final class c implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final d f57316a;

    /* renamed from: b  reason: collision with root package name */
    private final Function1 f57317b;

    /* renamed from: c  reason: collision with root package name */
    private String f57318c = "AudioFocusHelper";

    /* renamed from: d  reason: collision with root package name */
    private final AudioManager f57319d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f57320e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f57321f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f57322g;

    /* renamed from: h  reason: collision with root package name */
    private AudioFocusRequest f57323h;

    public c(d dVar, Function1 function1) {
        Intrinsics.h(dVar, "player");
        Intrinsics.h(function1, "callback");
        this.f57316a = dVar;
        this.f57317b = function1;
        Object systemService = Utils.a().getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f57319d = (AudioManager) systemService;
        e eVar = e.f62915a;
        String str = this.f57318c;
        e.b(eVar, str, "AudioFocusHelper orPlayer " + this, false, 4, (Object) null);
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder a11 = a.a(1);
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setUsage(14);
            builder.setContentType(2);
            AudioFocusRequest.Builder unused = a11.setAudioAttributes(builder.build());
            AudioFocusRequest.Builder unused2 = a11.setAcceptsDelayedFocusGain(true);
            AudioFocusRequest.Builder unused3 = a11.setOnAudioFocusChangeListener(this);
            this.f57323h = a11.build();
        }
    }

    private final void c(int i11) {
        e eVar = e.f62915a;
        String str = this.f57318c;
        e.b(eVar, str, "handleAudioFocusChange ------------ " + this + ", focusChange = " + i11, false, 4, (Object) null);
        if (i11 != -3) {
            if (i11 == -2 || i11 == -1) {
                String str2 = this.f57318c;
                boolean z10 = this.f57321f;
                e.i(eVar, str2, "handleAudioFocusChange LOSS, focusChange = " + i11 + ", isUserPause = " + z10, false, 4, (Object) null);
                this.f57317b.invoke(Boolean.TRUE);
                if (this.f57322g) {
                    this.f57316a.pause();
                }
            } else if (i11 == 1 || i11 == 2) {
                String str3 = this.f57318c;
                boolean z11 = this.f57320e;
                boolean z12 = this.f57321f;
                e.b(eVar, str3, "handleAudioFocusChange GAIN, focusChange = " + i11 + "， mStartRequested = " + z11 + ", isUserPause = " + z12, false, 4, (Object) null);
                this.f57317b.invoke(Boolean.FALSE);
                if (this.f57320e && !this.f57321f) {
                    this.f57316a.play();
                }
                if (!this.f57316a.isMute()) {
                    this.f57316a.setVolume(1.0f);
                }
            }
        } else if (this.f57322g && !this.f57316a.isMute()) {
            String str4 = this.f57318c;
            e.b(eVar, str4, "handleAudioFocusChange AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK, focusChange = " + i11, false, 4, (Object) null);
            this.f57316a.setVolume(1.0f);
        }
    }

    /* access modifiers changed from: private */
    public static final void d(c cVar, int i11) {
        cVar.c(i11);
    }

    public final void b() {
        e eVar = e.f62915a;
        String str = this.f57318c;
        e.b(eVar, str, "abandonFocus " + this, false, 4, (Object) null);
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.f57323h;
            if (audioFocusRequest != null) {
                int unused = this.f57319d.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            this.f57319d.abandonAudioFocus(this);
        }
        this.f57320e = false;
    }

    public final void e() {
        e eVar = e.f62915a;
        String str = this.f57318c;
        e.b(eVar, str, "requestFocus " + this, false, 4, (Object) null);
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.f57323h;
            if (audioFocusRequest != null) {
                int a11 = this.f57319d.requestAudioFocus(audioFocusRequest);
                String str2 = this.f57318c;
                e.b(eVar, str2, "requestFocus, result:" + a11, false, 4, (Object) null);
            }
        } else {
            int requestAudioFocus = this.f57319d.requestAudioFocus(this, 3, 1);
            String str3 = this.f57318c;
            e.b(eVar, str3, "requestFocus, result:" + requestAudioFocus, false, 4, (Object) null);
        }
        this.f57320e = true;
    }

    public final void f(boolean z10) {
        this.f57322g = z10;
    }

    public final void g(boolean z10) {
        this.f57321f = z10;
    }

    public void onAudioFocusChange(int i11) {
        ThreadUtils.k(new b(this, i11));
    }
}
