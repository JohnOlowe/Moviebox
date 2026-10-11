/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public final void a(Context context, String object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(object, "filePath");
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        File file = new File((String)object);
        object = Uri.fromFile(file);
        intent.setData((Uri)object);
        context.sendBroadcast(intent);
    }
}

