/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.ehanat;

import com.transsion.athena.ehanat.athena$aethna;
import com.transsion.athena.ehanat.athena$athena;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public class athena {
    public static athena$aethna a;

    static {
        athena$aethna athena$aethna;
        a = athena$aethna = new athena$aethna();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static SSLContext a() {
        Object object2 = null;
        Object object3 = "TLS";
        try {
            object3 = SSLContext.getInstance((String)object3);
        }
        catch (Exception exception) {
            return object2;
        }
        try {
            Object object = new athena$athena();
            int n8 = 1;
            TrustManager[] trustManagerArray = new TrustManager[n8];
            trustManagerArray[0] = object;
            object = new SecureRandom();
            ((SSLContext)object3).init(null, trustManagerArray, (SecureRandom)object);
            return object3;
        }
        catch (Exception exception) {
            object2 = object3;
            return object2;
        }
    }
}

