package com.transsion.home.bean;

import androidx.annotation.Keep;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\b\b\u0018\u0000 52\u00020\u0001:\u00016B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJJ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010$R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0013\u00100\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b/\u0010\u0017R\u0013\u00102\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b1\u0010\u0017R\u0013\u00104\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b3\u0010\u0017¨\u00067"}, d2 = {"Lcom/transsion/home/bean/UGCFilterVideoItem;", "Ljava/io/Serializable;", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "content", "", "channelId", "", "selectItems", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nonAdDelegate", "<init>", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContent;Ljava/lang/String;Ljava/util/Map;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/Map;", "component4", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "copy", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContent;Ljava/lang/String;Ljava/util/Map;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)Lcom/transsion/home/bean/UGCFilterVideoItem;", "toString", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "getContent", "Ljava/lang/String;", "getChannelId", "setChannelId", "(Ljava/lang/String;)V", "Ljava/util/Map;", "getSelectItems", "setSelectItems", "(Ljava/util/Map;)V", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "getNonAdDelegate", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "isAd", "()Z", "getVideoId", "videoId", "getTitle", "title", "getOps", "ops", "Companion", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCFilterVideoItem implements Serializable {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private String channelId;
    private final UGCContent content;
    private BiddingNativeManager nonAdDelegate;
    private Map<String, String> selectItems;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCFilterVideoItem a(BiddingNativeManager biddingNativeManager, String str, Map map) {
            BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
            Intrinsics.h(biddingNativeManager2, "adManager");
            return new UGCFilterVideoItem(new UGCContent("UGC_VIDEO", new UGCVideo((String) null, (String) null, (String) null, (List) null, (Cover) null, (Cover) null, (String) null, (Long) null, (String) null, (String) null, (Long) null, (String) null, (UGCVideoCreator) null, (UGCVideoInteractiveInfo) null, (UGCVideoBelongToCollection) null, (String) null, (String) null, (List) null, (UGCVideoDescImage) null, (String) null, (String) null, (List) null, (Integer) null, 0, false, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, 536806432, (DefaultConstructorMarker) null), (UGCCollection) null, (UGCVerticalRank) null, (UGCVideoHashTag) null), str, map, biddingNativeManager2);
        }

        public final UGCFilterVideoItem b(UGCContent uGCContent, String str, Map map) {
            Intrinsics.h(uGCContent, "content");
            return new UGCFilterVideoItem(uGCContent, str, map, (BiddingNativeManager) null);
        }

        private a() {
        }
    }

    public UGCFilterVideoItem(UGCContent uGCContent, String str, Map<String, String> map, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(uGCContent, "content");
        this.content = uGCContent;
        this.channelId = str;
        this.selectItems = map;
        this.nonAdDelegate = biddingNativeManager;
    }

    public static /* synthetic */ UGCFilterVideoItem copy$default(UGCFilterVideoItem uGCFilterVideoItem, UGCContent uGCContent, String str, Map<String, String> map, BiddingNativeManager biddingNativeManager, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uGCContent = uGCFilterVideoItem.content;
        }
        if ((i11 & 2) != 0) {
            str = uGCFilterVideoItem.channelId;
        }
        if ((i11 & 4) != 0) {
            map = uGCFilterVideoItem.selectItems;
        }
        if ((i11 & 8) != 0) {
            biddingNativeManager = uGCFilterVideoItem.nonAdDelegate;
        }
        return uGCFilterVideoItem.copy(uGCContent, str, map, biddingNativeManager);
    }

    public final UGCContent component1() {
        return this.content;
    }

    public final String component2() {
        return this.channelId;
    }

    public final Map<String, String> component3() {
        return this.selectItems;
    }

    public final BiddingNativeManager component4() {
        return this.nonAdDelegate;
    }

    public final UGCFilterVideoItem copy(UGCContent uGCContent, String str, Map<String, String> map, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(uGCContent, "content");
        return new UGCFilterVideoItem(uGCContent, str, map, biddingNativeManager);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        String str;
        String str2;
        String str3;
        if (this == obj) {
            return true;
        }
        String str4 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.c(UGCFilterVideoItem.class, cls)) {
            return false;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.home.bean.UGCFilterVideoItem");
        UGCFilterVideoItem uGCFilterVideoItem = (UGCFilterVideoItem) obj;
        if (!isAd() && !uGCFilterVideoItem.isAd()) {
            String topicType = this.content.getTopicType();
            if (!Intrinsics.c(topicType, uGCFilterVideoItem.content.getTopicType())) {
                return false;
            }
            if (topicType != null) {
                int hashCode = topicType.hashCode();
                if (hashCode != -1989652851) {
                    if (hashCode != 511113132) {
                        if (hashCode == 2033770325 && topicType.equals("VERTICAL_RANK")) {
                            UGCVerticalRank verticalRank = this.content.getVerticalRank();
                            if (verticalRank != null) {
                                str3 = verticalRank.getId();
                            } else {
                                str3 = null;
                            }
                            UGCVerticalRank verticalRank2 = uGCFilterVideoItem.content.getVerticalRank();
                            if (verticalRank2 != null) {
                                str4 = verticalRank2.getId();
                            }
                            return Intrinsics.c(str3, str4);
                        }
                    } else if (topicType.equals("UGC_COLLECTION")) {
                        UGCCollection collection = this.content.getCollection();
                        if (collection != null) {
                            str2 = collection.getCollectionId();
                        } else {
                            str2 = null;
                        }
                        UGCCollection collection2 = uGCFilterVideoItem.content.getCollection();
                        if (collection2 != null) {
                            str4 = collection2.getCollectionId();
                        }
                        return Intrinsics.c(str2, str4);
                    }
                } else if (topicType.equals("UGC_VIDEO")) {
                    UGCVideo video = this.content.getVideo();
                    if (video != null) {
                        str = video.getUgcVideoId();
                    } else {
                        str = null;
                    }
                    UGCVideo video2 = uGCFilterVideoItem.content.getVideo();
                    if (video2 != null) {
                        str4 = video2.getUgcVideoId();
                    }
                    return Intrinsics.c(str, str4);
                }
            }
            return Intrinsics.c(this.content, uGCFilterVideoItem.content);
        } else if (this == obj) {
            return true;
        } else {
            return false;
        }
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final UGCContent getContent() {
        return this.content;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        UGCVideo video;
        UGCCollection collection;
        UGCVerticalRank verticalRank;
        List<UGCVideo> videos;
        UGCVideo uGCVideo;
        String topicType = this.content.getTopicType();
        if (topicType == null) {
            return null;
        }
        int hashCode = topicType.hashCode();
        if (hashCode != -1989652851) {
            if (hashCode != 511113132) {
                if (hashCode != 2033770325 || !topicType.equals("VERTICAL_RANK") || (verticalRank = this.content.getVerticalRank()) == null || (videos = verticalRank.getVideos()) == null || (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) == null) {
                    return null;
                }
                return uGCVideo.getOps();
            } else if (topicType.equals("UGC_COLLECTION") && (collection = this.content.getCollection()) != null) {
                return collection.getOps();
            } else {
                return null;
            }
        } else if (topicType.equals("UGC_VIDEO") && (video = this.content.getVideo()) != null) {
            return video.getOps();
        } else {
            return null;
        }
    }

    public final Map<String, String> getSelectItems() {
        return this.selectItems;
    }

    public final String getTitle() {
        UGCVideo video;
        UGCCollection collection;
        UGCVerticalRank verticalRank;
        String topicType = this.content.getTopicType();
        if (topicType == null) {
            return null;
        }
        int hashCode = topicType.hashCode();
        if (hashCode != -1989652851) {
            if (hashCode != 511113132) {
                if (hashCode == 2033770325 && topicType.equals("VERTICAL_RANK") && (verticalRank = this.content.getVerticalRank()) != null) {
                    return verticalRank.getTitle();
                }
                return null;
            } else if (topicType.equals("UGC_COLLECTION") && (collection = this.content.getCollection()) != null) {
                return collection.getTitle();
            } else {
                return null;
            }
        } else if (topicType.equals("UGC_VIDEO") && (video = this.content.getVideo()) != null) {
            return video.getTitle();
        } else {
            return null;
        }
    }

    public final String getVideoId() {
        UGCVerticalRank verticalRank;
        String str = null;
        if (isAd()) {
            BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
            if (biddingNativeManager != null) {
                str = biddingNativeManager.getSceneId();
            }
            if (str == null) {
                str = TmcConstants.ROUTE_UNKNOWN;
            }
            int identityHashCode = System.identityHashCode(this.nonAdDelegate);
            return "ad_" + str + "_" + identityHashCode;
        } else if (Intrinsics.c(this.content.getTopicType(), "UGC_VIDEO")) {
            UGCVideo video = this.content.getVideo();
            if (video != null) {
                return video.getUgcVideoId();
            }
            return null;
        } else if (Intrinsics.c(this.content.getTopicType(), "UGC_COLLECTION")) {
            UGCCollection collection = this.content.getCollection();
            if (collection != null) {
                return collection.getCollectionId();
            }
            return null;
        } else if (!Intrinsics.c(this.content.getTopicType(), "VERTICAL_RANK") || (verticalRank = this.content.getVerticalRank()) == null) {
            return null;
        } else {
            return verticalRank.getId();
        }
    }

    public int hashCode() {
        String ugcVideoId;
        String collectionId;
        String id2;
        if (isAd()) {
            return System.identityHashCode(this);
        }
        String topicType = this.content.getTopicType();
        if (topicType != null) {
            int hashCode = topicType.hashCode();
            if (hashCode != -1989652851) {
                if (hashCode != 511113132) {
                    if (hashCode == 2033770325 && topicType.equals("VERTICAL_RANK")) {
                        UGCVerticalRank verticalRank = this.content.getVerticalRank();
                        if (verticalRank == null || (id2 = verticalRank.getId()) == null) {
                            return 0;
                        }
                        return id2.hashCode();
                    }
                } else if (topicType.equals("UGC_COLLECTION")) {
                    UGCCollection collection = this.content.getCollection();
                    if (collection == null || (collectionId = collection.getCollectionId()) == null) {
                        return 0;
                    }
                    return collectionId.hashCode();
                }
            } else if (topicType.equals("UGC_VIDEO")) {
                UGCVideo video = this.content.getVideo();
                if (video == null || (ugcVideoId = video.getUgcVideoId()) == null) {
                    return 0;
                }
                return ugcVideoId.hashCode();
            }
        }
        return this.content.hashCode();
    }

    public final boolean isAd() {
        if (this.nonAdDelegate != null) {
            return true;
        }
        return false;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setSelectItems(Map<String, String> map) {
        this.selectItems = map;
    }

    public String toString() {
        UGCContent uGCContent = this.content;
        String str = this.channelId;
        Map<String, String> map = this.selectItems;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        return "UGCFilterVideoItem(content=" + uGCContent + ", channelId=" + str + ", selectItems=" + map + ", nonAdDelegate=" + biddingNativeManager + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UGCFilterVideoItem(UGCContent uGCContent, String str, Map map, BiddingNativeManager biddingNativeManager, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(uGCContent, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : map, (i11 & 8) != 0 ? null : biddingNativeManager);
    }
}
