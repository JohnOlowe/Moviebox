/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.loader;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.transsion.lib_web.zip.loader.c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    private final Context a;
    private final List b;
    private String c;
    private String d;
    private String e;

    public d(Context object, List list2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(list2, "loaders");
        this.a = object;
        this.b = list2;
        this.c = object = "";
        this.d = object;
        this.e = object;
    }

    public final WebResourceResponse a(WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null) {
            boolean bl;
            Iterator iterator = ((Iterable)this.b).iterator();
            while (bl = iterator.hasNext()) {
                WebResourceResponse webResourceResponse = ((c)iterator.next()).a(webResourceRequest);
                if (webResourceResponse == null) continue;
                return webResourceResponse;
            }
        }
        return null;
    }

    public final boolean b() {
        boolean bl;
        Iterator iterator = ((Iterable)this.b).iterator();
        while (bl = iterator.hasNext()) {
            c cfr_ignored_0 = (c)iterator.next();
        }
        return false;
    }
}

