/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import androidx.compose.foundation.lazy.u;
import androidx.compose.runtime.snapshots.t;
import com.transsion.home.view.filter.popup.e$a;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ t b;

    public /* synthetic */ b(List list2, t t8) {
        this.a = list2;
        this.b = t8;
    }

    public final Object invoke(Object object) {
        List list2 = this.a;
        t t8 = this.b;
        object = (u)object;
        return e$a.c(list2, t8, (u)object);
    }
}

