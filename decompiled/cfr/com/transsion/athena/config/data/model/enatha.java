/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.transsion.athena.taaneh.aethna;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

public class enatha {
    private long a = 86400000L;
    private long b = 150000L;
    private boolean c = true;
    private String d = "";
    private JSONObject e;
    private long f = 0L;
    private long g = -1;
    private int h = 0;
    private boolean i = false;
    private String j;
    private List k;
    private List l;
    private Pair m;
    private String n;
    private int o;
    private int p;

    public enatha() {
        Pair<Integer, Integer> pair = new Pair<Integer, Integer>();
        this.k = pair;
        pair = new Pair<Integer, Integer>();
        this.l = pair;
        Integer n8 = 3;
        int n9 = 6;
        Integer n10 = n9;
        this.m = pair = new Pair<Integer, Integer>(n8, n10);
        this.o = n9;
        this.p = 10;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static enatha a(JSONObject jSONObject) {
        Exception exception2;
        block9: {
            int n8;
            int n9;
            int n10;
            int n11;
            long l8;
            boolean bl;
            enatha enatha2;
            Pair<Object, String[]> pair;
            Object object;
            Object object2;
            String string2;
            String string3;
            block8: {
                string3 = "dlt";
                string2 = "tz";
                object2 = "delays";
                object = "p";
                pair = "tidUrls";
                String string4 = "url";
                if (jSONObject == null) return null;
                try {
                    boolean bl2;
                    long l9;
                    enatha2 = new enatha();
                    String string5 = "pd";
                    enatha2.a = l9 = jSONObject.getLong(string5);
                    string5 = "th";
                    enatha2.b = l9 = jSONObject.getLong(string5);
                    string5 = "once";
                    enatha2.c = bl2 = jSONObject.getBoolean(string5);
                    bl2 = jSONObject.has(string4);
                    if (!bl2) break block8;
                    enatha2.d = string4 = jSONObject.getString(string4);
                }
                catch (Exception exception2) {
                    break block9;
                }
            }
            if (bl = jSONObject.has((String)((Object)pair))) {
                pair = jSONObject.getJSONObject((String)((Object)pair));
                enatha2.e = pair;
            }
            pair = "version";
            enatha2.f = l8 = jSONObject.getLong((String)((Object)pair));
            pair = "npt";
            enatha2.g = l8 = jSONObject.getLong((String)((Object)pair));
            pair = "rt";
            enatha2.h = n11 = jSONObject.getInt((String)((Object)pair));
            pair = "dd";
            n11 = jSONObject.getBoolean((String)((Object)pair)) ? 1 : 0;
            enatha2.i = n11;
            pair = "ddv";
            pair = jSONObject.optString((String)((Object)pair), null);
            enatha2.j = pair;
            n11 = jSONObject.has((String)object) ? 1 : 0;
            if (n11 != 0) {
                object = jSONObject.getJSONArray((String)object);
                enatha2.a((JSONArray)object);
            }
            if ((n10 = jSONObject.has((String)object2)) != 0) {
                object2 = jSONObject.getString((String)object2);
                object = ",";
                object2 = object2.split((String)object);
                n10 = 0;
                object = null;
                object = object2[0];
                n10 = Integer.parseInt((String)object);
                n11 = 1;
                object2 = object2[n11];
                n9 = Integer.parseInt((String)object2);
                object = n10;
                object2 = n9;
                enatha2.m = pair = new Pair<Object, String[]>(object, (String[])object2);
            }
            if ((n9 = jSONObject.has(string2)) != 0) {
                enatha2.n = string2 = jSONObject.getString(string2);
            }
            if ((n8 = jSONObject.optInt(string2 = "geo", n9 = 6)) > 0 && n8 < (n10 = 12)) {
                n9 = n8;
            }
            enatha2.o = n9;
            n8 = jSONObject.has(string3) ? 1 : 0;
            if (n8 != 0) {
                int n12;
                enatha2.p = n12 = jSONObject.getInt(string3);
            }
            return enatha2;
        }
        String string6 = Log.getStackTraceString(exception2);
        aethna.b(string6);
        return null;
    }

    public int a() {
        return this.o;
    }

    public String a(long l8) {
        boolean bl;
        String string2;
        block5: {
            string2 = String.valueOf(l8);
            JSONObject jSONObject = this.e;
            if (jSONObject != null && (bl = jSONObject.has(string2))) {
                jSONObject = this.e;
                try {
                    string2 = jSONObject.getString(string2);
                    break block5;
                }
                catch (Exception exception) {
                    string2 = Log.getStackTraceString(exception);
                    aethna.b(string2);
                }
            }
            string2 = null;
        }
        bl = TextUtils.isEmpty(string2);
        if (bl) {
            string2 = this.d;
        }
        return string2;
    }

    public void a(int n8, int n9) {
        Pair<Integer, Integer> pair;
        Integer n10 = n8;
        Integer n11 = n9;
        this.m = pair = new Pair<Integer, Integer>(n10, n11);
    }

    public void a(String string2) {
        this.j = string2;
    }

    public void a(JSONArray jSONArray) {
        int n8;
        if (jSONArray != null && (n8 = jSONArray.length()) != 0) {
            int n9;
            this.k.clear();
            this.l.clear();
            for (n8 = 0; n8 < (n9 = jSONArray.length()); ++n8) {
                List list2 = this.k;
                Object object = jSONArray.getString(n8);
                list2.add(object);
                list2 = this.l;
                object = jSONArray.getString(n8).getBytes();
                list2.add(object);
            }
        }
    }

    public void a(boolean bl) {
        this.i = bl;
    }

    public boolean a(int n8) {
        long l8;
        long l9;
        long l10 = this.g;
        long l11 = -1;
        long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        boolean bl = true;
        if (l12 != false && (l12 = (l9 = (l8 = this.a) - l11) == 0L ? 0 : (l9 < 0L ? -1 : 1)) != false) {
            long l13;
            l11 = System.currentTimeMillis();
            l8 = this.g;
            long l14 = Math.abs(l8 = l11 - l8);
            long l15 = l14 - (l13 = this.a);
            l12 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l12 >= 0) {
                this.b(l11);
                return bl;
            }
            l11 = 0L;
            long l16 = l8 - l11;
            l12 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
            if (l12 >= 0) {
                l12 = this.h;
                if (l12 >= n8) {
                    bl = false;
                }
                return bl;
            }
            return false;
        }
        return bl;
    }

    public List b() {
        return this.l;
    }

    public void b(int n8) {
        int n9;
        if (n8 <= 0 || n8 >= (n9 = 12)) {
            n8 = 6;
        }
        this.o = n8;
    }

    public void b(long l8) {
        this.g = l8;
        this.h = 0;
    }

    public void b(String string2) {
        this.n = string2;
    }

    public void b(JSONObject jSONObject) {
        this.e = jSONObject;
    }

    public void b(boolean bl) {
        this.c = bl;
    }

    public long c() {
        return this.a;
    }

    public void c(int n8) {
        this.h = n8;
    }

    public void c(long l8) {
        this.g = l8;
    }

    public void c(String string2) {
        this.d = string2;
    }

    public int d() {
        return this.h;
    }

    public void d(int n8) {
        this.p = n8;
    }

    public void d(long l8) {
        this.a = l8;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int e() {
        Random random;
        int n8;
        int n9;
        try {
            Object object = this.m;
            object = ((Pair)object).first;
            object = (Integer)object;
            n9 = (Integer)object;
            Object object2 = this.m;
            object2 = ((Pair)object2).second;
            object2 = (Integer)object2;
            n8 = (Integer)object2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 6;
        }
        {
            random = new Random();
            n8 = n8 - n9 + 1;
        }
        return random.nextInt(n8) + n9;
    }

    public void e(long l8) {
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            return;
        }
        this.b = l8;
    }

    public long f() {
        return this.b;
    }

    public void f(long l8) {
        this.f = l8;
    }

    public String g() {
        String string2 = this.n;
        boolean bl = TextUtils.isEmpty(string2);
        string2 = bl ? "Asia/Shanghai" : this.n;
        return string2;
    }

    public int h() {
        return this.p;
    }

    public long i() {
        return this.f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JSONObject j() {
        try {
            Object object = new JSONArray();
            Object object2 = this.k;
            object2 = object2.iterator();
            while (true) {
                Object object3;
                int n8;
                if ((n8 = object2.hasNext()) == 0) {
                    object2 = new JSONObject();
                    object3 = "pd";
                    long l8 = this.a;
                    object2 = ((JSONObject)object2).put((String)object3, l8);
                    object3 = "dlt";
                    boolean bl = this.p;
                    object2 = ((JSONObject)object2).put((String)object3, bl ? 1 : 0);
                    object3 = "th";
                    l8 = this.b;
                    object2 = ((JSONObject)object2).put((String)object3, l8);
                    object3 = "once";
                    bl = this.c;
                    object2 = ((JSONObject)object2).put((String)object3, bl);
                    object3 = "url";
                    Object object4 = this.d;
                    object2 = ((JSONObject)object2).put((String)object3, object4);
                    object3 = "tidUrls";
                    object4 = this.e;
                    object2 = ((JSONObject)object2).put((String)object3, object4);
                    object3 = "version";
                    l8 = this.f;
                    object2 = ((JSONObject)object2).put((String)object3, l8);
                    object3 = "npt";
                    l8 = this.g;
                    object2 = ((JSONObject)object2).put((String)object3, l8);
                    object3 = "rt";
                    bl = this.h;
                    object2 = ((JSONObject)object2).put((String)object3, bl ? 1 : 0);
                    object3 = "dd";
                    bl = this.i;
                    object2 = ((JSONObject)object2).put((String)object3, bl);
                    object3 = "ddv";
                    object4 = this.j;
                    object2 = ((JSONObject)object2).put((String)object3, object4);
                    object3 = "p";
                    object = ((JSONObject)object2).put((String)object3, object);
                    object2 = "tz";
                    object3 = this.n;
                    object = ((JSONObject)object).put((String)object2, object3);
                    object2 = "geo";
                    n8 = this.o;
                    object = ((JSONObject)object).put((String)object2, n8);
                    object2 = "delays";
                    object3 = new StringBuilder();
                    object4 = this.m;
                    object4 = ((Pair)object4).first;
                    ((StringBuilder)object3).append(object4);
                    object4 = ",";
                    ((StringBuilder)object3).append((String)object4);
                    object4 = this.m;
                    object4 = ((Pair)object4).second;
                    ((StringBuilder)object3).append(object4);
                    object3 = ((StringBuilder)object3).toString();
                    return ((JSONObject)object).put((String)object2, object3);
                }
                object3 = object2.next();
                object3 = (String)object3;
                ((JSONArray)object).put(object3);
            }
        }
        catch (Exception exception) {}
        aethna.b(Log.getStackTraceString(exception));
        return null;
    }
}

