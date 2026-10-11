/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferSelectListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class g8
implements Function1 {
    public final /* synthetic */ TransferSelectListFragment a;

    public /* synthetic */ g8(TransferSelectListFragment transferSelectListFragment) {
        this.a = transferSelectListFragment;
    }

    public final Object invoke(Object object) {
        TransferSelectListFragment transferSelectListFragment = this.a;
        object = (List)object;
        return TransferSelectListFragment.k0(transferSelectListFragment, (List)object);
    }
}

