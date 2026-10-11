/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class TvDownloadWebLinkActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof TvDownloadWebLinkActivity;
        if (bl) {
            int n8;
            object = (TvDownloadWebLinkActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                Object object2 = (a)iterator.next();
                String string2 = "int";
                String string3 = "int";
                String string4 = "index";
                String string5 = "";
                String string6 = "com.transsion.usercenter.tvlink.TvDownloadWebLinkActivity";
                String string7 = "initialTabIndex";
                String string8 = "No desc.";
                b b9 = new b(string3, string4, 0, string5, string6, string7, false, string8);
                object2 = object2.a(string2, object, b9);
                if ((object2 = (Integer)object2) == null) continue;
                n8 = (Integer)object2;
                try {
                    ((TvDownloadWebLinkActivity)object).a = n8;
                }
                catch (Exception exception) {
                    boolean bl2 = TheRouter.m();
                    if (!bl2) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

