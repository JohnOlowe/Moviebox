package com.transsion.transfer.androidasync.http.filter;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.t;

/* compiled from: source */
public class ChunkedInputFilter extends t {

    /* renamed from: g  reason: collision with root package name */
    private int f67482g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f67483h = 0;

    /* renamed from: i  reason: collision with root package name */
    private State f67484i = State.CHUNK_LEN;

    /* renamed from: j  reason: collision with root package name */
    ByteBufferList f67485j = new ByteBufferList();

    /* compiled from: source */
    private enum State {
        CHUNK_LEN,
        CHUNK_LEN_CR,
        CHUNK_LEN_CRLF,
        CHUNK,
        CHUNK_CR,
        CHUNK_CRLF,
        COMPLETE,
        ERROR
    }

    /* compiled from: source */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f67486a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State[] r0 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f67486a = r0
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.CHUNK_LEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f67486a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.CHUNK_LEN_CR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f67486a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.CHUNK     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f67486a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.CHUNK_CR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f67486a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.CHUNK_CRLF     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f67486a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State r1 = com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.State.COMPLETE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter.a.<clinit>():void");
        }
    }

    private boolean O(char c11, char c12) {
        if (c11 == c12) {
            return true;
        }
        this.f67484i = State.ERROR;
        M(new ChunkedDataException(c12 + " was expected, got " + c11));
        return false;
    }

    private boolean P(char c11) {
        return O(c11, 13);
    }

    private boolean Q(char c11) {
        return O(c11, 10);
    }

    public void F(p pVar, ByteBufferList byteBufferList) {
        if (this.f67484i == State.ERROR) {
            byteBufferList.B();
            return;
        }
        while (byteBufferList.C() > 0) {
            try {
                switch (a.f67486a[this.f67484i.ordinal()]) {
                    case 1:
                        char m11 = byteBufferList.m();
                        if (m11 == 13) {
                            this.f67484i = State.CHUNK_LEN_CR;
                        } else {
                            int i11 = this.f67482g * 16;
                            this.f67482g = i11;
                            if (m11 >= 'a' && m11 <= 'f') {
                                this.f67482g = i11 + (m11 - 'W');
                            } else if (m11 >= '0' && m11 <= '9') {
                                this.f67482g = i11 + (m11 - '0');
                            } else if (m11 < 'A' || m11 > 'F') {
                                M(new ChunkedDataException("invalid chunk length: " + m11));
                                return;
                            } else {
                                this.f67482g = i11 + (m11 - '7');
                            }
                        }
                        this.f67483h = this.f67482g;
                        break;
                    case 2:
                        if (Q(byteBufferList.m())) {
                            this.f67484i = State.CHUNK;
                            break;
                        } else {
                            return;
                        }
                    case 3:
                        int min = Math.min(this.f67483h, byteBufferList.C());
                        int i12 = this.f67483h - min;
                        this.f67483h = i12;
                        if (i12 == 0) {
                            this.f67484i = State.CHUNK_CR;
                        }
                        if (min != 0) {
                            byteBufferList.g(this.f67485j, min);
                            a0.a(this, this.f67485j);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (P(byteBufferList.m())) {
                            this.f67484i = State.CHUNK_CRLF;
                            break;
                        } else {
                            return;
                        }
                    case 5:
                        if (Q(byteBufferList.m())) {
                            if (this.f67482g > 0) {
                                this.f67484i = State.CHUNK_LEN;
                            } else {
                                this.f67484i = State.COMPLETE;
                                M((Exception) null);
                            }
                            this.f67482g = 0;
                            break;
                        } else {
                            return;
                        }
                    case 6:
                        return;
                }
            } catch (Exception e11) {
                M(e11);
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void M(Exception exc) {
        if (exc == null && this.f67484i != State.COMPLETE) {
            exc = new ChunkedDataException("chunked input ended before final chunk");
        }
        super.M(exc);
    }
}
