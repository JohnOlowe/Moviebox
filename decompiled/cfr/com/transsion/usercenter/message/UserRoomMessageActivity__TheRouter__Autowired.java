/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.usercenter.message.UserRoomMessageActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class UserRoomMessageActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof UserRoomMessageActivity;
        if (bl) {
            boolean bl2;
            object = (UserRoomMessageActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                Object object2 = (a)iterator.next();
                String string2 = "java.lang.String";
                String string3 = "java.lang.String";
                String string4 = "msgType";
                String string5 = "";
                String string6 = "com.transsion.usercenter.message.UserRoomMessageActivity";
                String string7 = "msgType";
                String string8 = "No desc.";
                b b9 = new b(string3, string4, 0, string5, string6, string7, false, string8);
                object2 = object2.a(string2, object, b9);
                if ((object2 = (String)object2) == null) continue;
                try {
                    ((UserRoomMessageActivity)object).i = object2;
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

