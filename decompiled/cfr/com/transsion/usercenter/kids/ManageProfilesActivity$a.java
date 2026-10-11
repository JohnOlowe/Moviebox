/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ManageProfilesActivity$a {
    private ManageProfilesActivity$a() {
    }

    public /* synthetic */ ManageProfilesActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(String object, String string2) {
        Navigator navigator = TheRouter.c("/kids/manage_profiles");
        String string3 = "";
        if (object == null) {
            object = string3;
        }
        String string4 = "arg_adult_nickname";
        object = navigator.K(string4, (String)object);
        if (string2 == null) {
            string2 = string3;
        }
        Navigator.x(((Navigator)object).K("arg_adult_avatar_url", string2), null, null, 3, null);
    }
}

