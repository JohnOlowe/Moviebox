/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import com.transsion.transfer.androidasync.util.FileCache;
import java.io.File;
import java.util.Comparator;

class FileCache$1
implements Comparator {
    final /* synthetic */ FileCache this$0;

    FileCache$1(FileCache fileCache) {
    }

    public int compare(File file, File file2) {
        long l8;
        long l9 = file.lastModified();
        long l10 = l9 - (l8 = file2.lastModified());
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            return -1;
        }
        long l12 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l12 > 0) {
            return 1;
        }
        return 0;
    }
}

