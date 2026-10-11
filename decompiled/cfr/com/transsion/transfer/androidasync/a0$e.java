/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.e;
import bv.j;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.util.a;
import com.transsion.transfer.androidasync.util.d;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

class a0$e
implements j {
    int a = 0;
    ByteBufferList b;
    a c;
    final /* synthetic */ s d;
    final /* synthetic */ InputStream e;
    final /* synthetic */ long f;
    final /* synthetic */ bv.a g;
    final /* synthetic */ e h;

    a0$e(s object, InputStream inputStream, long l8, bv.a a9, e e9) {
        this.d = object;
        this.e = inputStream;
        this.f = l8;
        this.g = a9;
        this.h = e9;
        this.b = object = new ByteBufferList();
        object = new a();
        int n8 = (int)Math.min(0x100000L, l8);
        this.c = object = ((a)object).d(n8);
    }

    private void b() {
        this.d.p(null);
        this.d.o(null);
        this.b.B();
        InputStream inputStream = this.e;
        Closeable[] closeableArray = new Closeable[]{inputStream};
        com.transsion.transfer.androidasync.util.d.a(closeableArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        Exception exception2;
        block7: {
            Object object2;
            boolean bl;
            do {
                block4: {
                    int n8;
                    block5: {
                        block6: {
                            int n9;
                            long l8;
                            try {
                                object2 = this.b;
                                bl = ((ByteBufferList)object2).r();
                                if (bl) break block4;
                                object2 = this.c;
                                object2 = ((a)object2).a();
                                l8 = this.f;
                                n9 = this.a;
                            }
                            catch (Exception exception2) {
                                break block7;
                            }
                            long l9 = n9;
                            l8 -= l9;
                            n9 = ((Buffer)object2).capacity();
                            l9 = n9;
                            l8 = Math.min(l8, l9);
                            Object object3 = this.e;
                            Object object4 = ((ByteBuffer)object2).array();
                            n8 = (int)l8;
                            n8 = ((InputStream)object3).read((byte[])object4, 0, n8);
                            n9 = -1;
                            if (n8 == n9) break block5;
                            n9 = this.a;
                            l9 = n9;
                            long l10 = this.f;
                            long l11 = l9 - l10;
                            if ((n9 = (int)(l11 == 0L ? 0 : (l11 < 0L ? -1 : 1))) == 0) break block5;
                            object3 = this.c;
                            long l12 = n8;
                            ((a)object3).e(l12);
                            this.a = n9 = this.a + n8;
                            object4 = this.h;
                            if (object4 == null) break block6;
                            l10 = n9;
                            long l13 = this.f;
                            object4.a(l10, l13);
                        }
                        ((ByteBuffer)object2).position(0);
                        ((ByteBuffer)object2).limit(n8);
                        object = this.b;
                        ((ByteBufferList)object).a((ByteBuffer)object2);
                        break block4;
                    }
                    this.b();
                    object2 = this.g;
                    n8 = 0;
                    object = null;
                    object2.g(null);
                    object2 = this.h;
                    if (object2 == null) return;
                    object2.b(null);
                    return;
                }
                object2 = this.d;
                object = this.b;
                object2.l((ByteBufferList)object);
            } while (!(bl = ((ByteBufferList)(object2 = this.b)).r()));
            return;
        }
        this.b();
        this.g.g(exception2);
        object = this.h;
        if (object == null) return;
        object.b(exception2);
    }
}

