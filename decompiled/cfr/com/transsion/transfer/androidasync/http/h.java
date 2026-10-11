/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.http.j;

public class h
extends j {
    public h(String object) {
        object = Uri.parse((String)object);
        super((Uri)object, "GET");
    }
}

