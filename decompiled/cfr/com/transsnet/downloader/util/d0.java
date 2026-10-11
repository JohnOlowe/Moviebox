/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.support.v4.media.session.c;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.util.c0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import sm.f;
import sm.f$a;

public final class d0 {
    public static final d0 a;
    private static final Lazy b;
    private static int c;
    private static int d;
    private static final int e;
    private static final int f;
    private static CopyOnWriteArrayList g;
    private static final b0 h;

    static {
        Object object = new d0();
        a = object;
        object = new c0();
        b = LazyKt.b((Function0)object);
        e = 20;
        f = 3;
        object = new CopyOnWriteArrayList();
        g = object;
        h = object = new b0();
    }

    private d0() {
    }

    public static /* synthetic */ MMKV a() {
        return d0.f();
    }

    private final int b() {
        int n8 = c;
        if (n8 <= 0) {
            block10: {
                Object object = sm.f.c;
                object = ((f$a)object).a();
                Object object2 = "shorts_unlock_config";
                boolean bl = true;
                object = ((f)object).c((String)object2, bl);
                if (object == null) break block10;
                object = ((ConfigBean)object).getValue();
                if (object == null) break block10;
                object2 = new JSONObject((String)object);
                object = "maxUnlockCount";
                n8 = ((JSONObject)object2).optInt((String)object);
            }
            try {
                n8 = e;
            }
            catch (Exception exception) {
                n8 = e;
            }
            c = n8;
        }
        return c;
    }

    private final MMKV d() {
        return (MMKV)b.getValue();
    }

    private static final MMKV f() {
        MMKV mMKV = MMKV.I("short_tv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    public final int c(String string2) {
        Intrinsics.h(string2, "subjectId");
        MMKV mMKV = this.d();
        int n8 = this.b();
        return mMKV.getInt(string2, n8);
    }

    public final int e() {
        int n8 = d;
        if (n8 <= 0) {
            block10: {
                Object object = sm.f.c;
                object = ((f$a)object).a();
                Object object2 = "shorts_unlock_config";
                boolean bl = true;
                object = ((f)object).c((String)object2, bl);
                if (object == null) break block10;
                object = ((ConfigBean)object).getValue();
                if (object == null) break block10;
                object2 = new JSONObject((String)object);
                object = "perUnlockCount";
                n8 = ((JSONObject)object2).optInt((String)object);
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

    public final void g(String object, int n8) {
        Intrinsics.h(object, "subjectId");
        MMKV mMKV = this.d();
        mMKV.putInt((String)object, n8);
        object = g.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object e9 = object.next();
            android.support.v4.media.session.c.a(e9);
        }
    }
}

