package com.transsion.json;

/* compiled from: source */
public class n extends Number {

    /* renamed from: a  reason: collision with root package name */
    private final String f1920a;

    /* renamed from: b  reason: collision with root package name */
    final String f1921b = "(\\p{Digit}+)";

    /* renamed from: c  reason: collision with root package name */
    final String f1922c = "(\\p{XDigit}+)";

    /* renamed from: d  reason: collision with root package name */
    final String f1923d = "[eE][+-]?(\\p{Digit}+)";

    /* renamed from: e  reason: collision with root package name */
    final String f1924e = "[\\x00-\\x20]*[+-]?(NaN|Infinity|((((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)([eE][+-]?(\\p{Digit}+))?)|(\\.((\\p{Digit}+))([eE][+-]?(\\p{Digit}+))?)|(((0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)))[pP][+-]?(\\p{Digit}+)))[fFdD]?))[\\x00-\\x20]*";

    public n(String str) {
        this.f1920a = str;
    }

    private boolean f() {
        return this.f1920a.startsWith("0x");
    }

    private boolean g() {
        if (this.f1920a.length() <= 1 || this.f1920a.charAt(0) != '0' || !Character.isDigit(this.f1920a.charAt(1))) {
            return false;
        }
        return true;
    }

    public boolean a() {
        return this.f1920a.matches("\\-?\\d+");
    }

    public Double b() {
        return Double.valueOf(Double.parseDouble(this.f1920a));
    }

    public Float c() {
        return Float.valueOf(Float.parseFloat(this.f1920a));
    }

    public Integer d() {
        if (f()) {
            return Integer.valueOf(Integer.parseInt(this.f1920a.substring(2), 16));
        }
        if (g()) {
            return Integer.valueOf(Integer.parseInt(this.f1920a.substring(1), 8));
        }
        return Integer.valueOf(Integer.parseInt(this.f1920a));
    }

    public double doubleValue() {
        return b().doubleValue();
    }

    public Long e() {
        if (f()) {
            return Long.valueOf(Long.parseLong(this.f1920a.substring(2), 16));
        }
        if (g()) {
            return Long.valueOf(Long.parseLong(this.f1920a.substring(1), 8));
        }
        return Long.valueOf(Long.parseLong(this.f1920a));
    }

    public float floatValue() {
        return c().floatValue();
    }

    public int intValue() {
        return d().intValue();
    }

    public long longValue() {
        return e().longValue();
    }
}
