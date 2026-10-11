package com.transsion.transfer.androidasync;

import android.support.v4.media.session.c;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

/* compiled from: source */
public class AsyncDatagramSocket extends AsyncNetworkSocket {
    public void F(final String str, final int i11, final ByteBuffer byteBuffer) {
        if (a().o() != Thread.currentThread()) {
            a().H(new Runnable() {
                public void run() {
                    AsyncDatagramSocket.this.F(str, i11, byteBuffer);
                }
            });
            return;
        }
        try {
            c.a(j());
            throw null;
        } catch (IOException unused) {
        }
    }

    public void H(final InetSocketAddress inetSocketAddress, final ByteBuffer byteBuffer) {
        if (a().o() != Thread.currentThread()) {
            a().H(new Runnable() {
                public void run() {
                    AsyncDatagramSocket.this.H(inetSocketAddress, byteBuffer);
                }
            });
            return;
        }
        try {
            c.a(j());
            throw null;
        } catch (IOException unused) {
        }
    }
}
