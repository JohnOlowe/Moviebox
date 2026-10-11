/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import com.transsion.athena.config.data.model.ehanat;
import com.transsion.ga.athena;
import java.util.LinkedList;

class athena$athena
implements Runnable {
    final /* synthetic */ athena a;

    athena$athena(athena athena2) {
        this.a = athena2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void run() {
        boolean bl;
        Object object;
        try {
            object = this.a;
            bl = false;
        }
        catch (Exception exception) {
            return;
        }
        athena.a((athena)object, 0);
        object = this.a;
        object = athena.c((athena)object);
        ((LinkedList)object).clear();
        object = this.a;
        bl = true;
        athena.f((athena)object, bl);
        object = this.a;
        long l8 = 0L;
        athena.b((athena)object, l8);
        object = "";
        ehanat.d((String)object);
    }
}

