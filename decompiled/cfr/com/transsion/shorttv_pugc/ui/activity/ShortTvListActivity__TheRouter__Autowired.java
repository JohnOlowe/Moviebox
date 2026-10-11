/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class ShortTvListActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "boolean";
        String string3 = "java.lang.String";
        boolean bl = object instanceof ShortTvListActivity;
        if (bl) {
            boolean bl2;
            object = (ShortTvListActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                Object object2;
                int n8;
                Object object3;
                Object object4;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object5;
                Object object6;
                Object object7;
                block67: {
                    boolean bl3;
                    block66: {
                        block65: {
                            block64: {
                                block63: {
                                    block62: {
                                        block61: {
                                            block60: {
                                                object7 = (a)iterator.next();
                                                object6 = "boolean";
                                                object5 = "historyFist";
                                                string9 = "";
                                                string8 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                                                string7 = "isHistoryFirst";
                                                string6 = "No desc.";
                                                string5 = null;
                                                string4 = null;
                                                object3 = object4;
                                                object4 = new b((String)object6, (String)object5, 0, string9, string8, string7, false, string6);
                                                object3 = object7.a(string2, object, (b)object4);
                                                object3 = (Boolean)object3;
                                                if (object3 == null) break block60;
                                                n8 = ((Boolean)object3).booleanValue();
                                                try {
                                                    ((ShortTvListActivity)object).h = n8;
                                                }
                                                catch (Exception exception) {
                                                    bl3 = TheRouter.m();
                                                    if (!bl3) break block60;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            string5 = "boolean";
                                            string9 = "ugc_without_history";
                                            string7 = "";
                                            string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                                            string6 = "ugcWithoutHistory";
                                            object2 = "No desc.";
                                            string8 = null;
                                            object4 = null;
                                            object5 = object3;
                                            object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                            object3 = object7.a(string2, object, (b)object3);
                                            object3 = (Boolean)object3;
                                            if (object3 == null) break block61;
                                            n8 = ((Boolean)object3).booleanValue();
                                            try {
                                                ((ShortTvListActivity)object).i = n8;
                                            }
                                            catch (Exception exception) {
                                                bl3 = TheRouter.m();
                                                if (!bl3) break block61;
                                                exception.printStackTrace();
                                            }
                                        }
                                        object3 = "int";
                                        object5 = "int";
                                        string5 = "ep";
                                        string8 = "";
                                        string7 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                                        string4 = "ep";
                                        object4 = "No desc.";
                                        string9 = null;
                                        string6 = null;
                                        object6 = object2;
                                        object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                                        object3 = object7.a((String)object3, object, (b)object2);
                                        object3 = (Integer)object3;
                                        if (object3 == null) break block62;
                                        n8 = (Integer)object3;
                                        try {
                                            ((ShortTvListActivity)object).f = n8;
                                        }
                                        catch (Exception exception) {
                                            bl3 = TheRouter.m();
                                            if (!bl3) break block62;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string5 = "java.lang.String";
                                    string9 = "collectionId";
                                    string7 = "";
                                    string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                                    string6 = "collectId";
                                    object2 = "No desc.";
                                    string8 = null;
                                    object4 = null;
                                    object5 = object3;
                                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                    object3 = object7.a(string3, object, (b)object3);
                                    object3 = (String)object3;
                                    if (object3 == null) break block63;
                                    try {
                                        ((ShortTvListActivity)object).l = object3;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block63;
                                        exception.printStackTrace();
                                    }
                                }
                                string5 = "java.lang.String";
                                string9 = "fromOptId";
                                string7 = "";
                                string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                                string6 = "fromOptId";
                                object2 = "No desc.";
                                string8 = null;
                                object4 = null;
                                object5 = object3;
                                object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                                object3 = object7.a(string3, object, (b)object3);
                                object3 = (String)object3;
                                if (object3 == null) break block64;
                                try {
                                    ((ShortTvListActivity)object).n = object3;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block64;
                                    exception.printStackTrace();
                                }
                            }
                            string5 = "java.lang.String";
                            string9 = "id";
                            string7 = "";
                            string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                            string6 = "ugcVideoId";
                            object2 = "No desc.";
                            string8 = null;
                            object4 = null;
                            object5 = object3;
                            object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                            object3 = object7.a(string3, object, (b)object3);
                            object3 = (String)object3;
                            if (object3 == null) break block65;
                            try {
                                ((ShortTvListActivity)object).j = object3;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block65;
                                exception.printStackTrace();
                            }
                        }
                        string5 = "java.lang.String";
                        string9 = "ops";
                        string7 = "";
                        string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                        string6 = "ops";
                        object2 = "No desc.";
                        string8 = null;
                        object4 = null;
                        object5 = object3;
                        object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                        object3 = object7.a(string3, object, (b)object3);
                        object3 = (String)object3;
                        if (object3 == null) break block66;
                        try {
                            ((ShortTvListActivity)object).m = object3;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block66;
                            exception.printStackTrace();
                        }
                    }
                    string5 = "java.lang.String";
                    string9 = "subjectId";
                    string7 = "";
                    string4 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                    string6 = "subjectId";
                    object2 = "No desc.";
                    string8 = null;
                    object4 = null;
                    object5 = object3;
                    object3 = new b(string5, string9, 0, string7, string4, string6, false, (String)object2);
                    object3 = object7.a(string3, object, (b)object3);
                    object3 = (String)object3;
                    if (object3 == null) break block67;
                    try {
                        ((ShortTvListActivity)object).k = object3;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block67;
                        exception.printStackTrace();
                    }
                }
                object3 = "long";
                object5 = "long";
                string5 = "ms";
                string8 = "";
                string7 = "com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity";
                string4 = "ms";
                object4 = "No desc.";
                string9 = null;
                string6 = null;
                object6 = object2;
                object2 = new b((String)object5, string5, 0, string8, string7, string4, false, (String)object4);
                object7 = object7.a((String)object3, object, (b)object2);
                if ((object7 = (Long)object7) == null) continue;
                long l8 = (Long)object7;
                try {
                    ((ShortTvListActivity)object).g = l8;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m() ? 1 : 0;
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

