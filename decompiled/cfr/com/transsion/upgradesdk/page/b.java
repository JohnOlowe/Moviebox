/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.page;

import android.os.Bundle;
import com.transsion.upgradesdk.page.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class b
extends Lambda
implements Function0 {
    public final /* synthetic */ f a;

    public b(f f9) {
        this.a = f9;
        super(0);
    }

    public final Object invoke() {
        Integer n8;
        block3: {
            block2: {
                Bundle bundle = this.a.getArguments();
                if (bundle == null) break block2;
                int n9 = bundle.getInt("confirmButtonTextColor", 0);
                n8 = n9;
                if (n9 != 0) break block3;
            }
            n8 = null;
        }
        return n8;
    }
}

