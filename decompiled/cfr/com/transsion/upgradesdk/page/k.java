/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import android.os.Bundle;
import aw.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class k
extends Lambda
implements Function0 {
    public final /* synthetic */ i a;

    public k(i i8) {
        this.a = i8;
        super(0);
    }

    public final Object invoke() {
        boolean bl;
        Bundle bundle = this.a.getArguments();
        if (bundle != null) {
            String string2 = "isManualClick";
            bl = bundle.getBoolean(string2);
        } else {
            bl = false;
            bundle = null;
        }
        return bl;
    }
}

