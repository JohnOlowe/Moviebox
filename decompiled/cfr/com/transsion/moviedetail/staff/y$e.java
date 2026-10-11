/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.transsion.moviedetail.staff.a$a;
import com.transsion.moviedetail.staff.y;
import io.reactivex.rxjava3.core.m;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.RequestBody;

final class y$e
implements h {
    final /* synthetic */ y a;

    y$e(y y8) {
        this.a = y8;
    }

    public final m a(RequestBody requestBody) {
        Intrinsics.h(requestBody, "it");
        return a$a.d(y.d(this.a), requestBody, null, 2, null);
    }
}

