/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferReceivedFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class o7
implements Function1 {
    public final /* synthetic */ TransferReceivedFragment a;

    public /* synthetic */ o7(TransferReceivedFragment transferReceivedFragment) {
        this.a = transferReceivedFragment;
    }

    public final Object invoke(Object object) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        object = (List)object;
        return TransferReceivedFragment.j1(transferReceivedFragment, (List)object);
    }
}

