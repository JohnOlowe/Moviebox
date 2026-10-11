/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.content.Context;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import com.transsnet.downloader.manager.g;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class p$a {
    private p$a() {
    }

    public /* synthetic */ p$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ g b(p$a p$a, Context context, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            context = null;
        }
        return p$a.a(context);
    }

    public final g a(Context context) {
        return DownloadManagerImpl.y.a();
    }
}

