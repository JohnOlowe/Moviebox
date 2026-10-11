/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.config.data.model.athena;
import com.transsion.athena.config.data.model.enatha;
import com.transsion.athena.taaneh.aethna;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

public class anateh {
    private enatha a;
    private List b;

    public anateh() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        this.b = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public static anateh a(String object) {
        block8: {
            Exception exception2;
            Object object2;
            block9: {
                block7: {
                    boolean bl = TextUtils.isEmpty((CharSequence)object);
                    if (bl) break block8;
                    try {
                        object2 = new JSONObject((String)object);
                    }
                    catch (Exception exception2) {}
                    object = new anateh();
                    String string2 = "global_config";
                    object2 = ((JSONObject)object2).getJSONObject(string2);
                    object2 = enatha.a((JSONObject)object2);
                    if (object2 == null) break block7;
                    ((anateh)object).a = object2;
                    break block9;
                }
                return object;
            }
            aethna.b(Log.getStackTraceString(exception2));
            object2 = "fromJSON";
            com.transsion.ga.anateh.a((String)object2, exception2);
        }
        return null;
    }

    public athena a(int n8) {
        Object object = this.b;
        boolean bl = anehat.b((Collection)object);
        if (bl) {
            boolean bl2;
            object = this.b.iterator();
            while (bl2 = object.hasNext()) {
                athena athena2 = (athena)object.next();
                int n9 = athena2.b();
                if (n9 != n8) continue;
                return athena2;
            }
        }
        return null;
    }

    public String a(long l8) {
        return this.a.a(l8);
    }

    public List a() {
        return this.b;
    }

    public void a(List list2) {
        this.b.clear();
        this.b.addAll(list2);
    }

    public enatha b() {
        return this.a;
    }

    public List c() {
        boolean bl;
        ArrayList arrayList = new ArrayList();
        Iterator iterator = this.b.iterator();
        while (bl = iterator.hasNext()) {
            List list2 = ((athena)iterator.next()).j();
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    public void d() {
        long l8;
        long l9;
        Iterator iterator = this.b.iterator();
        while (true) {
            boolean bl = iterator.hasNext();
            l9 = -1;
            l8 = 0L;
            if (!bl) break;
            athena athena2 = (athena)iterator.next();
            athena2.c(l8);
            athena2.b(l9);
        }
        this.a.f(l8);
        this.a.c(l9);
    }

    public String e() {
        String string2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            string2 = "global_config";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            com.transsion.ga.anateh.a("toJSON", exception);
            return "";
        }
        Object object = this.a;
        object = ((enatha)object).j();
        jSONObject.put(string2, object);
        return jSONObject.toString();
    }
}

