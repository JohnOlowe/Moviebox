/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class ShortTvListActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof ShortTvListActivity;
        if (bl) {
            boolean bl2;
            object = (ShortTvListActivity)object;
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
                block38: {
                    boolean bl3;
                    block37: {
                        block36: {
                            block35: {
                                object5 = (a)iterator.next();
                                object4 = "boolean";
                                object3 = "boolean";
                                string9 = "historyFist";
                                string8 = "";
                                string7 = "com.transsion.shorttv.ui.activity.ShortTvListActivity";
                                string6 = "isHistoryFirst";
                                string5 = "No desc.";
                                string4 = null;
                                string3 = null;
                                object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                object4 = object5.a((String)object4, object, (b)object2);
                                object4 = (Boolean)object4;
                                if (object4 == null) break block35;
                                n8 = ((Boolean)object4).booleanValue();
                                try {
                                    ((ShortTvListActivity)object).i = n8;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block35;
                                    exception.printStackTrace();
                                }
                            }
                            object4 = "int";
                            object3 = "int";
                            string9 = "ep";
                            string8 = "";
                            string7 = "com.transsion.shorttv.ui.activity.ShortTvListActivity";
                            string6 = "ep";
                            string5 = "No desc.";
                            string4 = null;
                            string3 = null;
                            object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                            object4 = object5.a((String)object4, object, (b)object2);
                            object4 = (Integer)object4;
                            if (object4 == null) break block36;
                            n8 = (Integer)object4;
                            try {
                                ((ShortTvListActivity)object).g = n8;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block36;
                                exception.printStackTrace();
                            }
                        }
                        string9 = "java.lang.String";
                        string4 = "id";
                        string7 = "";
                        string6 = "com.transsion.shorttv.ui.activity.ShortTvListActivity";
                        string3 = "subjectId";
                        object2 = "No desc.";
                        string8 = null;
                        string5 = null;
                        object3 = object4;
                        object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                        object4 = object5.a(string2, object, (b)object4);
                        object4 = (String)object4;
                        if (object4 == null) break block37;
                        try {
                            ((ShortTvListActivity)object).j = object4;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block37;
                            exception.printStackTrace();
                        }
                    }
                    string9 = "java.lang.String";
                    string4 = "ops";
                    string7 = "";
                    string6 = "com.transsion.shorttv.ui.activity.ShortTvListActivity";
                    string3 = "ops";
                    object2 = "No desc.";
                    string8 = null;
                    string5 = null;
                    object3 = object4;
                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                    object4 = object5.a(string2, object, (b)object4);
                    object4 = (String)object4;
                    if (object4 == null) break block38;
                    try {
                        ((ShortTvListActivity)object).k = object4;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block38;
                        exception.printStackTrace();
                    }
                }
                object4 = "long";
                object3 = "long";
                string9 = "ms";
                string8 = "";
                string7 = "com.transsion.shorttv.ui.activity.ShortTvListActivity";
                string6 = "ms";
                string5 = "No desc.";
                string4 = null;
                string3 = null;
                object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                object5 = object5.a((String)object4, object, (b)object2);
                if ((object5 = (Long)object5) == null) continue;
                long l8 = (Long)object5;
                try {
                    ((ShortTvListActivity)object).h = l8;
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

