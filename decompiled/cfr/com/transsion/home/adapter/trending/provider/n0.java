/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function3;

public final class n0
implements Function3 {
    public final /* synthetic */ Subject a;

    public /* synthetic */ n0(Subject subject) {
        this.a = subject;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        Subject subject = this.a;
        boolean bl = (Boolean)object;
        boolean bl2 = (Boolean)object2;
        long l8 = (Long)object3;
        return SubjectSingleImgItemProvider.D(subject, bl, bl2, l8);
    }
}

