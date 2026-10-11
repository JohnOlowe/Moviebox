/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelectableChannel;

abstract class o
implements ReadableByteChannel,
ScatteringByteChannel {
    private AbstractSelectableChannel a;

    o(AbstractSelectableChannel abstractSelectableChannel) {
        abstractSelectableChannel.configureBlocking(false);
        this.a = abstractSelectableChannel;
    }

    public void close() {
        this.a.close();
    }

    public boolean d() {
        return false;
    }

    public abstract boolean h();

    public abstract SelectionKey i(Selector var1);

    public boolean isOpen() {
        return this.a.isOpen();
    }

    public SelectionKey k(Selector selector, int n8) {
        return this.a.register(selector, n8);
    }

    public abstract void l();

    public abstract int m(ByteBuffer[] var1);
}

