/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import ok.b$a;
import ok.c;
import uh.b;

public final class DownloadTaskControlManagerDialog$a
implements ok.b {
    final /* synthetic */ DownloadTaskControlManagerDialog a;

    DownloadTaskControlManagerDialog$a(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog) {
        this.a = downloadTaskControlManagerDialog;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
        c c9 = c.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> interception() --> onFail() --> \u5931\u8d25\u4e86");
        string2 = stringBuilder.toString();
        c9.a(string2);
    }

    public void onSuccess() {
        Object object = c.a;
        Object object2 = this.a.getClassTag();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> checkRights --> onSuccess() --> \u6210\u529f\u4e86");
        object2 = ((StringBuilder)object3).toString();
        ((c)object).a((String)object2);
        object = new oy.c();
        int n8 = 0;
        object2 = new Object[]{};
        object3 = IMemberApi.class;
        object2 = (IMemberApi)TheRouter.d((Class)object3, (Object[])object2);
        int n9 = 1;
        n8 = object2 != null ? object2.D() : n9;
        ((oy.c)object).m(n8);
        object2 = p.a;
        p$a.b((p$a)object2, null, n9, null).r((oy.c)object);
        p$a.b((p$a)object2, null, n9, null).w();
        object = b.a;
        n8 = R$string.download_task_control_manager_start_mul;
        ((uh.b$a)object).d(n8);
        this.a.dismissAllowingStateLoss();
    }
}

