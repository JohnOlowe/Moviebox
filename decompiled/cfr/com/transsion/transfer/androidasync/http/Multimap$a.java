/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.http.Multimap$c;

class Multimap$a
implements Multimap$c {
    Multimap$a() {
    }

    public String decode(String string2) {
        return Uri.decode(string2);
    }
}

