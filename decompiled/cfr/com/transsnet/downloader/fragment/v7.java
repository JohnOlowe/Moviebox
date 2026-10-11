/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.fragment.TransferReceivedListFragment;
import kotlin.jvm.functions.Function3;

public final class v7
implements Function3 {
    public final /* synthetic */ TransferReceivedListFragment a;
    public final /* synthetic */ int b;
    public final /* synthetic */ HistoricalPlayRecordMultipleEntity c;

    public /* synthetic */ v7(TransferReceivedListFragment transferReceivedListFragment, int n8, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        this.a = transferReceivedListFragment;
        this.b = n8;
        this.c = historicalPlayRecordMultipleEntity;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        TransferReceivedListFragment transferReceivedListFragment = this.a;
        int n8 = this.b;
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = this.c;
        int n9 = (Integer)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return TransferReceivedListFragment.o1(transferReceivedListFragment, n8, historicalPlayRecordMultipleEntity, n9, (String)object4, (String)object5);
    }
}

