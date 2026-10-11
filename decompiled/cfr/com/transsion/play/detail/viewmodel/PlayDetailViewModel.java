/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.play.detail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.play.detail.viewmodel.PlayDetailViewModel$getSubjectPostCount$1;
import com.transsion.play.detail.viewmodel.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import zg.c;

public final class PlayDetailViewModel
extends t0 {
    private final Lazy a;
    private final b0 b;

    public PlayDetailViewModel() {
        Object object = LazyThreadSafetyMode.NONE;
        a a9 = new a();
        object = LazyKt.a(object, a9);
        this.a = object;
        this.b = object;
    }

    public static /* synthetic */ wn.a b() {
        return PlayDetailViewModel.h();
    }

    public static final /* synthetic */ wn.a c(PlayDetailViewModel playDetailViewModel) {
        return playDetailViewModel.e();
    }

    public static final /* synthetic */ b0 d(PlayDetailViewModel playDetailViewModel) {
        return playDetailViewModel.b;
    }

    private final wn.a e() {
        return (wn.a)this.a.getValue();
    }

    private static final wn.a h() {
        return (wn.a)c.e.a().h(wn.a.class);
    }

    public final void f(String string2) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        PlayDetailViewModel$getSubjectPostCount$1 playDetailViewModel$getSubjectPostCount$1 = new PlayDetailViewModel$getSubjectPostCount$1(this, string2, null);
        i.d(n02, null, null, playDetailViewModel$getSubjectPostCount$1, 3, null);
    }

    public final b0 g() {
        return this.b;
    }
}

