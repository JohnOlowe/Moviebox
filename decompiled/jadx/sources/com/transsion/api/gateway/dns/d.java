package com.transsion.api.gateway.dns;

import java.math.BigInteger;
import java.util.Arrays;

/* compiled from: source */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f51837a;

    /* renamed from: b  reason: collision with root package name */
    public String f51838b;

    /* renamed from: c  reason: collision with root package name */
    public int f51839c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f51840d = 0;

    /* renamed from: e  reason: collision with root package name */
    public boolean f51841e = false;

    /* renamed from: f  reason: collision with root package name */
    public String f51842f;

    /* renamed from: g  reason: collision with root package name */
    public BigInteger f51843g;

    public d(String str, int i11) {
        char[] cArr = new char[16];
        Arrays.fill(cArr, 'f');
        this.f51842f = new String(cArr);
        this.f51843g = new BigInteger(this.f51842f, 16);
        this.f51838b = str;
        this.f51837a = i11;
    }

    public d(d dVar) {
        char[] cArr = new char[16];
        Arrays.fill(cArr, 'f');
        this.f51842f = new String(cArr);
        this.f51843g = new BigInteger(this.f51842f, 16);
        this.f51838b = dVar.f51838b;
        this.f51837a = dVar.f51837a;
        this.f51839c = dVar.f51839c;
        this.f51840d = dVar.f51840d;
        this.f51841e = dVar.f51841e;
        this.f51843g = dVar.f51843g;
        this.f51842f = dVar.f51842f;
    }
}
