/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.dns;

import com.transsion.api.gateway.dns.d;
import java.util.concurrent.CopyOnWriteArrayList;

public class b {
    public String a;
    public CopyOnWriteArrayList b;

    public b(b object) {
        boolean bl;
        Object object2 = new CopyOnWriteArrayList();
        this.b = object2;
        this.a = object2 = ((b)object).a;
        object = ((b)object).b.iterator();
        while (bl = object.hasNext()) {
            object2 = (d)object.next();
            CopyOnWriteArrayList copyOnWriteArrayList = this.b;
            d d9 = new d((d)object2);
            copyOnWriteArrayList.add(d9);
        }
    }

    public b(String string2) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.b = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.a = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(String object, int n8) {
        Object object2;
        Class<b> clazz;
        Object object3;
        block9: {
            boolean bl;
            object3 = b.class;
            // MONITORENTER : object3
            clazz = this.b;
            clazz = ((CopyOnWriteArrayList)((Object)clazz)).iterator();
            while (bl = clazz.hasNext()) {
                object2 = clazz.next();
                object2 = (d)object2;
                String string2 = ((d)object2).b;
                boolean bl2 = string2.equals(object);
                if (!bl2) continue;
                // MONITOREXIT : object3
                break block9;
            }
            bl = false;
            object2 = null;
        }
        clazz = b.class;
        // MONITORENTER : clazz
        if (object2 == null) {
            object3 = new d((String)object, n8);
            object = this.b;
            ((CopyOnWriteArrayList)object).add(object3);
            return;
        }
        // MONITOREXIT : clazz
    }
}

