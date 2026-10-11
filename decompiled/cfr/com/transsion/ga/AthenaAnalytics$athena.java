/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import com.transsion.athena.taaneh.aethna;
import com.transsion.core.log.ObjectLogUtils$a;

class AthenaAnalytics$athena
implements Runnable {
    final /* synthetic */ boolean a;

    AthenaAnalytics$athena(boolean bl) {
        this.a = bl;
    }

    public void run() {
        ObjectLogUtils$a objectLogUtils$a = aethna.a.m();
        boolean bl = this.a;
        objectLogUtils$a.r(bl);
    }
}

