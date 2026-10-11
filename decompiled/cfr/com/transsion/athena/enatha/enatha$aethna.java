/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import com.transsion.athena.enatha.enatha;
import com.transsion.gslb.GslbSdk$InitListener;
import java.util.Map;

class enatha$aethna
implements GslbSdk$InitListener {
    final /* synthetic */ enatha a;

    enatha$aethna(enatha enatha2) {
        this.a = enatha2;
    }

    public void onInitFail() {
    }

    public void onInitSuccess(Map object) {
        enatha enatha2 = this.a;
        object = object == null ? "" : object.toString();
        enatha.a(enatha2, (String)object);
    }
}

