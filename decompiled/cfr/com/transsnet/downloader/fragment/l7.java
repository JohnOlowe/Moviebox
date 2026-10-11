/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferMainFragment;
import kotlin.jvm.functions.Function1;

public final class l7
implements Function1 {
    public final /* synthetic */ TransferMainFragment a;

    public /* synthetic */ l7(TransferMainFragment transferMainFragment) {
        this.a = transferMainFragment;
    }

    public final Object invoke(Object object) {
        TransferMainFragment transferMainFragment = this.a;
        object = (Integer)object;
        return TransferMainFragment.D0(transferMainFragment, (Integer)object);
    }
}

