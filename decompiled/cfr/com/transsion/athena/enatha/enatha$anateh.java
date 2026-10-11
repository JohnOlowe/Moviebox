/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import com.transsion.athena.config.data.model.athena;
import com.transsion.athena.enatha.enatha;
import com.transsion.gslb.GslbSdk$InitListener;
import java.util.Map;

class enatha$anateh
implements GslbSdk$InitListener {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ athena c;
    final /* synthetic */ enatha d;

    enatha$anateh(enatha enatha2, String string2, int n8, athena athena2) {
        this.d = enatha2;
        this.a = string2;
        this.b = n8;
        this.c = athena2;
    }

    public void onInitFail() {
    }

    public void onInitSuccess(Map object) {
        enatha enatha2 = this.d;
        String string2 = this.a;
        int n8 = this.b;
        athena athena2 = this.c;
        object = object == null ? "" : object.toString();
        enatha.a(enatha2, string2, n8, athena2, (String)object);
    }
}

