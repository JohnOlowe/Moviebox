/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferReceivedListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class u7
implements Function1 {
    public final /* synthetic */ TransferReceivedListFragment a;

    public /* synthetic */ u7(TransferReceivedListFragment transferReceivedListFragment) {
        this.a = transferReceivedListFragment;
    }

    public final Object invoke(Object object) {
        TransferReceivedListFragment transferReceivedListFragment = this.a;
        object = (List)object;
        return TransferReceivedListFragment.p1(transferReceivedListFragment, (List)object);
    }
}

