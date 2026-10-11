/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.web.activity.WebActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class WebActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "boolean";
        String string3 = "java.lang.String";
        boolean bl = object instanceof WebActivity;
        if (bl) {
            boolean bl2;
            object = (WebActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                String string4;
                boolean bl3;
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
                block37: {
                    boolean bl4;
                    block36: {
                        block35: {
                            block34: {
                                object4 = (a)iterator.next();
                                String string11 = "boolean";
                                object3 = "externalBrowser";
                                string10 = "";
                                string9 = "com.transsion.web.activity.WebActivity";
                                string8 = "externalBrowser";
                                string7 = "No desc.";
                                string6 = null;
                                string5 = null;
                                object2 = b9;
                                b9 = new b(string11, (String)object3, 0, string10, string9, string8, false, string7);
                                object2 = object4.a(string2, object, b9);
                                object2 = (Boolean)object2;
                                if (object2 == null) break block34;
                                bl3 = (Boolean)object2;
                                try {
                                    ((WebActivity)object).e = bl3;
                                }
                                catch (Exception exception) {
                                    bl4 = TheRouter.m();
                                    if (!bl4) break block34;
                                    exception.printStackTrace();
                                }
                            }
                            string6 = "boolean";
                            string10 = "load_url_only";
                            string8 = "";
                            string5 = "com.transsion.web.activity.WebActivity";
                            string7 = "loadUrlOnly";
                            string4 = "No desc.";
                            string9 = null;
                            b9 = null;
                            object3 = object2;
                            object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                            object2 = object4.a(string2, object, (b)object2);
                            object2 = (Boolean)object2;
                            if (object2 == null) break block35;
                            bl3 = (Boolean)object2;
                            try {
                                ((WebActivity)object).c = bl3;
                            }
                            catch (Exception exception) {
                                bl4 = TheRouter.m();
                                if (!bl4) break block35;
                                exception.printStackTrace();
                            }
                        }
                        string6 = "java.lang.String";
                        string10 = "deeplink";
                        string8 = "";
                        string5 = "com.transsion.web.activity.WebActivity";
                        string7 = "deeplink";
                        string4 = "No desc.";
                        string9 = null;
                        b9 = null;
                        object3 = object2;
                        object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                        object2 = object4.a(string3, object, (b)object2);
                        object2 = (String)object2;
                        if (object2 == null) break block36;
                        try {
                            ((WebActivity)object).b = object2;
                        }
                        catch (Exception exception) {
                            bl4 = TheRouter.m();
                            if (!bl4) break block36;
                            exception.printStackTrace();
                        }
                    }
                    string6 = "java.lang.String";
                    string10 = "page_from";
                    string8 = "";
                    string5 = "com.transsion.web.activity.WebActivity";
                    string7 = "pageFrom";
                    string4 = "No desc.";
                    string9 = null;
                    b9 = null;
                    object3 = object2;
                    object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                    object2 = object4.a(string3, object, (b)object2);
                    object2 = (String)object2;
                    if (object2 == null) break block37;
                    try {
                        ((WebActivity)object).d = object2;
                    }
                    catch (Exception exception) {
                        bl4 = TheRouter.m();
                        if (!bl4) break block37;
                        exception.printStackTrace();
                    }
                }
                string6 = "java.lang.String";
                string10 = "url";
                string8 = "";
                string5 = "com.transsion.web.activity.WebActivity";
                string7 = "url";
                string4 = "No desc.";
                string9 = null;
                b9 = null;
                object3 = object2;
                object2 = new b(string6, string10, 0, string8, string5, string7, false, string4);
                object4 = object4.a(string3, object, (b)object2);
                if ((object4 = (String)object4) == null) continue;
                try {
                    ((WebActivity)object).a = object4;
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

