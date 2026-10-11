/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.commercialization.aha.AhaGameAllActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class AhaGameAllActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof AhaGameAllActivity;
        if (bl) {
            boolean bl2;
            object = (AhaGameAllActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                Object object2 = (a)iterator.next();
                String string2 = "boolean";
                String string3 = "boolean";
                String string4 = "fromTask";
                String string5 = "";
                String string6 = "com.transsion.commercialization.aha.AhaGameAllActivity";
                String string7 = "fromTask";
                String string8 = "No desc.";
                b b9 = new b(string3, string4, 0, string5, string6, string7, false, string8);
                object2 = object2.a(string2, object, b9);
                if ((object2 = (Boolean)object2) == null) continue;
                bl2 = (Boolean)object2;
                try {
                    ((AhaGameAllActivity)object).i = bl2;
                }
                catch (Exception exception) {
                    boolean bl3 = TheRouter.m();
                    if (!bl3) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

