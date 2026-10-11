package com.transsion.athena.taaneh;

import java.io.File;
import java.util.Comparator;

/* compiled from: source */
class anateh implements Comparator<File> {
    anateh() {
    }

    public int compare(Object obj, Object obj2) {
        File file = (File) obj;
        File file2 = (File) obj2;
        if (file.lastModified() < file2.lastModified()) {
            return -1;
        }
        if (file.lastModified() == file2.lastModified()) {
            return 0;
        }
        return 1;
    }
}
