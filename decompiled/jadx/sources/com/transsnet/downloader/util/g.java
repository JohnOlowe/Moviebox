package com.transsnet.downloader.util;

import android.content.Intent;
import com.blankj.utilcode.util.Utils;
import com.transsnet.downloader.util.DocumentsUtils;

/* compiled from: source */
public final /* synthetic */ class g implements Utils.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f71909a;

    public /* synthetic */ g(String str) {
        this.f71909a = str;
    }

    public final void accept(Object obj) {
        DocumentsUtils.DocumentsPermissionTransActivityImpl.a.d(this.f71909a, (Intent) obj);
    }
}
