package com.transsnet.downloader.util;

import android.support.v4.media.session.c;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import sm.f;

/* compiled from: source */
public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    public static final d0 f71898a = new d0();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f71899b = LazyKt.b(new c0());

    /* renamed from: c  reason: collision with root package name */
    private static int f71900c;

    /* renamed from: d  reason: collision with root package name */
    private static int f71901d;

    /* renamed from: e  reason: collision with root package name */
    private static final int f71902e = 20;

    /* renamed from: f  reason: collision with root package name */
    private static final int f71903f = 3;

    /* renamed from: g  reason: collision with root package name */
    private static CopyOnWriteArrayList f71904g = new CopyOnWriteArrayList();

    /* renamed from: h  reason: collision with root package name */
    private static final b0 f71905h = new b0();

    private d0() {
    }

    private final int b() {
        int i11;
        String value;
        if (f71900c <= 0) {
            try {
                ConfigBean c11 = f.f2508c.a().c("shorts_unlock_config", true);
                if (c11 == null || (value = c11.getValue()) == null) {
                    i11 = f71902e;
                } else {
                    i11 = new JSONObject(value).optInt("maxUnlockCount");
                }
            } catch (Exception unused) {
                i11 = f71902e;
            }
            f71900c = i11;
        }
        return f71900c;
    }

    private final MMKV d() {
        return (MMKV) f71899b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV f() {
        MMKV I = MMKV.I("short_tv");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final int c(String str) {
        Intrinsics.h(str, "subjectId");
        return d().getInt(str, b());
    }

    public final int e() {
        int i11;
        String value;
        if (f71901d <= 0) {
            try {
                ConfigBean c11 = f.f2508c.a().c("shorts_unlock_config", true);
                if (c11 == null || (value = c11.getValue()) == null) {
                    i11 = f71903f;
                } else {
                    i11 = new JSONObject(value).optInt("perUnlockCount");
                }
            } catch (Exception unused) {
                i11 = f71903f;
            }
            f71901d = i11;
        }
        return f71901d;
    }

    public final void g(String str, int i11) {
        Intrinsics.h(str, "subjectId");
        d().putInt(str, i11);
        for (Object a11 : f71904g) {
            c.a(a11);
        }
    }
}
