/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.SubscriptionFeedBean$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionFeedBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List feedItems;
    private boolean hasMore;
    private String nextCursor;

    static {
        SubscriptionFeedBean$a subscriptionFeedBean$a = new SubscriptionFeedBean$a();
        CREATOR = subscriptionFeedBean$a;
    }

    public SubscriptionFeedBean(String string2, List list2, boolean bl) {
        this.nextCursor = string2;
        this.feedItems = list2;
        this.hasMore = bl;
    }

    public /* synthetic */ SubscriptionFeedBean(String string2, List list2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(string2, list2, bl);
    }

    public static /* synthetic */ SubscriptionFeedBean copy$default(SubscriptionFeedBean subscriptionFeedBean, String string2, List list2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subscriptionFeedBean.nextCursor;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = subscriptionFeedBean.feedItems;
        }
        if ((n8 &= 4) != 0) {
            bl = subscriptionFeedBean.hasMore;
        }
        return subscriptionFeedBean.copy(string2, list2, bl);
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

    public final SubscriptionFeedBean copy(String string2, List list2, boolean bl) {
        SubscriptionFeedBean subscriptionFeedBean = new SubscriptionFeedBean(string2, list2, bl);
        return subscriptionFeedBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubscriptionFeedBean;
        if (!bl2) {
            return false;
        }
        object = (SubscriptionFeedBean)object;
        Object object2 = this.nextCursor;
        Object object3 = ((SubscriptionFeedBean)object).nextCursor;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.feedItems;
        object3 = ((SubscriptionFeedBean)object).feedItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasMore;
        boolean bl3 = ((SubscriptionFeedBean)object).hasMore;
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
        int n8;
        String string2 = this.nextCursor;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.feedItems;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.hasMore);
        return n8 + n9;
    }

    public final void setFeedItems(List list2) {
        this.feedItems = list2;
    }

    public final void setHasMore(boolean bl) {
        this.hasMore = bl;
    }

    public final void setNextCursor(String string2) {
        this.nextCursor = string2;
    }

    public String toString() {
        String string2 = this.nextCursor;
        List list2 = this.feedItems;
        boolean bl = this.hasMore;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionFeedBean(nextCursor=");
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
        if (iterator == null) {
            n8 = 0;
            iterator = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
        n8 = this.hasMore ? 1 : 0;
        parcel.writeInt(n8);
    }
}

