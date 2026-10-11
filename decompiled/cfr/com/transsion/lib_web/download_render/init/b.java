/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.init;

import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.init.c;
import java.util.List;

public final class b
implements c {
    public void invoke() {
        Object object = com.transsion.lib_web.download_render.c.a.l();
        if (object == null) {
            return;
        }
        FileDownloadTaskManager fileDownloadTaskManager = FileDownloadTaskManager.a;
        object = ((PageListData)object).getH5Pages();
        fileDownloadTaskManager.g((List)object);
    }
}

