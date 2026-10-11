/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import com.transsion.bean.AhaGameResponse;
import com.transsion.commercialization.aha.AhaGameAllFragment;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ AhaGameAllFragment a;

    public /* synthetic */ a(AhaGameAllFragment ahaGameAllFragment) {
        this.a = ahaGameAllFragment;
    }

    public final Object invoke(Object object) {
        AhaGameAllFragment ahaGameAllFragment = this.a;
        object = (AhaGameResponse)object;
        return AhaGameAllFragment.j0(ahaGameAllFragment, (AhaGameResponse)object);
    }
}

