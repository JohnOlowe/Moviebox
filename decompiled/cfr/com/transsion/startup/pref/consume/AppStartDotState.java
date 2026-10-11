/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.collection.s;
import com.transsion.startup.pref.consume.AppStartDotState$a;
import com.transsion.startup.pref.consume.AppStartDotState$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AppStartDotState
implements Parcelable {
    public static final String AD_END = "ad_end";
    public static final String AD_LOADING = "ad_loading";
    public static final String AD_RENDERING = "ad_rendering";
    public static final String APP_END = "app_end";
    public static final String APP_START = "app_start";
    public static final Parcelable.Creator CREATOR;
    public static final AppStartDotState$a Companion;
    public static final String MAIN_CREATE = "main_create";
    public static final String SPLASH_RESUME = "splash_resume";
    public static final String SPLASH_START = "splash_start";
    public static final String TRENDING_CREATE = "trending_create";
    public static final String TRENDING_END = "trending_end";
    public static final String TRENDING_RENDER = "trending_render";
    private final String state;
    private final long timestamp;

    static {
        Object object = new AppStartDotState$a(null);
        Companion = object;
        CREATOR = object = new AppStartDotState$b();
    }

    public AppStartDotState(String string2, long l8) {
        Intrinsics.h(string2, "state");
        this.state = string2;
        this.timestamp = l8;
    }

    public /* synthetic */ AppStartDotState(String string2, long l8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            l8 = SystemClock.elapsedRealtime();
        }
        this(string2, l8);
    }

    public static /* synthetic */ AppStartDotState copy$default(AppStartDotState appStartDotState, String string2, long l8, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = appStartDotState.state;
        }
        if ((n8 &= 2) != 0) {
            l8 = appStartDotState.timestamp;
        }
        return appStartDotState.copy(string2, l8);
    }

    public final String component1() {
        return this.state;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final AppStartDotState copy(String string2, long l8) {
        Intrinsics.h(string2, "state");
        AppStartDotState appStartDotState = new AppStartDotState(string2, l8);
        return appStartDotState;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AppStartDotState;
        if (!bl2) {
            return false;
        }
        object = (AppStartDotState)object;
        String string2 = this.state;
        String string3 = ((AppStartDotState)object).state;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        long l8 = this.timestamp;
        long l9 = ((AppStartDotState)object).timestamp;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final String getState() {
        return this.state;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int n8 = this.state.hashCode() * 31;
        int n9 = s.a(this.timestamp);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.state;
        long l8 = this.timestamp;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppStartDotState(state=");
        stringBuilder.append(string2);
        stringBuilder.append(", timestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.state;
        parcel.writeString(string2);
        long l8 = this.timestamp;
        parcel.writeLong(l8);
    }
}

