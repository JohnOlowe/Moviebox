/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.sercurity;

import com.transsion.api.gateway.sercurity.a;
import com.transsion.api.gateway.sercurity.b;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class c {
    public final a a;

    public c(a a9) {
        this.a = a9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String a(String object) {
        String string2;
        Object object2 = "UTF-8";
        Object object3 = new HashMap();
        String string3 = "&";
        object = ((String)object).split(string3);
        int n8 = ((Object)object).length;
        Object var6_6 = null;
        int n9 = 0;
        while (true) {
            string2 = "=";
            if (n9 >= n8) break;
            Object object4 = object[n9];
            int n10 = ((String)object4).indexOf(string2);
            try {
                String string4 = ((String)object4).substring(0, n10);
                string4 = URLDecoder.decode(string4, (String)object2);
                string2 = ((String)object4).substring(++n10);
                string2 = URLDecoder.decode(string2, (String)object2);
                ((HashMap)object3).put(string4, string2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            ++n9;
        }
        try {
            boolean bl;
            object2 = ((HashMap)object3).entrySet();
            object = new ArrayList(object2);
            object2 = new b(this);
            Collections.sort(object, object2);
            object2 = new StringBuilder();
            object = ((ArrayList)object).iterator();
            while (bl = object.hasNext()) {
                object3 = object.next();
                String string5 = "";
                var6_6 = (object3 = (Map.Entry)object3).getKey();
                n8 = string5.equals(var6_6) ? 1 : 0;
                if (n8 != 0) continue;
                string5 = object3.getKey();
                object3 = object3.getValue();
                object3 = (String)object3;
                ((StringBuilder)object2).append(string5);
                ((StringBuilder)object2).append(string2);
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(string3);
            }
            int n11 = ((StringBuilder)object2).length();
            if (n11 <= 0) return ((StringBuilder)object2).toString();
            n11 = ((StringBuilder)object2).length() + -1;
            ((StringBuilder)object2).deleteCharAt(n11);
            return ((StringBuilder)object2).toString();
        }
        catch (Exception exception) {
            return null;
        }
    }
}

