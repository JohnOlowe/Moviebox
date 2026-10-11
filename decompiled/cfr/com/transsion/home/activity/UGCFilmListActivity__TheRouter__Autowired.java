/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.home.activity.UGCFilmListActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class UGCFilmListActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof UGCFilmListActivity;
        if (bl) {
            boolean bl2;
            object = (UGCFilmListActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                int n8;
                Object object2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object3;
                Object object4;
                Object object5;
                block36: {
                    boolean bl3;
                    block35: {
                        block34: {
                            block33: {
                                object5 = (a)iterator.next();
                                object4 = "int";
                                object3 = "int";
                                string9 = "tabId";
                                string8 = "";
                                string7 = "com.transsion.home.activity.UGCFilmListActivity";
                                string6 = "tabId";
                                string5 = "No desc.";
                                string4 = null;
                                string3 = null;
                                object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                object4 = object5.a((String)object4, object, (b)object2);
                                object4 = (Integer)object4;
                                if (object4 == null) break block33;
                                n8 = (Integer)object4;
                                try {
                                    ((UGCFilmListActivity)object).a = n8;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block33;
                                    exception.printStackTrace();
                                }
                            }
                            string9 = "java.lang.String";
                            string4 = "filmListTitle";
                            string7 = "";
                            string6 = "com.transsion.home.activity.UGCFilmListActivity";
                            string3 = "filmListTitle";
                            object2 = "No desc.";
                            string8 = null;
                            string5 = null;
                            object3 = object4;
                            object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                            object4 = object5.a(string2, object, (b)object4);
                            object4 = (String)object4;
                            if (object4 == null) break block34;
                            try {
                                ((UGCFilmListActivity)object).c = object4;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block34;
                                exception.printStackTrace();
                            }
                        }
                        string9 = "java.lang.String";
                        string4 = "filmType";
                        string7 = "";
                        string6 = "com.transsion.home.activity.UGCFilmListActivity";
                        string3 = "filmType";
                        object2 = "No desc.";
                        string8 = null;
                        string5 = null;
                        object3 = object4;
                        object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                        object4 = object5.a(string2, object, (b)object4);
                        object4 = (String)object4;
                        if (object4 == null) break block35;
                        try {
                            ((UGCFilmListActivity)object).b = object4;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block35;
                            exception.printStackTrace();
                        }
                    }
                    string9 = "java.lang.String";
                    string4 = "fromOptId";
                    string7 = "";
                    string6 = "com.transsion.home.activity.UGCFilmListActivity";
                    string3 = "fromOptId";
                    object2 = "No desc.";
                    string8 = null;
                    string5 = null;
                    object3 = object4;
                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                    object4 = object5.a(string2, object, (b)object4);
                    object4 = (String)object4;
                    if (object4 == null) break block36;
                    try {
                        ((UGCFilmListActivity)object).e = object4;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block36;
                        exception.printStackTrace();
                    }
                }
                string9 = "java.lang.String";
                string4 = "videoType";
                string7 = "";
                string6 = "com.transsion.home.activity.UGCFilmListActivity";
                string3 = "videoType";
                object2 = "No desc.";
                string8 = null;
                string5 = null;
                object3 = object4;
                object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                object5 = object5.a(string2, object, (b)object4);
                if ((object5 = (String)object5) == null) continue;
                try {
                    ((UGCFilmListActivity)object).d = object5;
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

