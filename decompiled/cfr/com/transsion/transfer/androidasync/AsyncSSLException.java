/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

public class AsyncSSLException
extends Exception {
    private boolean mIgnore = false;

    public AsyncSSLException(Throwable throwable) {
        super("Peer not trusted by any of the system trust managers.", throwable);
    }

    public boolean getIgnore() {
        return this.mIgnore;
    }

    public void setIgnore(boolean bl) {
        this.mIgnore = bl;
    }
}

