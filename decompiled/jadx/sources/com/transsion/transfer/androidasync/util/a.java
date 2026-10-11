package com.transsion.transfer.androidasync.util;

import com.transsion.transfer.androidasync.ByteBufferList;
import java.nio.ByteBuffer;

/* compiled from: source */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final int f67697a = ByteBufferList.f67300f;

    /* renamed from: b  reason: collision with root package name */
    int f67698b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f67699c = 4096;

    public ByteBuffer a() {
        return b(this.f67698b);
    }

    public ByteBuffer b(int i11) {
        return ByteBufferList.t(Math.min(Math.max(i11, this.f67699c), this.f67697a));
    }

    public int c() {
        return this.f67699c;
    }

    public a d(int i11) {
        this.f67699c = Math.max(0, i11);
        return this;
    }

    public void e(long j11) {
        this.f67698b = ((int) j11) * 2;
    }
}
