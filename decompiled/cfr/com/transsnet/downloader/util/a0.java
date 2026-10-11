/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.internal.Intrinsics;

public final class a0 {
    public static final a0 a;

    static {
        a0 a02;
        a = a02 = new a0();
    }

    private a0() {
    }

    public final void a(Context context, PopupManager popupManager, String object, String string2) {
        boolean bl;
        Intrinsics.h(context, "context");
        Intrinsics.h(popupManager, "popupManager");
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(string2, "traceId");
        boolean bl2 = false;
        Object object2 = null;
        Object object3 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object3 = (IMemberApi)TheRouter.d(clazz, (Object[])object3);
        if (object3 != null) {
            bl = object3.c();
        } else {
            bl = false;
            clazz = null;
        }
        if (bl) {
            int n8 = 6;
            PopupManager.M(popupManager, context, false, null, n8, null);
        } else {
            if (object3 != null) {
                bl2 = object3.f();
            }
            int n9 = 3;
            popupManager = null;
            if (bl2) {
                object2 = TheRouter.c("/member/MemberActivity");
                object3 = "scene_id";
                object = ((Navigator)object2).K((String)object3, (String)object);
                object2 = "trace_id";
                object = ((Navigator)object).K((String)object2, string2);
                Navigator.x((Navigator)object, null, null, n9, null);
            } else {
                object = TheRouter.c("/rewards/center");
                Navigator.x((Navigator)object, null, null, n9, null);
            }
        }
    }
}

