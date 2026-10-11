package com.transsion.json;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: source */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private int f1911a;

    /* renamed from: b  reason: collision with root package name */
    private final Reader f1912b;

    /* renamed from: c  reason: collision with root package name */
    private char f1913c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1914d;

    public l(Reader reader) {
        this.f1912b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f1914d = false;
        this.f1911a = 0;
    }

    private void e(Map map, String str, Object obj) {
        if (str == null) {
            return;
        }
        if (!map.containsKey(str)) {
            map.put(str, obj);
            return;
        }
        throw new k("Duplicate key \"" + str + "\"");
    }

    private boolean g(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if (!Character.isDigit(charAt) && charAt != '-' && charAt != '.' && charAt != '+' && charAt != 'e' && charAt != 'E') {
                return false;
            }
        }
        return true;
    }

    private Object i(String str) {
        if (str.equals("")) {
            return str;
        }
        if (str.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (str.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        if (str.equalsIgnoreCase("null")) {
            return null;
        }
        if (g(str)) {
            return new n(str);
        }
        return str;
    }

    private Map l() {
        HashMap hashMap = new HashMap();
        if (h() == '{') {
            while (true) {
                char h11 = h();
                if (h11 == 0) {
                    throw a("A JSONObject text must end with '}'");
                } else if (h11 == '}') {
                    return hashMap;
                } else {
                    d();
                    String obj = j().toString();
                    char h12 = h();
                    if (h12 == '=') {
                        if (f() != '>') {
                            d();
                        }
                    } else if (h12 != ':') {
                        throw a("Expected a ':' after a key");
                    }
                    e(hashMap, obj, j());
                    char h13 = h();
                    if (h13 == ',' || h13 == ';') {
                        if (h() == '}') {
                            return hashMap;
                        }
                        d();
                    } else if (h13 == '}') {
                        return hashMap;
                    } else {
                        throw a("Expected a ',' or '}'");
                    }
                }
            }
        } else {
            throw a("A JSONObject text must begin with '{'");
        }
    }

    public k a(String str) {
        return new k(str + toString());
    }

    public String b(char c11) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            char f11 = f();
            if (f11 != 0 && f11 != 10 && f11 != 13) {
                if (f11 == '\\') {
                    char f12 = f();
                    if (f12 == 'b') {
                        sb2.append(8);
                    } else if (f12 == 'f') {
                        sb2.append(12);
                    } else if (f12 == 'n') {
                        sb2.append(10);
                    } else if (f12 == 'r') {
                        sb2.append(13);
                    } else if (f12 == 'x') {
                        sb2.append((char) Integer.parseInt(c(2), 16));
                    } else if (f12 == 't') {
                        sb2.append(9);
                    } else if (f12 != 'u') {
                        sb2.append(f12);
                    } else {
                        sb2.append((char) Integer.parseInt(c(4), 16));
                    }
                } else if (f11 == c11) {
                    return sb2.toString();
                } else {
                    sb2.append(f11);
                }
            }
        }
        throw a("Unterminated string");
    }

    public String c(int i11) {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        int i12 = 0;
        if (this.f1914d) {
            this.f1914d = false;
            cArr[0] = this.f1913c;
            i12 = 1;
        }
        while (i12 < i11) {
            try {
                int read = this.f1912b.read(cArr, i12, i11 - i12);
                if (read == -1) {
                    break;
                }
                i12 += read;
            } catch (IOException e11) {
                throw new k((Throwable) e11);
            }
        }
        this.f1911a += i12;
        if (i12 >= i11) {
            this.f1913c = cArr[i11 - 1];
            return new String(cArr);
        }
        throw a("Substring bounds error");
    }

    public void d() {
        int i11;
        if (this.f1914d || (i11 = this.f1911a) <= 0) {
            throw new k("Stepping back two steps is not supported");
        }
        this.f1911a = i11 - 1;
        this.f1914d = true;
    }

    public char f() {
        if (this.f1914d) {
            this.f1914d = false;
            char c11 = this.f1913c;
            if (c11 != 0) {
                this.f1911a++;
            }
            return c11;
        }
        try {
            int read = this.f1912b.read();
            if (read <= 0) {
                this.f1913c = 0;
                return 0;
            }
            this.f1911a++;
            char c12 = (char) read;
            this.f1913c = c12;
            return c12;
        } catch (IOException e11) {
            throw new k((Throwable) e11);
        }
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public char h() {
        /*
            r2 = this;
        L_0x0000:
            char r0 = r2.f()
            if (r0 == 0) goto L_0x000a
            r1 = 32
            if (r0 <= r1) goto L_0x0000
        L_0x000a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.json.l.h():char");
    }

    public Object j() {
        char h11 = h();
        if (h11 != '\"') {
            if (h11 != '[') {
                if (h11 == '{') {
                    d();
                    return l();
                } else if (h11 != '\'') {
                    if (h11 != '(') {
                        StringBuilder sb2 = new StringBuilder();
                        while (h11 >= ' ' && ",:]}/\\\"[{;=#".indexOf(h11) < 0) {
                            sb2.append(h11);
                            h11 = f();
                        }
                        d();
                        String trim = sb2.toString().trim();
                        if (!trim.equals("")) {
                            return i(trim);
                        }
                        throw a("Missing value");
                    }
                }
            }
            d();
            return k();
        }
        return b(h11);
    }

    public List k() {
        char c11;
        char h11;
        ArrayList arrayList = new ArrayList();
        char h12 = h();
        if (h12 == '[') {
            c11 = ']';
        } else if (h12 == '(') {
            c11 = ')';
        } else {
            throw a("A JSONArray text must start with '['");
        }
        if (h() == ']') {
            return arrayList;
        }
        d();
        while (true) {
            if (h() == ',') {
                d();
                arrayList.add((Object) null);
            } else {
                d();
                arrayList.add(j());
            }
            h11 = h();
            if (h11 == ')') {
                break;
            } else if (h11 == ',' || h11 == ';') {
                if (h() == ']') {
                    return arrayList;
                }
                d();
            } else if (h11 != ']') {
                throw a("Expected a ',' or ']'");
            }
        }
        if (c11 == h11) {
            return arrayList;
        }
        throw a("Expected a '" + c11 + "'");
    }

    public String toString() {
        return " at character " + this.f1911a;
    }

    public l(String str) {
        this((Reader) new StringReader(str));
    }
}
