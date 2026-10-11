/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import kotlin.jvm.functions.Function3;

public final class c
implements Function3 {
    public final /* synthetic */ AllHistoricalPlayRecordFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment, int n8) {
        this.a = allHistoricalPlayRecordFragment;
        this.b = n8;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment = this.a;
        int n8 = this.b;
        int n9 = (Integer)object;
        object2 = (String)object2;
        object3 = (String)object3;
        return AllHistoricalPlayRecordFragment.k0(allHistoricalPlayRecordFragment, n8, n9, (String)object2, (String)object3);
    }
}

