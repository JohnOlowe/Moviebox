/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.Multimap$c;
import java.net.URLDecoder;

class Multimap$b
implements Multimap$c {
    Multimap$b() {
    }

    public String decode(String string2) {
        return URLDecoder.decode(string2);
    }
}

