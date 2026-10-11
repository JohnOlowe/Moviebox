/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.base.report.athena.sampler.EventStrategyBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class EventStrategyBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String batchKey;
    private final String eventExpr;
    private final Integer samplingRate;

    static {
        EventStrategyBean$a eventStrategyBean$a = new EventStrategyBean$a();
        CREATOR = eventStrategyBean$a;
    }

    public EventStrategyBean(String string2, String string3, Integer n8) {
        this.eventExpr = string2;
        this.batchKey = string3;
        this.samplingRate = n8;
    }

    public static /* synthetic */ EventStrategyBean copy$default(EventStrategyBean eventStrategyBean, String string2, String string3, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = eventStrategyBean.eventExpr;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = eventStrategyBean.batchKey;
        }
        if ((n9 &= 4) != 0) {
            n8 = eventStrategyBean.samplingRate;
        }
        return eventStrategyBean.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.eventExpr;
    }

    public final String component2() {
        return this.batchKey;
    }

    public final Integer component3() {
        return this.samplingRate;
    }

    public final EventStrategyBean copy(String string2, String string3, Integer n8) {
        EventStrategyBean eventStrategyBean = new EventStrategyBean(string2, string3, n8);
        return eventStrategyBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof EventStrategyBean;
        if (!bl2) {
            return false;
        }
        object = (EventStrategyBean)object;
        Object object2 = this.eventExpr;
        String string2 = ((EventStrategyBean)object).eventExpr;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.batchKey;
        string2 = ((EventStrategyBean)object).batchKey;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.samplingRate;
        object = ((EventStrategyBean)object).samplingRate;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBatchKey() {
        return this.batchKey;
    }

    public final String getEventExpr() {
        return this.eventExpr;
    }

    public final Integer getSamplingRate() {
        return this.samplingRate;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.eventExpr;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.batchKey;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.samplingRate;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EventStrategyBean(eventExpr=");
        Object object = this.eventExpr;
        stringBuilder.append((String)object);
        stringBuilder.append(", batchKey=");
        object = this.batchKey;
        stringBuilder.append((String)object);
        stringBuilder.append(", samplingRate=");
        object = this.samplingRate;
        stringBuilder.append(object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.eventExpr;
        parcel.writeString((String)object);
        object = this.batchKey;
        parcel.writeString((String)object);
        object = this.samplingRate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
    }
}

