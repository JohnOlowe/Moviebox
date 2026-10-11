package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.e;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.s;
import java.io.File;

/* compiled from: source */
public interface d extends s, a {
    String E();

    int b();

    d c(int i11);

    void d();

    Headers getHeaders();

    void n(File file, e eVar);

    void send(String str);

    void x();
}
