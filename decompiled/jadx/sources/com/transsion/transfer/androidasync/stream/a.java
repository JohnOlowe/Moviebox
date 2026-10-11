package com.transsion.transfer.androidasync.stream;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: source */
public abstract class a implements d, bv.a {

    /* renamed from: a  reason: collision with root package name */
    private OutputStream f67684a;

    public a(OutputStream outputStream) {
        this.f67684a = outputStream;
    }

    public void F(p pVar, ByteBufferList byteBufferList) {
        while (byteBufferList.E() > 0) {
            try {
                ByteBuffer D = byteBufferList.D();
                this.f67684a.write(D.array(), D.arrayOffset() + D.position(), D.remaining());
                ByteBufferList.A(D);
            } catch (Exception e11) {
                g(e11);
            } catch (Throwable th2) {
                byteBufferList.B();
                throw th2;
            }
        }
        byteBufferList.B();
    }

    public void g(Exception exc) {
        exc.printStackTrace();
    }
}
