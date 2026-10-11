package com.transsion.json.b;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: source */
public class p extends ConcurrentHashMap<Class, n> {

    /* renamed from: a  reason: collision with root package name */
    private p f1868a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f1869b;

    /* compiled from: source */
    class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1870a;

        a() {
        }

        public void a(boolean z10) {
            this.f1870a = z10;
        }

        public boolean b() {
            return this.f1870a;
        }
    }

    public p() {
    }

    public n a(Object obj) {
        p pVar;
        a aVar = new a();
        Class<?> cls = obj == null ? Void.TYPE : obj.getClass();
        n a11 = a(cls, cls, aVar);
        if (!(a11 != null || (pVar = this.f1868a) == null || (a11 = pVar.a(obj)) == null)) {
            a(obj == null ? Void.TYPE : obj.getClass(), a11);
        }
        if (!aVar.b()) {
            a(cls, a11);
        }
        return a11;
    }

    public p(p pVar) {
        this.f1868a = pVar;
    }

    private n a(Class cls, Class cls2, a aVar) {
        if (cls == null) {
            return null;
        }
        if (containsKey(cls)) {
            if (cls != cls2) {
                aVar.a(false);
            }
            return (n) get(cls);
        } else if (cls.isArray()) {
            aVar.a(false);
            return (n) get(Arrays.class);
        } else {
            for (Class a11 : cls.getInterfaces()) {
                n a12 = a(a11, cls2, aVar);
                if (a12 != null) {
                    return a12;
                }
            }
            return a(cls.getSuperclass(), cls2, aVar);
        }
    }

    public n a(Class cls, n nVar) {
        if (!this.f1869b) {
            put(cls, nVar);
        }
        return nVar;
    }
}
