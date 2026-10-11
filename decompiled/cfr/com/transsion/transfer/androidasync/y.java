/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.o;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;

class y
extends o {
    ServerSocketChannel b;

    y(ServerSocketChannel serverSocketChannel) {
        super(serverSocketChannel);
        this.b = serverSocketChannel;
    }

    public boolean h() {
        return false;
    }

    public SelectionKey i(Selector selector) {
        return this.b.register(selector, 16);
    }

    public void l() {
    }

    public int m(ByteBuffer[] object) {
        object = new IOException("Can't write ServerSocketChannel");
        throw object;
    }

    public int read(ByteBuffer object) {
        object = new IOException("Can't read ServerSocketChannel");
        throw object;
    }

    public long read(ByteBuffer[] object) {
        object = new IOException("Can't read ServerSocketChannel");
        throw object;
    }

    public long read(ByteBuffer[] object, int n8, int n9) {
        object = new IOException("Can't read ServerSocketChannel");
        throw object;
    }
}

