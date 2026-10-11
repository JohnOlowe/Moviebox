package com.transsion.transfer.androidasync;

import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

/* compiled from: source */
class z extends o {

    /* renamed from: b  reason: collision with root package name */
    SocketChannel f67737b;

    z(SocketChannel socketChannel) {
        super(socketChannel);
        this.f67737b = socketChannel;
    }

    public boolean h() {
        return this.f67737b.isConnected();
    }

    public SelectionKey i(Selector selector) {
        return k(selector, 8);
    }

    public void l() {
        try {
            this.f67737b.socket().shutdownOutput();
        } catch (Exception unused) {
        }
    }

    public int m(ByteBuffer[] byteBufferArr) {
        return (int) this.f67737b.write(byteBufferArr);
    }

    public int read(ByteBuffer byteBuffer) {
        return this.f67737b.read(byteBuffer);
    }

    public long read(ByteBuffer[] byteBufferArr) {
        return this.f67737b.read(byteBufferArr);
    }

    public long read(ByteBuffer[] byteBufferArr, int i11, int i12) {
        return this.f67737b.read(byteBufferArr, i11, i12);
    }
}
