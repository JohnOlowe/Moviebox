package com.transsion.room.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.v;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class RoomDetailFragment$showCover$2 extends CustomTarget {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ RoomDetailFragment f60279a;

    RoomDetailFragment$showCover$2(RoomDetailFragment roomDetailFragment) {
        this.f60279a = roomDetailFragment;
    }

    public void onResourceReady(Bitmap bitmap, Transition transition) {
        Intrinsics.h(bitmap, "resource");
        a.C0299a.f(a.f27369a, "RoomDetailFragment", NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, false, 4, (Object) null);
        t1 unused = k.d(v.a(this.f60279a), y0.c(), (CoroutineStart) null, new RoomDetailFragment$showCover$2$onResourceReady$1(bitmap, this.f60279a, (Continuation<? super RoomDetailFragment$showCover$2$onResourceReady$1>) null), 2, (Object) null);
    }

    public void onLoadCleared(Drawable drawable) {
    }
}
