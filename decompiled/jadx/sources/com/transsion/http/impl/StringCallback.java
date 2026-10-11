package com.transsion.http.impl;

/* compiled from: source */
public abstract class StringCallback extends q {
    public static String w(byte[] bArr, String str) {
        String str2;
        if (bArr == null) {
            str2 = null;
        } else {
            str2 = new String(bArr, str);
        }
        if (str2 == null || !str2.startsWith("﻿")) {
            return str2;
        }
        return str2.substring(1);
    }

    public void m(int i11, byte[] bArr, Throwable th2) {
        o oVar = new o(this, bArr, i11, th2);
        if (k() || j()) {
            oVar.run();
        } else {
            new Thread(oVar).start();
        }
    }

    public void s(int i11, byte[] bArr) {
        l lVar = new l(this, bArr, i11);
        if (k() || j()) {
            lVar.run();
        } else {
            new Thread(lVar).start();
        }
    }

    public abstract void x(int i11, String str, Throwable th2);

    public abstract void y(int i11, String str);
}
