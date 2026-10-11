/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.nio.ByteBuffer;
import java.util.Comparator;

class ByteBufferList$Reclaimer
implements Comparator {
    ByteBufferList$Reclaimer() {
    }

    public int compare(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int n8;
        int n9;
        int n10 = byteBuffer.capacity();
        if (n10 == (n9 = byteBuffer2.capacity())) {
            return 0;
        }
        int n11 = byteBuffer.capacity();
        if (n11 > (n8 = byteBuffer2.capacity())) {
            return 1;
        }
        return -1;
    }
}

