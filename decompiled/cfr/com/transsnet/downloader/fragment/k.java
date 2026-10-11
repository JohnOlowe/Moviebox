/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ AllHistoricalPlayRecordFragment a;

    public /* synthetic */ k(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        this.a = allHistoricalPlayRecordFragment;
    }

    public final Object invoke(Object object) {
        AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment = this.a;
        object = (List)object;
        return AllHistoricalPlayRecordFragment.v0(allHistoricalPlayRecordFragment, (List)object);
    }
}

