/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class ShortTvPlayListActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof ShortTvPlayListActivity;
        if (bl) {
            boolean bl2;
            object = (ShortTvPlayListActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                String string3;
                Object object2;
                b b9;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object3;
                Object object4;
                block21: {
                    boolean bl3;
                    block20: {
                        object4 = (a)iterator.next();
                        String string10 = "java.lang.String";
                        object3 = "category";
                        string9 = "";
                        string8 = "com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity";
                        string7 = "category";
                        string6 = "No desc.";
                        string5 = null;
                        string4 = null;
                        object2 = b9;
                        b9 = new b(string10, (String)object3, 0, string9, string8, string7, false, string6);
                        object2 = object4.a(string2, object, b9);
                        object2 = (String)object2;
                        if (object2 == null) break block20;
                        try {
                            ((ShortTvPlayListActivity)object).g = object2;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block20;
                            exception.printStackTrace();
                        }
                    }
                    string5 = "java.lang.String";
                    string9 = "label";
                    string7 = "";
                    string4 = "com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity";
                    string6 = "label";
                    string3 = "No desc.";
                    string8 = null;
                    b9 = null;
                    object3 = object2;
                    object2 = new b(string5, string9, 0, string7, string4, string6, false, string3);
                    object2 = object4.a(string2, object, (b)object2);
                    object2 = (String)object2;
                    if (object2 == null) break block21;
                    try {
                        ((ShortTvPlayListActivity)object).h = object2;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block21;
                        exception.printStackTrace();
                    }
                }
                string5 = "java.lang.String";
                string9 = "recType";
                string7 = "";
                string4 = "com.transsion.shorttv._channel.ui.activity.ShortTvPlayListActivity";
                string6 = "recType";
                string3 = "No desc.";
                string8 = null;
                b9 = null;
                object3 = object2;
                object2 = new b(string5, string9, 0, string7, string4, string6, false, string3);
                object4 = object4.a(string2, object, (b)object2);
                if ((object4 = (String)object4) == null) continue;
                try {
                    ((ShortTvPlayListActivity)object).i = object4;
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

