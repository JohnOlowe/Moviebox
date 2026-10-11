package com.transsion.home.hashtag.model;

import androidx.annotation.Keep;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/transsion/home/hashtag/model/HashTagItem;", "", "type", "Lcom/transsion/home/hashtag/model/HashTagItemType;", "tags", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "selectedTags", "ugcVideo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcCollection", "Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "verticalRank", "Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "<init>", "(Lcom/transsion/home/hashtag/model/HashTagItemType;Ljava/util/List;Ljava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;)V", "getType", "()Lcom/transsion/home/hashtag/model/HashTagItemType;", "getTags", "()Ljava/util/List;", "getSelectedTags", "getUgcVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "getUgcCollection", "()Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "getVerticalRank", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HashTagItem {
    public static final int $stable = 8;
    private final List<UGCVideoHashTag> selectedTags;
    private final List<UGCVideoHashTag> tags;
    private final HashTagItemType type;
    private final UGCCollection ugcCollection;
    private final UGCVideo ugcVideo;
    private final UGCVerticalRank verticalRank;

    public HashTagItem(HashTagItemType hashTagItemType, List<UGCVideoHashTag> list, List<UGCVideoHashTag> list2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(hashTagItemType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.type = hashTagItemType;
        this.tags = list;
        this.selectedTags = list2;
        this.ugcVideo = uGCVideo;
        this.ugcCollection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
    }

    public static /* synthetic */ HashTagItem copy$default(HashTagItem hashTagItem, HashTagItemType hashTagItemType, List<UGCVideoHashTag> list, List<UGCVideoHashTag> list2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hashTagItemType = hashTagItem.type;
        }
        if ((i11 & 2) != 0) {
            list = hashTagItem.tags;
        }
        List<UGCVideoHashTag> list3 = list;
        if ((i11 & 4) != 0) {
            list2 = hashTagItem.selectedTags;
        }
        List<UGCVideoHashTag> list4 = list2;
        if ((i11 & 8) != 0) {
            uGCVideo = hashTagItem.ugcVideo;
        }
        UGCVideo uGCVideo2 = uGCVideo;
        if ((i11 & 16) != 0) {
            uGCCollection = hashTagItem.ugcCollection;
        }
        UGCCollection uGCCollection2 = uGCCollection;
        if ((i11 & 32) != 0) {
            uGCVerticalRank = hashTagItem.verticalRank;
        }
        return hashTagItem.copy(hashTagItemType, list3, list4, uGCVideo2, uGCCollection2, uGCVerticalRank);
    }

    public final HashTagItemType component1() {
        return this.type;
    }

    public final List<UGCVideoHashTag> component2() {
        return this.tags;
    }

    public final List<UGCVideoHashTag> component3() {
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

    public final HashTagItem copy(HashTagItemType hashTagItemType, List<UGCVideoHashTag> list, List<UGCVideoHashTag> list2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(hashTagItemType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        return new HashTagItem(hashTagItemType, list, list2, uGCVideo, uGCCollection, uGCVerticalRank);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HashTagItem)) {
            return false;
        }
        HashTagItem hashTagItem = (HashTagItem) obj;
        if (this.type == hashTagItem.type && Intrinsics.c(this.tags, hashTagItem.tags) && Intrinsics.c(this.selectedTags, hashTagItem.selectedTags) && Intrinsics.c(this.ugcVideo, hashTagItem.ugcVideo) && Intrinsics.c(this.ugcCollection, hashTagItem.ugcCollection) && Intrinsics.c(this.verticalRank, hashTagItem.verticalRank)) {
            return true;
        }
        return false;
    }

    public final List<UGCVideoHashTag> getSelectedTags() {
        return this.selectedTags;
    }

    public final List<UGCVideoHashTag> getTags() {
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
        int i11;
        int i12;
        int i13;
        int i14;
        int hashCode = this.type.hashCode() * 31;
        List<UGCVideoHashTag> list = this.tags;
        int i15 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i16 = (hashCode + i11) * 31;
        List<UGCVideoHashTag> list2 = this.selectedTags;
        if (list2 == null) {
            i12 = 0;
        } else {
            i12 = list2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        UGCVideo uGCVideo = this.ugcVideo;
        if (uGCVideo == null) {
            i13 = 0;
        } else {
            i13 = uGCVideo.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        UGCCollection uGCCollection = this.ugcCollection;
        if (uGCCollection == null) {
            i14 = 0;
        } else {
            i14 = uGCCollection.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank != null) {
            i15 = uGCVerticalRank.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        HashTagItemType hashTagItemType = this.type;
        List<UGCVideoHashTag> list = this.tags;
        List<UGCVideoHashTag> list2 = this.selectedTags;
        UGCVideo uGCVideo = this.ugcVideo;
        UGCCollection uGCCollection = this.ugcCollection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        return "HashTagItem(type=" + hashTagItemType + ", tags=" + list + ", selectedTags=" + list2 + ", ugcVideo=" + uGCVideo + ", ugcCollection=" + uGCCollection + ", verticalRank=" + uGCVerticalRank + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ HashTagItem(com.transsion.home.hashtag.model.HashTagItemType r7, java.util.List r8, java.util.List r9, com.transsion.ugcvideodetail.api.bean.UGCVideo r10, com.transsion.ugcvideodetail.api.bean.UGCCollection r11, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r6 = this;
            r0 = r13 & 2
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r0 = r1
            goto L_0x0008
        L_0x0007:
            r0 = r8
        L_0x0008:
            r2 = r13 & 4
            if (r2 == 0) goto L_0x000e
            r2 = r1
            goto L_0x000f
        L_0x000e:
            r2 = r9
        L_0x000f:
            r3 = r13 & 8
            if (r3 == 0) goto L_0x0015
            r3 = r1
            goto L_0x0016
        L_0x0015:
            r3 = r10
        L_0x0016:
            r4 = r13 & 16
            if (r4 == 0) goto L_0x001c
            r4 = r1
            goto L_0x001d
        L_0x001c:
            r4 = r11
        L_0x001d:
            r5 = r13 & 32
            if (r5 == 0) goto L_0x0022
            goto L_0x0023
        L_0x0022:
            r1 = r12
        L_0x0023:
            r8 = r6
            r9 = r7
            r10 = r0
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.hashtag.model.HashTagItem.<init>(com.transsion.home.hashtag.model.HashTagItemType, java.util.List, java.util.List, com.transsion.ugcvideodetail.api.bean.UGCVideo, com.transsion.ugcvideodetail.api.bean.UGCCollection, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
