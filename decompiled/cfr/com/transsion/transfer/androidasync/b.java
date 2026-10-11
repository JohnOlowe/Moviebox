/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public final class b
implements HostnameVerifier {
    public final boolean verify(String string2, SSLSession sSLSession) {
        return AsyncSSLSocketWrapper.f(string2, sSLSession);
    }
}

