package com.transsion.http.d;

import java.util.UUID;

/* compiled from: source */
public enum a {
    FORM("application/x-www-form-urlencoded"),
    JSON("application/json"),
    FILE("multipart/form-data;boundary=--" + UUID.randomUUID().toString());
    

    /* renamed from: d  reason: collision with root package name */
    private final String f54977d;

    static {
        FORM = new a("FORM", 0, "application/x-www-form-urlencoded");
        JSON = new a("JSON", 1, "application/json");
        FILE = new a("FILE", 2, "multipart/form-data;boundary=--" + UUID.randomUUID().toString());
    }

    private a(String str) {
        this.f54977d = str;
    }

    public String toString() {
        return this.f54977d;
    }
}
