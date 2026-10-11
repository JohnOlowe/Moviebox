/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.os.Looper;
import com.transsion.transfer.androidasync.ByteBufferList$Reclaimer;
import com.transsion.transfer.androidasync.util.ArrayDeque;
import com.transsion.transfer.androidasync.util.c;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.PriorityQueue;

public class ByteBufferList {
    static PriorityQueue d;
    private static int e;
    public static int f;
    static int g;
    static int h;
    private static final Object i;
    public static final ByteBuffer j;
    ArrayDeque a;
    ByteOrder b;
    private int c;

    static {
        PriorityQueue priorityQueue;
        Object object = new ByteBufferList$Reclaimer();
        d = priorityQueue = new PriorityQueue(8, object);
        e = 0x100000;
        f = 262144;
        g = 0;
        h = 0;
        i = object = new Object();
        j = ByteBuffer.allocate(0);
    }

    public ByteBufferList() {
        Object object = new ArrayDeque();
        this.a = object;
        this.b = object = ByteOrder.BIG_ENDIAN;
        this.c = 0;
    }

    public ByteBufferList(byte[] object) {
        Object object2 = new ArrayDeque();
        this.a = object2;
        this.b = object2 = ByteOrder.BIG_ENDIAN;
        this.c = 0;
        object = ByteBuffer.wrap(object);
        this.a((ByteBuffer)object);
    }

    public ByteBufferList(ByteBuffer ... byteBufferArray) {
        Object object = new ArrayDeque();
        this.a = object;
        this.b = object = ByteOrder.BIG_ENDIAN;
        this.c = 0;
        this.b(byteBufferArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void A(ByteBuffer byteBuffer) {
        int n8;
        if (byteBuffer == null) return;
        int n9 = byteBuffer.isDirect();
        if (n9 != 0) {
            return;
        }
        n9 = byteBuffer.arrayOffset();
        if (n9 != 0) return;
        Object object = byteBuffer.array();
        n9 = ((byte[])object).length;
        if (n9 != (n8 = byteBuffer.capacity())) {
            return;
        }
        n9 = byteBuffer.capacity();
        if (n9 < (n8 = 8192)) {
            return;
        }
        n9 = byteBuffer.capacity();
        if (n9 > (n8 = f)) {
            return;
        }
        object = ByteBufferList.p();
        if (object == null) {
            return;
        }
        Object object2 = i;
        synchronized (object2) {
            Throwable throwable2;
            block11: {
                Object object3;
                int n10;
                int n11;
                while (true) {
                    try {
                        n11 = g;
                        n10 = e;
                        if (n11 <= n10 || (n11 = object.size()) <= 0) break;
                        object3 = object.peek();
                        n11 = ((Buffer)(object3 = (ByteBuffer)object3)).capacity();
                        if (n11 >= (n10 = byteBuffer.capacity())) break;
                        object3 = object.remove();
                        object3 = (ByteBuffer)object3;
                        n10 = g;
                        n11 = ((Buffer)object3).capacity();
                    }
                    catch (Throwable throwable2) {
                        break block11;
                    }
                    g = n10 -= n11;
                }
                if ((n11 = g) > (n10 = e)) {
                    return;
                }
                n11 = 0;
                object3 = null;
                byteBuffer.position(0);
                n11 = byteBuffer.capacity();
                byteBuffer.limit(n11);
                n11 = g;
                n10 = byteBuffer.capacity();
                g = n11 += n10;
                object.add(byteBuffer);
                n9 = h;
                int n12 = byteBuffer.capacity();
                h = n12 = Math.max(n9, n12);
                return;
            }
            throw throwable2;
        }
    }

    private void d(int n8) {
        int n9 = this.C();
        if (n9 >= 0) {
            this.c = n9 = this.c + n8;
        }
    }

    private static PriorityQueue p() {
        Thread thread;
        Object object = Looper.getMainLooper();
        if (object != null && (thread = Thread.currentThread()) == (object = ((Looper)object).getThread())) {
            return null;
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ByteBuffer t(int n8) {
        int n9 = h;
        if (n8 > n9) return ByteBuffer.allocate(Math.max(8192, n8));
        PriorityQueue priorityQueue = ByteBufferList.p();
        if (priorityQueue == null) return ByteBuffer.allocate(Math.max(8192, n8));
        Object object = i;
        synchronized (object) {
            Throwable throwable2;
            block6: {
                Object object2;
                int n10;
                do {
                    block5: {
                        try {
                            int n11 = priorityQueue.size();
                            if (n11 <= 0) return ByteBuffer.allocate(Math.max(8192, n8));
                            object2 = priorityQueue.remove();
                            object2 = (ByteBuffer)object2;
                            n10 = priorityQueue.size();
                            if (n10 != 0) break block5;
                            n10 = 0;
                            h = 0;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    n10 = g;
                    int n12 = ((Buffer)object2).capacity();
                    g = n10 -= n12;
                } while ((n10 = ((Buffer)object2).capacity()) < n8);
                return object2;
            }
            throw throwable2;
        }
    }

    private ByteBuffer x(int n8) {
        int n9 = this.C();
        if (n9 >= n8) {
            Object object;
            Buffer buffer;
            int n10;
            ByteBuffer byteBuffer = (ByteBuffer)this.a.peek();
            while (byteBuffer != null && (n10 = byteBuffer.hasRemaining()) == 0) {
                ByteBufferList.A((ByteBuffer)this.a.remove());
                byteBuffer = (ByteBuffer)this.a.peek();
            }
            if (byteBuffer == null) {
                return j;
            }
            n10 = byteBuffer.remaining();
            if (n10 >= n8) {
                ByteOrder byteOrder = this.b;
                return byteBuffer.order(byteOrder);
            }
            byteBuffer = ByteBufferList.t(n8);
            byteBuffer.limit(n8);
            byte[] byArray = byteBuffer.array();
            boolean bl = false;
            int n11 = 0;
            block1: while (true) {
                buffer = null;
                while (n11 < n8) {
                    buffer = (ByteBuffer)this.a.remove();
                    int n12 = n8 - n11;
                    int n13 = buffer.remaining();
                    n12 = Math.min(n12, n13);
                    ((ByteBuffer)buffer).get(byArray, n11, n12);
                    n11 += n12;
                    n12 = buffer.remaining();
                    if (n12 != 0) continue;
                    ByteBufferList.A((ByteBuffer)buffer);
                    continue block1;
                }
                break;
            }
            if (buffer != null && (n8 = buffer.remaining()) > 0) {
                object = this.a;
                ((ArrayDeque)object).addFirst(buffer);
            }
            this.a.addFirst(byteBuffer);
            object = this.b;
            return byteBuffer.order((ByteOrder)object);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("count : ");
        int n14 = this.C();
        stringBuilder.append(n14);
        stringBuilder.append("/");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(string2);
        throw illegalArgumentException;
    }

    public void B() {
        Object object;
        int n8;
        while ((n8 = ((ArrayDeque)(object = this.a)).size()) > 0) {
            object = (ByteBuffer)this.a.remove();
            ByteBufferList.A((ByteBuffer)object);
        }
        this.c = 0;
    }

    public int C() {
        return this.c;
    }

    public ByteBuffer D() {
        ByteBuffer byteBuffer = (ByteBuffer)this.a.remove();
        int n8 = this.c;
        int n9 = byteBuffer.remaining();
        this.c = n8 -= n9;
        return byteBuffer;
    }

    public int E() {
        return this.a.size();
    }

    public void F() {
        this.x(0);
    }

    public ByteBufferList a(ByteBuffer byteBuffer) {
        int n8 = byteBuffer.remaining();
        if (n8 <= 0) {
            ByteBufferList.A(byteBuffer);
            return this;
        }
        n8 = byteBuffer.remaining();
        this.d(n8);
        Object object = this.a;
        n8 = ((ArrayDeque)object).size();
        if (n8 > 0) {
            object = (ByteBuffer)this.a.getLast();
            int n9 = ((Buffer)object).capacity();
            int n10 = ((Buffer)object).limit();
            if ((n9 -= n10) >= (n10 = byteBuffer.remaining())) {
                ((ByteBuffer)object).mark();
                n9 = ((Buffer)object).limit();
                ((ByteBuffer)object).position(n9);
                n9 = ((Buffer)object).capacity();
                ((ByteBuffer)object).limit(n9);
                ((ByteBuffer)object).put(byteBuffer);
                n9 = ((Buffer)object).position();
                ((ByteBuffer)object).limit(n9);
                ((ByteBuffer)object).reset();
                ByteBufferList.A(byteBuffer);
                this.F();
                return this;
            }
        }
        this.a.add(byteBuffer);
        this.F();
        return this;
    }

    public ByteBufferList b(ByteBuffer ... byteBufferArray) {
        for (ByteBuffer byteBuffer : byteBufferArray) {
            this.a(byteBuffer);
        }
        return this;
    }

    public void c(ByteBuffer byteBuffer) {
        int n8;
        int n9;
        int n10 = byteBuffer.remaining();
        if (n10 <= 0) {
            ByteBufferList.A(byteBuffer);
            return;
        }
        n10 = byteBuffer.remaining();
        this.d(n10);
        Object object = this.a;
        n10 = ((ArrayDeque)object).size();
        if (n10 > 0 && (n9 = ((Buffer)(object = (ByteBuffer)this.a.getFirst())).position()) >= (n8 = byteBuffer.remaining())) {
            n9 = ((Buffer)object).position();
            n8 = byteBuffer.remaining();
            ((ByteBuffer)object).position(n9 -= n8);
            ((ByteBuffer)object).mark();
            ((ByteBuffer)object).put(byteBuffer);
            ((ByteBuffer)object).reset();
            ByteBufferList.A(byteBuffer);
            return;
        }
        this.a.addFirst(byteBuffer);
    }

    public byte e() {
        int n8;
        int n9 = 1;
        byte by = this.x(n9).get();
        this.c = n8 = this.c - n9;
        return by;
    }

    public void f(ByteBufferList byteBufferList) {
        int n8 = this.C();
        this.g(byteBufferList, n8);
    }

    public void g(ByteBufferList object, int n8) {
        int n9 = this.C();
        if (n9 >= n8) {
            int n10;
            n9 = 0;
            int n11 = 0;
            while (n11 < n8) {
                ByteBuffer byteBuffer = (ByteBuffer)this.a.remove();
                int n12 = byteBuffer.remaining();
                if (n12 == 0) {
                    ByteBufferList.A(byteBuffer);
                    continue;
                }
                if ((n12 += n11) > n8) {
                    n11 = n8 - n11;
                    ByteBuffer byteBuffer2 = ByteBufferList.t(n11);
                    byteBuffer2.limit(n11);
                    byte[] byArray = byteBuffer2.array();
                    byteBuffer.get(byArray, 0, n11);
                    ((ByteBufferList)object).a(byteBuffer2);
                    object = this.a;
                    ((ArrayDeque)object).addFirst(byteBuffer);
                    break;
                }
                ((ByteBufferList)object).a(byteBuffer);
                n11 = n12;
            }
            this.c = n10 = this.c - n8;
            return;
        }
        object = new IllegalArgumentException("length");
        throw object;
    }

    public void h(byte[] byArray) {
        int n8 = byArray.length;
        this.i(byArray, 0, n8);
    }

    public void i(byte[] object, int n8, int n9) {
        int n10 = this.C();
        if (n10 >= n9) {
            int n11;
            n10 = n9;
            while (n10 > 0) {
                ByteBuffer byteBuffer = (ByteBuffer)this.a.peek();
                int n12 = Math.min(byteBuffer.remaining(), n10);
                if (object != null) {
                    byteBuffer.get((byte[])object, n8, n12);
                } else {
                    int n13 = byteBuffer.position() + n12;
                    byteBuffer.position(n13);
                }
                n10 -= n12;
                n8 += n12;
                n12 = byteBuffer.remaining();
                if (n12 != 0) continue;
                ByteBuffer cfr_ignored_0 = (ByteBuffer)this.a.remove();
                ByteBufferList.A(byteBuffer);
            }
            this.c = n11 = this.c - n9;
            return;
        }
        object = new IllegalArgumentException;
        object("length");
        throw object;
    }

    public ByteBuffer j() {
        int n8 = this.C();
        if (n8 == 0) {
            return j;
        }
        n8 = this.C();
        this.x(n8);
        return this.D();
    }

    public ByteBuffer[] k() {
        Object[] objectArray = new ByteBuffer[this.a.size()];
        objectArray = (ByteBuffer[])this.a.toArray(objectArray);
        this.a.clear();
        this.c = 0;
        return objectArray;
    }

    public byte[] l() {
        byte[] byArray = new byte[this.C()];
        this.h(byArray);
        return byArray;
    }

    public char m() {
        int n8;
        int n9 = 1;
        char c9 = (char)this.x(n9).get();
        this.c = n8 = this.c - n9;
        return c9;
    }

    public int n() {
        int n8;
        int n9 = 4;
        int n10 = this.x(n9).getInt();
        this.c = n8 = this.c - n9;
        return n10;
    }

    public long o() {
        int n8;
        int n9 = 8;
        long l8 = this.x(n9).getLong();
        this.c = n8 = this.c - n9;
        return l8;
    }

    public short q() {
        int n8;
        int n9 = 2;
        short s8 = this.x(n9).getShort();
        this.c = n8 = this.c - n9;
        return s8;
    }

    public boolean r() {
        int n8 = this.C();
        n8 = n8 > 0 ? 1 : 0;
        return n8 != 0;
    }

    public boolean s() {
        int n8 = this.c;
        n8 = n8 == 0 ? 1 : 0;
        return n8 != 0;
    }

    public ByteBufferList u(ByteOrder byteOrder) {
        this.b = byteOrder;
        return this;
    }

    public String v() {
        return this.w(null);
    }

    public String w(Charset charset) {
        int n8;
        if (charset == null) {
            charset = com.transsion.transfer.androidasync.util.c.b;
        }
        StringBuilder stringBuilder = new StringBuilder();
        Iterator iterator = this.a.iterator();
        while ((n8 = iterator.hasNext()) != 0) {
            int n9;
            byte[] byArray;
            ByteBuffer byteBuffer = (ByteBuffer)iterator.next();
            int n10 = byteBuffer.isDirect();
            if (n10 != 0) {
                n10 = byteBuffer.remaining();
                byArray = new byte[n10];
                n9 = byteBuffer.remaining();
                byteBuffer.get(byArray);
                n8 = 0;
                byteBuffer = null;
            } else {
                byArray = byteBuffer.array();
                n9 = byteBuffer.arrayOffset();
                int n11 = byteBuffer.position();
                n8 = byteBuffer.remaining();
                int n12 = n9 += n11;
                n9 = n8;
                n8 = n12;
            }
            String string2 = new String(byArray, n8, n9, charset);
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }

    public String y() {
        return this.z(null);
    }

    public String z(Charset object) {
        object = this.w((Charset)object);
        this.B();
        return object;
    }
}

