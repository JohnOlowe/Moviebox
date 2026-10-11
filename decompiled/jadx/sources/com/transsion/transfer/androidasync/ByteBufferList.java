package com.transsion.transfer.androidasync;

import android.os.Looper;
import com.transsion.transfer.androidasync.util.ArrayDeque;
import com.transsion.transfer.androidasync.util.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;

/* compiled from: source */
public class ByteBufferList {

    /* renamed from: d  reason: collision with root package name */
    static PriorityQueue f67298d = new PriorityQueue(8, new Reclaimer());

    /* renamed from: e  reason: collision with root package name */
    private static int f67299e = 1048576;

    /* renamed from: f  reason: collision with root package name */
    public static int f67300f = 262144;

    /* renamed from: g  reason: collision with root package name */
    static int f67301g = 0;

    /* renamed from: h  reason: collision with root package name */
    static int f67302h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static final Object f67303i = new Object();

    /* renamed from: j  reason: collision with root package name */
    public static final ByteBuffer f67304j = ByteBuffer.allocate(0);

    /* renamed from: a  reason: collision with root package name */
    ArrayDeque f67305a = new ArrayDeque();

    /* renamed from: b  reason: collision with root package name */
    ByteOrder f67306b = ByteOrder.BIG_ENDIAN;

    /* renamed from: c  reason: collision with root package name */
    private int f67307c = 0;

    /* compiled from: source */
    static class Reclaimer implements Comparator<ByteBuffer> {
        Reclaimer() {
        }

        public int compare(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
            if (byteBuffer.capacity() == byteBuffer2.capacity()) {
                return 0;
            }
            return byteBuffer.capacity() > byteBuffer2.capacity() ? 1 : -1;
        }
    }

    public ByteBufferList() {
    }

    public static void A(ByteBuffer byteBuffer) {
        PriorityQueue p11;
        if (byteBuffer != null && !byteBuffer.isDirect() && byteBuffer.arrayOffset() == 0 && byteBuffer.array().length == byteBuffer.capacity() && byteBuffer.capacity() >= 8192 && byteBuffer.capacity() <= f67300f && (p11 = p()) != null) {
            synchronized (f67303i) {
                while (f67301g > f67299e && p11.size() > 0 && ((ByteBuffer) p11.peek()).capacity() < byteBuffer.capacity()) {
                    try {
                        f67301g -= ((ByteBuffer) p11.remove()).capacity();
                    } finally {
                    }
                }
                if (f67301g <= f67299e) {
                    byteBuffer.position(0);
                    byteBuffer.limit(byteBuffer.capacity());
                    f67301g += byteBuffer.capacity();
                    p11.add(byteBuffer);
                    f67302h = Math.max(f67302h, byteBuffer.capacity());
                }
            }
        }
    }

    private void d(int i11) {
        if (C() >= 0) {
            this.f67307c += i11;
        }
    }

    private static PriorityQueue p() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || Thread.currentThread() != mainLooper.getThread()) {
            return f67298d;
        }
        return null;
    }

    public static ByteBuffer t(int i11) {
        PriorityQueue p11;
        ByteBuffer byteBuffer;
        if (i11 <= f67302h && (p11 = p()) != null) {
            synchronized (f67303i) {
                do {
                    try {
                        if (p11.size() > 0) {
                            byteBuffer = (ByteBuffer) p11.remove();
                            if (p11.size() == 0) {
                                f67302h = 0;
                            }
                            f67301g -= byteBuffer.capacity();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } while (byteBuffer.capacity() < i11);
                return byteBuffer;
            }
        }
        return ByteBuffer.allocate(Math.max(8192, i11));
    }

    private ByteBuffer x(int i11) {
        ByteBuffer byteBuffer;
        if (C() >= i11) {
            ByteBuffer byteBuffer2 = (ByteBuffer) this.f67305a.peek();
            while (byteBuffer2 != null && !byteBuffer2.hasRemaining()) {
                A((ByteBuffer) this.f67305a.remove());
                byteBuffer2 = (ByteBuffer) this.f67305a.peek();
            }
            if (byteBuffer2 == null) {
                return f67304j;
            }
            if (byteBuffer2.remaining() >= i11) {
                return byteBuffer2.order(this.f67306b);
            }
            ByteBuffer t11 = t(i11);
            t11.limit(i11);
            byte[] array = t11.array();
            int i12 = 0;
            loop1:
            while (true) {
                byteBuffer = null;
                while (i12 < i11) {
                    byteBuffer = (ByteBuffer) this.f67305a.remove();
                    int min = Math.min(i11 - i12, byteBuffer.remaining());
                    byteBuffer.get(array, i12, min);
                    i12 += min;
                    if (byteBuffer.remaining() == 0) {
                        A(byteBuffer);
                    }
                }
                break loop1;
            }
            if (byteBuffer != null && byteBuffer.remaining() > 0) {
                this.f67305a.addFirst(byteBuffer);
            }
            this.f67305a.addFirst(t11);
            return t11.order(this.f67306b);
        }
        throw new IllegalArgumentException("count : " + C() + "/" + i11);
    }

    public void B() {
        while (this.f67305a.size() > 0) {
            A((ByteBuffer) this.f67305a.remove());
        }
        this.f67307c = 0;
    }

    public int C() {
        return this.f67307c;
    }

    public ByteBuffer D() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f67305a.remove();
        this.f67307c -= byteBuffer.remaining();
        return byteBuffer;
    }

    public int E() {
        return this.f67305a.size();
    }

    public void F() {
        x(0);
    }

    public ByteBufferList a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            A(byteBuffer);
            return this;
        }
        d(byteBuffer.remaining());
        if (this.f67305a.size() > 0) {
            ByteBuffer byteBuffer2 = (ByteBuffer) this.f67305a.getLast();
            if (byteBuffer2.capacity() - byteBuffer2.limit() >= byteBuffer.remaining()) {
                byteBuffer2.mark();
                byteBuffer2.position(byteBuffer2.limit());
                byteBuffer2.limit(byteBuffer2.capacity());
                byteBuffer2.put(byteBuffer);
                byteBuffer2.limit(byteBuffer2.position());
                byteBuffer2.reset();
                A(byteBuffer);
                F();
                return this;
            }
        }
        this.f67305a.add(byteBuffer);
        F();
        return this;
    }

    public ByteBufferList b(ByteBuffer... byteBufferArr) {
        for (ByteBuffer a11 : byteBufferArr) {
            a(a11);
        }
        return this;
    }

    public void c(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            A(byteBuffer);
            return;
        }
        d(byteBuffer.remaining());
        if (this.f67305a.size() > 0) {
            ByteBuffer byteBuffer2 = (ByteBuffer) this.f67305a.getFirst();
            if (byteBuffer2.position() >= byteBuffer.remaining()) {
                byteBuffer2.position(byteBuffer2.position() - byteBuffer.remaining());
                byteBuffer2.mark();
                byteBuffer2.put(byteBuffer);
                byteBuffer2.reset();
                A(byteBuffer);
                return;
            }
        }
        this.f67305a.addFirst(byteBuffer);
    }

    public byte e() {
        byte b11 = x(1).get();
        this.f67307c--;
        return b11;
    }

    public void f(ByteBufferList byteBufferList) {
        g(byteBufferList, C());
    }

    public void g(ByteBufferList byteBufferList, int i11) {
        if (C() >= i11) {
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    break;
                }
                ByteBuffer byteBuffer = (ByteBuffer) this.f67305a.remove();
                int remaining = byteBuffer.remaining();
                if (remaining == 0) {
                    A(byteBuffer);
                } else {
                    int i13 = remaining + i12;
                    if (i13 > i11) {
                        int i14 = i11 - i12;
                        ByteBuffer t11 = t(i14);
                        t11.limit(i14);
                        byteBuffer.get(t11.array(), 0, i14);
                        byteBufferList.a(t11);
                        this.f67305a.addFirst(byteBuffer);
                        break;
                    }
                    byteBufferList.a(byteBuffer);
                    i12 = i13;
                }
            }
            this.f67307c -= i11;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    public void h(byte[] bArr) {
        i(bArr, 0, bArr.length);
    }

    public void i(byte[] bArr, int i11, int i12) {
        if (C() >= i12) {
            int i13 = i12;
            while (i13 > 0) {
                ByteBuffer byteBuffer = (ByteBuffer) this.f67305a.peek();
                int min = Math.min(byteBuffer.remaining(), i13);
                if (bArr != null) {
                    byteBuffer.get(bArr, i11, min);
                } else {
                    byteBuffer.position(byteBuffer.position() + min);
                }
                i13 -= min;
                i11 += min;
                if (byteBuffer.remaining() == 0) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) this.f67305a.remove();
                    A(byteBuffer);
                }
            }
            this.f67307c -= i12;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    public ByteBuffer j() {
        if (C() == 0) {
            return f67304j;
        }
        x(C());
        return D();
    }

    public ByteBuffer[] k() {
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) this.f67305a.toArray(new ByteBuffer[this.f67305a.size()]);
        this.f67305a.clear();
        this.f67307c = 0;
        return byteBufferArr;
    }

    public byte[] l() {
        byte[] bArr = new byte[C()];
        h(bArr);
        return bArr;
    }

    public char m() {
        char c11 = (char) x(1).get();
        this.f67307c--;
        return c11;
    }

    public int n() {
        int i11 = x(4).getInt();
        this.f67307c -= 4;
        return i11;
    }

    public long o() {
        long j11 = x(8).getLong();
        this.f67307c -= 8;
        return j11;
    }

    public short q() {
        short s11 = x(2).getShort();
        this.f67307c -= 2;
        return s11;
    }

    public boolean r() {
        if (C() > 0) {
            return true;
        }
        return false;
    }

    public boolean s() {
        if (this.f67307c == 0) {
            return true;
        }
        return false;
    }

    public ByteBufferList u(ByteOrder byteOrder) {
        this.f67306b = byteOrder;
        return this;
    }

    public String v() {
        return w((Charset) null);
    }

    public String w(Charset charset) {
        int i11;
        byte[] bArr;
        int i12;
        if (charset == null) {
            charset = c.f67701b;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f67305a.iterator();
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            if (byteBuffer.isDirect()) {
                bArr = new byte[byteBuffer.remaining()];
                i11 = byteBuffer.remaining();
                byteBuffer.get(bArr);
                i12 = 0;
            } else {
                bArr = byteBuffer.array();
                int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                i11 = byteBuffer.remaining();
                i12 = arrayOffset;
            }
            sb2.append(new String(bArr, i12, i11, charset));
        }
        return sb2.toString();
    }

    public String y() {
        return z((Charset) null);
    }

    public String z(Charset charset) {
        String w11 = w(charset);
        B();
        return w11;
    }

    public ByteBufferList(ByteBuffer... byteBufferArr) {
        b(byteBufferArr);
    }

    public ByteBufferList(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
    }
}
