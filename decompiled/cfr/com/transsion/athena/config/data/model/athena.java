/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.taaneh.aethna;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

public class athena {
    private int a;
    private long b = -1;
    private int c = 0;
    private long d;
    private int e;
    private final List f;
    private String g;
    private String h;
    private int i;
    private int j;
    private String k;

    public athena() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.f = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public static athena a(String object) {
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 == 0) {
            JSONObject jSONObject = new JSONObject((String)object);
            object = new athena();
            String string2 = "npt";
            long l8 = jSONObject.getLong(string2);
            ((athena)object).b = l8;
            string2 = "rt";
            int n9 = jSONObject.getInt(string2);
            ((athena)object).c = n9;
            string2 = "ver";
            l8 = jSONObject.getLong(string2);
            ((athena)object).d = l8;
            string2 = "dim";
            n9 = jSONObject.optInt(string2);
            ((athena)object).e = n9;
            string2 = "url";
            string2 = jSONObject.optString(string2);
            ((athena)object).h = string2;
            string2 = "url_config";
            string2 = jSONObject.optString(string2);
            ((athena)object).k = string2;
            string2 = "opcode";
            string2 = jSONObject.optString(string2);
            ((athena)object).g = string2;
            string2 = "interval";
            n9 = jSONObject.optInt(string2);
            ((athena)object).i = n9;
            string2 = "offline";
            n8 = jSONObject.optInt(string2);
            try {
                ((athena)object).j = n8;
                return object;
            }
            catch (Exception exception) {
                object = Log.getStackTraceString(exception);
                aethna.b((String)object);
            }
        }
        return null;
    }

    public TidConfigBean a(long l8) {
        boolean bl;
        Iterator iterator = this.f.iterator();
        while (bl = iterator.hasNext()) {
            TidConfigBean tidConfigBean = (TidConfigBean)iterator.next();
            long l9 = tidConfigBean.getTid();
            long l10 = l9 - l8;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 != false) continue;
            return tidConfigBean;
        }
        return null;
    }

    public void a(int n8) {
        this.a = n8;
    }

    public void a(TidConfigBean tidConfigBean) {
        this.f.add(tidConfigBean);
    }

    public boolean a() {
        int n8 = this.j;
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public boolean a(long l8, int n8) {
        long l9 = this.b;
        long l10 = -1;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        boolean bl = true;
        if (l11 != false && (l11 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1)) != false) {
            l10 = System.currentTimeMillis();
            long l12 = this.b;
            long l13 = Math.abs(l12 = l10 - l12);
            long l14 = l13 - l8;
            long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (l15 >= 0) {
                this.b(l10);
                return bl;
            }
            l8 = 0L;
            long l16 = l12 - l8;
            l15 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
            if (l15 >= 0) {
                l15 = this.c;
                if (l15 >= n8) {
                    bl = false;
                }
                return bl;
            }
            l10 = this.b;
            Calendar calendar = Calendar.getInstance();
            calendar.get(bl ? 1 : 0);
            calendar.get(2);
            n8 = 5;
            calendar.get(n8);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            l11 = 14;
            calendar.set((int)l11, 0);
            l12 = calendar.getTimeInMillis();
            calendar.add(n8, bl ? 1 : 0);
            l13 = calendar.getTimeInMillis();
            l15 = l10 == l12 ? 0 : (l10 < l12 ? -1 : 1);
            if (l15 >= 0 && (l15 = l10 == l13 ? 0 : (l10 < l13 ? -1 : 1)) < 0) {
                return bl;
            }
            return false;
        }
        return bl;
    }

    public int b() {
        return this.a;
    }

    public TidConfigBean b(String string2) {
        boolean bl;
        Iterator iterator = this.f.iterator();
        while (bl = iterator.hasNext()) {
            TidConfigBean tidConfigBean = (TidConfigBean)iterator.next();
            String string3 = tidConfigBean.getEvent();
            boolean bl2 = TextUtils.equals(string3, string2);
            if (!bl2) continue;
            return tidConfigBean;
        }
        return null;
    }

    public void b(int n8) {
        this.e = n8;
    }

    public void b(long l8) {
        this.b = l8;
        this.c = 0;
    }

    public String c() {
        String string2 = this.k;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public void c(int n8) {
        this.i = n8;
    }

    public void c(long l8) {
        this.d = l8;
    }

    public void c(String string2) {
        this.k = string2;
    }

    public int d() {
        return this.e;
    }

    public void d(int n8) {
        this.j = n8;
    }

    public void d(String string2) {
        this.g = string2;
    }

    public int e() {
        return this.i;
    }

    public void e(int n8) {
        this.c = n8;
    }

    public void e(String string2) {
        this.h = string2;
    }

    public String f() {
        return this.g;
    }

    public int g() {
        return this.c;
    }

    public String h() {
        return this.h;
    }

    public long i() {
        List list2 = this.f;
        boolean bl = anehat.a(list2);
        if (bl) {
            return 0L;
        }
        return ((TidConfigBean)this.f.get(0)).getTidConfig().k();
    }

    public List j() {
        return this.f;
    }

    public long k() {
        return this.d;
    }

    public boolean l() {
        return anehat.a(this.f);
    }

    public String m() {
        String string2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            string2 = "npt";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return null;
        }
        long l8 = this.b;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "rt";
        int n8 = this.c;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "ver";
        l8 = this.d;
        jSONObject = jSONObject.put(string2, l8);
        string2 = "dim";
        n8 = this.e;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "url";
        String string3 = this.h;
        jSONObject = jSONObject.put(string2, string3);
        string2 = "url_config";
        string3 = this.k;
        jSONObject = jSONObject.put(string2, string3);
        string2 = "interval";
        n8 = this.i;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "offline";
        n8 = this.j;
        jSONObject = jSONObject.put(string2, n8);
        string2 = "opcode";
        string3 = this.g;
        jSONObject = jSONObject.put(string2, string3);
        return jSONObject.toString();
    }
}

