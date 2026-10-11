/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import android.os.Bundle;
import com.transsion.upgradesdk.page.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class e
extends Lambda
implements Function0 {
    public final /* synthetic */ f a;

    public e(f f9) {
        this.a = f9;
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

