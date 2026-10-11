/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import com.transsion.baselib.db.download.DownloadException$a;
import kotlin.jvm.internal.Intrinsics;

public class DownloadException
extends RuntimeException {
    public static final DownloadException$a Companion;
    private static final int DEFAULT_CODE = 0;
    public static final int EXCEPTION_FILE_SIZE_ZERO = 6;
    public static final int EXCEPTION_IO_EXCEPTION = 5;
    public static final int EXCEPTION_IO_HTTP_RETRY = 509;
    public static final int EXCEPTION_IO_MALFORMED_URL = 508;
    public static final int EXCEPTION_IO_SOCKET_BIND = 504;
    public static final int EXCEPTION_IO_SOCKET_CONNECT = 505;
    public static final int EXCEPTION_IO_SOCKET_NO_ROOT_TO_HOST = 506;
    public static final int EXCEPTION_IO_SOCKET_PORT_UNREACHABLE = 507;
    public static final int EXCEPTION_IO_SOCKET_TIMEOUT = 503;
    public static final int EXCEPTION_IO_SSL_HANDSHAKE = 510;
    public static final int EXCEPTION_IO_SSL_KEY = 511;
    public static final int EXCEPTION_IO_SSL_PEER_UNVERIFIED = 512;
    public static final int EXCEPTION_IO_SSL_PROTOCOL = 513;
    public static final int EXCEPTION_IO_UNKNOWN_HOST = 501;
    public static final int EXCEPTION_IO_UNKNOWN_SERVICE = 502;
    public static final String EXCEPTION_MESSAGE_FAILED_CONNECT = "failed to connect to host";
    public static final String EXCEPTION_MESSAGE_NO_NET = "noNetWork";
    public static final String EXCEPTION_MESSAGE_NO_SDCARD = "no sdcard";
    public static final String EXCEPTION_MESSAGE_SSL = "ssl_error";
    public static final int EXCEPTION_OTHER = 9;
    public static final int EXCEPTION_PATH_NULL = 1;
    public static final int EXCEPTION_PAUSE = 7;
    public static final int EXCEPTION_PROTOCOL = 4;
    public static final int EXCEPTION_SERVER_ERROR = 3;
    public static final int EXCEPTION_SERVER_SUPPORT_CODE = 8;
    public static final int EXCEPTION_URL_ERROR = 2;
    public static final int EXCEPTION_URL_NULL;
    private int code;
    private String formatMessage;
    private String range;
    private int responseCode;

    static {
        DownloadException$a downloadException$a;
        Companion = downloadException$a = new DownloadException$a(null);
        DEFAULT_CODE = -1;
    }

    public DownloadException(int n8) {
        String string2;
        this.formatMessage = string2 = "";
        this.range = string2;
        this.code = n8;
    }

    public DownloadException(int n8, String string2) {
        super(string2);
        this.formatMessage = string2 = "";
        this.range = string2;
        this.code = n8;
    }

    public DownloadException(int n8, String string2, Throwable throwable) {
        super(string2, throwable);
        this.formatMessage = string2 = "";
        this.range = string2;
        this.code = n8;
    }

    public DownloadException(int n8, Throwable object) {
        super((Throwable)object);
        this.formatMessage = object = "";
        this.range = object;
        this.code = n8;
    }

    public static final /* synthetic */ int access$getDEFAULT_CODE$cp() {
        return DEFAULT_CODE;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getFormatMessage() {
        return this.formatMessage;
    }

    public final String getRange() {
        return this.range;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public final void setCode(int n8) {
        this.code = n8;
    }

    public final void setFormatMessage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.formatMessage = string2;
    }

    public final void setRange(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.range = string2;
    }

    public final void setResponseCode(int n8) {
        this.responseCode = n8;
    }
}

