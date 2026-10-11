/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.ehanat;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

class athena$athena
implements X509TrustManager {
    athena$athena() {
    }

    public void checkClientTrusted(X509Certificate[] x509CertificateArray, String string2) {
    }

    public void checkServerTrusted(X509Certificate[] x509CertificateArray, String string2) {
    }

    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}

