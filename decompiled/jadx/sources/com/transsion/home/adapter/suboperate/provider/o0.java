package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class o0 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubRankingProvider f53752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53753b;

    public /* synthetic */ o0(SubRankingProvider subRankingProvider, OperateItem operateItem) {
        this.f53752a = subRankingProvider;
        this.f53753b = operateItem;
    }

    public final Object invoke(Object obj, Object obj2) {
        return SubRankingProvider.I(this.f53752a, this.f53753b, ((Integer) obj).intValue(), (Subject) obj2);
    }
}
