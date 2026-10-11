/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.fragment.TransferReceivedListFragment;
import kotlin.jvm.functions.Function1;

public final class w7
implements Function1 {
    public final /* synthetic */ TransferReceivedListFragment a;
    public final /* synthetic */ HistoricalPlayRecordMultipleEntity b;
    public final /* synthetic */ int c;

    public /* synthetic */ w7(TransferReceivedListFragment transferReceivedListFragment, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8) {
        this.a = transferReceivedListFragment;
        this.b = historicalPlayRecordMultipleEntity;
        this.c = n8;
    }

    public final Object invoke(Object object) {
        TransferReceivedListFragment transferReceivedListFragment = this.a;
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = this.b;
        int n8 = this.c;
        boolean bl = (Boolean)object;
        return TransferReceivedListFragment.r1(transferReceivedListFragment, historicalPlayRecordMultipleEntity, n8, bl);
    }
}

