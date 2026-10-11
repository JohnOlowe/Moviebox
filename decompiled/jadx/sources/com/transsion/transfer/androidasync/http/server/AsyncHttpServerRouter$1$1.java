package com.transsion.transfer.androidasync.http.server;

import java.io.File;
import java.util.Comparator;

/* compiled from: source */
class AsyncHttpServerRouter$1$1 implements Comparator<File> {
    final /* synthetic */ m this$1;

    AsyncHttpServerRouter$1$1(m mVar) {
    }

    public int compare(File file, File file2) {
        return file.getName().compareTo(file2.getName());
    }
}
