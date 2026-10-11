/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.sercurity;

import android.text.TextUtils;
import com.transsion.infra.gateway.core.bean.RequestBean;
import com.transsion.infra.gateway.core.sercurity.HttpSigner$1;
import com.transsion.infra.gateway.core.sercurity.SignAlgorithm;
import com.transsion.infra.gateway.core.sercurity.a;
import com.transsion.infra.gateway.core.sercurity.c;
import com.transsion.infra.gateway.core.utils.ObjectLogUtils;
import com.transsion.infra.gateway.core.utils.b;
import com.transsion.infra.gateway.core.utils.d;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HttpSigner {
    private final c a;

    public HttpSigner(c c9) {
        this.a = c9;
    }

    private String a(String string2) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        try {
            object = new URI(string2);
            string2 = ((URI)object).getPath();
            stringBuilder.append(string2);
        }
        catch (URISyntaxException uRISyntaxException) {
            uRISyntaxException.printStackTrace();
            return "";
        }
        string2 = ((URI)object).getQuery();
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            string2 = ((URI)object).getQuery();
            boolean bl2 = TextUtils.isEmpty(string2 = this.f(string2));
            if (!bl2) {
                object = "?";
                stringBuilder.append((String)object);
                stringBuilder.append(string2);
            }
        }
        return stringBuilder.toString();
    }

    public static String b(RequestBean object) {
        Object object2 = null;
        if (object == null) {
            com.transsion.infra.gateway.core.utils.c.a.g("request bean is null");
            return null;
        }
        Object object3 = ((RequestBean)object).getMethod();
        if (object3 == null) {
            com.transsion.infra.gateway.core.utils.c.a.g("request method is null");
            return null;
        }
        object3 = ((RequestBean)object).getUrl();
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (bl) {
            com.transsion.infra.gateway.core.utils.c.a.g("request url is null");
            return null;
        }
        object3 = ((RequestBean)object).getKey();
        String string2 = "request key is null";
        if (object3 == null) {
            com.transsion.infra.gateway.core.utils.c.a.g(string2);
            return null;
        }
        object3 = ((RequestBean)object).getKey().getKey();
        if (object3 == null) {
            com.transsion.infra.gateway.core.utils.c.a.g(string2);
            return null;
        }
        long l8 = d.a(com.transsion.infra.gateway.core.utils.a.a()).b("time_offset");
        long l9 = System.currentTimeMillis() + l8;
        object2 = ((RequestBean)object).getKey().getKey();
        object3 = new a((String)object2);
        HttpSigner httpSigner = new HttpSigner((c)object3);
        String string3 = ((RequestBean)object).getMethod();
        String string4 = ((RequestBean)object).getAccept();
        String string5 = ((RequestBean)object).getContentType();
        String string6 = ((RequestBean)object).getUrl();
        String string7 = ((RequestBean)object).getBody();
        SignAlgorithm signAlgorithm = ((RequestBean)object).getKey().getAlgorithm();
        object2 = httpSigner.e(string3, string4, string5, string6, string7, l9, signAlgorithm);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(l9);
        string2 = "|";
        ((StringBuilder)object3).append(string2);
        int n8 = ((RequestBean)object).getKey().getKeyVersion();
        ((StringBuilder)object3).append(n8);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object2 = com.transsion.infra.gateway.core.utils.c.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("x-tr-signature: ");
        ((StringBuilder)object3).append((String)object);
        object3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object2).g(object3);
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String c(Map object) {
        try {
            boolean bl;
            object = object.entrySet();
            Object object2 = new ArrayList(object);
            object = new HttpSigner$1(this);
            Collections.sort(object2, object);
            object = new StringBuilder();
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                Object object3 = object2.next();
                String string2 = "";
                Object k8 = (object3 = (Map.Entry)object3).getKey();
                boolean bl2 = string2.equals(k8);
                if (bl2) continue;
                string2 = object3.getKey();
                object3 = object3.getValue();
                object3 = (String)object3;
                ((StringBuilder)object).append(string2);
                string2 = "=";
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append((String)object3);
                object3 = "&";
                ((StringBuilder)object).append((String)object3);
            }
            int n8 = ((StringBuilder)object).length();
            if (n8 > 0) {
                n8 = ((StringBuilder)object).length() + -1;
                ((StringBuilder)object).deleteCharAt(n8);
            }
            return ((StringBuilder)object).toString();
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String d(String string2, String string3, String string4, String string5, String string6, long l8) {
        Object object;
        Object object2;
        Object object3;
        long l9;
        long l10;
        Object object4;
        StringBuilder stringBuilder;
        block7: {
            block8: {
                block5: {
                    block6: {
                        stringBuilder = new StringBuilder();
                        int n8 = TextUtils.isEmpty(string6);
                        object4 = "";
                        l10 = 0L;
                        if (n8 != 0) break block8;
                        try {
                            n8 = string6.length();
                        }
                        catch (Exception exception) {
                            l9 = l10;
                            break block5;
                        }
                        l9 = n8;
                        try {
                            System.currentTimeMillis();
                            n8 = string6.length();
                            int n9 = 102400;
                            if (n8 <= n9) break block6;
                            n8 = 0;
                            object3 = null;
                            object2 = string6;
                            object3 = string6.substring(0, n9);
                            object3 = b.c((String)object3);
                            break block7;
                        }
                        catch (Exception exception) {
                            break block5;
                        }
                    }
                    object2 = string6;
                    object3 = b.c(string6);
                    break block7;
                }
                object = com.transsion.infra.gateway.core.utils.c.a;
                object2 = new StringBuilder();
                String string7 = "generateContent exception";
                ((StringBuilder)object2).append(string7);
                object3 = object3.toString();
                ((StringBuilder)object2).append((String)object3);
                object3 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).i(object3);
                object3 = object4;
                break block7;
            }
            object3 = com.transsion.infra.gateway.core.utils.c.a;
            String string8 = "request body is null";
            ((ObjectLogUtils)object3).g(string8);
            object3 = object4;
            l9 = l10;
        }
        object = string2.toUpperCase();
        stringBuilder.append((String)object);
        object = "\n";
        stringBuilder.append((String)object);
        object2 = string3 == null ? object4 : string3;
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object);
        object2 = string4 == null ? object4 : string4;
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object);
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        Object object5 = l11 == false ? object4 : Long.valueOf(l9);
        stringBuilder.append(object5);
        stringBuilder.append((String)object);
        l10 = l8;
        stringBuilder.append(l8);
        stringBuilder.append((String)object);
        l11 = (long)TextUtils.isEmpty((CharSequence)object3);
        if (l11 == false) {
            object4 = object3;
        }
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object);
        object4 = this;
        object5 = string5;
        object3 = this.a(string5);
        stringBuilder.append((String)object3);
        object3 = com.transsion.infra.gateway.core.utils.c.a;
        object5 = stringBuilder.toString();
        ((ObjectLogUtils)object3).g(object5);
        return stringBuilder.toString();
    }

    private String f(String stringArray) {
        String string2 = "UTF-8";
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "&";
        for (String string4 : stringArray.split(string3)) {
            String string5 = "=";
            int n8 = string4.indexOf(string5);
            String string6 = string4.substring(0, n8);
            string6 = URLDecoder.decode(string6, string2);
            ++n8;
            string4 = string4.substring(n8);
            string4 = URLDecoder.decode(string4, string2);
            try {
                hashMap.put(string6, string4);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return this.c(hashMap);
    }

    public String e(String string2, String string3, String string4, String string5, String string6, long l8, SignAlgorithm signAlgorithm) {
        string2 = this.d(string2, string3, string4, string5, string6, l8);
        return this.a.a(signAlgorithm, string2);
    }
}

