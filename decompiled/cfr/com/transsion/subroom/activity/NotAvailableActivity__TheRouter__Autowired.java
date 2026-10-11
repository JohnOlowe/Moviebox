/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.subroom.activity.NotAvailableActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class NotAvailableActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof NotAvailableActivity;
        if (bl) {
            boolean bl2;
            object = (NotAvailableActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                Object object2;
                b b9;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                Object object3;
                Object object4;
                block14: {
                    object4 = (a)iterator.next();
                    String string9 = "java.lang.String";
                    object3 = "message";
                    string8 = "";
                    string7 = "com.transsion.subroom.activity.NotAvailableActivity";
                    string6 = "htmlMessage";
                    string5 = "No desc.";
                    string4 = null;
                    string3 = null;
                    object2 = b9;
                    b9 = new b(string9, (String)object3, 0, string8, string7, string6, false, string5);
                    object2 = object4.a(string2, object, b9);
                    object2 = (String)object2;
                    if (object2 == null) break block14;
                    try {
                        ((NotAvailableActivity)object).a = object2;
                    }
                    catch (Exception exception) {
                        boolean bl3 = TheRouter.m();
                        if (!bl3) break block14;
                        exception.printStackTrace();
                    }
                }
                string4 = "java.lang.String";
                string8 = "reason";
                string6 = "";
                string3 = "com.transsion.subroom.activity.NotAvailableActivity";
                string5 = "reason";
                String string10 = "No desc.";
                string7 = null;
                b9 = null;
                object3 = object2;
                object2 = new b(string4, string8, 0, string6, string3, string5, false, string10);
                object4 = object4.a(string2, object, (b)object2);
                if ((object4 = (String)object4) == null) continue;
                try {
                    ((NotAvailableActivity)object).b = object4;
                }
                catch (Exception exception) {
                    boolean bl4 = TheRouter.m();
                    if (!bl4) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

