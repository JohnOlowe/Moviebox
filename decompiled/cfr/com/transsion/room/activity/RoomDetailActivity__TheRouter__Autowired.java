/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.activity.RoomDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class RoomDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof RoomDetailActivity;
        if (bl) {
            boolean bl2;
            object = (RoomDetailActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                boolean bl3;
                b b9;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                Object object2;
                Object object3;
                block22: {
                    boolean bl4;
                    block21: {
                        object3 = (a)iterator.next();
                        object2 = "boolean";
                        string7 = "boolean";
                        string6 = "need_start_room_home";
                        string5 = "";
                        string4 = "com.transsion.room.activity.RoomDetailActivity";
                        string3 = "isNeedStartRoomHome";
                        string2 = "No desc.";
                        b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                        object2 = object3.a((String)object2, object, b9);
                        object2 = (Boolean)object2;
                        if (object2 == null) break block21;
                        bl3 = (Boolean)object2;
                        try {
                            ((RoomDetailActivity)object).k = bl3;
                        }
                        catch (Exception exception) {
                            bl4 = TheRouter.m();
                            if (!bl4) break block21;
                            exception.printStackTrace();
                        }
                    }
                    object2 = "com.transsion.moviedetailapi.bean.RoomItem";
                    string7 = "com.transsion.moviedetailapi.bean.RoomItem";
                    string6 = "item";
                    string5 = "";
                    string4 = "com.transsion.room.activity.RoomDetailActivity";
                    string3 = "item";
                    string2 = "No desc.";
                    b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                    object2 = object3.a((String)object2, object, b9);
                    object2 = (RoomItem)object2;
                    if (object2 == null) break block22;
                    try {
                        ((RoomDetailActivity)object).i = object2;
                    }
                    catch (Exception exception) {
                        bl4 = TheRouter.m();
                        if (!bl4) break block22;
                        exception.printStackTrace();
                    }
                }
                object2 = "java.lang.String";
                string7 = "java.lang.String";
                string6 = "id";
                string5 = "";
                string4 = "com.transsion.room.activity.RoomDetailActivity";
                string3 = "id";
                string2 = "No desc.";
                b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                object3 = object3.a((String)object2, object, b9);
                if ((object3 = (String)object3) == null) continue;
                try {
                    ((RoomDetailActivity)object).j = object3;
                }
                catch (Exception exception) {
                    bl3 = TheRouter.m();
                    if (!bl3) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

