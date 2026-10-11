/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.os.Handler;
import android.os.Message;
import com.transsion.athena.aethna.aethna;
import com.transsion.athena.aethna.athena;
import com.transsion.athena.config.data.model.enatha;
import com.transsion.athena.hatnea.a;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.hatnea.ehanat;
import java.util.Collection;

public class atenha
extends anateh {
    private final enatha c;
    private final aethna d;

    public atenha(Handler handler, enatha enatha2, aethna aethna2) {
        super(handler);
        this.c = enatha2;
        this.d = aethna2;
    }

    private /* synthetic */ void d() {
        aethna aethna2 = this.d;
        if (aethna2 != null) {
            aethna2.a(0, false);
        }
    }

    public static /* synthetic */ void d(atenha atenha2) {
        atenha2.d();
    }

    protected void a() {
        Object object = null;
        Object object2 = com.transsion.athena.config.data.model.ehanat.i();
        Object object3 = this.c;
        long l8 = ((enatha)object3).i();
        String string2 = "";
        object2 = anehat.a((String)object2, string2, l8);
        int n8 = ((ehanat)object2).a;
        int n9 = -1;
        int n10 = 1;
        if (n8 == n9 && (n8 = (int)(com.transsion.athena.config.data.model.anehat.a((Collection)(object3 = this.c.b())) ? 1 : 0)) != 0 && (n8 = (int)(com.transsion.athena.config.data.model.ehanat.u() ? 1 : 0)) != 0 && (n8 = (int)(((Handler)(object3 = this.a)).hasMessages(n9 = 298) ? 1 : 0)) == 0) {
            object = this.a.obtainMessage(n9);
            ((Message)object).arg1 = n10;
            object2 = this.a;
            l8 = 300000L;
            ((Handler)object2).sendMessageDelayed((Message)object, l8);
        } else {
            n8 = ((ehanat)object2).a;
            Object object4 = "<-- globalConfig:%s";
            if (n8 != 0) {
                if (n8 != n10) {
                    object = this.c;
                    int n11 = ((enatha)object).d() + n10;
                    ((enatha)object).c(n11);
                } else {
                    object2 = new Object[n10];
                    object2[0] = object3 = "NOT_MODIFIED";
                    com.transsion.athena.taaneh.aethna.c((String)object4, (Object[])object2);
                    object = this.c;
                    long l9 = System.currentTimeMillis();
                    object4 = this.c;
                    long l10 = ((enatha)object4).c();
                    ((enatha)object).b(l9 += l10);
                }
            } else {
                object2 = (String)((ehanat)object2).b;
                object3 = new Object[n10];
                object3[0] = object2;
                com.transsion.athena.taaneh.aethna.c((String)object4, (Object[])object3);
                athena.c().a((String)object2);
                object = this.c;
                long l11 = System.currentTimeMillis();
                object4 = this.c;
                long l12 = ((enatha)object4).c();
                ((enatha)object).b(l11 += l12);
                object = this.a;
                object2 = new a(this);
                ((Handler)object).postAtFrontOfQueue((Runnable)object2);
            }
            object = athena.c();
            ((athena)object).l();
        }
    }

    protected String c() {
        return "Retrieve-Global-Config";
    }
}

