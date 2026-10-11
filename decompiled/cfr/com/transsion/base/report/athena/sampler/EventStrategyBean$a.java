/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.base.report.athena.sampler.EventStrategyBean;
import kotlin.jvm.internal.Intrinsics;

public final class EventStrategyBean$a
implements Parcelable.Creator {
    public final EventStrategyBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        EventStrategyBean eventStrategyBean = new EventStrategyBean(string2, string3, (Integer)object);
        return eventStrategyBean;
    }

    public final EventStrategyBean[] b(int n8) {
        return new EventStrategyBean[n8];
    }
}

