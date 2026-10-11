/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.home.viewmodel.PlayListViewModel$getPlayList$1;
import com.transsion.home.viewmodel.m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ol.b;
import zg.c;

public final class PlayListViewModel
extends t0 {
    private final b a;
    private final Lazy b;
    private int c;
    private int d;

    public PlayListViewModel() {
        Object object = (b)zg.c.e.a().h(b.class);
        this.a = object;
        object = new m();
        this.b = object = LazyKt.b((Function0)object);
        this.c = 1;
        this.d = 8;
    }

    public static /* synthetic */ b0 b() {
        return PlayListViewModel.h();
    }

    public static final /* synthetic */ int c(PlayListViewModel playListViewModel) {
        return playListViewModel.d;
    }

    public static final /* synthetic */ b d(PlayListViewModel playListViewModel) {
        return playListViewModel.a;
    }

    private static final b0 h() {
        b0 b02 = new b0();
        return b02;
    }

    public final int e() {
        return this.c;
    }

    public final void f(String string2, String string3, String string4, String string5, int n8) {
        Intrinsics.h(string2, "label");
        Intrinsics.h(string3, "category");
        Intrinsics.h(string4, "recType");
        Intrinsics.h(string5, "topIds");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        PlayListViewModel$getPlayList$1 playListViewModel$getPlayList$1 = new PlayListViewModel$getPlayList$1(this, string2, string3, string4, string5, n8, null);
        i.d(n02, i02, null, playListViewModel$getPlayList$1, 2, null);
    }

    public final b0 g() {
        return (b0)this.b.getValue();
    }

    public final void i(int n8) {
        this.c = n8;
    }
}

