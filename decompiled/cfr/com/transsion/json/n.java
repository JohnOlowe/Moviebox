/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

public class n
extends Number {
    private final String a;
    final String b;
    final String c;
    final String d;
    final String e;

    public n(String string2) {
        this.b = "(\\p{Digit}+)";
        this.c = "(\\p{XDigit}+)";
        this.d = "[eE][+-]?(\\p{Digit}+)";
        this.e = "[\\x00-\\x20]*[+-]?(NaN|Infinity|((((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)([eE][+-]?(\\p{Digit}+))?)|(\\.((\\p{Digit}+))([eE][+-]?(\\p{Digit}+))?)|(((0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)))[pP][+-]?(\\p{Digit}+)))[fFdD]?))[\\x00-\\x20]*";
        this.a = string2;
    }

    private boolean f() {
        return this.a.startsWith("0x");
    }

    private boolean g() {
        int n8;
        String string2 = this.a;
        int n9 = string2.length();
        int n10 = 0;
        int n11 = 1;
        if (n9 > n11 && (n9 = (int)(string2 = this.a).charAt(0)) == (n8 = 48) && (n9 = (int)(Character.isDigit((string2 = this.a).charAt(n11)) ? 1 : 0)) != 0) {
            n10 = n11;
        }
        return n10 != 0;
    }

    public boolean a() {
        return this.a.matches("\\-?\\d+");
    }

    public Double b() {
        return Double.parseDouble(this.a);
    }

    public Float c() {
        return Float.valueOf(Float.parseFloat(this.a));
    }

    public Integer d() {
        boolean bl = this.f();
        if (bl) {
            return Integer.parseInt(this.a.substring(2), 16);
        }
        bl = this.g();
        if (bl) {
            return Integer.parseInt(this.a.substring(1), 8);
        }
        return Integer.parseInt(this.a);
    }

    public double doubleValue() {
        return this.b();
    }

    public Long e() {
        boolean bl = this.f();
        if (bl) {
            return Long.parseLong(this.a.substring(2), 16);
        }
        bl = this.g();
        if (bl) {
            return Long.parseLong(this.a.substring(1), 8);
        }
        return Long.parseLong(this.a);
    }

    public float floatValue() {
        return this.c().floatValue();
    }

    public int intValue() {
        return this.d();
    }

    public long longValue() {
        return this.e();
    }
}

