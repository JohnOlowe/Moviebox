/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.net.Uri;
import android.text.TextUtils;
import com.therouter.TheRouter;
import com.transsion.baselib.helper.ReferrerBean;
import com.transsion.baselib.helper.b;
import com.transsion.baselib.report.launch.RoomInstallReferrer$a;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.subroom.activity.SplashActivity$toMain$1$1$onResolved$2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SplashActivity$toMain$1$1
implements RoomInstallReferrer$a {
    SplashActivity$toMain$1$1() {
    }

    public void a(ReferrerBean parcelable) {
        Object[] objectArray;
        Object object;
        boolean bl;
        Object object2;
        block10: {
            Intrinsics.h(parcelable, "referrer");
            object2 = parcelable.getUtmContent();
            bl = TextUtils.isEmpty((CharSequence)object2);
            if (bl) {
                return;
            }
            object2 = parcelable.getUtmSource();
            object = "fission-share";
            bl = Intrinsics.c(object2, object);
            if (!bl) break block10;
            object2 = parcelable.getUtmContent();
            if (object2 == null) break block10;
            object = IFissionProvider.class;
            objectArray = null;
            objectArray = new Object[]{};
            object = TheRouter.d(object, objectArray);
            object = (IFissionProvider)object;
            if (object == null) break block10;
            try {
                object.a((String)object2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        object2 = b.a;
        parcelable = Uri.parse(parcelable.getUtmContent());
        if ((parcelable = ((b)object2).g((Uri)parcelable)) != null) {
            object = o0.a(y0.c());
            bl = false;
            object2 = null;
            SplashActivity$toMain$1$1$onResolved$2 splashActivity$toMain$1$1$onResolved$2 = new SplashActivity$toMain$1$1$onResolved$2((Uri)parcelable, null);
            int n8 = 3;
            objectArray = null;
            i.d((n0)object, null, null, splashActivity$toMain$1$1$onResolved$2, n8, null);
        }
    }
}

