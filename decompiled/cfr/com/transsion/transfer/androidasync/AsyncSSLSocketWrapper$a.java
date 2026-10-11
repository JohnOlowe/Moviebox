/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.security.cert.X509Certificate;
import java.util.Set;
import javax.net.ssl.X509TrustManager;

class AsyncSSLSocketWrapper$a
implements X509TrustManager {
    AsyncSSLSocketWrapper$a() {
    }

    public void checkClientTrusted(X509Certificate[] x509CertificateArray, String string2) {
    }

    public void checkServerTrusted(X509Certificate[] x509CertificateArray, String string2) {
        for (X509Certificate x509Certificate : x509CertificateArray) {
            Object object;
            if (x509Certificate == null || (object = x509Certificate.getCriticalExtensionOIDs()) == null) continue;
            Set<String> set = x509Certificate.getCriticalExtensionOIDs();
            object = "2.5.29.15";
            set.remove(object);
        }
    }

    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}

