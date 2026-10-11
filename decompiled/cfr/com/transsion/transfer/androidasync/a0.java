/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import bv.d;
import bv.e;
import bv.j;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0$a;
import com.transsion.transfer.androidasync.a0$b;
import com.transsion.transfer.androidasync.a0$c;
import com.transsion.transfer.androidasync.a0$d;
import com.transsion.transfer.androidasync.a0$e;
import com.transsion.transfer.androidasync.a0$f;
import com.transsion.transfer.androidasync.a0$g;
import com.transsion.transfer.androidasync.a0$h;
import com.transsion.transfer.androidasync.a0$i;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;

public class a0 {
    public static boolean a;

    public static void a(p object, ByteBufferList byteBufferList) {
        String string2;
        Object object2;
        int n8;
        Object object3;
        block3: {
            int n9;
            object3 = null;
            do {
                n8 = object.isPaused();
                string2 = "handler: ";
                if (n8 != 0 || (object3 = object.I()) == null || (n8 = byteBufferList.C()) <= 0) break block3;
                object3.F((p)object, byteBufferList);
            } while (n8 != (n9 = byteBufferList.C()) || object3 != (object2 = object.I()) || (n8 = (int)(object.isPaused() ? 1 : 0)) != 0);
            object = System.out;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(object3);
            object3 = ((StringBuilder)object2).toString();
            ((PrintStream)object).println((String)object3);
            byteBufferList.B();
            boolean bl = a;
            if (bl) {
                return;
            }
            object = new RuntimeException("mDataHandler failed to consume data, yet remains the mDataHandler.");
            throw object;
        }
        n8 = byteBufferList.C();
        if (n8 != 0 && (n8 = (int)(object.isPaused() ? 1 : 0)) == 0) {
            object2 = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            ((PrintStream)object2).println((String)object3);
            object3 = new StringBuilder();
            string2 = "emitter: ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(object);
            object = ((StringBuilder)object3).toString();
            ((PrintStream)object2).println((String)object);
            byteBufferList.B();
        }
    }

    public static void b(a a9, Exception exception) {
        if (a9 != null) {
            a9.g(exception);
        }
    }

    public static void c(p object, s s8, a a9) {
        Object object2 = new a0$f(s8);
        object.t((d)object2);
        object2 = new a0$g((p)object);
        s8.o((j)object2);
        object2 = new a0$h((p)object, s8, a9);
        object.s((a)object2);
        object = new a0$i((a)object2);
        s8.p((a)object);
    }

    public static void d(InputStream inputStream, long l8, s s8, a object) {
        a0$b a0$b = new a0$b((a)object);
        object = new a0$c(s8, inputStream, l8, a0$b);
        s8.o((j)object);
        s8.p(a0$b);
        object.a();
    }

    public static void e(InputStream inputStream, long l8, s s8, a object, e e9) {
        a0$d a0$d = new a0$d((a)object);
        object = new a0$e(s8, inputStream, l8, a0$d, e9);
        s8.o((j)object);
        s8.p(a0$d);
        object.a();
    }

    public static void f(InputStream inputStream, s s8, a a9) {
        a0.d(inputStream, Integer.MAX_VALUE, s8, a9);
    }

    public static void g(s s8, ByteBufferList byteBufferList, a a9) {
        a0$a a0$a = new a0$a(s8, byteBufferList, a9);
        s8.o(a0$a);
        a0$a.a();
    }

    public static void h(s s8, byte[] object, a a9) {
        ByteBuffer byteBuffer = ByteBufferList.t(((byte[])object).length);
        byteBuffer.put((byte[])object);
        byteBuffer.flip();
        object = new ByteBufferList;
        ((ByteBufferList)object)();
        ((ByteBufferList)object).a(byteBuffer);
        a0.g(s8, (ByteBufferList)object, a9);
    }
}

