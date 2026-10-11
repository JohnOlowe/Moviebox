package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/SubscriptionUserFeedData;", "Landroid/os/Parcelable;", "nextCursor", "", "feedItems", "", "Lcom/transsion/room/sub/bean/subscription/FeedItem;", "hasMore", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getNextCursor", "()Ljava/lang/String;", "getFeedItems", "()Ljava/util/List;", "getHasMore", "()Z", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SubscriptionUserFeedData implements Parcelable {
    public static final Parcelable.Creator<SubscriptionUserFeedData> CREATOR = new a();
    private final List<FeedItem> feedItems;
    private final boolean hasMore;
    private final String nextCursor;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SubscriptionUserFeedData createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            boolean z10 = false;
            for (int i11 = 0; i11 != readInt; i11++) {
                arrayList.add(FeedItem.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            }
            return new SubscriptionUserFeedData(readString, arrayList, z10);
        }

        /* renamed from: b */
        public final SubscriptionUserFeedData[] newArray(int i11) {
            return new SubscriptionUserFeedData[i11];
        }
    }

    public SubscriptionUserFeedData() {
        this((String) null, (List) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SubscriptionUserFeedData copy$default(SubscriptionUserFeedData subscriptionUserFeedData, String str, List<FeedItem> list, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = subscriptionUserFeedData.nextCursor;
        }
        if ((i11 & 2) != 0) {
            list = subscriptionUserFeedData.feedItems;
        }
        if ((i11 & 4) != 0) {
            z10 = subscriptionUserFeedData.hasMore;
        }
        return subscriptionUserFeedData.copy(str, list, z10);
    }

    public final String component1() {
        return this.nextCursor;
    }

    public final List<FeedItem> component2() {
        return this.feedItems;
    }

    public final boolean component3() {
        return this.hasMore;
    }

    public final SubscriptionUserFeedData copy(String str, List<FeedItem> list, boolean z10) {
        Intrinsics.h(str, "nextCursor");
        Intrinsics.h(list, "feedItems");
        return new SubscriptionUserFeedData(str, list, z10);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionUserFeedData)) {
            return false;
        }
        SubscriptionUserFeedData subscriptionUserFeedData = (SubscriptionUserFeedData) obj;
        if (Intrinsics.c(this.nextCursor, subscriptionUserFeedData.nextCursor) && Intrinsics.c(this.feedItems, subscriptionUserFeedData.feedItems) && this.hasMore == subscriptionUserFeedData.hasMore) {
            return true;
        }
        return false;
    }

    public final List<FeedItem> getFeedItems() {
        return this.feedItems;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public int hashCode() {
        return (((this.nextCursor.hashCode() * 31) + this.feedItems.hashCode()) * 31) + e.a(this.hasMore);
    }

    public String toString() {
        String str = this.nextCursor;
        List<FeedItem> list = this.feedItems;
        boolean z10 = this.hasMore;
        return "SubscriptionUserFeedData(nextCursor=" + str + ", feedItems=" + list + ", hasMore=" + z10 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.nextCursor);
        List<FeedItem> list = this.feedItems;
        parcel.writeInt(list.size());
        for (FeedItem writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
        parcel.writeInt(this.hasMore ? 1 : 0);
    }

    public SubscriptionUserFeedData(String str, List<FeedItem> list, boolean z10) {
        Intrinsics.h(str, "nextCursor");
        Intrinsics.h(list, "feedItems");
        this.nextCursor = str;
        this.feedItems = list;
        this.hasMore = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionUserFeedData(String str, List list, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? CollectionsKt.l() : list, (i11 & 4) != 0 ? false : z10);
    }
}
