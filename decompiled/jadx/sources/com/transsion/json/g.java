package com.transsion.json;

/* compiled from: source */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private final Class f55062a;

    /* renamed from: b  reason: collision with root package name */
    private Object f55063b;

    public g(Class cls) {
        this.f55062a = cls;
    }

    public synchronized Object a() {
        try {
            if (this.f55063b == null) {
                this.f55063b = this.f55062a.newInstance();
            }
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
        return this.f55063b;
    }
}
