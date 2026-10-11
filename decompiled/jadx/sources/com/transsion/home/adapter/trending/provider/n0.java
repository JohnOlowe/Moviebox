package com.transsion.home.adapter.trending.provider;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class n0 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53926a;

    public /* synthetic */ n0(Subject subject) {
        this.f53926a = subject;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return SubjectSingleImgItemProvider.F(this.f53926a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Long) obj3).longValue());
    }
}
