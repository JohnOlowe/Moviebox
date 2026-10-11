package com.transsion.audio.player;

import android.text.TextUtils;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.PlayError;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private AudioBean f52201a;

    /* renamed from: b  reason: collision with root package name */
    private final String f52202b = a.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private long f52203c;

    /* renamed from: d  reason: collision with root package name */
    private long f52204d;

    /* renamed from: e  reason: collision with root package name */
    private long f52205e;

    /* renamed from: f  reason: collision with root package name */
    private long f52206f;

    /* renamed from: g  reason: collision with root package name */
    private int f52207g;

    /* renamed from: h  reason: collision with root package name */
    private long f52208h;

    /* renamed from: i  reason: collision with root package name */
    private long f52209i;

    /* renamed from: j  reason: collision with root package name */
    private long f52210j;

    /* renamed from: k  reason: collision with root package name */
    private int f52211k;

    /* renamed from: l  reason: collision with root package name */
    private long f52212l;

    /* renamed from: m  reason: collision with root package name */
    private long f52213m;

    /* renamed from: n  reason: collision with root package name */
    private Integer f52214n;

    public a(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        this.f52201a = audioBean;
        this.f52203c = System.currentTimeMillis();
        a.C0299a.f(lg.a.f27369a, "video_play", "initView", false, 4, (Object) null);
    }

    private final void a() {
        String str;
        String str2;
        String str3;
        long j11;
        Long duration;
        String ops;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AudioBean audioBean = this.f52201a;
        String str4 = "";
        if (audioBean == null || (str = audioBean.getPostId()) == null) {
            str = str4;
        }
        linkedHashMap.put("post_id", str);
        AudioBean audioBean2 = this.f52201a;
        if (audioBean2 == null || (str2 = audioBean2.getSubjectId()) == null) {
            str2 = str4;
        }
        linkedHashMap.put("subject_id", str2);
        AudioBean audioBean3 = this.f52201a;
        if (audioBean3 != null) {
            str3 = audioBean3.getOps();
        } else {
            str3 = null;
        }
        if (!TextUtils.isEmpty(str3)) {
            AudioBean audioBean4 = this.f52201a;
            if (!(audioBean4 == null || (ops = audioBean4.getOps()) == null)) {
                str4 = ops;
            }
            linkedHashMap.put("ops", str4);
        }
        if (this.f52204d > 0) {
            linkedHashMap.put("is_start", "1");
            linkedHashMap.put("delay_v", String.valueOf(this.f52204d - this.f52203c));
            linkedHashMap.put("buffer_time", String.valueOf(this.f52205e));
            linkedHashMap.put("buffer_count", String.valueOf(this.f52207g));
            float f11 = (float) this.f52208h;
            AudioBean audioBean5 = this.f52201a;
            if (audioBean5 == null || (duration = audioBean5.getDuration()) == null) {
                j11 = 1;
            } else {
                j11 = duration.longValue();
            }
            linkedHashMap.put("play_complete", String.valueOf(((f11 / ((float) j11)) * 100.0f) + (((float) this.f52211k) * 100.0f)));
            linkedHashMap.put("play_duration", String.valueOf(this.f52210j));
            linkedHashMap.put("pause_duration", String.valueOf(this.f52213m));
        } else {
            linkedHashMap.put("is_start", "0");
            linkedHashMap.put("delay_v", String.valueOf(System.currentTimeMillis() - this.f52203c));
        }
        Integer num = this.f52214n;
        if (num != null) {
            linkedHashMap.put("error_code", String.valueOf(num));
        }
        i.f61672a.H("postdetail", "audio_play", this.f52210j, linkedHashMap);
    }

    public final void b() {
        a();
    }

    public final void c() {
        if (this.f52204d > 0) {
            this.f52206f = System.currentTimeMillis();
        }
    }

    public final void d() {
        if (this.f52206f > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f52206f;
            this.f52206f = currentTimeMillis;
            this.f52205e += currentTimeMillis;
            this.f52207g++;
        }
    }

    public final void e(PlayError playError) {
        Intrinsics.h(playError, "errorInfo");
        this.f52214n = playError.getErrorCode();
    }

    public final void f(long j11) {
        long j12 = this.f52209i;
        long j13 = j11 - j12;
        if (1 <= j13 && j13 < 1000) {
            this.f52210j += j11 - j12;
        }
        this.f52209i = j11;
        if (j11 > this.f52208h) {
            this.f52208h = j11;
        }
    }

    public final void g() {
        a.C0299a.f(lg.a.f27369a, "video_play", "onRenderFirstFrame", false, 4, (Object) null);
        if (this.f52204d <= 0) {
            this.f52204d = System.currentTimeMillis();
        }
    }

    public final void h() {
        this.f52212l = System.currentTimeMillis();
    }

    public final void i() {
        if (this.f52212l != 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f52212l;
            this.f52212l = currentTimeMillis;
            this.f52213m += currentTimeMillis;
        }
    }
}
