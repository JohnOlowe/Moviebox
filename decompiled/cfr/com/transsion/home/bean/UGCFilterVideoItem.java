/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.bean.UGCFilterVideoItem$a;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterVideoItem
implements Serializable {
    public static final int $stable;
    public static final UGCFilterVideoItem$a Companion;
    private String channelId;
    private final UGCContent content;
    private BiddingNativeManager nonAdDelegate;
    private Map selectItems;

    static {
        UGCFilterVideoItem$a uGCFilterVideoItem$a;
        Companion = uGCFilterVideoItem$a = new UGCFilterVideoItem$a(null);
        $stable = 8;
    }

    public UGCFilterVideoItem(UGCContent uGCContent, String string2, Map map2, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(uGCContent, "content");
        this.content = uGCContent;
        this.channelId = string2;
        this.selectItems = map2;
        this.nonAdDelegate = biddingNativeManager;
    }

    public /* synthetic */ UGCFilterVideoItem(UGCContent uGCContent, String string2, Map map2, BiddingNativeManager biddingNativeManager, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            map2 = null;
        }
        if ((n8 &= 8) != 0) {
            biddingNativeManager = null;
        }
        this(uGCContent, string2, map2, biddingNativeManager);
    }

    public static /* synthetic */ UGCFilterVideoItem copy$default(UGCFilterVideoItem uGCFilterVideoItem, UGCContent uGCContent, String string2, Map map2, BiddingNativeManager biddingNativeManager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            uGCContent = uGCFilterVideoItem.content;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = uGCFilterVideoItem.channelId;
        }
        if ((n9 = n8 & 4) != 0) {
            map2 = uGCFilterVideoItem.selectItems;
        }
        if ((n8 &= 8) != 0) {
            biddingNativeManager = uGCFilterVideoItem.nonAdDelegate;
        }
        return uGCFilterVideoItem.copy(uGCContent, string2, map2, biddingNativeManager);
    }

    public final UGCContent component1() {
        return this.content;
    }

    public final String component2() {
        return this.channelId;
    }

    public final Map component3() {
        return this.selectItems;
    }

    public final BiddingNativeManager component4() {
        return this.nonAdDelegate;
    }

    public final UGCFilterVideoItem copy(UGCContent uGCContent, String string2, Map map2, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(uGCContent, "content");
        UGCFilterVideoItem uGCFilterVideoItem = new UGCFilterVideoItem(uGCContent, string2, map2, biddingNativeManager);
        return uGCFilterVideoItem;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        boolean bl;
        Object object2;
        int n8 = 1;
        if (this == object) {
            return n8 != 0;
        }
        String string2 = null;
        if (object != null) {
            object2 = object.getClass();
        } else {
            bl = false;
            object2 = null;
        }
        bl = Intrinsics.c(UGCFilterVideoItem.class, object2);
        int n9 = 0;
        if (!bl) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.home.bean.UGCFilterVideoItem");
        object2 = object;
        object2 = (UGCFilterVideoItem)object;
        boolean bl2 = this.isAd();
        if (!bl2 && !(bl2 = ((UGCFilterVideoItem)object2).isAd())) {
            Object object3;
            object = this.content.getTopicType();
            n8 = Intrinsics.c(object, object3 = ((UGCFilterVideoItem)object2).content.getTopicType());
            if (n8 == 0) {
                return false;
            }
            if (object != null) {
                boolean bl3;
                n8 = ((String)object).hashCode();
                if (n8 != (n9 = -1989652851)) {
                    n9 = 511113132;
                    if (n8 != n9) {
                        n9 = 2033770325;
                        if (n8 == n9 && (bl3 = ((String)object).equals(object3 = "VERTICAL_RANK"))) {
                            object = this.content.getVerticalRank();
                            if (object != null) {
                                object = ((UGCVerticalRank)object).getId();
                            } else {
                                bl3 = false;
                                object = null;
                            }
                            object3 = ((UGCFilterVideoItem)object2).content.getVerticalRank();
                            if (object3 == null) return Intrinsics.c(object, string2);
                            string2 = ((UGCVerticalRank)object3).getId();
                            return Intrinsics.c(object, string2);
                        }
                    } else {
                        object3 = "UGC_COLLECTION";
                        bl3 = ((String)object).equals(object3);
                        if (bl3) {
                            object = this.content.getCollection();
                            if (object != null) {
                                object = ((UGCCollection)object).getCollectionId();
                            } else {
                                bl3 = false;
                                object = null;
                            }
                            object3 = ((UGCFilterVideoItem)object2).content.getCollection();
                            if (object3 == null) return Intrinsics.c(object, string2);
                            string2 = ((UGCCollection)object3).getCollectionId();
                            return Intrinsics.c(object, string2);
                        }
                    }
                } else {
                    object3 = "UGC_VIDEO";
                    bl3 = ((String)object).equals(object3);
                    if (bl3) {
                        object = this.content.getVideo();
                        if (object != null) {
                            object = ((UGCVideo)object).getUgcVideoId();
                        } else {
                            bl3 = false;
                            object = null;
                        }
                        object3 = ((UGCFilterVideoItem)object2).content.getVideo();
                        if (object3 == null) return Intrinsics.c(object, string2);
                        string2 = ((UGCVideo)object3).getUgcVideoId();
                        return Intrinsics.c(object, string2);
                    }
                }
            }
            object = this.content;
            object3 = ((UGCFilterVideoItem)object2).content;
            return Intrinsics.c(object, object3);
        }
        if (this != object) return 0 != 0;
        return n8 != 0;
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
        Object object = this.content.getTopicType();
        String string2 = null;
        if (object != null) {
            int n8;
            int n9 = ((String)object).hashCode();
            if (n9 != (n8 = -1989652851)) {
                n8 = 511113132;
                if (n9 != n8) {
                    String string3;
                    boolean bl;
                    n8 = 2033770325;
                    if (n9 == n8 && (bl = ((String)object).equals(string3 = "VERTICAL_RANK")) && (object = this.content.getVerticalRank()) != null && (object = ((UGCVerticalRank)object).getVideos()) != null && (object = (UGCVideo)CollectionsKt.k0((List)object)) != null) {
                        string2 = ((UGCVideo)object).getOps();
                    }
                } else {
                    String string4 = "UGC_COLLECTION";
                    boolean bl = ((String)object).equals(string4);
                    if (bl && (object = this.content.getCollection()) != null) {
                        string2 = ((UGCCollection)object).getOps();
                    }
                }
            } else {
                String string5 = "UGC_VIDEO";
                boolean bl = ((String)object).equals(string5);
                if (bl && (object = this.content.getVideo()) != null) {
                    string2 = ((UGCVideo)object).getOps();
                }
            }
        }
        return string2;
    }

    public final Map getSelectItems() {
        return this.selectItems;
    }

    public final String getTitle() {
        Object object = this.content.getTopicType();
        String string2 = null;
        if (object != null) {
            int n8;
            int n9 = ((String)object).hashCode();
            if (n9 != (n8 = -1989652851)) {
                n8 = 511113132;
                if (n9 != n8) {
                    String string3;
                    boolean bl;
                    n8 = 2033770325;
                    if (n9 == n8 && (bl = ((String)object).equals(string3 = "VERTICAL_RANK")) && (object = this.content.getVerticalRank()) != null) {
                        string2 = ((UGCVerticalRank)object).getTitle();
                    }
                } else {
                    String string4 = "UGC_COLLECTION";
                    boolean bl = ((String)object).equals(string4);
                    if (bl && (object = this.content.getCollection()) != null) {
                        string2 = ((UGCCollection)object).getTitle();
                    }
                }
            } else {
                String string5 = "UGC_VIDEO";
                boolean bl = ((String)object).equals(string5);
                if (bl && (object = this.content.getVideo()) != null) {
                    string2 = ((UGCVideo)object).getTitle();
                }
            }
        }
        return string2;
    }

    public final String getVideoId() {
        int n8 = this.isAd();
        String string2 = null;
        if (n8 != 0) {
            BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
            if (biddingNativeManager != null) {
                string2 = biddingNativeManager.getSceneId();
            }
            if (string2 == null) {
                string2 = "unknown";
            }
            biddingNativeManager = this.nonAdDelegate;
            n8 = System.identityHashCode(biddingNativeManager);
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "ad_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            stringBuilder.append("_");
            stringBuilder.append(n8);
            string2 = stringBuilder.toString();
        } else {
            String string4;
            Object object = this.content.getTopicType();
            n8 = Intrinsics.c(object, string4 = "UGC_VIDEO");
            if (n8 != 0) {
                object = this.content.getVideo();
                if (object != null) {
                    string2 = ((UGCVideo)object).getUgcVideoId();
                }
            } else {
                object = this.content.getTopicType();
                n8 = Intrinsics.c(object, string4 = "UGC_COLLECTION") ? 1 : 0;
                if (n8 != 0) {
                    object = this.content.getCollection();
                    if (object != null) {
                        string2 = ((UGCCollection)object).getCollectionId();
                    }
                } else {
                    object = this.content.getTopicType();
                    n8 = Intrinsics.c(object, string4 = "VERTICAL_RANK") ? 1 : 0;
                    if (n8 != 0 && (object = this.content.getVerticalRank()) != null) {
                        string2 = ((UGCVerticalRank)object).getId();
                    }
                }
            }
        }
        return string2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int hashCode() {
        boolean bl = this.isAd();
        if (bl) {
            return System.identityHashCode(this);
        }
        Object object = this.content.getTopicType();
        if (object != null) {
            int n8 = ((String)object).hashCode();
            int n9 = -1989652851;
            int n10 = 0;
            if (n8 != n9) {
                n9 = 511113132;
                if (n8 != n9) {
                    String string2;
                    n9 = 2033770325;
                    if (n8 == n9 && (bl = ((String)object).equals(string2 = "VERTICAL_RANK"))) {
                        object = this.content.getVerticalRank();
                        if (object == null) return n10;
                        if ((object = ((UGCVerticalRank)object).getId()) == null) return n10;
                        return ((String)object).hashCode();
                    }
                } else {
                    String string3 = "UGC_COLLECTION";
                    bl = ((String)object).equals(string3);
                    if (bl) {
                        object = this.content.getCollection();
                        if (object == null) return n10;
                        if ((object = ((UGCCollection)object).getCollectionId()) == null) return n10;
                        return ((String)object).hashCode();
                    }
                }
            } else {
                String string4 = "UGC_VIDEO";
                bl = ((String)object).equals(string4);
                if (bl) {
                    object = this.content.getVideo();
                    if (object == null) return n10;
                    if ((object = ((UGCVideo)object).getUgcVideoId()) == null) return n10;
                    return ((String)object).hashCode();
                }
            }
        }
        object = this.content;
        return ((UGCContent)object).hashCode();
    }

    public final boolean isAd() {
        boolean bl;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        if (biddingNativeManager != null) {
            bl = true;
        } else {
            bl = false;
            biddingNativeManager = null;
        }
        return bl;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setSelectItems(Map map2) {
        this.selectItems = map2;
    }

    public String toString() {
        UGCContent uGCContent = this.content;
        String string2 = this.channelId;
        Map map2 = this.selectItems;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCFilterVideoItem(content=");
        stringBuilder.append(uGCContent);
        stringBuilder.append(", channelId=");
        stringBuilder.append(string2);
        stringBuilder.append(", selectItems=");
        stringBuilder.append(map2);
        stringBuilder.append(", nonAdDelegate=");
        stringBuilder.append(biddingNativeManager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

