/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Intent;
import com.blankj.utilcode.util.Utils$b;
import com.transsnet.downloader.util.DocumentsUtils$DocumentsPermissionTransActivityImpl$a;

public final class g
implements Utils$b {
    public final /* synthetic */ String a;

    public /* synthetic */ g(String string2) {
        this.a = string2;
    }

    public final void accept(Object object) {
        String string2 = this.a;
        object = (Intent)object;
        DocumentsUtils$DocumentsPermissionTransActivityImpl$a.a(string2, (Intent)object);
    }
}

