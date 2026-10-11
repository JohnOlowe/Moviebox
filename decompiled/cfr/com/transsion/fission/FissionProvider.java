/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.content.Context;
import com.tencent.mmkv.MMKV;
import com.transsion.fission.FissionProvider$finishPalmPayTask$1;
import com.transsion.fission.WebViewCacheConfigData;
import com.transsion.fission.k;
import com.transsion.fission.l;
import com.transsion.fission.m;
import com.transsion.fissionapi.IFissionProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import zk.b;

public final class FissionProvider
implements IFissionProvider {
    private final Lazy a;

    public FissionProvider() {
        Object object = new m();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ xk.b j() {
        return FissionProvider.m();
    }

    public static final /* synthetic */ xk.b k(FissionProvider fissionProvider) {
        return fissionProvider.l();
    }

    private final xk.b l() {
        return (xk.b)this.a.getValue();
    }

    private static final xk.b m() {
        return (xk.b)zg.c.e.a().h(xk.b.class);
    }

    public void a(String string2) {
        Intrinsics.h(string2, "inviteCode");
        l.a.c(string2);
    }

    public void b(boolean bl) {
        c.a.b().putBoolean("kv_task_is_exists", bl);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updatePalmPayTask() ---> isExists = ");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        a$a.g(a$a, string2, false, 2, null);
    }

    public void c(boolean bl) {
    }

    public String d() {
        return k.a.c();
    }

    public void e(Context context) {
        Intrinsics.h(context, "context");
        b b9 = new b(context);
        b9.show();
    }

    public boolean enable() {
        int n8;
        Object object = k.a.d();
        if (object != null) {
            object = ((WebViewCacheConfigData)object).getHtmlUrl();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (object != null && (n8 = object.length()) != 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = n9;
        }
        return (n8 ^ n9) != 0;
    }

    public void f(int n8) {
        Object object;
        MMKV mMKV = c.a.b();
        boolean bl = mMKV.getBoolean((String)(object = "kv_task_is_exists"), false);
        if (!bl) {
            return;
        }
        object = o0.a(y0.b());
        FissionProvider$finishPalmPayTask$1 fissionProvider$finishPalmPayTask$1 = new FissionProvider$finishPalmPayTask$1(n8, this, null);
        i.d((n0)object, null, null, fissionProvider$finishPalmPayTask$1, 3, null);
    }

    public boolean g() {
        Object object = c.a;
        MMKV mMKV = ((c)object).b();
        boolean bl = false;
        boolean bl2 = mMKV.getBoolean("kv_task_is_exists", false);
        object = ((c)object).b();
        String string2 = "kv_task_is_finished";
        boolean bl3 = ((MMKV)object).getBoolean(string2, false);
        if (bl2 && !bl3) {
            bl = true;
        }
        return bl;
    }

    public String h() {
        return l.a.a();
    }

    public void i(boolean bl) {
    }
}

