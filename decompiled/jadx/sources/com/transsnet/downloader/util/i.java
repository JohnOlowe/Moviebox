package com.transsnet.downloader.util;

import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f71911a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static String f71912b = "";

    /* renamed from: c  reason: collision with root package name */
    private static long f71913c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f71914d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f71915e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f71916f;

    /* renamed from: g  reason: collision with root package name */
    private static String f71917g = "";

    /* renamed from: h  reason: collision with root package name */
    private static final ConcurrentHashMap f71918h = new ConcurrentHashMap();

    private i() {
    }

    public final Map a() {
        if (f71914d) {
            c(PrepareException.ERROR_NO_URL);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap concurrentHashMap = f71918h;
        linkedHashMap.putAll(concurrentHashMap);
        concurrentHashMap.clear();
        f71915e = false;
        f71916f = false;
        return linkedHashMap;
    }

    public final void b(String str) {
        Intrinsics.h(str, "step");
        if (f71914d && !Intrinsics.c(f71917g, str)) {
            if (Intrinsics.c(str, "4")) {
                if (!f71915e) {
                    f71915e = true;
                } else {
                    return;
                }
            }
            if (Intrinsics.c(str, "3")) {
                if (!f71916f) {
                    f71916f = true;
                } else {
                    return;
                }
            }
            f71917g = str;
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "DownloadProxyLog", "logPoint, step = " + str, false, 4, (Object) null);
            long currentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap = f71918h;
            String str2 = f71912b;
            concurrentHashMap.put("delay_step_" + str2 + "_" + str, Long.valueOf(currentTimeMillis - f71913c));
            f71912b = str;
            f71913c = currentTimeMillis;
        }
    }

    public final void c(String str) {
        Intrinsics.h(str, "step");
        a.C0299a aVar = a.f27369a;
        a.C0299a.v(aVar, "DownloadProxyLog", "onFinish, step = " + str, false, 4, (Object) null);
        b(str);
        f71914d = false;
        f71913c = 0;
    }

    public final void d(String str) {
        Intrinsics.h(str, "step");
        a.C0299a aVar = a.f27369a;
        a.C0299a.v(aVar, "DownloadProxyLog", "onStart, step = " + str, false, 4, (Object) null);
        f71914d = true;
        f71912b = str;
        f71913c = System.currentTimeMillis();
        f71918h.clear();
    }
}
