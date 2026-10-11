package com.transsion.transfer.androidasync;

/* compiled from: source */
public abstract class u extends n {
    public u(s sVar) {
        super(sVar);
        q(0);
    }

    /* access modifiers changed from: protected */
    public void j(ByteBufferList byteBufferList) {
        ByteBufferList s11 = s(byteBufferList);
        if (s11 != byteBufferList) {
            byteBufferList.B();
            s11.f(byteBufferList);
        }
    }

    public abstract ByteBufferList s(ByteBufferList byteBufferList);
}
