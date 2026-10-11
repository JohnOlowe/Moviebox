/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import android.text.TextUtils;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.PlayError;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class a {
    private AudioBean a;
    private final String b;
    private long c;
    private long d;
    private long e;
    private long f;
    private int g;
    private long h;
    private long i;
    private long j;
    private int k;
    private long l;
    private long m;
    private Integer n;

    public a(AudioBean audioBean) {
        long l8;
        String string2;
        Intrinsics.h(audioBean, "audioBean");
        this.b = string2 = a.class.getSimpleName();
        this.a = audioBean;
        this.c = l8 = System.currentTimeMillis();
        a$a.f(lg.a.a, "video_play", "initView", false, 4, null);
    }

    private final void a() {
        float f9;
        int n8;
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        Object object = this.a;
        Object object2 = "";
        if (object == null || (object = ((AudioBean)object).getPostId()) == null) {
            object = object2;
        }
        String string2 = "post_id";
        linkedHashMap.put(string2, object);
        object = this.a;
        if (object == null || (object = ((AudioBean)object).getSubjectId()) == null) {
            object = object2;
        }
        string2 = "subject_id";
        linkedHashMap.put(string2, object);
        object = this.a;
        if (object != null) {
            object = ((AudioBean)object).getOps();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 == 0) {
            object = this.a;
            if (object != null && (object = ((AudioBean)object).getOps()) != null) {
                object2 = object;
            }
            object = "ops";
            linkedHashMap.put(object, object2);
        }
        long l8 = this.d;
        long l9 = 0L;
        n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        object2 = "delay_v";
        string2 = "is_start";
        if (n8 > 0) {
            linkedHashMap.put(string2, "1");
            l9 = this.d;
            long l10 = this.c;
            object = String.valueOf(l9 -= l10);
            linkedHashMap.put(object2, object);
            object = String.valueOf(this.e);
            linkedHashMap.put("buffer_time", object);
            n8 = this.g;
            object = String.valueOf(n8);
            linkedHashMap.put("buffer_count", object);
            l8 = this.h;
            f9 = l8;
            object2 = this.a;
            long l11 = object2 != null && (object2 = ((AudioBean)object2).getDuration()) != null ? (Long)object2 : 1L;
            float f10 = l11;
            f9 /= f10;
            f10 = 100.0f;
            f9 *= f10;
            int n9 = this.k;
            float f11 = (float)n9 * f10;
            object = String.valueOf(f9 += f11);
            linkedHashMap.put("play_complete", object);
            object = String.valueOf(this.j);
            linkedHashMap.put("play_duration", object);
            l8 = this.m;
            object = String.valueOf(l8);
            object2 = "pause_duration";
            linkedHashMap.put(object2, object);
        } else {
            linkedHashMap.put(string2, "0");
            l9 = System.currentTimeMillis();
            long l12 = this.c;
            object = String.valueOf(l9 -= l12);
            linkedHashMap.put(object2, object);
        }
        object = this.n;
        if (object != null) {
            object = String.valueOf(object);
            object2 = "error_code";
            linkedHashMap.put(object2, object);
        }
        object = hj.i.a;
        long l13 = this.j;
        ((i)object).H("postdetail", "audio_play", l13, linkedHashMap);
    }

    public final void b() {
        this.a();
    }

    public final void c() {
        long l8 = this.d;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            this.f = l8 = System.currentTimeMillis();
        }
    }

    public final void d() {
        long l8 = this.f;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.f;
            this.f = l8 -= l9;
            this.e = l9 = this.e + l8;
            l11 = this.g + 1;
            this.g = (int)l11;
        }
    }

    public final void e(PlayError object) {
        Intrinsics.h(object, "errorInfo");
        this.n = object = ((PlayError)object).getErrorCode();
    }

    public final void f(long l8) {
        long l9;
        long l10;
        long l11 = 1L;
        long l12 = this.i;
        long l13 = l8 - l12;
        long l14 = l11 - l13;
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 <= 0 && (l10 = (l9 = l13 - (l11 = 1000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l13 = this.j;
            l12 = l8 - l12;
            this.j = l13 += l12;
        }
        this.i = l8;
        l12 = this.h;
        long l16 = l8 - l12;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 > 0) {
            this.h = l8;
        }
    }

    public final void g() {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "video_play";
        String string3 = "onRenderFirstFrame";
        a$a.f(a$a, string2, string3, false, n8, null);
        long l8 = this.d;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            return;
        }
        this.d = l8 = System.currentTimeMillis();
    }

    public final void h() {
        long l8;
        this.l = l8 = System.currentTimeMillis();
    }

    public final void i() {
        long l8 = this.l;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            l8 = System.currentTimeMillis();
            l9 = this.l;
            this.l = l8 -= l9;
            this.m = l9 = this.m + l8;
        }
    }
}

