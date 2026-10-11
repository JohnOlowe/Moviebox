/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$b;
import hj.b;
import java.util.HashMap;

public final class UserProfileFragment$e
implements UserProfileVideoFragment$b {
    final /* synthetic */ UserProfileFragment a;

    UserProfileFragment$e(UserProfileFragment userProfileFragment) {
        this.a = userProfileFragment;
    }

    public void a(Long object, String object2, UGCVideo object3) {
        Object object4 = this.a;
        boolean bl = UserProfileFragment.B0((UserProfileFragment)object4);
        if (bl) {
            return;
        }
        object4 = this.a;
        UserProfileFragment.H0((UserProfileFragment)object4, (UGCVideo)object3);
        object3 = this.a;
        bl = true;
        UserProfileFragment.I0((UserProfileFragment)object3, bl);
        object3 = this.a.getLogViewConfig();
        if (object3 != null) {
            ((b)object3).k(bl);
        }
        object3 = this.a.getLogViewConfig();
        object4 = "";
        if (object3 != null && (object3 = ((b)object3).g()) != null) {
            if (object == null || (object = ((Long)object).toString()) == null) {
                object = object4;
            }
            String string2 = "load_duration";
            object = (String)((HashMap)object3).put(string2, object);
        }
        if ((object = this.a.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            if (object2 == null) {
                object2 = object4;
            }
            object3 = "ops";
            object = (String)((HashMap)object).put(object3, object2);
        }
    }
}

