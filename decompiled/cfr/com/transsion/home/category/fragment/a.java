/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import com.transsion.moviedetailapi.bean.Subject;
import org.json.JSONObject;

public abstract class a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final String a(Subject object, String string2) {
        Exception exception2;
        String string3;
        block4: {
            int n8;
            String string4;
            block3: {
                string3 = null;
                if (object != null) {
                    try {
                        string4 = ((Subject)object).getOps();
                        break block3;
                    }
                    catch (Exception exception2) {
                        break block4;
                    }
                }
                n8 = 0;
                string4 = null;
            }
            JSONObject jSONObject = string4 != null && (n8 = string4.length()) != 0 ? (object != null && (string4 = ((Subject)object).getOps()) != null ? new JSONObject(string4) : new JSONObject()) : new JSONObject();
            string4 = "rec_type";
            jSONObject.put(string4, string2);
            return jSONObject.toString();
        }
        exception2.printStackTrace();
        if (object == null) return string3;
        string3 = ((Subject)object).getOps();
        return string3;
    }
}

