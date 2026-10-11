package com.transsion.home.adapter.suboperate.provider;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class l implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53738a;

    public /* synthetic */ l(Subject subject) {
        this.f53738a = subject;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return SubFeedsEducationProvider.C(this.f53738a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Long) obj3).longValue());
    }
}
