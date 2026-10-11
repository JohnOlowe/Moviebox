/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.graphics.Bitmap;
import android.os.Parcelable;
import com.transsion.push.feature.sport.ServerMatchListItemData;
import kotlin.jvm.internal.Intrinsics;

final class SportsNotificationRenderer$b {
    private final ServerMatchListItemData a;
    private final Bitmap b;
    private final Bitmap c;

    public SportsNotificationRenderer$b(ServerMatchListItemData serverMatchListItemData, Bitmap bitmap2, Bitmap bitmap3) {
        Intrinsics.h(serverMatchListItemData, "matchData");
        this.a = serverMatchListItemData;
        this.b = bitmap2;
        this.c = bitmap3;
    }

    public final ServerMatchListItemData a() {
        return this.a;
    }

    public final Bitmap b() {
        return this.b;
    }

    public final Bitmap c() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SportsNotificationRenderer$b;
        if (!bl2) {
            return false;
        }
        object = (SportsNotificationRenderer$b)object;
        Parcelable parcelable = this.a;
        Parcelable parcelable2 = ((SportsNotificationRenderer$b)object).a;
        bl2 = Intrinsics.c(parcelable, parcelable2);
        if (!bl2) {
            return false;
        }
        parcelable = this.b;
        parcelable2 = ((SportsNotificationRenderer$b)object).b;
        bl2 = Intrinsics.c(parcelable, parcelable2);
        if (!bl2) {
            return false;
        }
        parcelable = this.c;
        object = ((SportsNotificationRenderer$b)object).c;
        boolean bl3 = Intrinsics.c(parcelable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        ServerMatchListItemData serverMatchListItemData = this.a;
        int n9 = serverMatchListItemData.hashCode() * 31;
        Bitmap bitmap2 = this.b;
        int n10 = 0;
        if (bitmap2 == null) {
            n8 = 0;
            bitmap2 = null;
        } else {
            n8 = bitmap2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        bitmap2 = this.c;
        if (bitmap2 != null) {
            n10 = bitmap2.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        ServerMatchListItemData serverMatchListItemData = this.a;
        Bitmap bitmap2 = this.b;
        Bitmap bitmap3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MatchPayload(matchData=");
        stringBuilder.append(serverMatchListItemData);
        stringBuilder.append(", team1Bitmap=");
        stringBuilder.append(bitmap2);
        stringBuilder.append(", team2Bitmap=");
        stringBuilder.append(bitmap3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

