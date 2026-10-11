/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.jvm.functions.Function0;
import zm.b;

public final class BaseVideoAdHelper$c
implements b {
    final /* synthetic */ BaseVideoAdHelper a;
    final /* synthetic */ Function0 b;

    BaseVideoAdHelper$c(BaseVideoAdHelper baseVideoAdHelper, Function0 function0) {
        this.a = baseVideoAdHelper;
        this.b = function0;
    }

    public void a() {
    }

    public void onSuccess() {
        this.a.P();
        Function0 function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
    }
}

