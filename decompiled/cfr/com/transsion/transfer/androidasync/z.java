/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.o;
import java.io.Closeable;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

class z
extends o {
    SocketChannel b;

    z(SocketChannel socketChannel) {
        super(socketChannel);
        this.b = socketChannel;
    }

    public boolean h() {
        return this.b.isConnected();
    }

    public SelectionKey i(Selector selector) {
        return this.k(selector, 8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void l() {
        Closeable closeable;
        try {
            closeable = this.b;
        }
        catch (Exception exception) {
            return;
        }
        closeable = ((SocketChannel)closeable).socket();
        ((Socket)closeable).shutdownOutput();
    }

    public int m(ByteBuffer[] byteBufferArray) {
        return (int)this.b.write(byteBufferArray);
    }

    public int read(ByteBuffer byteBuffer) {
        return this.b.read(byteBuffer);
    }

    public long read(ByteBuffer[] byteBufferArray) {
        return this.b.read(byteBufferArray);
    }

    public long read(ByteBuffer[] byteBufferArray, int n8, int n9) {
        return this.b.read(byteBufferArray, n8, n9);
    }
}

