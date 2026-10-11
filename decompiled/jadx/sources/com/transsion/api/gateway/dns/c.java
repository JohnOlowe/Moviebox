package com.transsion.api.gateway.dns;

import com.transsion.api.gateway.config.d;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: source */
public class c {
    private static volatile c INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public static CopyOnWriteArrayList f51836a = new CopyOnWriteArrayList();

    public static c a() {
        if (INSTANCE == null) {
            synchronized (c.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new c();
                        INSTANCE.b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return INSTANCE;
    }

    public final void b() {
        b bVar = new b("apigateway.tmctool.com");
        b bVar2 = new b("apigateway.tmctool.com");
        for (String a11 : d.f51832a) {
            bVar.a(a11, 443);
        }
        for (String a12 : com.transsion.api.gateway.config.c.f51831a) {
            bVar2.a(a12, 443);
        }
        f51836a.add(bVar);
        f51836a.add(bVar2);
    }
}
