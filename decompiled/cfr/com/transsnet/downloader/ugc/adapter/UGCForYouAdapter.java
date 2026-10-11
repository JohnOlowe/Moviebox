/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsnet.downloader.ugc.adapter.UGCForYouAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.provider.UGCForYouGridProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class UGCForYouAdapter
extends BaseProviderMultiAdapter
implements i {
    public UGCForYouAdapter() {
        super(null, 1, null);
        UGCForYouGridProvider uGCForYouGridProvider = new UGCForYouGridProvider();
        this.F1(uGCForYouGridProvider);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return UGCForYouAdapter$ItemType.UGC_GRID_ITEM.ordinal();
    }
}

