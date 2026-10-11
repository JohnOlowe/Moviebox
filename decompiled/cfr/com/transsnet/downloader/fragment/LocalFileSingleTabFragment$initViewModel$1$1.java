/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.LocalFileSingleTabFragment;
import com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1$1$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class LocalFileSingleTabFragment$initViewModel$1$1
implements c {
    final /* synthetic */ LocalFileSingleTabFragment a;

    LocalFileSingleTabFragment$initViewModel$1$1(LocalFileSingleTabFragment localFileSingleTabFragment) {
        this.a = localFileSingleTabFragment;
    }

    public final Object a(int n8, Continuation object) {
        LocalFileSingleTabFragment localFileSingleTabFragment;
        LocalFileSingleTabFragment$initViewModel$1$1$1 localFileSingleTabFragment$initViewModel$1$1$1;
        a2 a22 = y0.c();
        Object object2 = i.g(a22, localFileSingleTabFragment$initViewModel$1$1$1 = new LocalFileSingleTabFragment$initViewModel$1$1$1(n8, localFileSingleTabFragment = this.a, null), (Continuation)object);
        if (object2 == (object = IntrinsicsKt.f())) {
            return object2;
        }
        return Unit.a;
    }
}

