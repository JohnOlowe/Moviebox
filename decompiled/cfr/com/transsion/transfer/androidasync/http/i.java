/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.http.j;

public class i
extends j {
    public i(Uri uri) {
        super(uri, "POST");
    }

    public i(String object) {
        object = Uri.parse((String)object);
        this((Uri)object);
    }
}

