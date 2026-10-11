/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class UGCMyDownloadsActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof UGCMyDownloadsActivity;
        if (bl) {
            boolean bl2;
            object = (UGCMyDownloadsActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                int n8;
                b b9;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                Object object2;
                Object object3;
                block15: {
                    object3 = (a)iterator.next();
                    object2 = "int";
                    string7 = "int";
                    string6 = "main_tab_index";
                    string5 = "";
                    string4 = "com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity";
                    string3 = "mainTabIndex";
                    string2 = "No desc.";
                    b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                    object2 = object3.a((String)object2, object, b9);
                    object2 = (Integer)object2;
                    if (object2 == null) break block15;
                    n8 = (Integer)object2;
                    try {
                        ((UGCMyDownloadsActivity)object).i = n8;
                    }
                    catch (Exception exception) {
                        boolean bl3 = TheRouter.m();
                        if (!bl3) break block15;
                        exception.printStackTrace();
                    }
                }
                object2 = "java.lang.String";
                string7 = "java.lang.String";
                string6 = "sub_tab_title";
                string5 = "";
                string4 = "com.transsnet.downloader.ugc.activity.UGCMyDownloadsActivity";
                string3 = "subTabTitle";
                string2 = "No desc.";
                b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                object3 = object3.a((String)object2, object, b9);
                if ((object3 = (String)object3) == null) continue;
                try {
                    ((UGCMyDownloadsActivity)object).j = object3;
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

