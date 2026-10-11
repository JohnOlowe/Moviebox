/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import com.transsion.compressor.image.c;
import com.transsion.compressor.image.h$a;
import java.io.FileInputStream;
import java.io.InputStream;

class h$a$a
extends c {
    final /* synthetic */ String b;
    final /* synthetic */ h$a c;

    h$a$a(h$a h$a, String string2) {
        this.c = h$a;
        this.b = string2;
    }

    public InputStream a() {
        String string2 = this.b;
        FileInputStream fileInputStream = new FileInputStream(string2);
        return fileInputStream;
    }

    public String getPath() {
        return this.b;
    }
}

