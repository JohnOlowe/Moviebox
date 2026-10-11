/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.stream;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public abstract class a
implements d,
bv.a {
    private OutputStream a;

    public a(OutputStream outputStream) {
        this.a = outputStream;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void F(p object, ByteBufferList byteBufferList) {
        Throwable throwable2;
        block6: {
            block5: {
                try {
                    int n8;
                    while ((n8 = byteBufferList.E()) > 0) {
                        object = byteBufferList.D();
                        OutputStream outputStream = this.a;
                        byte[] byArray = ((ByteBuffer)object).array();
                        int n9 = ((ByteBuffer)object).arrayOffset();
                        int n10 = ((Buffer)object).position();
                        n9 += n10;
                        n10 = ((Buffer)object).remaining();
                        outputStream.write(byArray, n9, n10);
                        ByteBufferList.A((ByteBuffer)object);
                    }
                    break block5;
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                catch (Exception exception) {}
                {
                    this.g(exception);
                }
            }
            byteBufferList.B();
            return;
        }
        byteBufferList.B();
        throw throwable2;
    }

    public void g(Exception exception) {
        exception.printStackTrace();
    }
}

