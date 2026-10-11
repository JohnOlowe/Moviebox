/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.room.fragment.RoomDetailFragment;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class RoomDetailFragment$showCover$2
extends CustomTarget {
    final /* synthetic */ RoomDetailFragment a;

    RoomDetailFragment$showCover$2(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public void onLoadCleared(Drawable drawable2) {
    }

    public void onResourceReady(Bitmap bitmap2, Transition object) {
        Intrinsics.h(bitmap2, "resource");
        a$a.f(lg.a.a, "RoomDetailFragment", "success", false, 4, null);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.a);
        a2 a22 = y0.c();
        object = this.a;
        RoomDetailFragment$showCover$2$onResourceReady$1 roomDetailFragment$showCover$2$onResourceReady$1 = new RoomDetailFragment$showCover$2$onResourceReady$1(bitmap2, (RoomDetailFragment)object, null);
        i.d(lifecycleCoroutineScope, a22, null, roomDetailFragment$showCover$2$onResourceReady$1, 2, null);
    }
}

