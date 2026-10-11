/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.http.server.m;
import java.io.File;
import java.util.Comparator;

class AsyncHttpServerRouter$1$1
implements Comparator {
    final /* synthetic */ m this$1;

    AsyncHttpServerRouter$1$1(m m8) {
    }

    public int compare(File object, File object2) {
        object = ((File)object).getName();
        object2 = ((File)object2).getName();
        return ((String)object).compareTo((String)object2);
    }
}

