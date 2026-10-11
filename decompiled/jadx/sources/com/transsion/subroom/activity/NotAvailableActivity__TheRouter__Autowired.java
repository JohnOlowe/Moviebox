package com.transsion.subroom.activity;

import androidx.annotation.Keep;
import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import java.util.Iterator;

@Keep
/* compiled from: source */
public class NotAvailableActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object obj) {
        if (obj instanceof NotAvailableActivity) {
            NotAvailableActivity notAvailableActivity = (NotAvailableActivity) obj;
            Iterator it = TheRouter.g().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                try {
                    String str = (String) aVar.a("java.lang.String", notAvailableActivity, new b("java.lang.String", "message", 0, "", "com.transsion.subroom.activity.NotAvailableActivity", "htmlMessage", false, "No desc."));
                    if (str != null) {
                        notAvailableActivity.f66752a = str;
                    }
                } catch (Exception e11) {
                    if (TheRouter.m()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) aVar.a("java.lang.String", notAvailableActivity, new b("java.lang.String", "reason", 0, "", "com.transsion.subroom.activity.NotAvailableActivity", "reason", false, "No desc."));
                    if (str2 != null) {
                        notAvailableActivity.f66753b = str2;
                    }
                } catch (Exception e12) {
                    if (TheRouter.m()) {
                        e12.printStackTrace();
                    }
                }
            }
        }
    }
}
