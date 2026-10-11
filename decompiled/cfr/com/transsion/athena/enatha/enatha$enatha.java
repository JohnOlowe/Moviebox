/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.os.Bundle;
import com.transsion.athena.enatha.enatha;
import com.transsion.ga.anateh;
import com.transsion.ga.i;

class enatha$enatha
implements com.transsion.athena.data.anateh.enatha {
    enatha$enatha(enatha enatha2) {
    }

    public void a(Object object) {
        object = (String)object;
        Bundle bundle = new Bundle();
        bundle.putString("v", (String)object);
        object = new anateh("cleanupEvents_oom", bundle);
        i.a().c((anateh)object);
    }
}

