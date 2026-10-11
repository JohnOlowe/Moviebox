/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.FeedItem;
import com.transsion.room.sub.bean.subscription.SubscriptionUserFeedData$a;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUserFeedData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List feedItems;
    private final boolean hasMore;
    private final String nextCursor;

    static {
        SubscriptionUserFeedData$a subscriptionUserFeedData$a = new SubscriptionUserFeedData$a();
        CREATOR = subscriptionUserFeedData$a;
    }

    public SubscriptionUserFeedData() {
        this(null, null, false, 7, null);
    }

    public SubscriptionUserFeedData(String string2, List list2, boolean bl) {
        Intrinsics.h(string2, "nextCursor");
        Intrinsics.h(list2, "feedItems");
        this.nextCursor = string2;
        this.feedItems = list2;
        this.hasMore = bl;
    }

    public /* synthetic */ SubscriptionUserFeedData(String string2, List list2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "";
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = CollectionsKt.l();
        }
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(string2, list2, bl);
    }

    public static /* synthetic */ SubscriptionUserFeedData copy$default(SubscriptionUserFeedData subscriptionUserFeedData, String string2, List list2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subscriptionUserFeedData.nextCursor;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = subscriptionUserFeedData.feedItems;
        }
        if ((n8 &= 4) != 0) {
            bl = subscriptionUserFeedData.hasMore;
        }
        return subscriptionUserFeedData.copy(string2, list2, bl);
    }

    public final String component1() {
        return this.nextCursor;
    }

    public final List component2() {
        return this.feedItems;
    }

    public final boolean component3() {
        return this.hasMore;
    }

    public final SubscriptionUserFeedData copy(String string2, List list2, boolean bl) {
        Intrinsics.h(string2, "nextCursor");
        Intrinsics.h(list2, "feedItems");
        SubscriptionUserFeedData subscriptionUserFeedData = new SubscriptionUserFeedData(string2, list2, bl);
        return subscriptionUserFeedData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscriptionUserFeedData;
        if (!bl2) {
            return false;
        }
        object = (SubscriptionUserFeedData)object;
        Object object2 = this.nextCursor;
        Object object3 = ((SubscriptionUserFeedData)object).nextCursor;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.feedItems;
        object3 = ((SubscriptionUserFeedData)object).feedItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasMore;
        boolean bl3 = ((SubscriptionUserFeedData)object).hasMore;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final List getFeedItems() {
        return this.feedItems;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public int hashCode() {
        int n8 = this.nextCursor.hashCode() * 31;
        int n9 = ((Object)this.feedItems).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.hasMore);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.nextCursor;
        List list2 = this.feedItems;
        boolean bl = this.hasMore;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionUserFeedData(nextCursor=");
        stringBuilder.append(string2);
        stringBuilder.append(", feedItems=");
        stringBuilder.append(list2);
        stringBuilder.append(", hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.nextCursor;
        parcel.writeString((String)((Object)iterator));
        iterator = this.feedItems;
        int n9 = iterator.size();
        parcel.writeInt(n9);
        iterator = iterator.iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            FeedItem feedItem = (FeedItem)iterator.next();
            feedItem.writeToParcel(parcel, n8);
        }
        n8 = this.hasMore ? 1 : 0;
        parcel.writeInt(n8);
    }
}

