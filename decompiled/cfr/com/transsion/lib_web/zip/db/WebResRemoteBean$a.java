/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.lib_web.zip.db.WebResRemoteBean;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class WebResRemoteBean$a
implements Parcelable.Creator {
    public final WebResRemoteBean a(Parcel object) {
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = WebViewCacheConfigData.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
            object3 = object2;
        }
        object = ((Parcel)object).readString();
        object2 = new WebResRemoteBean((List)object3, (String)object);
        return object2;
    }

    public final WebResRemoteBean[] b(int n8) {
        return new WebResRemoteBean[n8];
    }
}

