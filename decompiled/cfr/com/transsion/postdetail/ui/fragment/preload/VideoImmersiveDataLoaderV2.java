/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2$loadDataFromService$1;
import com.transsion.postdetail.ui.fragment.preload.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import xo.b;
import zg.c;

public final class VideoImmersiveDataLoaderV2
extends qm.b {
    private String f;
    private String g;
    private String h;
    private int i;
    private final Lazy j;

    public VideoImmersiveDataLoaderV2(String object, String string2, String string3, int n8) {
        Intrinsics.h(string2, "postId");
        Intrinsics.h(string3, "page");
        this.f = object;
        this.g = string2;
        this.h = string3;
        this.i = n8;
        object = new d();
        this.j = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ VideoImmersiveDataLoaderV2(String string2, String string3, String string4, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            string3 = "0";
        }
        if ((n10 = n9 & 4) != 0) {
            string4 = "1";
        }
        if ((n9 &= (n10 = 8)) != 0) {
            n8 = n10;
        }
        this(string2, string3, string4, n8);
    }

    public static /* synthetic */ b k() {
        return VideoImmersiveDataLoaderV2.r();
    }

    public static final /* synthetic */ b l(VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2) {
        return videoImmersiveDataLoaderV2.q();
    }

    private final b q() {
        return (b)this.j.getValue();
    }

    private static final b r() {
        return (b)c.e.a().h(b.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        VideoImmersiveDataLoaderV2$loadDataFromService$1 videoImmersiveDataLoaderV2$loadDataFromService$1 = new VideoImmersiveDataLoaderV2$loadDataFromService$1(this, null);
        object = kotlinx.coroutines.i.d(n02, null, null, videoImmersiveDataLoaderV2$loadDataFromService$1, 3, null);
        this.j((t1)object);
    }

    public final String m() {
        return this.h;
    }

    public final String n() {
        return this.f;
    }

    public final int o() {
        return this.i;
    }

    public final String p() {
        return this.g;
    }

    public final void s(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.h = string2;
    }

    public final void t(int n8) {
        this.i = n8;
    }

    public final void u(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.g = string2;
    }
}

