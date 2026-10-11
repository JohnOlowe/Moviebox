package com.transsion.subroom.activity;

import androidx.annotation.Keep;
import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import java.util.Iterator;

@Keep
/* compiled from: source */
public class MainActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object obj) {
        if (obj instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) obj;
            Iterator it = TheRouter.g().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                try {
                    Integer num = (Integer) aVar.a("int", mainActivity, new b("int", "secondTabIndex", 0, "", "com.transsion.subroom.activity.MainActivity", "mSecondTabIndex", false, "No desc."));
                    if (num != null) {
                        mainActivity.f2083n = num.intValue();
                    }
                } catch (Exception e11) {
                    if (TheRouter.m()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) aVar.a("int", mainActivity, new b("int", "tabIndex", 0, "", "com.transsion.subroom.activity.MainActivity", "mInitTabId", false, "No desc."));
                    if (num2 != null) {
                        mainActivity.f2082m = num2.intValue();
                    }
                } catch (Exception e12) {
                    if (TheRouter.m()) {
                        e12.printStackTrace();
                    }
                }
                try {
                    String str = (String) aVar.a("java.lang.String", mainActivity, new b("java.lang.String", "bottomTab", 0, "", "com.transsion.subroom.activity.MainActivity", "mBottomTabCode", false, "No desc."));
                    if (str != null) {
                        mainActivity.f2081l = str;
                    }
                } catch (Exception e13) {
                    if (TheRouter.m()) {
                        e13.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) aVar.a("java.lang.String", mainActivity, new b("java.lang.String", "topTab", 0, "", "com.transsion.subroom.activity.MainActivity", "mTopTabCode", false, "No desc."));
                    if (str2 != null) {
                        mainActivity.f2080k = str2;
                    }
                } catch (Exception e14) {
                    if (TheRouter.m()) {
                        e14.printStackTrace();
                    }
                }
            }
        }
    }
}
