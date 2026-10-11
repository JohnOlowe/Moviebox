/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.text.TextUtils;
import com.transsion.audio.view.EnFloatingView;
import com.transsion.audio.view.d;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import lj.a;

class EnFloatingView$a
extends a {
    final /* synthetic */ EnFloatingView a;

    EnFloatingView$a(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public void e(DownloadBean object, String object2) {
        String string2;
        boolean bl = ((DownloadBean)object).isVideo();
        if (bl) {
            return;
        }
        object2 = d.k().m();
        String string3 = ((AudioBean)object2).getResourceId();
        boolean bl2 = TextUtils.equals(string3, string2 = ((DownloadBean)object).getResourceId());
        if (!bl2) {
            return;
        }
        string3 = ((AudioBean)object2).getUrl();
        if (string3 != null && (string3 = ((DownloadBean)object).getPath()) != null && (bl2 = (string3 = ((AudioBean)object2).getUrl()).startsWith(string2 = "http"))) {
            object = ((DownloadBean)object).getPath();
            ((AudioBean)object2).setUrl((String)object);
            boolean bl3 = true;
            ((AudioBean)object2).setChangeToLocalPath(bl3);
            object = HistoryListManager.e.b();
            ((HistoryListManager)object).k((AudioBean)object2);
        }
    }
}

