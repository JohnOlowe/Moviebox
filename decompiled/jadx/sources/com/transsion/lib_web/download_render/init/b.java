package com.transsion.lib_web.download_render.init;

import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.c;
import com.transsion.lib_web.download_render.data.PageListData;

/* compiled from: source */
public final class b implements c {
    public void invoke() {
        PageListData l11 = c.f55124a.l();
        if (l11 != null) {
            FileDownloadTaskManager.f55104a.g(l11.getH5Pages());
        }
    }
}
