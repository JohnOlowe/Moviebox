package com.transsion.transfer.androidasync;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: source */
public final /* synthetic */ class b implements HostnameVerifier {
    public final boolean verify(String str, SSLSession sSLSession) {
        return AsyncSSLSocketWrapper.y(str, sSLSession);
    }
}
