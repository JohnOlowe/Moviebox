/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.b.g;
import com.transsion.json.b.n;
import com.transsion.json.c;
import com.transsion.json.d;
import com.transsion.json.f;
import com.transsion.json.h;
import com.transsion.json.q;
import com.transsion.json.u;
import java.util.Set;

public class l
extends a {
    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object object) {
        boolean bl;
        Object object2;
        Object object3;
        q q8;
        h h9;
        block10: {
            h9 = this.b();
            q8 = h9.x();
            object3 = h9.z();
            try {
                boolean bl2 = ((f)object3).contains(object);
                if (bl2) {
                    object = this.b();
                    if ((object = ((h)object).A()) == null) return;
                    ((u)object).a();
                    return;
                }
                object2 = new f((Set)object3);
                h9.f((f)object2);
                object3 = h9.z();
                ((f)object3).add(object);
                object3 = this.c(object);
                object3 = c.a((Class)object3);
                object2 = h9.H();
                object3 = object3 != null ? ((c)object3).c() : null;
                object3 = object3.iterator();
                break block10;
            }
            catch (IllegalAccessException illegalAccessException) {}
            illegalAccessException.printStackTrace();
            return;
            catch (InstantiationException instantiationException) {}
            instantiationException.printStackTrace();
            return;
        }
        while (bl = object3.hasNext()) {
            block11: {
                Object object4;
                Object object5;
                Object object6;
                block13: {
                    Object object7;
                    boolean bl3;
                    block12: {
                        object6 = object3.next();
                        object6 = (d)object6;
                        object5 = ((d)object6).e();
                        q8.a((String)object5);
                        boolean bl4 = h9.n((d)object6);
                        if (!bl4 || !(bl4 = ((Boolean)(object5 = ((d)object6).n())).booleanValue())) break block11;
                        object5 = ((d)object6).a(object);
                        object4 = h9.z();
                        boolean bl5 = ((f)object4).contains(object5);
                        if (bl5) break block11;
                        object4 = h9.a((d)object6, object5);
                        bl3 = object4 instanceof g;
                        if (!bl3) break block12;
                        object7 = object4;
                        object7 = (g)object4;
                        bl3 = (Boolean)(object7 = object7.a());
                        if (bl3) break block13;
                    }
                    if (bl3 = ((u)object2).e()) {
                        h9.E();
                    }
                    ((u)object2).d();
                    object7 = ((d)object6).b();
                    h9.u((String)object7);
                }
                object6 = ((d)object6).b();
                ((u)object2).b((String)object6);
                ((n)object4).a(object5);
            }
            q8.d();
        }
        h9.D();
        object = h9.z();
        object = ((f)object).a();
        object = (f)object;
        h9.f((f)object);
    }

    protected Class c(Object object) {
        return object.getClass();
    }
}

