package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010Y\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010Z\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u00100J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010a\u001a\u00020\bHÆ\u0003J\t\u0010b\u001a\u00020\bHÆ\u0003Jô\u0001\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010dJ\u0006\u0010e\u001a\u00020fJ\u0013\u0010g\u001a\u00020\b2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0003J\t\u0010j\u001a\u00020fHÖ\u0001J\t\u0010k\u001a\u00020\u0003HÖ\u0001J\u0016\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u0010\r\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b6\u00100\"\u0004\b7\u00102R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010\u001fR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010\u0018\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010\u0019\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010I\"\u0004\bL\u0010KR \u0010M\u001a\u00020\bX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bN\u0010O\u001a\u0004\bM\u0010I\"\u0004\bP\u0010K¨\u0006q"}, d2 = {"Lcom/transsion/moviedetailapi/bean/RoomItem;", "Landroid/os/Parcelable;", "avatar", "", "creatorId", "description", "groupId", "hasJoin", "", "lastPostTime", "name", "newPostCount", "", "postCount", "userCount", "memberAvatars", "", "level", "ops", "tags", "latestPosts", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "builtIn", "isFooter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;ZZ)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getCreatorId", "setCreatorId", "getDescription", "setDescription", "getGroupId", "setGroupId", "getHasJoin", "()Ljava/lang/Boolean;", "setHasJoin", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLastPostTime", "setLastPostTime", "getName", "setName", "getNewPostCount", "()Ljava/lang/Long;", "setNewPostCount", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPostCount", "setPostCount", "getUserCount", "setUserCount", "getMemberAvatars", "()Ljava/util/List;", "setMemberAvatars", "(Ljava/util/List;)V", "getLevel", "setLevel", "getOps", "setOps", "getTags", "setTags", "getLatestPosts", "setLatestPosts", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getBuiltIn", "()Z", "setBuiltIn", "(Z)V", "setFooter", "isSelected", "isSelected$annotations", "()V", "setSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;ZZ)Lcom/transsion/moviedetailapi/bean/RoomItem;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomItem implements Parcelable {
    public static final Parcelable.Creator<RoomItem> CREATOR = new a();
    private String avatar;
    private boolean builtIn;
    private Cover cover;
    private String creatorId;
    private String description;
    private String groupId;
    private Boolean hasJoin;
    private boolean isFooter;
    private transient boolean isSelected;
    private String lastPostTime;
    private List<PostSubjectItem> latestPosts;
    private String level;
    private List<String> memberAvatars;
    private String name;
    private Long newPostCount;
    private String ops;
    private Long postCount;
    private List<String> tags;
    private Long userCount;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RoomItem createFromParcel(Parcel parcel) {
            Boolean bool;
            Long l11;
            Long l12;
            Long l13;
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            boolean z12;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                bool = Boolean.valueOf(z12);
            }
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                l12 = null;
            } else {
                l12 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                l13 = null;
            } else {
                l13 = Long.valueOf(parcel.readLong());
            }
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                int i11 = 0;
                while (i11 != readInt) {
                    arrayList2.add(parcel.readSerializable());
                    i11++;
                    Parcel parcel2 = parcel;
                }
                arrayList = arrayList2;
            }
            Cover cover = (Cover) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            return new RoomItem(readString, readString2, readString3, readString4, bool, readString5, readString6, l11, l12, l13, createStringArrayList, readString7, readString8, createStringArrayList2, arrayList, cover, z10, z11);
        }

        /* renamed from: b */
        public final RoomItem[] newArray(int i11) {
            return new RoomItem[i11];
        }
    }

    public RoomItem(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, Long l11, Long l12, Long l13, List<String> list, String str7, String str8, List<String> list2, List<PostSubjectItem> list3, Cover cover2, boolean z10, boolean z11) {
        this.avatar = str;
        this.creatorId = str2;
        this.description = str3;
        this.groupId = str4;
        this.hasJoin = bool;
        this.lastPostTime = str5;
        this.name = str6;
        this.newPostCount = l11;
        this.postCount = l12;
        this.userCount = l13;
        this.memberAvatars = list;
        this.level = str7;
        this.ops = str8;
        this.tags = list2;
        this.latestPosts = list3;
        this.cover = cover2;
        this.builtIn = z10;
        this.isFooter = z11;
    }

    public static /* synthetic */ RoomItem copy$default(RoomItem roomItem, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, Long l11, Long l12, Long l13, List list, String str7, String str8, List list2, List list3, Cover cover2, boolean z10, boolean z11, int i11, Object obj) {
        RoomItem roomItem2 = roomItem;
        int i12 = i11;
        return roomItem.copy((i12 & 1) != 0 ? roomItem2.avatar : str, (i12 & 2) != 0 ? roomItem2.creatorId : str2, (i12 & 4) != 0 ? roomItem2.description : str3, (i12 & 8) != 0 ? roomItem2.groupId : str4, (i12 & 16) != 0 ? roomItem2.hasJoin : bool, (i12 & 32) != 0 ? roomItem2.lastPostTime : str5, (i12 & 64) != 0 ? roomItem2.name : str6, (i12 & 128) != 0 ? roomItem2.newPostCount : l11, (i12 & 256) != 0 ? roomItem2.postCount : l12, (i12 & 512) != 0 ? roomItem2.userCount : l13, (i12 & 1024) != 0 ? roomItem2.memberAvatars : list, (i12 & 2048) != 0 ? roomItem2.level : str7, (i12 & 4096) != 0 ? roomItem2.ops : str8, (i12 & 8192) != 0 ? roomItem2.tags : list2, (i12 & 16384) != 0 ? roomItem2.latestPosts : list3, (i12 & 32768) != 0 ? roomItem2.cover : cover2, (i12 & 65536) != 0 ? roomItem2.builtIn : z10, (i12 & 131072) != 0 ? roomItem2.isFooter : z11);
    }

    public final String component1() {
        return this.avatar;
    }

    public final Long component10() {
        return this.userCount;
    }

    public final List<String> component11() {
        return this.memberAvatars;
    }

    public final String component12() {
        return this.level;
    }

    public final String component13() {
        return this.ops;
    }

    public final List<String> component14() {
        return this.tags;
    }

    public final List<PostSubjectItem> component15() {
        return this.latestPosts;
    }

    public final Cover component16() {
        return this.cover;
    }

    public final boolean component17() {
        return this.builtIn;
    }

    public final boolean component18() {
        return this.isFooter;
    }

    public final String component2() {
        return this.creatorId;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.groupId;
    }

    public final Boolean component5() {
        return this.hasJoin;
    }

    public final String component6() {
        return this.lastPostTime;
    }

    public final String component7() {
        return this.name;
    }

    public final Long component8() {
        return this.newPostCount;
    }

    public final Long component9() {
        return this.postCount;
    }

    public final RoomItem copy(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, Long l11, Long l12, Long l13, List<String> list, String str7, String str8, List<String> list2, List<PostSubjectItem> list3, Cover cover2, boolean z10, boolean z11) {
        return new RoomItem(str, str2, str3, str4, bool, str5, str6, l11, l12, l13, list, str7, str8, list2, list3, cover2, z10, z11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomItem)) {
            return false;
        }
        RoomItem roomItem = (RoomItem) obj;
        if (Intrinsics.c(this.avatar, roomItem.avatar) && Intrinsics.c(this.creatorId, roomItem.creatorId) && Intrinsics.c(this.description, roomItem.description) && Intrinsics.c(this.groupId, roomItem.groupId) && Intrinsics.c(this.hasJoin, roomItem.hasJoin) && Intrinsics.c(this.lastPostTime, roomItem.lastPostTime) && Intrinsics.c(this.name, roomItem.name) && Intrinsics.c(this.newPostCount, roomItem.newPostCount) && Intrinsics.c(this.postCount, roomItem.postCount) && Intrinsics.c(this.userCount, roomItem.userCount) && Intrinsics.c(this.memberAvatars, roomItem.memberAvatars) && Intrinsics.c(this.level, roomItem.level) && Intrinsics.c(this.ops, roomItem.ops) && Intrinsics.c(this.tags, roomItem.tags) && Intrinsics.c(this.latestPosts, roomItem.latestPosts) && Intrinsics.c(this.cover, roomItem.cover) && this.builtIn == roomItem.builtIn && this.isFooter == roomItem.isFooter) {
            return true;
        }
        return false;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getCreatorId() {
        return this.creatorId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Boolean getHasJoin() {
        return this.hasJoin;
    }

    public final String getLastPostTime() {
        return this.lastPostTime;
    }

    public final List<PostSubjectItem> getLatestPosts() {
        return this.latestPosts;
    }

    public final String getLevel() {
        return this.level;
    }

    public final List<String> getMemberAvatars() {
        return this.memberAvatars;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getNewPostCount() {
        return this.newPostCount;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Long getPostCount() {
        return this.postCount;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        String str = this.avatar;
        int i26 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i27 = i11 * 31;
        String str2 = this.creatorId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i28 = (i27 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i29 = (i28 + i13) * 31;
        String str4 = this.groupId;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i30 = (i29 + i14) * 31;
        Boolean bool = this.hasJoin;
        if (bool == null) {
            i15 = 0;
        } else {
            i15 = bool.hashCode();
        }
        int i31 = (i30 + i15) * 31;
        String str5 = this.lastPostTime;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i32 = (i31 + i16) * 31;
        String str6 = this.name;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i33 = (i32 + i17) * 31;
        Long l11 = this.newPostCount;
        if (l11 == null) {
            i18 = 0;
        } else {
            i18 = l11.hashCode();
        }
        int i34 = (i33 + i18) * 31;
        Long l12 = this.postCount;
        if (l12 == null) {
            i19 = 0;
        } else {
            i19 = l12.hashCode();
        }
        int i35 = (i34 + i19) * 31;
        Long l13 = this.userCount;
        if (l13 == null) {
            i20 = 0;
        } else {
            i20 = l13.hashCode();
        }
        int i36 = (i35 + i20) * 31;
        List<String> list = this.memberAvatars;
        if (list == null) {
            i21 = 0;
        } else {
            i21 = list.hashCode();
        }
        int i37 = (i36 + i21) * 31;
        String str7 = this.level;
        if (str7 == null) {
            i22 = 0;
        } else {
            i22 = str7.hashCode();
        }
        int i38 = (i37 + i22) * 31;
        String str8 = this.ops;
        if (str8 == null) {
            i23 = 0;
        } else {
            i23 = str8.hashCode();
        }
        int i39 = (i38 + i23) * 31;
        List<String> list2 = this.tags;
        if (list2 == null) {
            i24 = 0;
        } else {
            i24 = list2.hashCode();
        }
        int i40 = (i39 + i24) * 31;
        List<PostSubjectItem> list3 = this.latestPosts;
        if (list3 == null) {
            i25 = 0;
        } else {
            i25 = list3.hashCode();
        }
        int i41 = (i40 + i25) * 31;
        Cover cover2 = this.cover;
        if (cover2 != null) {
            i26 = cover2.hashCode();
        }
        return ((((i41 + i26) * 31) + e.a(this.builtIn)) * 31) + e.a(this.isFooter);
    }

    public final boolean isFooter() {
        return this.isFooter;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setCreatorId(String str) {
        this.creatorId = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setFooter(boolean z10) {
        this.isFooter = z10;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasJoin(Boolean bool) {
        this.hasJoin = bool;
    }

    public final void setLastPostTime(String str) {
        this.lastPostTime = str;
    }

    public final void setLatestPosts(List<PostSubjectItem> list) {
        this.latestPosts = list;
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setMemberAvatars(List<String> list) {
        this.memberAvatars = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNewPostCount(Long l11) {
        this.newPostCount = l11;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPostCount(Long l11) {
        this.postCount = l11;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setUserCount(Long l11) {
        this.userCount = l11;
    }

    public String toString() {
        String str = this.avatar;
        String str2 = this.creatorId;
        String str3 = this.description;
        String str4 = this.groupId;
        Boolean bool = this.hasJoin;
        String str5 = this.lastPostTime;
        String str6 = this.name;
        Long l11 = this.newPostCount;
        Long l12 = this.postCount;
        Long l13 = this.userCount;
        List<String> list = this.memberAvatars;
        String str7 = this.level;
        String str8 = this.ops;
        List<String> list2 = this.tags;
        List<PostSubjectItem> list3 = this.latestPosts;
        Cover cover2 = this.cover;
        boolean z10 = this.builtIn;
        boolean z11 = this.isFooter;
        return "RoomItem(avatar=" + str + ", creatorId=" + str2 + ", description=" + str3 + ", groupId=" + str4 + ", hasJoin=" + bool + ", lastPostTime=" + str5 + ", name=" + str6 + ", newPostCount=" + l11 + ", postCount=" + l12 + ", userCount=" + l13 + ", memberAvatars=" + list + ", level=" + str7 + ", ops=" + str8 + ", tags=" + list2 + ", latestPosts=" + list3 + ", cover=" + cover2 + ", builtIn=" + z10 + ", isFooter=" + z11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.avatar);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.description);
        parcel.writeString(this.groupId);
        Boolean bool = this.hasJoin;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.lastPostTime);
        parcel.writeString(this.name);
        Long l11 = this.newPostCount;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.postCount;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        Long l13 = this.userCount;
        if (l13 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l13.longValue());
        }
        parcel.writeStringList(this.memberAvatars);
        parcel.writeString(this.level);
        parcel.writeString(this.ops);
        parcel.writeStringList(this.tags);
        List<PostSubjectItem> list = this.latestPosts;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (PostSubjectItem writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeSerializable(this.cover);
        parcel.writeInt(this.builtIn ? 1 : 0);
        parcel.writeInt(this.isFooter ? 1 : 0);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RoomItem(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, Long l11, Long l12, Long l13, List list, String str7, String str8, List list2, List list3, Cover cover2, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, bool, str5, str6, l11, l12, l13, list, str7, str8, list2, list3, cover2, (i11 & 65536) != 0 ? false : z10, (i11 & 131072) != 0 ? false : z11);
    }
}
