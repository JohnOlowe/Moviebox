/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import com.transsion.baselib.db.download.DownloadException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadException$a {
    private DownloadException$a() {
    }

    public /* synthetic */ DownloadException$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final int a() {
        return DownloadException.access$getDEFAULT_CODE$cp();
    }

    public final int b(Exception exception, int n8) {
        String string2 = "exception";
        Intrinsics.h(exception, string2);
        boolean bl = exception instanceof UnknownHostException;
        if (bl) {
            return 501;
        }
        bl = exception instanceof UnknownServiceException;
        if (bl) {
            return 502;
        }
        bl = exception instanceof BindException;
        if (bl) {
            return 504;
        }
        bl = exception instanceof ConnectException;
        if (bl) {
            return 505;
        }
        bl = exception instanceof NoRouteToHostException;
        if (bl) {
            return 506;
        }
        bl = exception instanceof PortUnreachableException;
        if (bl) {
            return 507;
        }
        bl = exception instanceof SocketTimeoutException;
        if (bl) {
            return 503;
        }
        bl = exception instanceof MalformedURLException;
        if (bl) {
            return 508;
        }
        bl = exception instanceof HttpRetryException;
        if (bl) {
            return 509;
        }
        bl = exception instanceof SSLHandshakeException;
        if (bl) {
            return 510;
        }
        bl = exception instanceof SSLKeyException;
        if (bl) {
            return 511;
        }
        bl = exception instanceof SSLPeerUnverifiedException;
        if (bl) {
            return 512;
        }
        boolean bl2 = exception instanceof SSLProtocolException;
        if (bl2) {
            return 513;
        }
        return n8;
    }

    public final boolean c(int n8) {
        switch (n8) {
            default: {
                n8 = 0;
                break;
            }
            case 501: 
            case 502: 
            case 503: 
            case 504: 
            case 505: 
            case 506: 
            case 507: {
                n8 = 1;
            }
        }
        return n8 != 0;
    }
}

