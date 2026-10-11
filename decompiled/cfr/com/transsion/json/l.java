/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.k;
import com.transsion.json.n;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class l {
    private int a;
    private final Reader b;
    private char c;
    private boolean d;

    public l(Reader reader) {
        boolean bl = reader.markSupported();
        if (!bl) {
            BufferedReader bufferedReader = new BufferedReader(reader);
            reader = bufferedReader;
        }
        this.b = reader;
        this.d = false;
        this.a = 0;
    }

    public l(String string2) {
        StringReader stringReader = new StringReader(string2);
        this(stringReader);
    }

    private void e(Map object, String string2, Object object2) {
        if (string2 != null) {
            boolean bl = object.containsKey(string2);
            if (!bl) {
                object.put(string2, object2);
            } else {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("Duplicate key \"");
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append("\"");
                string2 = ((StringBuilder)object2).toString();
                object = new k(string2);
                throw object;
            }
        }
    }

    private boolean g(String string2) {
        int n8;
        for (int i8 = 0; i8 < (n8 = string2.length()); ++i8) {
            n8 = string2.charAt(i8);
            int n9 = Character.isDigit((char)n8);
            if (n9 != 0 || n8 == (n9 = 45) || n8 == (n9 = 46) || n8 == (n9 = 43) || n8 == (n9 = 101) || n8 == (n9 = 69)) continue;
            return false;
        }
        return true;
    }

    private Object i(String string2) {
        Object object = "";
        boolean bl = string2.equals(object);
        if (bl) {
            return string2;
        }
        object = "true";
        bl = string2.equalsIgnoreCase((String)object);
        if (bl) {
            return Boolean.TRUE;
        }
        object = "false";
        bl = string2.equalsIgnoreCase((String)object);
        if (bl) {
            return Boolean.FALSE;
        }
        object = "null";
        bl = string2.equalsIgnoreCase((String)object);
        if (bl) {
            return null;
        }
        bl = this.g(string2);
        if (bl) {
            object = new n(string2);
            return object;
        }
        return string2;
    }

    private Map l() {
        block9: {
            int n8;
            HashMap hashMap = new HashMap();
            int n9 = this.h();
            if (n9 != (n8 = 123)) break block9;
            while ((n9 = this.h()) != 0) {
                block10: {
                    block13: {
                        int n10;
                        String string2;
                        block12: {
                            int n11;
                            block11: {
                                n8 = 125;
                                if (n9 == n8) break block10;
                                this.d();
                                string2 = this.j().toString();
                                n10 = this.h();
                                n11 = 61;
                                if (n10 != n11) break block11;
                                n10 = this.f();
                                if (n10 != (n11 = 62)) {
                                    this.d();
                                }
                                break block12;
                            }
                            n11 = 58;
                            if (n10 != n11) break block13;
                        }
                        Object object = this.j();
                        this.e(hashMap, string2, object);
                        n9 = this.h();
                        n10 = 44;
                        if (n9 != n10 && n9 != (n10 = 59)) {
                            if (n9 == n8) {
                                return hashMap;
                            }
                            throw this.a("Expected a ',' or '}'");
                        }
                        n9 = this.h();
                        if (n9 == n8) {
                            return hashMap;
                        }
                        this.d();
                        continue;
                    }
                    throw this.a("Expected a ':' after a key");
                }
                return hashMap;
            }
            throw this.a("A JSONObject text must end with '}'");
        }
        throw this.a("A JSONObject text must begin with '{'");
    }

    public k a(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = this.toString();
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        k k8 = new k(string2);
        return k8;
    }

    public String b(char c9) {
        char c10;
        char c11;
        char c12;
        StringBuilder stringBuilder = new StringBuilder();
        while ((c12 = this.f()) != '\u0000' && c12 != (c11 = '\n') && c12 != (c10 = '\r')) {
            char c13 = '\\';
            if (c12 != c13) {
                if (c12 == c9) {
                    return stringBuilder.toString();
                }
                stringBuilder.append(c12);
                continue;
            }
            c12 = this.f();
            if (c12 != (c13 = 'b')) {
                c13 = 'f';
                if (c12 != c13) {
                    c13 = 'n';
                    if (c12 != c13) {
                        c11 = 'r';
                        if (c12 != c11) {
                            String string2;
                            c11 = 'x';
                            c10 = '\u0010';
                            if (c12 != c11) {
                                c11 = 't';
                                if (c12 != c11) {
                                    c11 = 'u';
                                    if (c12 != c11) {
                                        stringBuilder.append(c12);
                                        continue;
                                    }
                                    string2 = this.c(4);
                                    c12 = (char)Integer.parseInt(string2, c10);
                                    stringBuilder.append(c12);
                                    continue;
                                }
                                c12 = '\t';
                                stringBuilder.append(c12);
                                continue;
                            }
                            string2 = this.c(2);
                            c12 = (char)Integer.parseInt(string2, c10);
                            stringBuilder.append(c12);
                            continue;
                        }
                        stringBuilder.append(c10);
                        continue;
                    }
                    stringBuilder.append(c11);
                    continue;
                }
                c12 = '\f';
                stringBuilder.append(c12);
                continue;
            }
            c12 = '\b';
            stringBuilder.append(c12);
        }
        throw this.a("Unterminated string");
    }

    public String c(int n8) {
        if (n8 == 0) {
            return "";
        }
        Object object = new char[n8];
        int n9 = this.d;
        int n10 = 1;
        int n11 = 0;
        if (n9 != 0) {
            this.d = false;
            object[0] = n9 = this.c;
            n11 = n10;
        }
        while (n11 < n8) {
            int n12;
            Reader reader;
            try {
                reader = this.b;
                n12 = n8 - n11;
            }
            catch (IOException iOException) {
                object = new k;
                object(iOException);
                throw object;
            }
            n9 = reader.read((char[])object, n11, n12);
            n12 = -1;
            if (n9 == n12) break;
            n11 += n9;
        }
        this.a = n9 = this.a + n11;
        if (n11 >= n8) {
            n8 -= n10;
            n8 = object[n8];
            this.c = (char)n8;
            String string2 = new String((char[])object);
            return string2;
        }
        throw this.a("Substring bounds error");
    }

    public void d() {
        int n8 = this.d;
        if (n8 == 0 && (n8 = this.a) > 0) {
            int n9 = 1;
            this.a = n8 -= n9;
            this.d = n9;
            return;
        }
        k k8 = new k("Stepping back two steps is not supported");
        throw k8;
    }

    public char f() {
        char c9;
        Reader reader;
        boolean c92 = this.d;
        int n8 = 0;
        k k8 = null;
        if (c92) {
            this.d = false;
            char c10 = this.c;
            if (c10 != '\u0000') {
                this.a = n8 = this.a + 1;
            }
            return c10;
        }
        try {
            reader = this.b;
        }
        catch (IOException iOException) {
            k8 = new k(iOException);
            throw k8;
        }
        int n9 = reader.read();
        if (n9 <= 0) {
            this.c = '\u0000';
            return '\u0000';
        }
        this.a = n8 = this.a + 1;
        this.c = c9 = (char)n9;
        return c9;
    }

    public char h() {
        char c9;
        char c10;
        while ((c10 = this.f()) != '\u0000' && c10 <= (c9 = ' ')) {
        }
        return c10;
    }

    public Object j() {
        char c9;
        block3: {
            block4: {
                block5: {
                    char c10;
                    c9 = this.h();
                    if (c9 == (c10 = '\"')) break block3;
                    c10 = '[';
                    if (c9 == c10) break block4;
                    c10 = '{';
                    if (c9 == c10) break block5;
                    c10 = '\'';
                    if (c9 == c10) break block3;
                    c10 = '(';
                    if (c9 != c10) {
                        String string2;
                        int n8;
                        CharSequence charSequence = new StringBuilder();
                        while (c9 >= (n8 = 32) && (n8 = (string2 = ",:]}/\\\"[{;=#").indexOf(c9)) < 0) {
                            ((StringBuilder)charSequence).append(c9);
                            c9 = this.f();
                        }
                        this.d();
                        String string3 = ((StringBuilder)charSequence).toString().trim();
                        charSequence = "";
                        c10 = (char)(string3.equals(charSequence) ? 1 : 0);
                        if (c10 == '\u0000') {
                            return this.i(string3);
                        }
                        throw this.a("Missing value");
                    }
                    break block4;
                }
                this.d();
                return this.l();
            }
            this.d();
            return this.k();
        }
        return this.b(c9);
    }

    public List k() {
        block12: {
            char c9;
            char c10;
            char c11;
            char c12;
            Object object;
            block11: {
                block10: {
                    object = new ArrayList();
                    c12 = this.h();
                    c11 = '[';
                    c10 = ')';
                    c9 = ']';
                    if (c12 != c11) break block10;
                    c12 = c9;
                    break block11;
                }
                c11 = '(';
                if (c12 != c11) break block12;
                c12 = c10;
            }
            c11 = this.h();
            if (c11 == c9) {
                return object;
            }
            this.d();
            while (true) {
                Object object2;
                int n8;
                if ((c11 = (char)this.h()) == (n8 = 44)) {
                    this.d();
                    c11 = '\u0000';
                    object2 = null;
                    object.add(null);
                } else {
                    this.d();
                    object2 = this.j();
                    object.add(object2);
                }
                c11 = this.h();
                if (c11 == c10) break;
                if (c11 != n8 && c11 != (n8 = 59)) {
                    if (c11 == c9) break;
                    throw this.a("Expected a ',' or ']'");
                }
                c11 = this.h();
                if (c11 == c9) {
                    return object;
                }
                this.d();
            }
            if (c12 == c11) {
                return object;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append("Expected a '");
            ((StringBuilder)object).append(c12);
            ((StringBuilder)object).append("'");
            object = ((StringBuilder)object).toString();
            throw this.a((String)object);
        }
        throw this.a("A JSONArray text must start with '['");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" at character ");
        int n8 = this.a;
        stringBuilder.append(n8);
        return stringBuilder.toString();
    }
}

