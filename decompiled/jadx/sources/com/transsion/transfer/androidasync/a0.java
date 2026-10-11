package com.transsion.transfer.androidasync;

import android.support.v4.media.session.PlaybackStateCompat;
import bv.j;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;

/* compiled from: source */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f67309a;

    /* compiled from: source */
    class a implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f67310a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ByteBufferList f67311b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ bv.a f67312c;

        a(s sVar, ByteBufferList byteBufferList, bv.a aVar) {
            this.f67310a = sVar;
            this.f67311b = byteBufferList;
            this.f67312c = aVar;
        }

        public void a() {
            this.f67310a.l(this.f67311b);
            if (this.f67311b.C() == 0 && this.f67312c != null) {
                this.f67310a.o((j) null);
                this.f67312c.g((Exception) null);
            }
        }
    }

    /* compiled from: source */
    class b implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        boolean f67313a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ bv.a f67314b;

        b(bv.a aVar) {
            this.f67314b = aVar;
        }

        public void g(Exception exc) {
            if (!this.f67313a) {
                this.f67313a = true;
                this.f67314b.g(exc);
            }
        }
    }

    /* compiled from: source */
    class c implements j {

        /* renamed from: a  reason: collision with root package name */
        int f67315a = 0;

        /* renamed from: b  reason: collision with root package name */
        ByteBufferList f67316b = new ByteBufferList();

        /* renamed from: c  reason: collision with root package name */
        com.transsion.transfer.androidasync.util.a f67317c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ s f67318d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ InputStream f67319e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ long f67320f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ bv.a f67321g;

        c(s sVar, InputStream inputStream, long j11, bv.a aVar) {
            this.f67318d = sVar;
            this.f67319e = inputStream;
            this.f67320f = j11;
            this.f67321g = aVar;
            this.f67317c = new com.transsion.transfer.androidasync.util.a().d((int) Math.min(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, j11));
        }

        private void b() {
            this.f67318d.p((bv.a) null);
            this.f67318d.o((j) null);
            this.f67316b.B();
            com.transsion.transfer.androidasync.util.d.a(this.f67319e);
        }

        public void a() {
            do {
                try {
                    if (!this.f67316b.r()) {
                        ByteBuffer a11 = this.f67317c.a();
                        int read = this.f67319e.read(a11.array(), 0, (int) Math.min(this.f67320f - ((long) this.f67315a), (long) a11.capacity()));
                        if (read != -1) {
                            if (((long) this.f67315a) != this.f67320f) {
                                this.f67317c.e((long) read);
                                this.f67315a += read;
                                a11.position(0);
                                a11.limit(read);
                                this.f67316b.a(a11);
                            }
                        }
                        b();
                        this.f67321g.g((Exception) null);
                        return;
                    }
                    this.f67318d.l(this.f67316b);
                } catch (Exception e11) {
                    b();
                    this.f67321g.g(e11);
                    return;
                }
            } while (!this.f67316b.r());
        }
    }

    /* compiled from: source */
    class d implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        boolean f67322a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ bv.a f67323b;

        d(bv.a aVar) {
            this.f67323b = aVar;
        }

        public void g(Exception exc) {
            if (!this.f67322a) {
                this.f67322a = true;
                this.f67323b.g(exc);
            }
        }
    }

    /* compiled from: source */
    class e implements j {

        /* renamed from: a  reason: collision with root package name */
        int f67324a = 0;

        /* renamed from: b  reason: collision with root package name */
        ByteBufferList f67325b = new ByteBufferList();

        /* renamed from: c  reason: collision with root package name */
        com.transsion.transfer.androidasync.util.a f67326c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ s f67327d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ InputStream f67328e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ long f67329f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ bv.a f67330g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ bv.e f67331h;

        e(s sVar, InputStream inputStream, long j11, bv.a aVar, bv.e eVar) {
            this.f67327d = sVar;
            this.f67328e = inputStream;
            this.f67329f = j11;
            this.f67330g = aVar;
            this.f67331h = eVar;
            this.f67326c = new com.transsion.transfer.androidasync.util.a().d((int) Math.min(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, j11));
        }

        private void b() {
            this.f67327d.p((bv.a) null);
            this.f67327d.o((j) null);
            this.f67325b.B();
            com.transsion.transfer.androidasync.util.d.a(this.f67328e);
        }

        public void a() {
            do {
                try {
                    if (!this.f67325b.r()) {
                        ByteBuffer a11 = this.f67326c.a();
                        int read = this.f67328e.read(a11.array(), 0, (int) Math.min(this.f67329f - ((long) this.f67324a), (long) a11.capacity()));
                        if (read != -1) {
                            if (((long) this.f67324a) != this.f67329f) {
                                this.f67326c.e((long) read);
                                int i11 = this.f67324a + read;
                                this.f67324a = i11;
                                bv.e eVar = this.f67331h;
                                if (eVar != null) {
                                    eVar.a((long) i11, this.f67329f);
                                }
                                a11.position(0);
                                a11.limit(read);
                                this.f67325b.a(a11);
                            }
                        }
                        b();
                        this.f67330g.g((Exception) null);
                        bv.e eVar2 = this.f67331h;
                        if (eVar2 != null) {
                            eVar2.b((Exception) null);
                            return;
                        }
                        return;
                    }
                    this.f67327d.l(this.f67325b);
                } catch (Exception e11) {
                    b();
                    this.f67330g.g(e11);
                    bv.e eVar3 = this.f67331h;
                    if (eVar3 != null) {
                        eVar3.b(e11);
                        return;
                    }
                    return;
                }
            } while (!this.f67325b.r());
        }
    }

    /* compiled from: source */
    class f implements bv.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f67332a;

        f(s sVar) {
            this.f67332a = sVar;
        }

        public void F(p pVar, ByteBufferList byteBufferList) {
            this.f67332a.l(byteBufferList);
            if (byteBufferList.C() > 0) {
                pVar.pause();
            }
        }
    }

    /* compiled from: source */
    class g implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f67333a;

        g(p pVar) {
            this.f67333a = pVar;
        }

        public void a() {
            this.f67333a.resume();
        }
    }

    /* compiled from: source */
    class h implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        boolean f67334a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p f67335b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ s f67336c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ bv.a f67337d;

        h(p pVar, s sVar, bv.a aVar) {
            this.f67335b = pVar;
            this.f67336c = sVar;
            this.f67337d = aVar;
        }

        public void g(Exception exc) {
            if (!this.f67334a) {
                this.f67334a = true;
                this.f67335b.t((bv.d) null);
                this.f67335b.s((bv.a) null);
                this.f67336c.p((bv.a) null);
                this.f67336c.o((j) null);
                this.f67337d.g(exc);
            }
        }
    }

    /* compiled from: source */
    class i implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bv.a f67338a;

        i(bv.a aVar) {
            this.f67338a = aVar;
        }

        public void g(Exception exc) {
            if (exc == null) {
                exc = new IOException("sink was closed before emitter ended");
            }
            this.f67338a.g(exc);
        }
    }

    public static void a(p pVar, ByteBufferList byteBufferList) {
        int C;
        bv.d dVar = null;
        while (!pVar.isPaused() && (dVar = pVar.I()) != null && (C = byteBufferList.C()) > 0) {
            dVar.F(pVar, byteBufferList);
            if (C == byteBufferList.C() && dVar == pVar.I() && !pVar.isPaused()) {
                PrintStream printStream = System.out;
                printStream.println("handler: " + dVar);
                byteBufferList.B();
                if (!f67309a) {
                    throw new RuntimeException("mDataHandler failed to consume data, yet remains the mDataHandler.");
                }
                return;
            }
        }
        if (byteBufferList.C() != 0 && !pVar.isPaused()) {
            PrintStream printStream2 = System.out;
            printStream2.println("handler: " + dVar);
            printStream2.println("emitter: " + pVar);
            byteBufferList.B();
        }
    }

    public static void b(bv.a aVar, Exception exc) {
        if (aVar != null) {
            aVar.g(exc);
        }
    }

    public static void c(p pVar, s sVar, bv.a aVar) {
        pVar.t(new f(sVar));
        sVar.o(new g(pVar));
        h hVar = new h(pVar, sVar, aVar);
        pVar.s(hVar);
        sVar.p(new i(hVar));
    }

    public static void d(InputStream inputStream, long j11, s sVar, bv.a aVar) {
        b bVar = new b(aVar);
        c cVar = new c(sVar, inputStream, j11, bVar);
        sVar.o(cVar);
        sVar.p(bVar);
        cVar.a();
    }

    public static void e(InputStream inputStream, long j11, s sVar, bv.a aVar, bv.e eVar) {
        d dVar = new d(aVar);
        e eVar2 = new e(sVar, inputStream, j11, dVar, eVar);
        sVar.o(eVar2);
        sVar.p(dVar);
        eVar2.a();
    }

    public static void f(InputStream inputStream, s sVar, bv.a aVar) {
        d(inputStream, 2147483647L, sVar, aVar);
    }

    public static void g(s sVar, ByteBufferList byteBufferList, bv.a aVar) {
        a aVar2 = new a(sVar, byteBufferList, aVar);
        sVar.o(aVar2);
        aVar2.a();
    }

    public static void h(s sVar, byte[] bArr, bv.a aVar) {
        ByteBuffer t11 = ByteBufferList.t(bArr.length);
        t11.put(bArr);
        t11.flip();
        ByteBufferList byteBufferList = new ByteBufferList();
        byteBufferList.a(t11);
        g(sVar, byteBufferList, aVar);
    }
}
