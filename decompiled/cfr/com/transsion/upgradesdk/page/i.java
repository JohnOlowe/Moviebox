/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class i
extends Lambda
implements Function0 {
    public final /* synthetic */ aw.i a;

    public i(aw.i i8) {
        this.a = i8;
        super(0);
    }

    public final Object invoke() {
        Bundle bundle = this.a.getArguments();
        int n8 = 0;
        if (bundle != null) {
            String string2 = "dialogStyle";
            n8 = bundle.getInt(string2, 0);
        }
        return n8;
    }
}

