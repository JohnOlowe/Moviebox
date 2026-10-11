/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$serverConnectListener$1$invoke$1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class TransferInnerMainFragment$serverConnectListener$1
implements Function4 {
    final /* synthetic */ TransferInnerMainFragment a;

    TransferInnerMainFragment$serverConnectListener$1(TransferInnerMainFragment transferInnerMainFragment) {
        this.a = transferInnerMainFragment;
    }

    public void a(String object, String string2, boolean bl, String string3) {
        Intrinsics.h(object, "clientIp");
        Intrinsics.h(string2, "transferId");
        n0 n02 = o0.a(y0.c());
        object = this.a;
        TransferInnerMainFragment$serverConnectListener$1$invoke$1 transferInnerMainFragment$serverConnectListener$1$invoke$1 = new TransferInnerMainFragment$serverConnectListener$1$invoke$1((TransferInnerMainFragment)object, bl, null);
        i.d(n02, null, null, transferInnerMainFragment$serverConnectListener$1$invoke$1, 3, null);
    }
}

