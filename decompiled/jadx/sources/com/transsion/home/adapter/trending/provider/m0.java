package com.transsion.home.adapter.trending.provider;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class m0 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53922a;

    public /* synthetic */ m0(Subject subject) {
        this.f53922a = subject;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return SubjectItemProvider.F(this.f53922a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Long) obj3).longValue());
    }
}
