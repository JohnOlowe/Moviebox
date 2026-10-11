/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.b;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class b$a
extends a {
    final /* synthetic */ b d;

    b$a(b b9) {
        this.d = b9;
    }

    public void a(String string2, String object) {
        object = this.d;
        Pair pair = new Pair(string2, null);
        ((qm.b)object).c(pair);
    }

    public void e(Subject subject) {
        b b9;
        if (subject != null) {
            b9 = this.d;
            boolean bl = b9.m();
            subject.setRefreshViewOnly(bl);
        }
        b9 = this.d;
        Pair pair = new Pair("0", subject);
        b9.d(pair);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        this.d.i(c9);
    }
}

