/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.room.activity.RoomListActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class RoomListActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof RoomListActivity;
        if (bl) {
            int n8;
            object = (RoomListActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                boolean bl2;
                b b9;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                Object object2;
                Object object3;
                block16: {
                    object3 = (a)iterator.next();
                    object2 = "boolean";
                    string7 = "boolean";
                    string6 = "is_select_room";
                    string5 = "";
                    string4 = "com.transsion.room.activity.RoomListActivity";
                    string3 = "isSelectRoom";
                    string2 = "No desc.";
                    b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                    object2 = object3.a((String)object2, object, b9);
                    object2 = (Boolean)object2;
                    if (object2 == null) break block16;
                    bl2 = (Boolean)object2;
                    try {
                        ((RoomListActivity)object).i = bl2;
                    }
                    catch (Exception exception) {
                        boolean bl3 = TheRouter.m();
                        if (!bl3) break block16;
                        exception.printStackTrace();
                    }
                }
                object2 = "int";
                string7 = "int";
                string6 = "index";
                string5 = "";
                string4 = "com.transsion.room.activity.RoomListActivity";
                string3 = "index";
                string2 = "No desc.";
                b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                object3 = object3.a((String)object2, object, b9);
                if ((object3 = (Integer)object3) == null) continue;
                n8 = (Integer)object3;
                try {
                    ((RoomListActivity)object).j = n8;
                }
                catch (Exception exception) {
                    bl2 = TheRouter.m();
                    if (!bl2) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

