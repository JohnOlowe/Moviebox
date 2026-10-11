/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.v$a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public class v
implements d {
    Charset a;
    ByteBufferList b;
    v$a c;

    public v() {
        this(null);
    }

    public v(Charset charset) {
        ByteBufferList byteBufferList;
        this.b = byteBufferList = new ByteBufferList();
        this.a = charset;
    }

    public void F(p object, ByteBufferList object2) {
        byte by;
        int n8 = ((ByteBufferList)object2).C();
        object = ByteBuffer.allocate(n8);
        while ((by = ((ByteBufferList)object2).C()) > 0) {
            byte by2;
            by = ((ByteBufferList)object2).e();
            if (by == (by2 = 10)) {
                ((ByteBuffer)object).flip();
                this.b.a((ByteBuffer)object);
                object = this.c;
                object2 = this.b;
                Charset charset = this.a;
                object2 = ((ByteBufferList)object2).z(charset);
                object.a((String)object2);
                this.b = object = new ByteBufferList();
                return;
            }
            ((ByteBuffer)object).put(by);
        }
        ((ByteBuffer)object).flip();
        this.b.a((ByteBuffer)object);
    }

    public void a(v$a v$a) {
        this.c = v$a;
    }
}

