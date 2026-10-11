package com.transsion.lib_web.zip.loader;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Context f55163a;

    /* renamed from: b  reason: collision with root package name */
    private final List f55164b;

    /* renamed from: c  reason: collision with root package name */
    private String f55165c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f55166d = "";

    /* renamed from: e  reason: collision with root package name */
    private String f55167e = "";

    public d(Context context, List list) {
        Intrinsics.h(context, "context");
        Intrinsics.h(list, "loaders");
        this.f55163a = context;
        this.f55164b = list;
    }

    public final WebResourceResponse a(WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null) {
            return null;
        }
        for (c a11 : this.f55164b) {
            WebResourceResponse a12 = a11.a(webResourceRequest);
            if (a12 != null) {
                return a12;
            }
        }
        return null;
    }

    public final boolean b() {
        for (c cVar : this.f55164b) {
        }
        return false;
    }
}
