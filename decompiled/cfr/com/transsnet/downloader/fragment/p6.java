/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.HistoricalPlayRecordFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class p6
implements Function1 {
    public final /* synthetic */ HistoricalPlayRecordFragment a;

    public /* synthetic */ p6(HistoricalPlayRecordFragment historicalPlayRecordFragment) {
        this.a = historicalPlayRecordFragment;
    }

    public final Object invoke(Object object) {
        HistoricalPlayRecordFragment historicalPlayRecordFragment = this.a;
        object = (List)object;
        return HistoricalPlayRecordFragment.o0(historicalPlayRecordFragment, (List)object);
    }
}

