/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.LocalFileFragment;
import com.transsnet.downloader.fragment.LocalFileFragment$initViewModel$1$1$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class LocalFileFragment$initViewModel$1$1
implements c {
    final /* synthetic */ LocalFileFragment a;

    LocalFileFragment$initViewModel$1$1(LocalFileFragment localFileFragment) {
        this.a = localFileFragment;
    }

    public final Object a(int n8, Continuation object) {
        LocalFileFragment localFileFragment;
        LocalFileFragment$initViewModel$1$1$1 localFileFragment$initViewModel$1$1$1;
        a2 a22 = y0.c();
        Object object2 = i.g(a22, localFileFragment$initViewModel$1$1$1 = new LocalFileFragment$initViewModel$1$1$1(n8, localFileFragment = this.a, null), (Continuation)object);
        if (object2 == (object = IntrinsicsKt.f())) {
            return object2;
        }
        return Unit.a;
    }
}

