/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionBelongInfoFeed;
import com.transsion.room.sub.bean.subscription.CoverInfoFeed;
import com.transsion.room.sub.bean.subscription.CreatorInfoFeed;
import com.transsion.room.sub.bean.subscription.FeedItem$a;
import com.transsion.room.sub.bean.subscription.HashTagFeed;
import com.transsion.room.sub.bean.subscription.InteractiveInfoFeed;
import com.transsion.room.sub.bean.subscription.OperatingInfoFeed;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FeedItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private CollectionBelongInfoFeed belongToCollection;
    private String category;
    private String corner;
    private List country;
    private CoverInfoFeed cover;
    private CreatorInfoFeed creator;
    private String description;
    private int duration;
    private List genres;
    private List hashTags;
    private InteractiveInfoFeed interactiveInfo;
    private OperatingInfoFeed operatingInfo;
    private String ops;
    private String publishTime;
    private String releaseDate;
    private String subjectId;
    private String title;
    private String ugcVideoId;
    private String watchNum;

    static {
        FeedItem$a feedItem$a = new FeedItem$a();
        CREATOR = feedItem$a;
    }

    public FeedItem(String string2, String string3, String string4, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String string5, List list2, int n8, String string6, String string7, List list3, InteractiveInfoFeed interactiveInfoFeed, String string8, CollectionBelongInfoFeed collectionBelongInfoFeed, String string9, String string10, List list4, String string11, OperatingInfoFeed operatingInfoFeed) {
        Intrinsics.h(list3, "hashTags");
        this.ugcVideoId = string2;
        this.title = string3;
        this.description = string4;
        this.cover = coverInfoFeed;
        this.creator = creatorInfoFeed;
        this.category = string5;
        this.genres = list2;
        this.duration = n8;
        this.publishTime = string6;
        this.watchNum = string7;
        this.hashTags = list3;
        this.interactiveInfo = interactiveInfoFeed;
        this.subjectId = string8;
        this.belongToCollection = collectionBelongInfoFeed;
        this.ops = string9;
        this.corner = string10;
        this.country = list4;
        this.releaseDate = string11;
        this.operatingInfo = operatingInfoFeed;
    }

    public /* synthetic */ FeedItem(String string2, String string3, String string4, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String string5, List list2, int n8, String string6, String string7, List list3, InteractiveInfoFeed interactiveInfoFeed, String string8, CollectionBelongInfoFeed collectionBelongInfoFeed, String string9, String string10, List list4, String string11, OperatingInfoFeed operatingInfoFeed, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10;
        int n11 = n9;
        int n12 = n9 & 1;
        String string12 = n12 != 0 ? null : string2;
        n12 = n11 & 2;
        String string13 = n12 != 0 ? null : string3;
        n12 = n11 & 4;
        String string14 = n12 != 0 ? null : string4;
        n12 = n11 & 8;
        CoverInfoFeed coverInfoFeed2 = n12 != 0 ? null : coverInfoFeed;
        n12 = n11 & 0x10;
        CreatorInfoFeed creatorInfoFeed2 = n12 != 0 ? null : creatorInfoFeed;
        n12 = n11 & 0x20;
        String string15 = n12 != 0 ? null : string5;
        n12 = n11 & 0x80;
        if (n12 != 0) {
            n12 = 0;
            n10 = 0;
        } else {
            n10 = n8;
        }
        n12 = n11 & 0x100;
        String string16 = n12 != 0 ? null : string6;
        n12 = n11 & 0x200;
        String string17 = n12 != 0 ? null : string7;
        n12 = n11 & 0x800;
        InteractiveInfoFeed interactiveInfoFeed2 = n12 != 0 ? null : interactiveInfoFeed;
        n12 = n11 & 0x1000;
        String string18 = n12 != 0 ? null : string8;
        n12 = n11 & 0x2000;
        CollectionBelongInfoFeed collectionBelongInfoFeed2 = n12 != 0 ? null : collectionBelongInfoFeed;
        n12 = n11 & 0x4000;
        String string19 = n12 != 0 ? null : string9;
        n12 = 0x8000 & n11;
        String string20 = n12 != 0 ? null : string10;
        n12 = 0x10000 & n11;
        List list5 = n12 != 0 ? null : list4;
        n12 = 0x20000 & n11;
        String string21 = n12 != 0 ? null : string11;
        n12 = 262144;
        OperatingInfoFeed operatingInfoFeed2 = (n11 &= n12) != 0 ? null : operatingInfoFeed;
        this(string12, string13, string14, coverInfoFeed2, creatorInfoFeed2, string15, list2, n10, string16, string17, list3, interactiveInfoFeed2, string18, collectionBelongInfoFeed2, string19, string20, list5, string21, operatingInfoFeed2);
    }

    public static /* synthetic */ FeedItem copy$default(FeedItem feedItem, String string2, String string3, String string4, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String string5, List list2, int n8, String string6, String string7, List list3, InteractiveInfoFeed interactiveInfoFeed, String string8, CollectionBelongInfoFeed collectionBelongInfoFeed, String object, String object2, List object3, String object4, OperatingInfoFeed operatingInfoFeed, int n9, Object object5) {
        FeedItem feedItem2 = feedItem;
        int n10 = n9;
        int n11 = n9 & 1;
        String string9 = n11 != 0 ? feedItem.ugcVideoId : string2;
        int n12 = n10 & 2;
        String string10 = n12 != 0 ? feedItem2.title : string3;
        int n13 = n10 & 4;
        String string11 = n13 != 0 ? feedItem2.description : string4;
        int n14 = n10 & 8;
        CoverInfoFeed coverInfoFeed2 = n14 != 0 ? feedItem2.cover : coverInfoFeed;
        int n15 = n10 & 0x10;
        CreatorInfoFeed creatorInfoFeed2 = n15 != 0 ? feedItem2.creator : creatorInfoFeed;
        int n16 = n10 & 0x20;
        String string12 = n16 != 0 ? feedItem2.category : string5;
        int n17 = n10 & 0x40;
        List list4 = n17 != 0 ? feedItem2.genres : list2;
        int n18 = n10 & 0x80;
        n18 = n18 != 0 ? feedItem2.duration : n8;
        int n19 = n10 & 0x100;
        String string13 = n19 != 0 ? feedItem2.publishTime : string6;
        int n20 = n10 & 0x200;
        String string14 = n20 != 0 ? feedItem2.watchNum : string7;
        int n21 = n10 & 0x400;
        List list5 = n21 != 0 ? feedItem2.hashTags : list3;
        int n22 = n10 & 0x800;
        InteractiveInfoFeed interactiveInfoFeed2 = n22 != 0 ? feedItem2.interactiveInfo : interactiveInfoFeed;
        int n23 = n10 & 0x1000;
        String string15 = n23 != 0 ? feedItem2.subjectId : string8;
        int n24 = n10 & 0x2000;
        Object object6 = n24 != 0 ? feedItem2.belongToCollection : collectionBelongInfoFeed;
        collectionBelongInfoFeed = object6;
        n24 = n10 & 0x4000;
        object6 = n24 != 0 ? feedItem2.ops : object;
        int n25 = n10 & 0x8000;
        object = object6;
        object6 = n25 != 0 ? feedItem2.corner : object2;
        n25 = n10 & 0x10000;
        object2 = object6;
        object6 = n25 != 0 ? feedItem2.country : object3;
        n25 = n10 & 0x20000;
        object3 = object6;
        object6 = n25 != 0 ? feedItem2.releaseDate : object4;
        n25 = 262144;
        OperatingInfoFeed operatingInfoFeed2 = (n10 &= n25) != 0 ? feedItem2.operatingInfo : operatingInfoFeed;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        coverInfoFeed = coverInfoFeed2;
        creatorInfoFeed = creatorInfoFeed2;
        string5 = string12;
        list2 = list4;
        n8 = n18;
        string6 = string13;
        string7 = string14;
        list3 = list5;
        interactiveInfoFeed = interactiveInfoFeed2;
        string8 = string15;
        object4 = object6;
        operatingInfoFeed = operatingInfoFeed2;
        return feedItem.copy(string9, string10, string11, coverInfoFeed2, creatorInfoFeed2, string12, list4, n18, string13, string14, list5, interactiveInfoFeed2, string15, collectionBelongInfoFeed, (String)object, (String)object2, (List)object3, (String)object6, operatingInfoFeed2);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final String component10() {
        return this.watchNum;
    }

    public final List component11() {
        return this.hashTags;
    }

    public final InteractiveInfoFeed component12() {
        return this.interactiveInfo;
    }

    public final String component13() {
        return this.subjectId;
    }

    public final CollectionBelongInfoFeed component14() {
        return this.belongToCollection;
    }

    public final String component15() {
        return this.ops;
    }

    public final String component16() {
        return this.corner;
    }

    public final List component17() {
        return this.country;
    }

    public final String component18() {
        return this.releaseDate;
    }

    public final OperatingInfoFeed component19() {
        return this.operatingInfo;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final CoverInfoFeed component4() {
        return this.cover;
    }

    public final CreatorInfoFeed component5() {
        return this.creator;
    }

    public final String component6() {
        return this.category;
    }

    public final List component7() {
        return this.genres;
    }

    public final int component8() {
        return this.duration;
    }

    public final String component9() {
        return this.publishTime;
    }

    public final FeedItem copy(String string2, String string3, String string4, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String string5, List list2, int n8, String string6, String string7, List list3, InteractiveInfoFeed interactiveInfoFeed, String string8, CollectionBelongInfoFeed collectionBelongInfoFeed, String string9, String string10, List list4, String string11, OperatingInfoFeed operatingInfoFeed) {
        Intrinsics.h(list3, "hashTags");
        FeedItem feedItem = new FeedItem(string2, string3, string4, coverInfoFeed, creatorInfoFeed, string5, list2, n8, string6, string7, list3, interactiveInfoFeed, string8, collectionBelongInfoFeed, string9, string10, list4, string11, operatingInfoFeed);
        return feedItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FeedItem;
        if (n8 == 0) {
            return false;
        }
        object = (FeedItem)object;
        Object object2 = this.ugcVideoId;
        Object object3 = ((FeedItem)object).ugcVideoId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((FeedItem)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((FeedItem)object).description;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((FeedItem)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.creator;
        object3 = ((FeedItem)object).creator;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.category;
        object3 = ((FeedItem)object).category;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.genres;
        object3 = ((FeedItem)object).genres;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.duration;
        int n9 = ((FeedItem)object).duration;
        if (n8 != n9) {
            return false;
        }
        object2 = this.publishTime;
        object3 = ((FeedItem)object).publishTime;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.watchNum;
        object3 = ((FeedItem)object).watchNum;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.hashTags;
        object3 = ((FeedItem)object).hashTags;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.interactiveInfo;
        object3 = ((FeedItem)object).interactiveInfo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((FeedItem)object).subjectId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.belongToCollection;
        object3 = ((FeedItem)object).belongToCollection;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object3 = ((FeedItem)object).ops;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.corner;
        object3 = ((FeedItem)object).corner;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.country;
        object3 = ((FeedItem)object).country;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((FeedItem)object).releaseDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.operatingInfo;
        object = ((FeedItem)object).operatingInfo;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final CollectionBelongInfoFeed getBelongToCollection() {
        return this.belongToCollection;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final List getCountry() {
        return this.country;
    }

    public final CoverInfoFeed getCover() {
        return this.cover;
    }

    public final CreatorInfoFeed getCreator() {
        return this.creator;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final List getGenres() {
        return this.genres;
    }

    public final List getHashTags() {
        return this.hashTags;
    }

    public final InteractiveInfoFeed getInteractiveInfo() {
        return this.interactiveInfo;
    }

    public final OperatingInfoFeed getOperatingInfo() {
        return this.operatingInfo;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPublishTime() {
        return this.publishTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getWatchNum() {
        return this.watchNum;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.ugcVideoId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CoverInfoFeed)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.creator;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CreatorInfoFeed)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genres;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.duration;
        n9 = (n9 + n8) * 31;
        object = this.publishTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.watchNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = ((Object)this.hashTags).hashCode();
        n9 = (n9 + n8) * 31;
        object = this.interactiveInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((InteractiveInfoFeed)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.belongToCollection;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CollectionBelongInfoFeed)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.corner;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.country;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.releaseDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.operatingInfo;
        if (object != null) {
            n10 = ((OperatingInfoFeed)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setBelongToCollection(CollectionBelongInfoFeed collectionBelongInfoFeed) {
        this.belongToCollection = collectionBelongInfoFeed;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setCorner(String string2) {
        this.corner = string2;
    }

    public final void setCountry(List list2) {
        this.country = list2;
    }

    public final void setCover(CoverInfoFeed coverInfoFeed) {
        this.cover = coverInfoFeed;
    }

    public final void setCreator(CreatorInfoFeed creatorInfoFeed) {
        this.creator = creatorInfoFeed;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDuration(int n8) {
        this.duration = n8;
    }

    public final void setGenres(List list2) {
        this.genres = list2;
    }

    public final void setHashTags(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.hashTags = list2;
    }

    public final void setInteractiveInfo(InteractiveInfoFeed interactiveInfoFeed) {
        this.interactiveInfo = interactiveInfoFeed;
    }

    public final void setOperatingInfo(OperatingInfoFeed operatingInfoFeed) {
        this.operatingInfo = operatingInfoFeed;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPublishTime(String string2) {
        this.publishTime = string2;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public final void setWatchNum(String string2) {
        this.watchNum = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.ugcVideoId;
        String string2 = this.title;
        String string3 = this.description;
        CoverInfoFeed coverInfoFeed = this.cover;
        CreatorInfoFeed creatorInfoFeed = this.creator;
        String string4 = this.category;
        List list2 = this.genres;
        int n8 = this.duration;
        String string5 = this.publishTime;
        String string6 = this.watchNum;
        List list3 = this.hashTags;
        InteractiveInfoFeed interactiveInfoFeed = this.interactiveInfo;
        String string7 = this.subjectId;
        CollectionBelongInfoFeed collectionBelongInfoFeed = this.belongToCollection;
        String string8 = this.ops;
        String string9 = this.corner;
        List list4 = this.country;
        String string10 = this.releaseDate;
        OperatingInfoFeed operatingInfoFeed = this.operatingInfo;
        object = new StringBuilder();
        ((StringBuilder)object).append("FeedItem(ugcVideoId=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", description=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", cover=");
        ((StringBuilder)object).append(coverInfoFeed);
        ((StringBuilder)object).append(", creator=");
        ((StringBuilder)object).append(creatorInfoFeed);
        ((StringBuilder)object).append(", category=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", genres=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", duration=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", publishTime=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", watchNum=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", hashTags=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", interactiveInfo=");
        ((StringBuilder)object).append(interactiveInfoFeed);
        ((StringBuilder)object).append(", subjectId=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", belongToCollection=");
        ((StringBuilder)object).append(collectionBelongInfoFeed);
        ((StringBuilder)object).append(", ops=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", corner=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", country=");
        object2 = list4;
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", releaseDate=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", operatingInfo=");
        object2 = operatingInfoFeed;
        ((StringBuilder)object).append(operatingInfoFeed);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.ugcVideoId;
        parcel.writeString((String)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.description;
        parcel.writeString((String)object);
        object = this.cover;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CoverInfoFeed)object).writeToParcel(parcel, n8);
        }
        object = this.creator;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CreatorInfoFeed)object).writeToParcel(parcel, n8);
        }
        object = this.category;
        parcel.writeString((String)object);
        object = this.genres;
        parcel.writeStringList((List<String>)object);
        int n10 = this.duration;
        parcel.writeInt(n10);
        object = this.publishTime;
        parcel.writeString((String)object);
        object = this.watchNum;
        parcel.writeString((String)object);
        object = this.hashTags;
        int n11 = object.size();
        parcel.writeInt(n11);
        object = object.iterator();
        while ((n11 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            HashTagFeed hashTagFeed = (HashTagFeed)object.next();
            hashTagFeed.writeToParcel(parcel, n8);
        }
        object = this.interactiveInfo;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((InteractiveInfoFeed)object).writeToParcel(parcel, n8);
        }
        object = this.subjectId;
        parcel.writeString((String)object);
        object = this.belongToCollection;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CollectionBelongInfoFeed)object).writeToParcel(parcel, n8);
        }
        object = this.ops;
        parcel.writeString((String)object);
        object = this.corner;
        parcel.writeString((String)object);
        object = this.country;
        parcel.writeStringList((List<String>)object);
        object = this.releaseDate;
        parcel.writeString((String)object);
        object = this.operatingInfo;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((OperatingInfoFeed)object).writeToParcel(parcel, n8);
        }
    }
}

