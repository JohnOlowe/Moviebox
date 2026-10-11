/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.r;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;
import vg.a;

final class r$e
implements h {
    final /* synthetic */ r a;

    r$e(r r8) {
        this.a = r8;
    }

    public final m a(RequestBody requestBody) {
        Intrinsics.h(requestBody, "it");
        az.a a9 = r.w(this.a);
        String string2 = vg.a.a.a();
        return a9.h(string2, requestBody);
    }
}

