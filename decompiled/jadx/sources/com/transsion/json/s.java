package com.transsion.json;

/* compiled from: source */
public class s implements p {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f1929a;

    public s(StringBuilder sb2) {
        this.f1929a = sb2;
    }

    public p a(String str) {
        this.f1929a.append(str);
        return this;
    }

    public int b(String str, int i11, int i12, String str2) {
        this.f1929a.append(str, i11, i12);
        this.f1929a.append(str2);
        return i12 + 1;
    }

    public String toString() {
        return this.f1929a.toString();
    }

    public int a(String str, int i11, int i12) {
        this.f1929a.append(str, i11, i12);
        return i12;
    }
}
