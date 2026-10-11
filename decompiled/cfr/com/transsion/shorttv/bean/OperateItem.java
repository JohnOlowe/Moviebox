/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.FilterItem;
import com.transsion.shorttv.bean.LiveListItem;
import com.transsion.shorttv.bean.OperateItem$a;
import com.transsion.shorttv.bean.PlayListItem;
import com.transsion.shorttv.bean.RankingData;
import com.transsion.shorttv.bean.RankingListData;
import com.transsion.shorttv.bean.SingleImagePage;
import com.transsion.shorttv.bean.Subject;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OperateItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private BannerBean banner;
    private CustomData customData;
    private String deepLink;
    private Subject feedsSubject;
    private List filters;
    private List groups;
    private List liveList;
    private String md5;
    private transient BiddingNativeManager nonAdDelegate;
    private String opId;
    private transient String ops;
    private SingleImagePage page;
    private transient String pageName;
    private PlayListItem playListData;
    private Integer position;
    private RankingData rankingData;
    private RankingListData rankingListData;
    private List rankings;
    private List subjects;
    private String title;
    private String type;

    static {
        OperateItem$a operateItem$a = new OperateItem$a();
        CREATOR = operateItem$a;
    }

    public OperateItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFF, null);
    }

    public OperateItem(String string2, String string3, Integer n8, String string4, BannerBean bannerBean, List list2, List list3, CustomData customData, PlayListItem playListItem, Subject subject, String string5, SingleImagePage singleImagePage, List list4, RankingData rankingData, RankingListData rankingListData, List list5, List list6, BiddingNativeManager biddingNativeManager, String string6, String string7, String string8) {
        this.title = string2;
        this.type = string3;
        this.position = n8;
        this.deepLink = string4;
        this.banner = bannerBean;
        this.filters = list2;
        this.subjects = list3;
        this.customData = customData;
        this.playListData = playListItem;
        this.feedsSubject = subject;
        this.opId = string5;
        this.page = singleImagePage;
        this.rankings = list4;
        this.rankingData = rankingData;
        this.rankingListData = rankingListData;
        this.liveList = list5;
        this.groups = list6;
        this.nonAdDelegate = biddingNativeManager;
        this.pageName = string6;
        this.md5 = string7;
        this.ops = string8;
    }

    public /* synthetic */ OperateItem(String object, String string2, Integer object2, String object3, BannerBean object4, List object5, List list2, CustomData object6, PlayListItem parcelable, Subject object7, String object8, SingleImagePage object9, List object10, RankingData object11, RankingListData parcelable2, List object12, List list3, BiddingNativeManager object13, String object14, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string5;
        String string6;
        String string7;
        BiddingNativeManager biddingNativeManager;
        List list4;
        List list5;
        RankingListData rankingListData;
        RankingData rankingData;
        List list6;
        SingleImagePage singleImagePage;
        String string8;
        Subject subject;
        PlayListItem playListItem;
        CustomData customData;
        List list7;
        List list8;
        BannerBean bannerBean;
        String string9;
        Integer n9;
        int n10 = n8;
        int n11 = n8 & 1;
        String string10 = "";
        Object object15 = n11 != 0 ? string10 : object;
        int n12 = n10 & 2;
        if (n12 == 0) {
            string10 = string2;
        }
        n12 = n10 & 4;
        if (n12 != 0) {
            n12 = 0;
            n9 = 0;
        } else {
            n9 = object2;
        }
        int n13 = n10 & 8;
        if (n13 != 0) {
            n13 = 0;
            string9 = null;
        } else {
            string9 = object3;
        }
        int n14 = n10 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            bannerBean = null;
        } else {
            bannerBean = object4;
        }
        int n15 = n10 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            list8 = null;
        } else {
            list8 = object5;
        }
        int n16 = n10 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            list7 = null;
        } else {
            list7 = list2;
        }
        int n17 = n10 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            customData = null;
        } else {
            customData = object6;
        }
        int n18 = n10 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            playListItem = null;
        } else {
            playListItem = parcelable;
        }
        int n19 = n10 & 0x200;
        if (n19 != 0) {
            n19 = 0;
            subject = null;
        } else {
            subject = object7;
        }
        int n20 = n10 & 0x400;
        if (n20 != 0) {
            n20 = 0;
            string8 = null;
        } else {
            string8 = object8;
        }
        int n21 = n10 & 0x800;
        if (n21 != 0) {
            n21 = 0;
            singleImagePage = null;
        } else {
            singleImagePage = object9;
        }
        int n22 = n10 & 0x1000;
        if (n22 != 0) {
            n22 = 0;
            list6 = null;
        } else {
            list6 = object10;
        }
        int n23 = n10 & 0x2000;
        if (n23 != 0) {
            n23 = 0;
            rankingData = null;
        } else {
            rankingData = object11;
        }
        int n24 = n10 & 0x4000;
        if (n24 != 0) {
            n24 = 0;
            rankingListData = null;
        } else {
            rankingListData = parcelable2;
        }
        int n25 = n10 & 0x8000;
        if (n25 != 0) {
            n25 = 0;
            list5 = null;
        } else {
            list5 = object12;
        }
        int n26 = n10 & 0x10000;
        if (n26 != 0) {
            n26 = 0;
            list4 = null;
        } else {
            list4 = list3;
        }
        int n27 = n10 & 0x20000;
        if (n27 != 0) {
            n27 = 0;
            biddingNativeManager = null;
        } else {
            biddingNativeManager = object13;
        }
        int n28 = n10 & 0x40000;
        if (n28 != 0) {
            n28 = 0;
            string7 = null;
        } else {
            string7 = object14;
        }
        int n29 = n10 & 0x80000;
        if (n29 != 0) {
            n29 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n30 = 0x100000;
        if ((n10 &= n30) != 0) {
            n10 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        string2 = object15;
        object2 = string10;
        object3 = n9;
        object4 = string9;
        object5 = bannerBean;
        list2 = list8;
        object6 = list7;
        parcelable = customData;
        object7 = playListItem;
        object8 = subject;
        object9 = string8;
        object10 = singleImagePage;
        object11 = list6;
        parcelable2 = rankingData;
        object12 = rankingListData;
        list3 = list5;
        object13 = list4;
        object14 = biddingNativeManager;
        string3 = string7;
        string4 = string6;
        this((String)object15, string10, n9, string9, bannerBean, list8, list7, customData, playListItem, subject, string8, singleImagePage, list6, rankingData, rankingListData, list5, list4, biddingNativeManager, string7, string6, string5);
    }

    public static /* synthetic */ OperateItem copy$default(OperateItem operateItem, String string2, String string3, Integer n8, String string4, BannerBean bannerBean, List list2, List list3, CustomData customData, PlayListItem playListItem, Subject subject, String string5, SingleImagePage singleImagePage, List list4, RankingData rankingData, RankingListData parcelable, List object, List object2, BiddingNativeManager object3, String object4, String object5, String string6, int n9, Object object6) {
        OperateItem operateItem2 = operateItem;
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? operateItem.title : string2;
        int n12 = n10 & 2;
        String string8 = n12 != 0 ? operateItem2.type : string3;
        int n13 = n10 & 4;
        Integer n14 = n13 != 0 ? operateItem2.position : n8;
        int n15 = n10 & 8;
        String string9 = n15 != 0 ? operateItem2.deepLink : string4;
        int n16 = n10 & 0x10;
        BannerBean bannerBean2 = n16 != 0 ? operateItem2.banner : bannerBean;
        int n17 = n10 & 0x20;
        List list5 = n17 != 0 ? operateItem2.filters : list2;
        int n18 = n10 & 0x40;
        List list6 = n18 != 0 ? operateItem2.subjects : list3;
        int n19 = n10 & 0x80;
        CustomData customData2 = n19 != 0 ? operateItem2.customData : customData;
        int n20 = n10 & 0x100;
        PlayListItem playListItem2 = n20 != 0 ? operateItem2.playListData : playListItem;
        int n21 = n10 & 0x200;
        Subject subject2 = n21 != 0 ? operateItem2.feedsSubject : subject;
        int n22 = n10 & 0x400;
        String string10 = n22 != 0 ? operateItem2.opId : string5;
        int n23 = n10 & 0x800;
        SingleImagePage singleImagePage2 = n23 != 0 ? operateItem2.page : singleImagePage;
        int n24 = n10 & 0x1000;
        List list7 = n24 != 0 ? operateItem2.rankings : list4;
        int n25 = n10 & 0x2000;
        Object object7 = n25 != 0 ? operateItem2.rankingData : rankingData;
        rankingData = object7;
        n25 = n10 & 0x4000;
        object7 = n25 != 0 ? operateItem2.rankingListData : parcelable;
        int n26 = n10 & 0x8000;
        parcelable = object7;
        object7 = n26 != 0 ? operateItem2.liveList : object;
        n26 = n10 & 0x10000;
        object = object7;
        object7 = n26 != 0 ? operateItem2.groups : object2;
        n26 = n10 & 0x20000;
        object2 = object7;
        object7 = n26 != 0 ? operateItem2.nonAdDelegate : object3;
        n26 = n10 & 0x40000;
        object3 = object7;
        object7 = n26 != 0 ? operateItem2.pageName : object4;
        n26 = n10 & 0x80000;
        object4 = object7;
        object7 = n26 != 0 ? operateItem2.md5 : object5;
        n26 = 0x100000;
        String string11 = (n10 &= n26) != 0 ? operateItem2.ops : string6;
        string2 = string7;
        string3 = string8;
        n8 = n14;
        string4 = string9;
        bannerBean = bannerBean2;
        list2 = list5;
        list3 = list6;
        customData = customData2;
        playListItem = playListItem2;
        subject = subject2;
        string5 = string10;
        singleImagePage = singleImagePage2;
        list4 = list7;
        object5 = object7;
        string6 = string11;
        return operateItem.copy(string7, string8, n14, string9, bannerBean2, list5, list6, customData2, playListItem2, subject2, string10, singleImagePage2, list7, rankingData, (RankingListData)parcelable, (List)object, (List)object2, (BiddingNativeManager)object3, (String)object4, (String)object7, string11);
    }

    public static /* synthetic */ void getNonAdDelegate$annotations() {
    }

    public final String component1() {
        return this.title;
    }

    public final Subject component10() {
        return this.feedsSubject;
    }

    public final String component11() {
        return this.opId;
    }

    public final SingleImagePage component12() {
        return this.page;
    }

    public final List component13() {
        return this.rankings;
    }

    public final RankingData component14() {
        return this.rankingData;
    }

    public final RankingListData component15() {
        return this.rankingListData;
    }

    public final List component16() {
        return this.liveList;
    }

    public final List component17() {
        return this.groups;
    }

    public final BiddingNativeManager component18() {
        return this.nonAdDelegate;
    }

    public final String component19() {
        return this.pageName;
    }

    public final String component2() {
        return this.type;
    }

    public final String component20() {
        return this.md5;
    }

    public final String component21() {
        return this.ops;
    }

    public final Integer component3() {
        return this.position;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final BannerBean component5() {
        return this.banner;
    }

    public final List component6() {
        return this.filters;
    }

    public final List component7() {
        return this.subjects;
    }

    public final CustomData component8() {
        return this.customData;
    }

    public final PlayListItem component9() {
        return this.playListData;
    }

    public final OperateItem copy(String string2, String string3, Integer n8, String string4, BannerBean bannerBean, List list2, List list3, CustomData customData, PlayListItem playListItem, Subject subject, String string5, SingleImagePage singleImagePage, List list4, RankingData rankingData, RankingListData rankingListData, List list5, List list6, BiddingNativeManager biddingNativeManager, String string6, String string7, String string8) {
        OperateItem operateItem = new OperateItem(string2, string3, n8, string4, bannerBean, list2, list3, customData, playListItem, subject, string5, singleImagePage, list4, rankingData, rankingListData, list5, list6, biddingNativeManager, string6, string7, string8);
        return operateItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof OperateItem;
        if (!bl2) {
            return false;
        }
        object = (OperateItem)object;
        Object object2 = this.title;
        Object object3 = ((OperateItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((OperateItem)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.position;
        object3 = ((OperateItem)object).position;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deepLink;
        object3 = ((OperateItem)object).deepLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.banner;
        object3 = ((OperateItem)object).banner;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.filters;
        object3 = ((OperateItem)object).filters;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((OperateItem)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.customData;
        object3 = ((OperateItem)object).customData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.playListData;
        object3 = ((OperateItem)object).playListData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.feedsSubject;
        object3 = ((OperateItem)object).feedsSubject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.opId;
        object3 = ((OperateItem)object).opId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.page;
        object3 = ((OperateItem)object).page;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rankings;
        object3 = ((OperateItem)object).rankings;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rankingData;
        object3 = ((OperateItem)object).rankingData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.rankingListData;
        object3 = ((OperateItem)object).rankingListData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.liveList;
        object3 = ((OperateItem)object).liveList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groups;
        object3 = ((OperateItem)object).groups;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nonAdDelegate;
        object3 = ((OperateItem)object).nonAdDelegate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pageName;
        object3 = ((OperateItem)object).pageName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.md5;
        object3 = ((OperateItem)object).md5;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((OperateItem)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final BannerBean getBanner() {
        return this.banner;
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Subject getFeedsSubject() {
        return this.feedsSubject;
    }

    public final List getFilters() {
        return this.filters;
    }

    public final List getGroups() {
        return this.groups;
    }

    public final List getLiveList() {
        return this.liveList;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOpId() {
        return this.opId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final SingleImagePage getPage() {
        return this.page;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final PlayListItem getPlayListData() {
        return this.playListData;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final RankingData getRankingData() {
        return this.rankingData;
    }

    public final RankingListData getRankingListData() {
        return this.rankingListData;
    }

    public final List getRankings() {
        return this.rankings;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.position;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deepLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.banner;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((BannerBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.filters;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.customData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CustomData)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.playListData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PlayListItem)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.feedsSubject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.opId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.page;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((SingleImagePage)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rankings;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rankingData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((RankingData)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.rankingListData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((RankingListData)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.liveList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groups;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nonAdDelegate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pageName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.md5;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setBanner(BannerBean bannerBean) {
        this.banner = bannerBean;
    }

    public final void setCustomData(CustomData customData) {
        this.customData = customData;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setFeedsSubject(Subject subject) {
        this.feedsSubject = subject;
    }

    public final void setFilters(List list2) {
        this.filters = list2;
    }

    public final void setGroups(List list2) {
        this.groups = list2;
    }

    public final void setLiveList(List list2) {
        this.liveList = list2;
    }

    public final void setMd5(String string2) {
        this.md5 = string2;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOpId(String string2) {
        this.opId = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPage(SingleImagePage singleImagePage) {
        this.page = singleImagePage;
    }

    public final void setPageName(String string2) {
        this.pageName = string2;
    }

    public final void setPlayListData(PlayListItem playListItem) {
        this.playListData = playListItem;
    }

    public final void setPosition(Integer n8) {
        this.position = n8;
    }

    public final void setRankingData(RankingData rankingData) {
        this.rankingData = rankingData;
    }

    public final void setRankingListData(RankingListData rankingListData) {
        this.rankingListData = rankingListData;
    }

    public final void setRankings(List list2) {
        this.rankings = list2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.title;
        String string2 = this.type;
        Integer n8 = this.position;
        String string3 = this.deepLink;
        BannerBean bannerBean = this.banner;
        List list2 = this.filters;
        List list3 = this.subjects;
        CustomData customData = this.customData;
        PlayListItem playListItem = this.playListData;
        Subject subject = this.feedsSubject;
        String string4 = this.opId;
        SingleImagePage singleImagePage = this.page;
        List list4 = this.rankings;
        RankingData rankingData = this.rankingData;
        RankingListData rankingListData = this.rankingListData;
        List list5 = this.liveList;
        List list6 = this.groups;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        String string5 = this.pageName;
        String string6 = this.md5;
        String string7 = this.ops;
        object = new StringBuilder();
        ((StringBuilder)object).append("OperateItem(title=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", position=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", deepLink=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", banner=");
        ((StringBuilder)object).append(bannerBean);
        ((StringBuilder)object).append(", filters=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", subjects=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", customData=");
        ((StringBuilder)object).append(customData);
        ((StringBuilder)object).append(", playListData=");
        ((StringBuilder)object).append(playListItem);
        ((StringBuilder)object).append(", feedsSubject=");
        ((StringBuilder)object).append(subject);
        ((StringBuilder)object).append(", opId=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", page=");
        ((StringBuilder)object).append(singleImagePage);
        ((StringBuilder)object).append(", rankings=");
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", rankingData=");
        ((StringBuilder)object).append(rankingData);
        ((StringBuilder)object).append(", rankingListData=");
        object2 = rankingListData;
        ((StringBuilder)object).append(rankingListData);
        ((StringBuilder)object).append(", liveList=");
        object2 = list5;
        ((StringBuilder)object).append(list5);
        ((StringBuilder)object).append(", groups=");
        object2 = list6;
        ((StringBuilder)object).append(list6);
        ((StringBuilder)object).append(", nonAdDelegate=");
        object2 = biddingNativeManager;
        ((StringBuilder)object).append(biddingNativeManager);
        ((StringBuilder)object).append(", pageName=");
        object2 = string5;
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", md5=");
        object2 = string6;
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", ops=");
        object2 = string7;
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Object object;
        int n9;
        int n10;
        Intrinsics.h(parcel, "dest");
        Object object2 = this.title;
        parcel.writeString((String)object2);
        object2 = this.type;
        parcel.writeString((String)object2);
        object2 = this.position;
        int n11 = 1;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = (Integer)object2;
            parcel.writeInt(n10);
        }
        object2 = this.deepLink;
        parcel.writeString((String)object2);
        object2 = this.banner;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((BannerBean)object2).writeToParcel(parcel, n8);
        }
        object2 = this.filters;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (FilterItem)object2.next();
                ((FilterItem)object).writeToParcel(parcel, n8);
            }
        }
        object2 = this.subjects;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
        object2 = this.customData;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((CustomData)object2).writeToParcel(parcel, n8);
        }
        object2 = this.playListData;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((PlayListItem)object2).writeToParcel(parcel, n8);
        }
        object2 = this.feedsSubject;
        parcel.writeSerializable((Serializable)object2);
        object2 = this.opId;
        parcel.writeString((String)object2);
        object2 = this.page;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((SingleImagePage)object2).writeToParcel(parcel, n8);
        }
        object2 = this.rankings;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
        object2 = this.rankingData;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((RankingData)object2).writeToParcel(parcel, n8);
        }
        object2 = this.rankingListData;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((RankingListData)object2).writeToParcel(parcel, n8);
        }
        object2 = this.liveList;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (LiveListItem)object2.next();
                ((LiveListItem)object).writeToParcel(parcel, n8);
            }
        }
        Object object3 = this.groups;
        if (object3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = object3.size();
            parcel.writeInt(n10);
            object3 = object3.iterator();
            while ((n10 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object2 = (Serializable)object3.next();
                parcel.writeSerializable((Serializable)object2);
            }
        }
        object3 = this.pageName;
        parcel.writeString((String)object3);
        object3 = this.md5;
        parcel.writeString((String)object3);
        object3 = this.ops;
        parcel.writeString((String)object3);
    }
}

