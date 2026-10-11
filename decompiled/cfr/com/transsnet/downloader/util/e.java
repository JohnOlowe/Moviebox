/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.net.Uri;
import com.transsnet.downloader.util.DocumentsUtils;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ e(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        object = (Uri)object;
        return DocumentsUtils.a(function1, (Uri)object);
    }
}

