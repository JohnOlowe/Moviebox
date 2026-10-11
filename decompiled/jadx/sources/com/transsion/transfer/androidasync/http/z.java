package com.transsion.transfer.androidasync.http;

import com.google.android.gms.security.ProviderInstaller;
import com.transsion.transfer.androidasync.http.g;
import java.lang.reflect.Field;
import java.util.Hashtable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;

/* compiled from: source */
public class z implements m {

    /* renamed from: a  reason: collision with root package name */
    Hashtable f67662a = new Hashtable();

    /* compiled from: source */
    private static class a implements m {

        /* renamed from: a  reason: collision with root package name */
        Field f67663a;

        /* renamed from: b  reason: collision with root package name */
        Field f67664b;

        /* renamed from: c  reason: collision with root package name */
        Field f67665c;

        /* renamed from: d  reason: collision with root package name */
        Field f67666d;

        /* renamed from: e  reason: collision with root package name */
        boolean f67667e;

        public a(Class cls) {
            try {
                Field declaredField = cls.getSuperclass().getDeclaredField("peerHost");
                this.f67663a = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = cls.getSuperclass().getDeclaredField("peerPort");
                this.f67664b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("sslParameters");
                this.f67665c = declaredField3;
                declaredField3.setAccessible(true);
                Field declaredField4 = this.f67665c.getType().getDeclaredField("useSni");
                this.f67666d = declaredField4;
                declaredField4.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
        }

        public SSLEngine a(SSLContext sSLContext, String str, int i11) {
            return null;
        }

        public void b(SSLEngine sSLEngine, g.a aVar, String str, int i11) {
            if (this.f67666d != null && !this.f67667e) {
                try {
                    this.f67663a.set(sSLEngine, str);
                    this.f67664b.set(sSLEngine, Integer.valueOf(i11));
                    this.f67666d.set(this.f67665c.get(sSLEngine), Boolean.TRUE);
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public SSLEngine a(SSLContext sSLContext, String str, int i11) {
        ProviderInstaller.PROVIDER_NAME.equals(sSLContext.getProvider().getName());
        return sSLContext.createSSLEngine(str, i11);
    }

    public void b(SSLEngine sSLEngine, g.a aVar, String str, int i11) {
        c(sSLEngine).b(sSLEngine, aVar, str, i11);
    }

    /* access modifiers changed from: package-private */
    public a c(SSLEngine sSLEngine) {
        String canonicalName = sSLEngine.getClass().getCanonicalName();
        a aVar = (a) this.f67662a.get(canonicalName);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(sSLEngine.getClass());
        this.f67662a.put(canonicalName, aVar2);
        return aVar2;
    }
}
