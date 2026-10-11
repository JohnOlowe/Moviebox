/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.d;
import kotlin.jvm.internal.Intrinsics;

public final class FileDownloadTaskManager$a
implements d {
    FileDownloadTaskManager$a() {
    }

    public void a(String string2) {
        Intrinsics.h(string2, "url");
        FileDownloadTaskManager.e(string2);
    }

    public void b() {
        FileDownloadTaskManager.e(null);
    }
}

