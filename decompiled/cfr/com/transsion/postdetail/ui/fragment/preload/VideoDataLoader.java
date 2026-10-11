/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader$loadDataFromService$1;
import com.transsion.postdetail.ui.fragment.preload.b;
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
import zg.c;

public final class VideoDataLoader
extends qm.b {
    private String f;
    private final Lazy g;

    public VideoDataLoader() {
        this(null, 1, null);
    }

    public VideoDataLoader(String object) {
        Intrinsics.h(object, "postId");
        this.f = object;
        object = new b();
        this.g = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ VideoDataLoader(String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = "";
        }
        this(string2);
    }

    public static /* synthetic */ xo.b k() {
        return VideoDataLoader.o();
    }

    public static final /* synthetic */ xo.b l(VideoDataLoader videoDataLoader) {
        return videoDataLoader.n();
    }

    private final xo.b n() {
        return (xo.b)this.g.getValue();
    }

    private static final xo.b o() {
        return (xo.b)c.e.a().h(xo.b.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        VideoDataLoader$loadDataFromService$1 videoDataLoader$loadDataFromService$1 = new VideoDataLoader$loadDataFromService$1(this, null);
        object = i.d(n02, null, null, videoDataLoader$loadDataFromService$1, 3, null);
        this.j((t1)object);
    }

    public final String m() {
        return this.f;
    }

    public final void p(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.f = string2;
    }
}

