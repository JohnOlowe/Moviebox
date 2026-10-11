/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.ehanat;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

class athena$aethna
implements HostnameVerifier {
    private HostnameVerifier a;

    public athena$aethna() {
        HostnameVerifier hostnameVerifier;
        this.a = hostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
    }

    public boolean verify(String string2, SSLSession sSLSession) {
        return this.a.verify(string2, sSLSession);
    }
}

