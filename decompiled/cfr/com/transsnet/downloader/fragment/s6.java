/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.fragment.HistoricalPlayRecordFragment;
import kotlin.jvm.functions.Function0;

public final class s6
implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseQuickAdapter b;
    public final /* synthetic */ HistoricalPlayRecordFragment c;

    public /* synthetic */ s6(int n8, BaseQuickAdapter baseQuickAdapter, HistoricalPlayRecordFragment historicalPlayRecordFragment) {
        this.a = n8;
        this.b = baseQuickAdapter;
        this.c = historicalPlayRecordFragment;
    }

    public final Object invoke() {
        int n8 = this.a;
        BaseQuickAdapter baseQuickAdapter = this.b;
        HistoricalPlayRecordFragment historicalPlayRecordFragment = this.c;
        return HistoricalPlayRecordFragment.q0(n8, baseQuickAdapter, historicalPlayRecordFragment);
    }
}

