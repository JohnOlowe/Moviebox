/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.DisplayMeta;
import com.transsion.room.sub.bean.subscription.ItemTrending$a;
import com.transsion.room.sub.bean.subscription.TopicItemTrending;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ItemTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private TopicItemTrending content;
    private DisplayMeta displayMeta;

    static {
        ItemTrending$a itemTrending$a = new ItemTrending$a();
        CREATOR = itemTrending$a;
    }

    public ItemTrending() {
        this(null, null, 3, null);
    }

    public ItemTrending(TopicItemTrending topicItemTrending, DisplayMeta displayMeta) {
        Intrinsics.h(topicItemTrending, "content");
        Intrinsics.h(displayMeta, "displayMeta");
        this.content = topicItemTrending;
        this.displayMeta = displayMeta;
    }

    public /* synthetic */ ItemTrending(TopicItemTrending topicItemTrending, DisplayMeta displayMeta, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            int n10 = 15;
            topicItemTrending = new TopicItemTrending(null, null, null, null, n10, null);
        }
        if ((n8 &= 2) != 0) {
            n8 = 0;
            n9 = 1;
            displayMeta = new DisplayMeta(null, n9, null);
        }
        this(topicItemTrending, displayMeta);
    }

    public static /* synthetic */ ItemTrending copy$default(ItemTrending itemTrending, TopicItemTrending topicItemTrending, DisplayMeta displayMeta, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            topicItemTrending = itemTrending.content;
        }
        if ((n8 &= 2) != 0) {
            displayMeta = itemTrending.displayMeta;
        }
        return itemTrending.copy(topicItemTrending, displayMeta);
    }

    public final TopicItemTrending component1() {
        return this.content;
    }

    public final DisplayMeta component2() {
        return this.displayMeta;
    }

    public final ItemTrending copy(TopicItemTrending topicItemTrending, DisplayMeta displayMeta) {
        Intrinsics.h(topicItemTrending, "content");
        Intrinsics.h(displayMeta, "displayMeta");
        ItemTrending itemTrending = new ItemTrending(topicItemTrending, displayMeta);
        return itemTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ItemTrending;
        if (!bl2) {
            return false;
        }
        object = (ItemTrending)object;
        Parcelable parcelable = this.content;
        TopicItemTrending topicItemTrending = ((ItemTrending)object).content;
        bl2 = Intrinsics.c(parcelable, topicItemTrending);
        if (!bl2) {
            return false;
        }
        parcelable = this.displayMeta;
        object = ((ItemTrending)object).displayMeta;
        boolean bl3 = Intrinsics.c(parcelable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final TopicItemTrending getContent() {
        return this.content;
    }

    public final DisplayMeta getDisplayMeta() {
        return this.displayMeta;
    }

    public int hashCode() {
        int n8 = this.content.hashCode() * 31;
        int n9 = this.displayMeta.hashCode();
        return n8 + n9;
    }

    public final void setContent(TopicItemTrending topicItemTrending) {
        Intrinsics.h(topicItemTrending, "<set-?>");
        this.content = topicItemTrending;
    }

    public final void setDisplayMeta(DisplayMeta displayMeta) {
        Intrinsics.h(displayMeta, "<set-?>");
        this.displayMeta = displayMeta;
    }

    public String toString() {
        TopicItemTrending topicItemTrending = this.content;
        DisplayMeta displayMeta = this.displayMeta;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ItemTrending(content=");
        stringBuilder.append(topicItemTrending);
        stringBuilder.append(", displayMeta=");
        stringBuilder.append(displayMeta);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        this.content.writeToParcel(parcel, n8);
        this.displayMeta.writeToParcel(parcel, n8);
    }
}

