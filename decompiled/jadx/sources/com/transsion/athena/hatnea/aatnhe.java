package com.transsion.athena.hatnea;

import java.util.List;

/* compiled from: source */
public class aatnhe {

    /* renamed from: a  reason: collision with root package name */
    public int f52054a;

    /* renamed from: b  reason: collision with root package name */
    public String f52055b;

    /* renamed from: c  reason: collision with root package name */
    public List<athena> f52056c;

    /* renamed from: d  reason: collision with root package name */
    public String f52057d;

    /* compiled from: source */
    public static class athena {

        /* renamed from: a  reason: collision with root package name */
        public int f52058a;

        /* renamed from: b  reason: collision with root package name */
        public int f52059b;

        /* renamed from: c  reason: collision with root package name */
        public long f52060c;

        athena(int i11, int i12, long j11) {
            this.f52058a = i11;
            this.f52059b = i12;
            this.f52060c = j11;
        }

        public String a() {
            return this.f52059b + "-" + this.f52060c;
        }

        public String toString() {
            return "{appId=" + this.f52058a + ", type=" + this.f52059b + ", version=" + this.f52060c + '}';
        }
    }

    aatnhe() {
    }

    aatnhe(String str) {
        this.f52057d = str;
    }
}
