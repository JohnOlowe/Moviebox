package com.transsion.transfer.androidasync;

/* compiled from: source */
public class AsyncSSLException extends Exception {
    private boolean mIgnore = false;

    public AsyncSSLException(Throwable th2) {
        super("Peer not trusted by any of the system trust managers.", th2);
    }

    public boolean getIgnore() {
        return this.mIgnore;
    }

    public void setIgnore(boolean z10) {
        this.mIgnore = z10;
    }
}
