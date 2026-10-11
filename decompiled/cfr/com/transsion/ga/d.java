/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import com.transsion.athena.enatha.athena;
import com.transsion.ga.AthenaAnalytics;

public final class d
implements Runnable {
    public final /* synthetic */ athena a;

    public /* synthetic */ d(athena athena2) {
        this.a = athena2;
    }

    public final void run() {
        AthenaAnalytics.d(this.a);
    }
}

