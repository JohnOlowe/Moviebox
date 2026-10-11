package com.transsion.transfer.androidasync;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;

/* compiled from: source */
public class w implements bv.d {

    /* renamed from: n  reason: collision with root package name */
    static Hashtable f67707n = new Hashtable();

    /* renamed from: a  reason: collision with root package name */
    private l f67708a = new a(0);

    /* renamed from: b  reason: collision with root package name */
    private l f67709b = new b(1);

    /* renamed from: c  reason: collision with root package name */
    private l f67710c = new c(2);

    /* renamed from: d  reason: collision with root package name */
    private l f67711d = new d(4);

    /* renamed from: e  reason: collision with root package name */
    private l f67712e = new e(8);

    /* renamed from: f  reason: collision with root package name */
    private j f67713f = new f();

    /* renamed from: g  reason: collision with root package name */
    private j f67714g = new g();

    /* renamed from: h  reason: collision with root package name */
    private j f67715h = new h();

    /* renamed from: i  reason: collision with root package name */
    p f67716i;

    /* renamed from: j  reason: collision with root package name */
    private LinkedList f67717j = new LinkedList();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f67718k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    ByteOrder f67719l = ByteOrder.BIG_ENDIAN;

    /* renamed from: m  reason: collision with root package name */
    ByteBufferList f67720m = new ByteBufferList();

    /* compiled from: source */
    class a extends l {
        a(int i11) {
            super(i11);
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            w.this.f67718k.add((Object) null);
            return null;
        }
    }

    /* compiled from: source */
    class b extends l {
        b(int i11) {
            super(i11);
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            w.this.f67718k.add(Byte.valueOf(byteBufferList.e()));
            return null;
        }
    }

    /* compiled from: source */
    class c extends l {
        c(int i11) {
            super(i11);
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            w.this.f67718k.add(Short.valueOf(byteBufferList.q()));
            return null;
        }
    }

    /* compiled from: source */
    class d extends l {
        d(int i11) {
            super(i11);
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            w.this.f67718k.add(Integer.valueOf(byteBufferList.n()));
            return null;
        }
    }

    /* compiled from: source */
    class e extends l {
        e(int i11) {
            super(i11);
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            w.this.f67718k.add(Long.valueOf(byteBufferList.o()));
            return null;
        }
    }

    /* compiled from: source */
    class f implements j {
        f() {
        }

        /* renamed from: b */
        public void a(byte[] bArr) {
            w.this.f67718k.add(bArr);
        }
    }

    /* compiled from: source */
    class g implements j {
        g() {
        }

        /* renamed from: b */
        public void a(ByteBufferList byteBufferList) {
            w.this.f67718k.add(byteBufferList);
        }
    }

    /* compiled from: source */
    class h implements j {
        h() {
        }

        /* renamed from: b */
        public void a(byte[] bArr) {
            w.this.f67718k.add(new String(bArr));
        }
    }

    /* compiled from: source */
    static class i extends l {

        /* renamed from: b  reason: collision with root package name */
        j f67729b;

        public i(int i11, j jVar) {
            super(i11);
            if (i11 > 0) {
                this.f67729b = jVar;
                return;
            }
            throw new IllegalArgumentException("length should be > 0");
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            byte[] bArr = new byte[this.f67732a];
            byteBufferList.h(bArr);
            this.f67729b.a(bArr);
            return null;
        }
    }

    /* compiled from: source */
    public interface j {
        void a(Object obj);
    }

    /* compiled from: source */
    static class k extends l {

        /* renamed from: b  reason: collision with root package name */
        byte f67730b;

        /* renamed from: c  reason: collision with root package name */
        bv.d f67731c;

        public k(byte b11, bv.d dVar) {
            super(1);
            this.f67730b = b11;
            this.f67731c = dVar;
        }

        public l a(p pVar, ByteBufferList byteBufferList) {
            ByteBufferList byteBufferList2 = new ByteBufferList();
            boolean z10 = true;
            while (true) {
                if (byteBufferList.E() <= 0) {
                    break;
                }
                ByteBuffer D = byteBufferList.D();
                D.mark();
                int i11 = 0;
                while (D.remaining() > 0) {
                    if (D.get() == this.f67730b) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                }
                D.reset();
                if (z10) {
                    byteBufferList.c(D);
                    byteBufferList.g(byteBufferList2, i11);
                    byteBufferList.e();
                    break;
                }
                byteBufferList2.a(D);
            }
            this.f67731c.F(pVar, byteBufferList2);
            if (z10) {
                return null;
            }
            return this;
        }
    }

    /* compiled from: source */
    static abstract class l {

        /* renamed from: a  reason: collision with root package name */
        int f67732a;

        public l(int i11) {
            this.f67732a = i11;
        }

        public abstract l a(p pVar, ByteBufferList byteBufferList);
    }

    public w(p pVar) {
        this.f67716i = pVar;
        pVar.t(this);
    }

    public void F(p pVar, ByteBufferList byteBufferList) {
        byteBufferList.f(this.f67720m);
        while (this.f67717j.size() > 0 && this.f67720m.C() >= ((l) this.f67717j.peek()).f67732a) {
            this.f67720m.u(this.f67719l);
            l a11 = ((l) this.f67717j.poll()).a(pVar, this.f67720m);
            if (a11 != null) {
                this.f67717j.addFirst(a11);
            }
        }
        if (this.f67717j.size() == 0) {
            this.f67720m.f(byteBufferList);
        }
    }

    public w b(int i11, j jVar) {
        this.f67717j.add(new i(i11, jVar));
        return this;
    }

    public w c(byte b11, bv.d dVar) {
        this.f67717j.add(new k(b11, dVar));
        return this;
    }
}
