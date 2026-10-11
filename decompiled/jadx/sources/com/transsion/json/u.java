package com.transsion.json;

/* compiled from: source */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private a f1933a;

    /* renamed from: b  reason: collision with root package name */
    private int f1934b = 0;

    /* renamed from: c  reason: collision with root package name */
    private String f1935c;

    public u(a aVar) {
        this.f1933a = aVar;
    }

    public void a() {
        this.f1934b = Math.max(this.f1934b - 1, 0);
    }

    public void b(String str) {
        this.f1935c = str;
    }

    public a c() {
        return this.f1933a;
    }

    public void d() {
        this.f1934b++;
    }

    public boolean e() {
        if (this.f1934b != 0) {
            return true;
        }
        return false;
    }
}
