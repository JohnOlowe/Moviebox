/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subroom.activity.MainActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class MainActivity$routerToDownloadsFragment$1$a
implements c {
    final /* synthetic */ MainActivity a;

    MainActivity$routerToDownloadsFragment$1$a(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public final Object a(DownloadBean object, Continuation continuation) {
        object = this.a;
        int n8 = MainActivity.A0((MainActivity)object, "DOWNLOADS", -1);
        MainActivity.D0((MainActivity)object, n8);
        return Unit.a;
    }
}

