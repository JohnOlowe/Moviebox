/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.content.Context;
import com.transsion.athena.aethna.aethna;
import com.transsion.athena.config.data.model.athena;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.hatnea.ehanat;
import com.transsion.ga.AthenaAnalytics;
import org.json.JSONObject;

public class athaen
extends anateh {
    private final athena c;
    private long d;
    private final int e;
    private final aethna f;

    public athaen(athena athena2, long l8, aethna aethna2) {
        int n8;
        Object object = AthenaAnalytics.J();
        this.e = n8 = com.transsion.athena.config.data.model.anehat.b((Context)object);
        long l9 = athena2.k();
        long l10 = 0L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (l11 > 0 && n8 != (l11 = (long)athena2.d())) {
            object = "dimensionChanged, so set appConfig version to 0";
            com.transsion.athena.taaneh.aethna.c((String)object);
            athena2.c(l10);
        }
        this.c = athena2;
        this.d = l8;
        this.f = aethna2;
    }

    protected void a() {
        int n8;
        Object object;
        int n9 = 0;
        Object object2 = null;
        int n10 = 1;
        Object object3 = AthenaAnalytics.J();
        object3 = com.transsion.athena.config.data.model.anehat.a((Context)object3);
        Object object4 = "sname";
        Object object5 = this.c;
        int n11 = ((athena)object5).b();
        object5 = String.valueOf(n11);
        ((JSONObject)object3).put((String)object4, object5);
        object4 = "sdkver";
        object5 = this.c;
        n11 = ((athena)object5).b();
        object5 = com.transsion.athena.config.data.model.ehanat.a(n11);
        try {
            ((JSONObject)object3).put((String)object4, object5);
            object3 = ((JSONObject)object3).toString();
        }
        catch (Exception exception) {
            com.transsion.athena.taaneh.aethna.b(exception.getMessage());
            object3 = "";
        }
        object4 = com.transsion.athena.config.data.model.ehanat.a(this.c.c());
        long l8 = this.c.k();
        athena athena2 = this.c;
        int n12 = athena2.b();
        object3 = anehat.a((String)object4, (String)object3, l8, n12);
        int n13 = ((ehanat)object3).a;
        object5 = "<-- appIdConfig:%s";
        if (n13 != 0) {
            if (n13 != n10) {
                object3 = this.c;
                n13 = ((athena)object3).g() + n10;
                ((athena)object3).e(n13);
            } else {
                object = new Object[n10];
                object[0] = object3 = "NOT_MODIFIED";
                com.transsion.athena.taaneh.aethna.c((String)object5, (Object[])object);
                object = this.c;
                n8 = this.e;
                ((athena)object).b(n8);
                object = this.c;
                long l9 = System.currentTimeMillis();
                l8 = this.d;
                ((athena)object).b(l9 += l8);
            }
        } else {
            long l10;
            object3 = (String)((ehanat)object3).b;
            object4 = new Object[n10];
            object4[0] = object3;
            com.transsion.athena.taaneh.aethna.c((String)object5, object4);
            object2 = com.transsion.athena.aethna.athena.c();
            object4 = this.c;
            ((com.transsion.athena.aethna.athena)object2).a((athena)object4, (String)object3);
            object2 = this.c;
            n8 = this.e;
            ((athena)object2).b(n8);
            object2 = this.c;
            n9 = ((athena)object2).e();
            if (n9 > 0) {
                object2 = this.c;
                n9 = ((athena)object2).e();
                l10 = n9;
                l8 = 3600000L;
                this.d = l10 *= l8;
            }
            object2 = this.c;
            l10 = System.currentTimeMillis();
            l8 = this.d;
            ((athena)object2).b(l10 += l8);
            n9 = n10;
        }
        object = this.f;
        if (object != null) {
            object3 = this.c;
            n8 = ((athena)object3).b();
            ((aethna)object).a(n8, n9 != 0);
        }
    }

    protected String c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Retrieve-");
        int n8 = this.c.b();
        stringBuilder.append(n8);
        stringBuilder.append("-Config");
        return stringBuilder.toString();
    }
}

