package com.transsion.usercenter.profile.see;

import androidx.annotation.Keep;
import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import java.util.Iterator;

@Keep
/* compiled from: source */
public class ProfileSeeActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object obj) {
        if (obj instanceof ProfileSeeActivity) {
            ProfileSeeActivity profileSeeActivity = (ProfileSeeActivity) obj;
            Iterator it = TheRouter.g().iterator();
            while (it.hasNext()) {
                try {
                    String str = (String) ((a) it.next()).a("java.lang.String", profileSeeActivity, new b("java.lang.String", "userId", 0, "", "com.transsion.usercenter.profile.see.ProfileSeeActivity", "mUserId", false, "No desc."));
                    if (str != null) {
                        profileSeeActivity.f69369i = str;
                    }
                } catch (Exception e11) {
                    if (TheRouter.m()) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }
}
