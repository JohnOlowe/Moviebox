/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import lg.a$a;
import sg.a;

public final class DownloadListManager$b
extends a {
    final /* synthetic */ DownloadListManager d;

    DownloadListManager$b(DownloadListManager downloadListManager) {
        this.d = downloadListManager;
    }

    public void a(String object, String charSequence) {
        boolean bl;
        a$a a$a = lg.a.a;
        object = this.d.Q();
        if (object == null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("url download, get config failure, liveData is null = ");
        ((StringBuilder)charSequence).append(bl);
        String string2 = ((StringBuilder)charSequence).toString();
        int n8 = 4;
        String string3 = "downloadAna";
        a$a.f(a$a, string3, string2, false, n8, null);
        object = this.d.Q();
        if (object != null) {
            charSequence = null;
            ((b0)object).n(null);
        }
    }

    public void e(DownloadUrlBean downloadUrlBean) {
        boolean bl;
        Object object = lg.a.a;
        Object object2 = this.d.Q();
        if (object2 == null) {
            bl = true;
        } else {
            bl = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("url download, get config success, liveData is null = ");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        int n8 = 4;
        object2 = "downloadAna";
        a$a.v((a$a)object, (String)object2, (String)charSequence, false, n8, null);
        object = this.d.Q();
        if (object != null) {
            ((b0)object).n(downloadUrlBean);
        }
    }
}

