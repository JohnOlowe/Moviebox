/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.x;

final class Protocol$1
extends Protocol {
    private Protocol$1(String string3) {
    }

    /* synthetic */ Protocol$1(String string2, int n8, String string3, x x8) {
        this(string3);
    }

    public boolean needsSpdyConnection() {
        return true;
    }
}

