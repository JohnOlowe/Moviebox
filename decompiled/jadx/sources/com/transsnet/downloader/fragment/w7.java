package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class w7 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferReceivedListFragment f71420a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HistoricalPlayRecordMultipleEntity f71421b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f71422c;

    public /* synthetic */ w7(TransferReceivedListFragment transferReceivedListFragment, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int i11) {
        this.f71420a = transferReceivedListFragment;
        this.f71421b = historicalPlayRecordMultipleEntity;
        this.f71422c = i11;
    }

    public final Object invoke(Object obj) {
        return TransferReceivedListFragment.x1(this.f71420a, this.f71421b, this.f71422c, ((Boolean) obj).booleanValue());
    }
}
