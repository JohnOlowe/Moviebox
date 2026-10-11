package com.transsion.athena.aatnhe;

import android.text.TextUtils;
import java.util.Objects;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    public String f51848a;

    /* renamed from: b  reason: collision with root package name */
    public String f51849b;

    /* renamed from: c  reason: collision with root package name */
    public int f51850c;

    /* renamed from: d  reason: collision with root package name */
    public int f51851d;

    /* renamed from: e  reason: collision with root package name */
    public int f51852e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f51853f;

    public athena() {
    }

    public String a() {
        return this.f51848a + "-" + this.f51849b + "-" + this.f51851d + "-" + this.f51850c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof athena) {
            return TextUtils.equals(a(), ((athena) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f51848a, this.f51849b, Integer.valueOf(this.f51850c), Integer.valueOf(this.f51851d), Integer.valueOf(this.f51852e), Boolean.valueOf(this.f51853f)});
    }

    public athena(String str, String str2, int i11, int i12, int i13, boolean z10) {
        this.f51848a = str;
        this.f51849b = str2;
        this.f51850c = i11;
        this.f51851d = i12;
        this.f51852e = i13;
        this.f51853f = z10;
    }
}
