package com.transsion.shorttv_pugc.utils;

import android.support.v4.media.session.c;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import st.b;
import tt.a;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f66653a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f66654b = LazyKt.b(new f());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f66655c = LazyKt.b(new g());

    /* renamed from: d  reason: collision with root package name */
    private static int f66656d;

    /* renamed from: e  reason: collision with root package name */
    private static int f66657e;

    /* renamed from: f  reason: collision with root package name */
    private static final int f66658f = 20;

    /* renamed from: g  reason: collision with root package name */
    private static final int f66659g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static CopyOnWriteArrayList f66660h = new CopyOnWriteArrayList();

    /* renamed from: i  reason: collision with root package name */
    private static b f66661i;

    /* renamed from: j  reason: collision with root package name */
    private static final b0 f66662j = new b0();

    private h() {
    }

    private final b c() {
        b bVar = f66661i;
        if (bVar == null) {
            a b11 = ys.a.f77538a.b();
            if (b11 != null) {
                bVar = b11.h();
            } else {
                bVar = null;
            }
            f66661i = bVar;
        }
        return bVar;
    }

    private final int d() {
        int i11;
        String a11;
        if (f66656d <= 0) {
            try {
                b c11 = c();
                if (c11 == null || (a11 = c11.a()) == null) {
                    i11 = f66658f;
                } else {
                    i11 = new JSONObject(a11).optInt("maxUnlockCount");
                }
            } catch (Exception unused) {
                i11 = f66658f;
            }
            f66656d = i11;
        }
        return f66656d;
    }

    /* access modifiers changed from: private */
    public static final MMKV i() {
        MMKV I = MMKV.I("short_tv");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    /* access modifiers changed from: private */
    public static final MMKV j() {
        MMKV I = MMKV.I("kv_app");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    public final int e(String str) {
        Intrinsics.h(str, "subjectId");
        return f().getInt(str, d());
    }

    public final MMKV f() {
        return (MMKV) f66654b.getValue();
    }

    public final MMKV g() {
        return (MMKV) f66655c.getValue();
    }

    public final int h() {
        int i11;
        String a11;
        if (f66657e <= 0) {
            try {
                b c11 = c();
                if (c11 == null || (a11 = c11.a()) == null) {
                    i11 = f66659g;
                } else {
                    i11 = new JSONObject(a11).optInt("perUnlockCount");
                }
            } catch (Exception unused) {
                i11 = f66659g;
            }
            f66657e = i11;
        }
        return f66657e;
    }

    public final void k(String str, int i11) {
        Intrinsics.h(str, "subjectId");
        f().putInt(str, i11);
        for (Object a11 : f66660h) {
            c.a(a11);
        }
    }
}
