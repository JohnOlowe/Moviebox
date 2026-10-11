/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.usercenter.profile.ProfileActivity;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.AbstractCollection;
import java.util.Iterator;

public class ProfileActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        boolean bl = object instanceof ProfileActivity;
        if (bl) {
            boolean bl2;
            object = (ProfileActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                b b9;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                Object object2;
                Object object3;
                block14: {
                    object3 = (a)iterator.next();
                    object2 = "com.transsnet.loginapi.bean.UserInfo";
                    string7 = "com.transsnet.loginapi.bean.UserInfo";
                    string6 = "userInfo";
                    string5 = "";
                    string4 = "com.transsion.usercenter.profile.ProfileActivity";
                    string3 = "userInfo";
                    string2 = "No desc.";
                    b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                    object2 = object3.a((String)object2, object, b9);
                    object2 = (UserInfo)object2;
                    if (object2 == null) break block14;
                    try {
                        ((ProfileActivity)object).i = object2;
                    }
                    catch (Exception exception) {
                        boolean bl3 = TheRouter.m();
                        if (!bl3) break block14;
                        exception.printStackTrace();
                    }
                }
                object2 = "java.lang.String";
                string7 = "java.lang.String";
                string6 = "userId";
                string5 = "";
                string4 = "com.transsion.usercenter.profile.ProfileActivity";
                string3 = "userId";
                string2 = "No desc.";
                b9 = new b(string7, string6, 0, string5, string4, string3, false, string2);
                object3 = object3.a((String)object2, object, b9);
                if ((object3 = (String)object3) == null) continue;
                try {
                    ((ProfileActivity)object).j = object3;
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

