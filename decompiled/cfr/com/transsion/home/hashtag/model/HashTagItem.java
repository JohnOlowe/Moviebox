/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.hashtag.model;

import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagItem {
    public static final int $stable = 8;
    private final List selectedTags;
    private final List tags;
    private final HashTagItemType type;
    private final UGCCollection ugcCollection;
    private final UGCVideo ugcVideo;
    private final UGCVerticalRank verticalRank;

    public HashTagItem(HashTagItemType hashTagItemType, List list2, List list3, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h((Object)hashTagItemType, "type");
        this.type = hashTagItemType;
        this.tags = list2;
        this.selectedTags = list3;
        this.ugcVideo = uGCVideo;
        this.ugcCollection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
    }

    public /* synthetic */ HashTagItem(HashTagItemType hashTagItemType, List object, List object2, UGCVideo object3, UGCCollection object4, UGCVerticalRank object5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        UGCCollection uGCCollection;
        UGCVideo uGCVideo;
        List list2;
        List list3;
        int n9 = n8 & 2;
        UGCVerticalRank uGCVerticalRank = null;
        if (n9 != 0) {
            n9 = 0;
            list3 = null;
        } else {
            list3 = object;
        }
        int n10 = n8 & 4;
        if (n10 != 0) {
            n10 = 0;
            list2 = null;
        } else {
            list2 = object2;
        }
        int n11 = n8 & 8;
        if (n11 != 0) {
            n11 = 0;
            uGCVideo = null;
        } else {
            uGCVideo = object3;
        }
        int n12 = n8 & 0x10;
        if (n12 != 0) {
            n12 = 0;
            uGCCollection = null;
        } else {
            uGCCollection = object4;
        }
        int n13 = n8 & 0x20;
        if (n13 == 0) {
            uGCVerticalRank = object5;
        }
        object = this;
        object2 = hashTagItemType;
        object3 = list3;
        object4 = list2;
        object5 = uGCVideo;
        this(hashTagItemType, list3, list2, uGCVideo, uGCCollection, uGCVerticalRank);
    }

    public static /* synthetic */ HashTagItem copy$default(HashTagItem hashTagItem, HashTagItemType hashTagItemType, List object, List object2, UGCVideo object3, UGCCollection object4, UGCVerticalRank object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            hashTagItemType = hashTagItem.type;
        }
        if ((n9 = n8 & 2) != 0) {
            object = hashTagItem.tags;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = hashTagItem.selectedTags;
        }
        List list2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = hashTagItem.ugcVideo;
        }
        UGCVideo uGCVideo = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = hashTagItem.ugcCollection;
        }
        UGCCollection uGCCollection = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object5 = hashTagItem.verticalRank;
        }
        UGCVerticalRank uGCVerticalRank = object5;
        object = hashTagItem;
        object2 = hashTagItemType;
        object3 = object6;
        object4 = list2;
        object5 = uGCVideo;
        object6 = uGCVerticalRank;
        return hashTagItem.copy(hashTagItemType, (List)object3, list2, uGCVideo, uGCCollection, uGCVerticalRank);
    }

    public final HashTagItemType component1() {
        return this.type;
    }

    public final List component2() {
        return this.tags;
    }

    public final List component3() {
        return this.selectedTags;
    }

    public final UGCVideo component4() {
        return this.ugcVideo;
    }

    public final UGCCollection component5() {
        return this.ugcCollection;
    }

    public final UGCVerticalRank component6() {
        return this.verticalRank;
    }

    public final HashTagItem copy(HashTagItemType hashTagItemType, List list2, List list3, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h((Object)hashTagItemType, "type");
        HashTagItem hashTagItem = new HashTagItem(hashTagItemType, list2, list3, uGCVideo, uGCCollection, uGCVerticalRank);
        return hashTagItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HashTagItem;
        if (!bl2) {
            return false;
        }
        object = (HashTagItem)object;
        Object object2 = this.type;
        Object object3 = ((HashTagItem)object).type;
        if (object2 != object3) {
            return false;
        }
        object2 = this.tags;
        object3 = ((HashTagItem)object).tags;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.selectedTags;
        object3 = ((HashTagItem)object).selectedTags;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ugcVideo;
        object3 = ((HashTagItem)object).ugcVideo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ugcCollection;
        object3 = ((HashTagItem)object).ugcCollection;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object = ((HashTagItem)object).verticalRank;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getSelectedTags() {
        return this.selectedTags;
    }

    public final List getTags() {
        return this.tags;
    }

    public final HashTagItemType getType() {
        return this.type;
    }

    public final UGCCollection getUgcCollection() {
        return this.ugcCollection;
    }

    public final UGCVideo getUgcVideo() {
        return this.ugcVideo;
    }

    public final UGCVerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public int hashCode() {
        int n8;
        HashTagItemType hashTagItemType = this.type;
        int n9 = ((Object)((Object)hashTagItemType)).hashCode() * 31;
        Object object = this.tags;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.selectedTags;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ugcVideo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ugcCollection;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((UGCCollection)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRank;
        if (object != null) {
            n10 = ((UGCVerticalRank)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        HashTagItemType hashTagItemType = this.type;
        List list2 = this.tags;
        List list3 = this.selectedTags;
        UGCVideo uGCVideo = this.ugcVideo;
        UGCCollection uGCCollection = this.ugcCollection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HashTagItem(type=");
        stringBuilder.append((Object)hashTagItemType);
        stringBuilder.append(", tags=");
        stringBuilder.append(list2);
        stringBuilder.append(", selectedTags=");
        stringBuilder.append(list3);
        stringBuilder.append(", ugcVideo=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", ugcCollection=");
        stringBuilder.append(uGCCollection);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(uGCVerticalRank);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

