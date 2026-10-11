package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class v7 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferReceivedListFragment f71413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f71414b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ HistoricalPlayRecordMultipleEntity f71415c;

    public /* synthetic */ v7(TransferReceivedListFragment transferReceivedListFragment, int i11, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        this.f71413a = transferReceivedListFragment;
        this.f71414b = i11;
        this.f71415c = historicalPlayRecordMultipleEntity;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return TransferReceivedListFragment.w1(this.f71413a, this.f71414b, this.f71415c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}
