/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import androidx.lifecycle.b0;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoader$loadDataFromService$1;
import com.transsion.postdetail.ui.fragment.preload.c;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import xo.b;

public final class VideoImmersiveDataLoader
extends qm.b {
    private ImmVideoRequestEntity f;
    private final Lazy g;

    public VideoImmersiveDataLoader() {
        this(null, 1, null);
    }

    public VideoImmersiveDataLoader(ImmVideoRequestEntity object) {
        this.f = object;
        object = new c();
        this.g = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ VideoImmersiveDataLoader(ImmVideoRequestEntity immVideoRequestEntity, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            immVideoRequestEntity = null;
        }
        this(immVideoRequestEntity);
    }

    public static /* synthetic */ b k() {
        return VideoImmersiveDataLoader.o();
    }

    public static final /* synthetic */ b l(VideoImmersiveDataLoader videoImmersiveDataLoader) {
        return videoImmersiveDataLoader.n();
    }

    private final b n() {
        return (b)this.g.getValue();
    }

    private static final b o() {
        return (b)zg.c.e.a().h(b.class);
    }

    public void h(b0 object) {
        n0 n02 = o0.a(y0.b());
        VideoImmersiveDataLoader$loadDataFromService$1 videoImmersiveDataLoader$loadDataFromService$1 = new VideoImmersiveDataLoader$loadDataFromService$1(this, null);
        object = i.d(n02, null, null, videoImmersiveDataLoader$loadDataFromService$1, 3, null);
        this.j((t1)object);
    }

    public final ImmVideoRequestEntity m() {
        return this.f;
    }
}

