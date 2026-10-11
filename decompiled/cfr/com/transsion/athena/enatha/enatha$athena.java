/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import com.transsion.athena.enatha.enatha;
import com.transsion.athena.taaneh.aethna;

class enatha$athena
extends com.transsion.athena.aethna.aethna {
    final /* synthetic */ enatha a;

    enatha$athena(enatha enatha2) {
        this.a = enatha2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, boolean bl) {
        Exception exception2;
        if (n8 > 0) {
            try {
                enatha enatha2 = this.a;
                enatha.a(enatha2, n8, bl);
                return;
            }
            catch (Exception exception2) {}
        } else {
            enatha enatha3 = this.a;
            enatha.a(enatha3);
            return;
        }
        String string2 = exception2.getMessage();
        bl = true;
        Object[] objectArray = new Object[bl];
        Object var3_4 = null;
        objectArray[0] = string2;
        string2 = "onConfigChanged exception : %s";
        aethna.b(string2, objectArray);
    }
}

