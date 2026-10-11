/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.os.Handler;
import android.util.Log;
import com.tencent.mmkv.MMKV;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.enatha.enatha;
import com.transsion.athena.taaneh.aethna;

class enatha$anehat
implements Runnable {
    final /* synthetic */ enatha a;

    enatha$anehat(enatha enatha2) {
        this.a = enatha2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        Exception exception2;
        block4: {
            Object object;
            block3: {
                boolean bl = ehanat.r();
                if (!bl) {
                    aethna.c("Athena SDK isAthenaEnable = false");
                    return;
                }
                object = "AthenaKV";
                int n8 = 2;
                try {
                    object = MMKV.J((String)object, n8);
                    Object object2 = ((MMKV)object).a();
                    if (object2 == null || (n8 = ((String[])object2).length) <= 0) break block3;
                    object2 = this.a;
                    enatha.a((enatha)object2, (MMKV)object);
                }
                catch (Exception exception2) {
                    break block4;
                }
            }
            object = this.a;
            object = ((athena)object).b;
            long l8 = 300000L;
            ((Handler)object).postDelayed(this, l8);
            return;
        }
        String string2 = Log.getStackTraceString(exception2);
        aethna.b(string2);
    }
}

