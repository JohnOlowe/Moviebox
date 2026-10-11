package com.transsion.lib_web.zip.loader;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55159a = a.f55160a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f55160a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final HashMap f55161b = MapsKt.j(new Pair(OSSHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*"), new Pair("Access-Control-Allow-Credentials", "*"));

        /* renamed from: c  reason: collision with root package name */
        private static final String f55162c = "versionCode";

        private a() {
        }

        public final HashMap a() {
            return f55161b;
        }
    }

    /* compiled from: source */
    public static final class b {
        public static Map a(c cVar, Map map) {
            Intrinsics.h(map, "headers");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(c.f55159a.a());
            return linkedHashMap;
        }
    }

    WebResourceResponse a(WebResourceRequest webResourceRequest);
}
