/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.subroom.activity.MainActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class MainActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        String string3 = "int";
        boolean bl = object instanceof MainActivity;
        if (bl) {
            boolean bl2;
            object = (MainActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                String string4;
                int n8;
                Object object2;
                b b9;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                String string10;
                Object object3;
                Object object4;
                block30: {
                    boolean bl3;
                    block29: {
                        block28: {
                            object4 = (a)iterator.next();
                            String string11 = "int";
                            object3 = "secondTabIndex";
                            string10 = "";
                            string9 = "com.transsion.subroom.activity.MainActivity";
                            string8 = "mSecondTabIndex";
                            string7 = "No desc.";
                            string6 = null;
                            string5 = null;
                            object2 = b9;
                            b9 = new b(string11, (String)object3, 0, string10, string9, string8, false, string7);
                            object2 = object4.a(string3, object, b9);
                            object2 = (Integer)object2;
                            if (object2 == null) break block28;
                            n8 = (Integer)object2;
                            try {
                                ((MainActivity)object).n = n8;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block28;
                                exception.printStackTrace();
                            }
                        }
                        string6 = "int";
                        string10 = "tabIndex";
                        string8 = "";
                        string5 = "com.transsion.subroom.activity.MainActivity";
                        string7 = "mInitTabId";
                        string4 = "No desc.";
                        string9 = null;
                        b9 = null;
                        object3 = object2;
                        object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                        object2 = object4.a(string3, object, (b)object2);
                        object2 = (Integer)object2;
                        if (object2 == null) break block29;
                        n8 = (Integer)object2;
                        try {
                            ((MainActivity)object).m = n8;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block29;
                            exception.printStackTrace();
                        }
                    }
                    string6 = "java.lang.String";
                    string10 = "bottomTab";
                    string8 = "";
                    string5 = "com.transsion.subroom.activity.MainActivity";
                    string7 = "mBottomTabCode";
                    string4 = "No desc.";
                    string9 = null;
                    b9 = null;
                    object3 = object2;
                    object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                    object2 = object4.a(string2, object, (b)object2);
                    object2 = (String)object2;
                    if (object2 == null) break block30;
                    try {
                        ((MainActivity)object).l = object2;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block30;
                        exception.printStackTrace();
                    }
                }
                string6 = "java.lang.String";
                string10 = "topTab";
                string8 = "";
                string5 = "com.transsion.subroom.activity.MainActivity";
                string7 = "mTopTabCode";
                string4 = "No desc.";
                string9 = null;
                b9 = null;
                object3 = object2;
                object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                object4 = object4.a(string2, object, (b)object2);
                if ((object4 = (String)object4) == null) continue;
                try {
                    ((MainActivity)object).k = object4;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m();
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

