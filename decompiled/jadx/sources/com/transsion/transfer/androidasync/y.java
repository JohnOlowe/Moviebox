package com.transsion.transfer.androidasync;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;

/* compiled from: source */
class y extends o {

    /* renamed from: b  reason: collision with root package name */
    ServerSocketChannel f67736b;

    y(ServerSocketChannel serverSocketChannel) {
        super(serverSocketChannel);
        this.f67736b = serverSocketChannel;
    }

    public boolean h() {
        return false;
    }

    public SelectionKey i(Selector selector) {
        return this.f67736b.register(selector, 16);
    }

    public int m(ByteBuffer[] byteBufferArr) {
        throw new IOException("Can't write ServerSocketChannel");
    }

    public int read(ByteBuffer byteBuffer) {
        throw new IOException("Can't read ServerSocketChannel");
    }

    public long read(ByteBuffer[] byteBufferArr) {
        throw new IOException("Can't read ServerSocketChannel");
    }

    public long read(ByteBuffer[] byteBufferArr, int i11, int i12) {
        throw new IOException("Can't read ServerSocketChannel");
    }

    public void l() {
    }
}
