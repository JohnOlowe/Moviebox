/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import android.support.v4.media.session.c;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsion.shorttv_pugc.utils.f;
import com.transsion.shorttv_pugc.utils.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import st.b;
import ys.a;

public final class h {
    public static final h a;
    private static final Lazy b;
    private static final Lazy c;
    private static int d;
    private static int e;
    private static final int f;
    private static final int g;
    private static CopyOnWriteArrayList h;
    private static b i;
    private static final b0 j;

    static {
        Object object = new h();
        a = object;
        object = new f();
        b = LazyKt.b((Function0)object);
        object = new g();
        c = LazyKt.b((Function0)object);
        f = 20;
        g = 3;
        object = new CopyOnWriteArrayList();
        h = object;
        j = object = new b0();
    }

    private h() {
    }

    public static /* synthetic */ MMKV a() {
        return com.transsion.shorttv_pugc.utils.h.j();
    }

    public static /* synthetic */ MMKV b() {
        return com.transsion.shorttv_pugc.utils.h.i();
    }

    private final b c() {
        Object object = i;
        if (object == null) {
            object = ys.a.a.b();
            object = object != null ? object.h() : null;
            i = object;
        }
        return object;
    }

    private final int d() {
        int n8 = d;
        if (n8 <= 0) {
            block8: {
                Object object = this.c();
                if (object == null) break block8;
                object = object.a();
                if (object == null) break block8;
                JSONObject jSONObject = new JSONObject((String)object);
                object = "maxUnlockCount";
                n8 = jSONObject.optInt((String)object);
            }
            try {
                n8 = f;
            }
            catch (Exception exception) {
                n8 = f;
            }
            d = n8;
        }
        return d;
    }

    private static final MMKV i() {
        MMKV mMKV = MMKV.I("short_tv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    private static final MMKV j() {
        MMKV mMKV = MMKV.I("kv_app");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final int e(String string2) {
        Intrinsics.h(string2, "subjectId");
        MMKV mMKV = this.f();
        int n8 = this.d();
        return mMKV.getInt(string2, n8);
    }

    public final MMKV f() {
        return (MMKV)b.getValue();
    }

    public final MMKV g() {
        return (MMKV)c.getValue();
    }

    public final int h() {
        int n8 = e;
        if (n8 <= 0) {
            block8: {
                Object object = this.c();
                if (object == null) break block8;
                object = object.a();
                if (object == null) break block8;
                JSONObject jSONObject = new JSONObject((String)object);
                object = "perUnlockCount";
                n8 = jSONObject.optInt((String)object);
            }
            try {
                n8 = g;
            }
            catch (Exception exception) {
                n8 = g;
            }
            e = n8;
        }
        return e;
    }

    public final void k(String object, int n8) {
        Intrinsics.h(object, "subjectId");
        MMKV mMKV = this.f();
        mMKV.putInt((String)object, n8);
        object = h.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object e9 = object.next();
            android.support.v4.media.session.c.a(e9);
        }
    }
}

