package com.transsion.transfer.androidasync;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelectableChannel;

/* compiled from: source */
abstract class o implements ReadableByteChannel, ScatteringByteChannel {

    /* renamed from: a  reason: collision with root package name */
    private AbstractSelectableChannel f67677a;

    o(AbstractSelectableChannel abstractSelectableChannel) {
        abstractSelectableChannel.configureBlocking(false);
        this.f67677a = abstractSelectableChannel;
    }

    public void close() {
        this.f67677a.close();
    }

    public boolean d() {
        return false;
    }

    public abstract boolean h();

    public abstract SelectionKey i(Selector selector);

    public boolean isOpen() {
        return this.f67677a.isOpen();
    }

    public SelectionKey k(Selector selector, int i11) {
        return this.f67677a.register(selector, i11);
    }

    public abstract void l();

    public abstract int m(ByteBuffer[] byteBufferArr);
}
