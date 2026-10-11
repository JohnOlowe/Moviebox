/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;

final class UGCVideoDetailViewModel$toggleFavorite$1$a
implements c {
    public static final UGCVideoDetailViewModel$toggleFavorite$1$a a;

    static {
        UGCVideoDetailViewModel$toggleFavorite$1$a uGCVideoDetailViewModel$toggleFavorite$1$a;
        a = uGCVideoDetailViewModel$toggleFavorite$1$a = new UGCVideoDetailViewModel$toggleFavorite$1$a();
    }

    UGCVideoDetailViewModel$toggleFavorite$1$a() {
    }

    public final Object a(Boolean bl, Continuation object) {
        if (bl != null) {
            object = Boxing.a(false);
            Intrinsics.c(bl, object);
        }
        return Unit.a;
    }
}

