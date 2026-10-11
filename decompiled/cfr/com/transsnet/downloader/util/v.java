/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ String b;

    public /* synthetic */ v(List list2, String string2) {
        this.a = list2;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        List list2 = this.a;
        String string2 = this.b;
        object = (String)object;
        return LocalVideoNotExistUtil.b(list2, string2, (String)object);
    }
}

