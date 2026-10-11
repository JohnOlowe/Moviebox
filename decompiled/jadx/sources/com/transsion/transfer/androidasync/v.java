package com.transsion.transfer.androidasync;

import bv.d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: source */
public class v implements d {

    /* renamed from: a  reason: collision with root package name */
    Charset f67704a;

    /* renamed from: b  reason: collision with root package name */
    ByteBufferList f67705b;

    /* renamed from: c  reason: collision with root package name */
    a f67706c;

    /* compiled from: source */
    public interface a {
        void a(String str);
    }

    public v() {
        this((Charset) null);
    }

    public void F(p pVar, ByteBufferList byteBufferList) {
        ByteBuffer allocate = ByteBuffer.allocate(byteBufferList.C());
        while (byteBufferList.C() > 0) {
            byte e11 = byteBufferList.e();
            if (e11 == 10) {
                allocate.flip();
                this.f67705b.a(allocate);
                this.f67706c.a(this.f67705b.z(this.f67704a));
                this.f67705b = new ByteBufferList();
                return;
            }
            allocate.put(e11);
        }
        allocate.flip();
        this.f67705b.a(allocate);
    }

    public void a(a aVar) {
        this.f67706c = aVar;
    }

    public v(Charset charset) {
        this.f67705b = new ByteBufferList();
        this.f67704a = charset;
    }
}
