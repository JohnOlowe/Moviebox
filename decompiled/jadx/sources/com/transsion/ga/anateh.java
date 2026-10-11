package com.transsion.ga;

import android.os.Bundle;

/* compiled from: source */
public class anateh extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f53313a = 0;

    /* renamed from: b  reason: collision with root package name */
    private final String f53314b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f53315c;

    public anateh(String str, Throwable th2) {
        super(str, th2);
        this.f53314b = str;
        this.f53315c = null;
    }

    public static void a(String str, Throwable th2) {
        i.a().c(new anateh(str, th2));
    }

    /* access modifiers changed from: package-private */
    public Bundle b() {
        return this.f53315c;
    }

    /* access modifiers changed from: package-private */
    public String a() {
        return this.f53314b;
    }

    public anateh(String str, Bundle bundle) {
        super(str, (Throwable) null);
        this.f53314b = str;
        this.f53315c = bundle;
    }
}
