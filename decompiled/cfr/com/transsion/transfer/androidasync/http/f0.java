/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import android.util.Base64;
import bv.a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.androidasync.http.b0$a;
import com.transsion.transfer.androidasync.http.b0$b;
import com.transsion.transfer.androidasync.http.b0$c;
import com.transsion.transfer.androidasync.http.c0;
import com.transsion.transfer.androidasync.http.d0;
import com.transsion.transfer.androidasync.http.e0;
import com.transsion.transfer.androidasync.http.f0$a;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.n;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.security.MessageDigest;
import java.util.LinkedList;
import java.util.UUID;

public class f0
implements b0 {
    private LinkedList a;
    private com.transsion.transfer.androidasync.j b;
    n c;
    String d;
    HybiParser e;
    a f;
    private b0$c g;
    private bv.d h;
    private b0$b i;

    public f0(b object, d d9) {
        Object object2 = object.getSocket();
        this((com.transsion.transfer.androidasync.j)object2);
        object2 = object.getHeaders().c("Sec-WebSocket-Key");
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
        object2 = f0.w(((StringBuilder)object3).toString());
        object.getHeaders().c("Origin");
        d9.c(101);
        object3 = d9.getHeaders();
        String string2 = "Upgrade";
        ((Headers)object3).f(string2, "WebSocket");
        d9.getHeaders().f("Connection", string2);
        object3 = d9.getHeaders();
        String string3 = "Sec-WebSocket-Accept";
        ((Headers)object3).f(string3, (String)object2);
        object = object.getHeaders();
        object2 = "Sec-WebSocket-Protocol";
        object = ((Headers)object).c((String)object2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            object3 = d9.getHeaders();
            ((Headers)object3).f((String)object2, (String)object);
        }
        d9.x();
        this.N(false, false);
    }

    public f0(com.transsion.transfer.androidasync.j j8) {
        n n8;
        this.b = j8;
        this.c = n8 = new n(j8);
    }

    public static void C(j object, String ... object2) {
        Object object3 = ((j)object).h();
        Object object4 = f0.O(UUID.randomUUID());
        int n8 = 2;
        object4 = Base64.encodeToString(object4, n8);
        String string2 = "13";
        ((Headers)object3).f("Sec-WebSocket-Version", string2);
        ((Headers)object3).f("Sec-WebSocket-Key", (String)object4);
        ((Headers)object3).f("Sec-WebSocket-Extensions", "x-webkit-deflate-frame");
        String string3 = "Upgrade";
        ((Headers)object3).f("Connection", string3);
        object4 = "websocket";
        ((Headers)object3).f(string3, (String)object4);
        if (object2 != null) {
            int n9 = ((String[])object2).length;
            string3 = null;
            for (n8 = 0; n8 < n9; ++n8) {
                string2 = object2[n8];
                String string4 = "Sec-WebSocket-Protocol";
                ((Headers)object3).a(string4, string2);
            }
        }
        object4 = "no-cache";
        ((Headers)object3).f("Pragma", (String)object4);
        ((Headers)object3).f("Cache-Control", (String)object4);
        object2 = ((j)object).h();
        object3 = "User-Agent";
        object2 = ((Headers)object2).c((String)object3);
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            object = ((j)object).h();
            object2 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_8_2) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/27.0.1453.15 Safari/537.36";
            ((Headers)object).f((String)object3, (String)object2);
        }
    }

    public static b0 F(Headers object, k object2) {
        boolean bl;
        int n8;
        boolean bl2 = false;
        String string2 = null;
        if (object2 == null) {
            return null;
        }
        int n9 = object2.b();
        if (n9 != (n8 = 101)) {
            return null;
        }
        Object object3 = "websocket";
        Object object4 = object2.e().c("Upgrade");
        n9 = ((String)object3).equalsIgnoreCase((String)object4) ? 1 : 0;
        if (n9 == 0) {
            return null;
        }
        object4 = object2.e();
        object3 = "Sec-WebSocket-Accept";
        if ((object4 = ((Headers)object4).c((String)object3)) == null) {
            return null;
        }
        object3 = ((Headers)object).c("Sec-WebSocket-Key");
        if (object3 == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
        object3 = f0.w(stringBuilder.toString()).trim();
        n9 = ((String)object4).equalsIgnoreCase((String)object3) ? 1 : 0;
        if (n9 == 0) {
            return null;
        }
        string2 = "Sec-WebSocket-Extensions";
        object = ((Headers)object).c(string2);
        bl2 = true;
        if (object != null && (bl = ((String)object).equals(object4 = "x-webkit-deflate-frame"))) {
            bl = bl2;
        } else {
            bl = false;
            object = null;
        }
        object3 = object2.z();
        object4 = new f0((com.transsion.transfer.androidasync.j)object3);
        ((f0)object4).d = object2 = object2.e().c("Sec-WebSocket-Protocol");
        super.N(bl2, bl);
        return object4;
    }

    private /* synthetic */ void H(String object) {
        n n8 = this.c;
        object = ByteBuffer.wrap(this.e.G((String)object));
        ByteBuffer[] byteBufferArray = new ByteBuffer[]{object};
        ByteBufferList byteBufferList = new ByteBufferList(byteBufferArray);
        n8.l(byteBufferList);
    }

    private /* synthetic */ void K(byte[] byArray) {
        n n8 = this.c;
        byArray = this.e.t(byArray);
        ByteBufferList byteBufferList = new ByteBufferList(byArray);
        n8.l(byteBufferList);
    }

    private /* synthetic */ void L(String object) {
        n n8 = this.c;
        object = this.e.s((String)object);
        ByteBufferList byteBufferList = new ByteBufferList((byte[])object);
        n8.l(byteBufferList);
    }

    private void N(boolean bl, boolean bl2) {
        com.transsion.transfer.androidasync.j j8 = this.b;
        f0$a f0$a = new f0$a(this, j8);
        this.e = f0$a;
        f0$a.L(bl);
        this.e.K(bl2);
        com.transsion.transfer.androidasync.j j9 = this.b;
        bl = j9.isPaused();
        if (bl) {
            j9 = this.b;
            j9.resume();
        }
    }

    private static byte[] O(UUID object) {
        byte[] byArray = new byte[16];
        LongBuffer longBuffer = ByteBuffer.wrap(byArray).asLongBuffer();
        long l8 = ((UUID)object).getMostSignificantBits();
        long l9 = ((UUID)object).getLeastSignificantBits();
        object = new long[2];
        object[0] = l8;
        object[1] = l9;
        longBuffer.put((long[])object);
        return byArray;
    }

    public static /* synthetic */ void f(f0 f02, String string2) {
        f02.L(string2);
    }

    public static /* synthetic */ void g(f0 f02, String string2) {
        f02.H(string2);
    }

    public static /* synthetic */ void j(f0 f02, byte[] byArray) {
        f02.K(byArray);
    }

    static /* bridge */ /* synthetic */ b0$a k(f0 f02) {
        f02.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ b0$b m(f0 f02) {
        return f02.i;
    }

    static /* bridge */ /* synthetic */ com.transsion.transfer.androidasync.j q(f0 f02) {
        return f02.b;
    }

    static /* bridge */ /* synthetic */ b0$c r(f0 f02) {
        return f02.g;
    }

    static /* bridge */ /* synthetic */ void u(f0 f02, ByteBufferList byteBufferList) {
        f02.y(byteBufferList);
    }

    private static String w(String object) {
        Object object2;
        Object object3 = "SHA-1";
        try {
            object3 = MessageDigest.getInstance((String)object3);
            object2 = "iso-8859-1";
        }
        catch (Exception exception) {
            return null;
        }
        object2 = ((String)object).getBytes((String)object2);
        int n8 = ((String)object).length();
        ((MessageDigest)object3).update((byte[])object2, 0, n8);
        object = ((MessageDigest)object3).digest();
        int n9 = 2;
        return Base64.encodeToString((byte[])object, n9);
    }

    private void y(ByteBufferList object) {
        int n8;
        LinkedList linkedList = this.a;
        if (linkedList == null) {
            a0.a(this, (ByteBufferList)object);
            int n9 = ((ByteBufferList)object).C();
            if (n9 > 0) {
                this.a = linkedList = new LinkedList();
                linkedList.add(object);
            }
            return;
        }
        while ((n8 = this.isPaused()) == 0) {
            object = (ByteBufferList)this.a.remove();
            a0.a(this, (ByteBufferList)object);
            int n10 = ((ByteBufferList)object).C();
            if (n10 <= 0) continue;
            linkedList = this.a;
            linkedList.add(0, object);
        }
        object = this.a;
        n8 = ((LinkedList)object).size();
        if (n8 == 0) {
            n8 = 0;
            object = null;
            this.a = null;
        }
    }

    public void A(String string2) {
        AsyncServer asyncServer = this.a();
        c0 c02 = new c0(this, string2);
        asyncServer.D(c02);
    }

    public void G(b0$b b0$b) {
        this.i = b0$b;
    }

    public bv.d I() {
        return this.h;
    }

    public void J(b0$c b0$c) {
        this.g = b0$c;
    }

    public void M(byte[] byArray) {
        AsyncServer asyncServer = this.a();
        d0 d02 = new d0(this, byArray);
        asyncServer.D(d02);
    }

    public AsyncServer a() {
        return this.b.a();
    }

    public void close() {
        this.b.close();
    }

    public void d() {
        this.b.d();
    }

    public bv.j i() {
        return this.c.i();
    }

    public boolean isOpen() {
        return this.b.isOpen();
    }

    public boolean isPaused() {
        return this.b.isPaused();
    }

    public void l(ByteBufferList object) {
        object = ((ByteBufferList)object).l();
        this.M((byte[])object);
    }

    public void o(bv.j j8) {
        this.c.o(j8);
    }

    public void p(a a9) {
        this.b.p(a9);
    }

    public void pause() {
        this.b.pause();
    }

    public void resume() {
        this.b.resume();
    }

    public void s(a a9) {
        this.f = a9;
    }

    public void send(String string2) {
        AsyncServer asyncServer = this.a();
        e0 e02 = new e0(this, string2);
        asyncServer.D(e02);
    }

    public void t(bv.d d9) {
        this.h = d9;
    }

    public String v() {
        return null;
    }
}

