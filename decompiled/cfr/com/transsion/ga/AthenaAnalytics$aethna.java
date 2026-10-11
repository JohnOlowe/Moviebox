/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.taaneh.anehat;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.AthenaAnalytics$athena;

class AthenaAnalytics$aethna
implements Runnable {
    private athena a;

    private AthenaAnalytics$aethna(athena athena2) {
        this.a = athena2;
    }

    /* synthetic */ AthenaAnalytics$aethna(athena athena2, AthenaAnalytics$athena athenaAnalytics$athena) {
        this(athena2);
    }

    public void run() {
        boolean bl = ehanat.v();
        long l8 = 60000L;
        String string2 = "]";
        if (bl) {
            Object object = new StringBuilder();
            ((StringBuilder)object).append("Athena is in Test mode\uff0cshould not release this APK\uff08\u6d4b\u8bd5\u6a21\u5f0f\uff09[");
            String string3 = AthenaAnalytics.g().getPackageName();
            ((StringBuilder)object).append(string3);
            ((StringBuilder)object).append(string2);
            anehat.a(((StringBuilder)object).toString());
            object = this.a;
            ((athena)object).a(this, l8);
        } else {
            bl = ehanat.t();
            if (bl && (bl = ehanat.q())) {
                Object object = new StringBuilder();
                ((StringBuilder)object).append("  - Athena is in Release mode with log enabled. Please set AthenaAnalytics.setDebug(false) to release this APK \uff08Debug\u6a21\u5f0f\uff09[");
                String string4 = AthenaAnalytics.g().getPackageName();
                ((StringBuilder)object).append(string4);
                ((StringBuilder)object).append(string2);
                anehat.a(((StringBuilder)object).toString());
                object = this.a;
                ((athena)object).a(this, l8);
            }
        }
    }
}

