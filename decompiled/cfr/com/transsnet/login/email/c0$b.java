/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.a$a;
import com.transsnet.login.email.c0;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;

final class c0$b
implements h {
    final /* synthetic */ c0 a;

    c0$b(c0 c02) {
        this.a = c02;
    }

    public final m a(RequestBody requestBody) {
        Intrinsics.h(requestBody, "it");
        return a$a.a(c0.e(this.a), requestBody, null, 2, null);
    }
}

