package com.transsion.lib_web.download_render.utils;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f55147a = new e();

    private e() {
    }

    public final String a(String str) {
        Intrinsics.h(str, "url");
        String uri = Uri.parse(str).buildUpon().clearQuery().build().toString();
        Intrinsics.g(uri, "toString(...)");
        return uri;
    }
}
