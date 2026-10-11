/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function2;

public final class o0
implements Function2 {
    public final /* synthetic */ SubRankingProvider a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ o0(SubRankingProvider subRankingProvider, OperateItem operateItem) {
        this.a = subRankingProvider;
        this.b = operateItem;
    }

    public final Object invoke(Object object, Object object2) {
        SubRankingProvider subRankingProvider = this.a;
        OperateItem operateItem = this.b;
        int n8 = (Integer)object;
        object2 = (Subject)object2;
        return SubRankingProvider.z(subRankingProvider, operateItem, n8, (Subject)object2);
    }
}

