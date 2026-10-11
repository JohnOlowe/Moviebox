/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem$a;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class OperateItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private BannerBean banner;
    private List contentList;
    private Integer currentPage;
    private CustomData customData;
    private String deepLink;
    private Integer enableDedup;
    private Subject feedsSubject;
    private UGCVideo feedsUGCVideo;
    private List filters;
    private List groups;
    private List hashtagList;
    private transient HomePreferencesConfig homePreferencesConfig;
    private List liveList;
    private String md5;
    private transient BiddingNativeManager nonAdDelegate;
    private String opId;
    private transient String ops;
    private transient OperateItem originalOperateItem;
    private SingleImagePage page;
    private Integer position;
    private List postData;
    private RankingData rankingData;
    private RankingListData rankingListData;
    private List rankings;
    private MemberRemindData remindData;
    private String styleTemplate;
    private List subjects;
    private String title;
    private TvChannelItem tvChannelItem;
    private String type;
    private String version;

    static {
        OperateItem$a operateItem$a = new OperateItem$a();
        CREATOR = operateItem$a;
        $stable = 8;
    }

    public OperateItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1 >>> 1, null);
    }

    public OperateItem(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, BannerBean bannerBean, List list2, List list3, CustomData customData, Subject subject, SingleImagePage singleImagePage, RankingData rankingData, RankingListData rankingListData, List list4, List list5, List list6, List list7, UGCVideo uGCVideo, List list8, List list9, String string7, MemberRemindData memberRemindData, BiddingNativeManager biddingNativeManager, String string8, String string9, OperateItem operateItem, HomePreferencesConfig homePreferencesConfig, TvChannelItem tvChannelItem) {
        this.title = string2;
        this.type = string3;
        this.position = n8;
        this.deepLink = string4;
        this.opId = string5;
        this.version = string6;
        this.enableDedup = n9;
        this.currentPage = n10;
        this.banner = bannerBean;
        this.filters = list2;
        this.subjects = list3;
        this.customData = customData;
        this.feedsSubject = subject;
        this.page = singleImagePage;
        this.rankingData = rankingData;
        this.rankingListData = rankingListData;
        this.liveList = list4;
        this.groups = list5;
        this.rankings = list6;
        this.postData = list7;
        this.feedsUGCVideo = uGCVideo;
        this.contentList = list8;
        this.hashtagList = list9;
        this.styleTemplate = string7;
        this.remindData = memberRemindData;
        this.nonAdDelegate = biddingNativeManager;
        this.md5 = string8;
        this.ops = string9;
        this.originalOperateItem = operateItem;
        this.homePreferencesConfig = homePreferencesConfig;
        this.tvChannelItem = tvChannelItem;
    }

    public /* synthetic */ OperateItem(String object, String string2, Integer object2, String object3, String string3, String string4, Integer object4, Integer n8, BannerBean object5, List object6, List list2, CustomData object7, Subject object8, SingleImagePage object9, RankingData parcelable, RankingListData parcelable2, List object10, List list3, List list4, List list5, UGCVideo object11, List object12, List list6, String object13, MemberRemindData object14, BiddingNativeManager object15, String object16, String string5, OperateItem object17, HomePreferencesConfig object18, TvChannelItem object19, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        TvChannelItem tvChannelItem;
        HomePreferencesConfig homePreferencesConfig;
        OperateItem operateItem;
        String string6;
        String string7;
        BiddingNativeManager biddingNativeManager;
        MemberRemindData memberRemindData;
        String string8;
        List list7;
        List list8;
        UGCVideo uGCVideo;
        List list9;
        List list10;
        List list11;
        List list12;
        RankingListData rankingListData;
        RankingData rankingData;
        SingleImagePage singleImagePage;
        Subject subject;
        CustomData customData;
        List list13;
        List list14;
        BannerBean bannerBean;
        Integer n10;
        Integer n11;
        String string9;
        String string10;
        String string11;
        Integer n12;
        int n13 = n9;
        int n14 = n9 & 1;
        String string12 = "";
        Object object20 = n14 != 0 ? string12 : object;
        int n15 = n13 & 2;
        if (n15 == 0) {
            string12 = string2;
        }
        n15 = n13 & 4;
        if (n15 != 0) {
            n15 = 0;
            n12 = 0;
        } else {
            n12 = object2;
        }
        int n16 = n13 & 8;
        if (n16 != 0) {
            n16 = 0;
            string11 = null;
        } else {
            string11 = object3;
        }
        int n17 = n13 & 0x10;
        if (n17 != 0) {
            n17 = 0;
            string10 = null;
        } else {
            string10 = string3;
        }
        int n18 = n13 & 0x20;
        if (n18 != 0) {
            n18 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n19 = n13 & 0x40;
        if (n19 != 0) {
            n19 = 0;
            n11 = null;
        } else {
            n11 = object4;
        }
        int n20 = n13 & 0x80;
        if (n20 != 0) {
            n20 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        int n21 = n13 & 0x100;
        if (n21 != 0) {
            n21 = 0;
            bannerBean = null;
        } else {
            bannerBean = object5;
        }
        int n22 = n13 & 0x200;
        if (n22 != 0) {
            n22 = 0;
            list14 = null;
        } else {
            list14 = object6;
        }
        int n23 = n13 & 0x400;
        if (n23 != 0) {
            n23 = 0;
            list13 = null;
        } else {
            list13 = list2;
        }
        int n24 = n13 & 0x800;
        if (n24 != 0) {
            n24 = 0;
            customData = null;
        } else {
            customData = object7;
        }
        int n25 = n13 & 0x1000;
        if (n25 != 0) {
            n25 = 0;
            subject = null;
        } else {
            subject = object8;
        }
        int n26 = n13 & 0x2000;
        if (n26 != 0) {
            n26 = 0;
            singleImagePage = null;
        } else {
            singleImagePage = object9;
        }
        int n27 = n13 & 0x4000;
        if (n27 != 0) {
            n27 = 0;
            rankingData = null;
        } else {
            rankingData = parcelable;
        }
        int n28 = n13 & 0x8000;
        if (n28 != 0) {
            n28 = 0;
            rankingListData = null;
        } else {
            rankingListData = parcelable2;
        }
        int n29 = n13 & 0x10000;
        if (n29 != 0) {
            n29 = 0;
            list12 = null;
        } else {
            list12 = object10;
        }
        int n30 = n13 & 0x20000;
        if (n30 != 0) {
            n30 = 0;
            list11 = null;
        } else {
            list11 = list3;
        }
        int n31 = n13 & 0x40000;
        if (n31 != 0) {
            n31 = 0;
            list10 = null;
        } else {
            list10 = list4;
        }
        int n32 = n13 & 0x80000;
        if (n32 != 0) {
            n32 = 0;
            list9 = null;
        } else {
            list9 = list5;
        }
        int n33 = n13 & 0x100000;
        if (n33 != 0) {
            n33 = 0;
            uGCVideo = null;
        } else {
            uGCVideo = object11;
        }
        int n34 = n13 & 0x200000;
        if (n34 != 0) {
            n34 = 0;
            list8 = null;
        } else {
            list8 = object12;
        }
        int n35 = n13 & 0x400000;
        if (n35 != 0) {
            n35 = 0;
            list7 = null;
        } else {
            list7 = list6;
        }
        int n36 = n13 & 0x800000;
        if (n36 != 0) {
            n36 = 0;
            string8 = null;
        } else {
            string8 = object13;
        }
        int n37 = n13 & 0x1000000;
        if (n37 != 0) {
            n37 = 0;
            memberRemindData = null;
        } else {
            memberRemindData = object14;
        }
        int n38 = n13 & 0x2000000;
        if (n38 != 0) {
            n38 = 0;
            biddingNativeManager = null;
        } else {
            biddingNativeManager = object15;
        }
        int n39 = n13 & 0x4000000;
        if (n39 != 0) {
            n39 = 0;
            string7 = null;
        } else {
            string7 = object16;
        }
        int n40 = n13 & 0x8000000;
        if (n40 != 0) {
            n40 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        int n41 = n13 & 0x10000000;
        if (n41 != 0) {
            n41 = 0;
            operateItem = null;
        } else {
            operateItem = object17;
        }
        int n42 = n13 & 0x20000000;
        if (n42 != 0) {
            n42 = 0;
            homePreferencesConfig = null;
        } else {
            homePreferencesConfig = object18;
        }
        int n43 = 0x40000000;
        if ((n13 &= n43) != 0) {
            n13 = 0;
            tvChannelItem = null;
        } else {
            tvChannelItem = object19;
        }
        object = this;
        string2 = object20;
        object2 = string12;
        object3 = n12;
        string3 = string11;
        string4 = string10;
        object4 = string9;
        n8 = n11;
        object5 = n10;
        object6 = bannerBean;
        list2 = list14;
        object7 = list13;
        object8 = customData;
        object9 = subject;
        parcelable = singleImagePage;
        parcelable2 = rankingData;
        object10 = rankingListData;
        list3 = list12;
        list4 = list11;
        list5 = list10;
        object11 = list9;
        object12 = uGCVideo;
        list6 = list8;
        object13 = list7;
        object14 = string8;
        object15 = memberRemindData;
        object16 = biddingNativeManager;
        string5 = string7;
        object17 = string6;
        object18 = operateItem;
        object19 = homePreferencesConfig;
        this((String)object20, string12, n12, string11, string10, string9, n11, n10, bannerBean, list14, list13, customData, subject, singleImagePage, rankingData, rankingListData, list12, list11, list10, list9, uGCVideo, list8, list7, string8, memberRemindData, biddingNativeManager, string7, string6, operateItem, homePreferencesConfig, tvChannelItem);
    }

    public static /* synthetic */ OperateItem copy$default(OperateItem operateItem, String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, BannerBean bannerBean, List list2, List list3, CustomData customData, Subject subject, SingleImagePage singleImagePage, RankingData parcelable, RankingListData parcelable2, List object, List object2, List object3, List object4, UGCVideo object5, List object6, List object7, String object8, MemberRemindData object9, BiddingNativeManager object10, String object11, String object12, OperateItem object13, HomePreferencesConfig object14, TvChannelItem tvChannelItem, int n11, Object object15) {
        OperateItem operateItem2 = operateItem;
        int n12 = n11;
        int n13 = n11 & 1;
        String string7 = n13 != 0 ? operateItem.title : string2;
        int n14 = n12 & 2;
        String string8 = n14 != 0 ? operateItem2.type : string3;
        int n15 = n12 & 4;
        Integer n16 = n15 != 0 ? operateItem2.position : n8;
        int n17 = n12 & 8;
        String string9 = n17 != 0 ? operateItem2.deepLink : string4;
        int n18 = n12 & 0x10;
        String string10 = n18 != 0 ? operateItem2.opId : string5;
        int n19 = n12 & 0x20;
        String string11 = n19 != 0 ? operateItem2.version : string6;
        int n20 = n12 & 0x40;
        Integer n21 = n20 != 0 ? operateItem2.enableDedup : n9;
        int n22 = n12 & 0x80;
        Integer n23 = n22 != 0 ? operateItem2.currentPage : n10;
        int n24 = n12 & 0x100;
        BannerBean bannerBean2 = n24 != 0 ? operateItem2.banner : bannerBean;
        int n25 = n12 & 0x200;
        List list4 = n25 != 0 ? operateItem2.filters : list2;
        int n26 = n12 & 0x400;
        List list5 = n26 != 0 ? operateItem2.subjects : list3;
        int n27 = n12 & 0x800;
        CustomData customData2 = n27 != 0 ? operateItem2.customData : customData;
        int n28 = n12 & 0x1000;
        Subject subject2 = n28 != 0 ? operateItem2.feedsSubject : subject;
        int n29 = n12 & 0x2000;
        Object object16 = n29 != 0 ? operateItem2.page : singleImagePage;
        singleImagePage = object16;
        n29 = n12 & 0x4000;
        object16 = n29 != 0 ? operateItem2.rankingData : parcelable;
        int n30 = n12 & 0x8000;
        parcelable = object16;
        object16 = n30 != 0 ? operateItem2.rankingListData : parcelable2;
        n30 = n12 & 0x10000;
        parcelable2 = object16;
        object16 = n30 != 0 ? operateItem2.liveList : object;
        n30 = n12 & 0x20000;
        object = object16;
        object16 = n30 != 0 ? operateItem2.groups : object2;
        n30 = n12 & 0x40000;
        object2 = object16;
        object16 = n30 != 0 ? operateItem2.rankings : object3;
        n30 = n12 & 0x80000;
        object3 = object16;
        object16 = n30 != 0 ? operateItem2.postData : object4;
        n30 = n12 & 0x100000;
        object4 = object16;
        object16 = n30 != 0 ? operateItem2.feedsUGCVideo : object5;
        n30 = n12 & 0x200000;
        object5 = object16;
        object16 = n30 != 0 ? operateItem2.contentList : object6;
        n30 = n12 & 0x400000;
        object6 = object16;
        object16 = n30 != 0 ? operateItem2.hashtagList : object7;
        n30 = n12 & 0x800000;
        object7 = object16;
        object16 = n30 != 0 ? operateItem2.styleTemplate : object8;
        n30 = n12 & 0x1000000;
        object8 = object16;
        object16 = n30 != 0 ? operateItem2.remindData : object9;
        n30 = n12 & 0x2000000;
        object9 = object16;
        object16 = n30 != 0 ? operateItem2.nonAdDelegate : object10;
        n30 = n12 & 0x4000000;
        object10 = object16;
        object16 = n30 != 0 ? operateItem2.md5 : object11;
        n30 = n12 & 0x8000000;
        object11 = object16;
        object16 = n30 != 0 ? operateItem2.ops : object12;
        n30 = n12 & 0x10000000;
        object12 = object16;
        object16 = n30 != 0 ? operateItem2.originalOperateItem : object13;
        n30 = n12 & 0x20000000;
        object13 = object16;
        object16 = n30 != 0 ? operateItem2.homePreferencesConfig : object14;
        n30 = 0x40000000;
        TvChannelItem tvChannelItem2 = (n12 &= n30) != 0 ? operateItem2.tvChannelItem : tvChannelItem;
        string2 = string7;
        string3 = string8;
        n8 = n16;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        n9 = n21;
        n10 = n23;
        bannerBean = bannerBean2;
        list2 = list4;
        list3 = list5;
        customData = customData2;
        subject = subject2;
        object14 = object16;
        tvChannelItem = tvChannelItem2;
        return operateItem.copy(string7, string8, n16, string9, string10, string11, n21, n23, bannerBean2, list4, list5, customData2, subject2, singleImagePage, (RankingData)parcelable, (RankingListData)parcelable2, (List)object, (List)object2, (List)object3, (List)object4, (UGCVideo)object5, (List)object6, (List)object7, (String)object8, (MemberRemindData)object9, (BiddingNativeManager)object10, (String)object11, (String)object12, (OperateItem)object13, (HomePreferencesConfig)object16, tvChannelItem2);
    }

    public static /* synthetic */ void getHomePreferencesConfig$annotations() {
    }

    public static /* synthetic */ void getNonAdDelegate$annotations() {
    }

    public final String component1() {
        return this.title;
    }

    public final List component10() {
        return this.filters;
    }

    public final List component11() {
        return this.subjects;
    }

    public final CustomData component12() {
        return this.customData;
    }

    public final Subject component13() {
        return this.feedsSubject;
    }

    public final SingleImagePage component14() {
        return this.page;
    }

    public final RankingData component15() {
        return this.rankingData;
    }

    public final RankingListData component16() {
        return this.rankingListData;
    }

    public final List component17() {
        return this.liveList;
    }

    public final List component18() {
        return this.groups;
    }

    public final List component19() {
        return this.rankings;
    }

    public final String component2() {
        return this.type;
    }

    public final List component20() {
        return this.postData;
    }

    public final UGCVideo component21() {
        return this.feedsUGCVideo;
    }

    public final List component22() {
        return this.contentList;
    }

    public final List component23() {
        return this.hashtagList;
    }

    public final String component24() {
        return this.styleTemplate;
    }

    public final MemberRemindData component25() {
        return this.remindData;
    }

    public final BiddingNativeManager component26() {
        return this.nonAdDelegate;
    }

    public final String component27() {
        return this.md5;
    }

    public final String component28() {
        return this.ops;
    }

    public final OperateItem component29() {
        return this.originalOperateItem;
    }

    public final Integer component3() {
        return this.position;
    }

    public final HomePreferencesConfig component30() {
        return this.homePreferencesConfig;
    }

    public final TvChannelItem component31() {
        return this.tvChannelItem;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final String component5() {
        return this.opId;
    }

    public final String component6() {
        return this.version;
    }

    public final Integer component7() {
        return this.enableDedup;
    }

    public final Integer component8() {
        return this.currentPage;
    }

    public final BannerBean component9() {
        return this.banner;
    }

    public final OperateItem copy(String string2, String string3, Integer n8, String string4, String string5, String string6, Integer n9, Integer n10, BannerBean bannerBean, List list2, List list3, CustomData customData, Subject subject, SingleImagePage singleImagePage, RankingData rankingData, RankingListData rankingListData, List list4, List list5, List list6, List list7, UGCVideo uGCVideo, List list8, List list9, String string7, MemberRemindData memberRemindData, BiddingNativeManager biddingNativeManager, String string8, String string9, OperateItem operateItem, HomePreferencesConfig homePreferencesConfig, TvChannelItem tvChannelItem) {
        OperateItem operateItem2 = new OperateItem(string2, string3, n8, string4, string5, string6, n9, n10, bannerBean, list2, list3, customData, subject, singleImagePage, rankingData, rankingListData, list4, list5, list6, list7, uGCVideo, list8, list9, string7, memberRemindData, biddingNativeManager, string8, string9, operateItem, homePreferencesConfig, tvChannelItem);
        return operateItem2;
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
        object2 = this.opId;
        object3 = ((OperateItem)object).opId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object3 = ((OperateItem)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.enableDedup;
        object3 = ((OperateItem)object).enableDedup;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currentPage;
        object3 = ((OperateItem)object).currentPage;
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
        object2 = this.feedsSubject;
        object3 = ((OperateItem)object).feedsSubject;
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
        object2 = this.rankings;
        object3 = ((OperateItem)object).rankings;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postData;
        object3 = ((OperateItem)object).postData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.feedsUGCVideo;
        object3 = ((OperateItem)object).feedsUGCVideo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.contentList;
        object3 = ((OperateItem)object).contentList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hashtagList;
        object3 = ((OperateItem)object).hashtagList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.styleTemplate;
        object3 = ((OperateItem)object).styleTemplate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remindData;
        object3 = ((OperateItem)object).remindData;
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
        object2 = this.md5;
        object3 = ((OperateItem)object).md5;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((OperateItem)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.originalOperateItem;
        object3 = ((OperateItem)object).originalOperateItem;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.homePreferencesConfig;
        object3 = ((OperateItem)object).homePreferencesConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tvChannelItem;
        object = ((OperateItem)object).tvChannelItem;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final BannerBean getBanner() {
        return this.banner;
    }

    public final List getContentList() {
        return this.contentList;
    }

    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Integer getEnableDedup() {
        return this.enableDedup;
    }

    public final Subject getFeedsSubject() {
        return this.feedsSubject;
    }

    public final UGCVideo getFeedsUGCVideo() {
        return this.feedsUGCVideo;
    }

    public final List getFilters() {
        return this.filters;
    }

    public final List getGroups() {
        return this.groups;
    }

    public final List getHashtagList() {
        return this.hashtagList;
    }

    public final HomePreferencesConfig getHomePreferencesConfig() {
        return this.homePreferencesConfig;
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

    public final OperateItem getOriginalOperateItem() {
        return this.originalOperateItem;
    }

    public final SingleImagePage getPage() {
        return this.page;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final List getPostData() {
        return this.postData;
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

    public final MemberRemindData getRemindData() {
        return this.remindData;
    }

    public final String getStyleTemplate() {
        return this.styleTemplate;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TvChannelItem getTvChannelItem() {
        return this.tvChannelItem;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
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
        object = this.opId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.version;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.enableDedup;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.currentPage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.feedsSubject;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.rankings;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.feedsUGCVideo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.contentList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hashtagList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.styleTemplate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.remindData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MemberRemindData)object).hashCode();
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
        object = this.md5;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.originalOperateItem;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((OperateItem)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.homePreferencesConfig;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((HomePreferencesConfig)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tvChannelItem;
        if (object != null) {
            n10 = ((TvChannelItem)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setBanner(BannerBean bannerBean) {
        this.banner = bannerBean;
    }

    public final void setContentList(List list2) {
        this.contentList = list2;
    }

    public final void setCurrentPage(Integer n8) {
        this.currentPage = n8;
    }

    public final void setCustomData(CustomData customData) {
        this.customData = customData;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setEnableDedup(Integer n8) {
        this.enableDedup = n8;
    }

    public final void setFeedsSubject(Subject subject) {
        this.feedsSubject = subject;
    }

    public final void setFeedsUGCVideo(UGCVideo uGCVideo) {
        this.feedsUGCVideo = uGCVideo;
    }

    public final void setFilters(List list2) {
        this.filters = list2;
    }

    public final void setGroups(List list2) {
        this.groups = list2;
    }

    public final void setHashtagList(List list2) {
        this.hashtagList = list2;
    }

    public final void setHomePreferencesConfig(HomePreferencesConfig homePreferencesConfig) {
        this.homePreferencesConfig = homePreferencesConfig;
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

    public final void setOriginalOperateItem(OperateItem operateItem) {
        this.originalOperateItem = operateItem;
    }

    public final void setPage(SingleImagePage singleImagePage) {
        this.page = singleImagePage;
    }

    public final void setPosition(Integer n8) {
        this.position = n8;
    }

    public final void setPostData(List list2) {
        this.postData = list2;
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

    public final void setRemindData(MemberRemindData memberRemindData) {
        this.remindData = memberRemindData;
    }

    public final void setStyleTemplate(String string2) {
        this.styleTemplate = string2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTvChannelItem(TvChannelItem tvChannelItem) {
        this.tvChannelItem = tvChannelItem;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public final void setVersion(String string2) {
        this.version = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.title;
        String string2 = this.type;
        Integer n8 = this.position;
        String string3 = this.deepLink;
        String string4 = this.opId;
        String string5 = this.version;
        Integer n9 = this.enableDedup;
        Integer n10 = this.currentPage;
        BannerBean bannerBean = this.banner;
        List list2 = this.filters;
        List list3 = this.subjects;
        CustomData customData = this.customData;
        Subject subject = this.feedsSubject;
        SingleImagePage singleImagePage = this.page;
        RankingData rankingData = this.rankingData;
        RankingListData rankingListData = this.rankingListData;
        List list4 = this.liveList;
        List list5 = this.groups;
        List list6 = this.rankings;
        List list7 = this.postData;
        UGCVideo uGCVideo = this.feedsUGCVideo;
        List list8 = this.contentList;
        List list9 = this.hashtagList;
        String string6 = this.styleTemplate;
        MemberRemindData memberRemindData = this.remindData;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        String string7 = this.md5;
        String string8 = this.ops;
        OperateItem operateItem = this.originalOperateItem;
        HomePreferencesConfig homePreferencesConfig = this.homePreferencesConfig;
        TvChannelItem tvChannelItem = this.tvChannelItem;
        object = new StringBuilder();
        ((StringBuilder)object).append("OperateItem(title=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", position=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", deepLink=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", opId=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", version=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", enableDedup=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", currentPage=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", banner=");
        ((StringBuilder)object).append(bannerBean);
        ((StringBuilder)object).append(", filters=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", subjects=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", customData=");
        ((StringBuilder)object).append(customData);
        ((StringBuilder)object).append(", feedsSubject=");
        ((StringBuilder)object).append(subject);
        ((StringBuilder)object).append(", page=");
        ((StringBuilder)object).append(singleImagePage);
        ((StringBuilder)object).append(", rankingData=");
        object2 = rankingData;
        ((StringBuilder)object).append(rankingData);
        ((StringBuilder)object).append(", rankingListData=");
        object2 = rankingListData;
        ((StringBuilder)object).append(rankingListData);
        ((StringBuilder)object).append(", liveList=");
        object2 = list4;
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", groups=");
        object2 = list5;
        ((StringBuilder)object).append(list5);
        ((StringBuilder)object).append(", rankings=");
        object2 = list6;
        ((StringBuilder)object).append(list6);
        ((StringBuilder)object).append(", postData=");
        object2 = list7;
        ((StringBuilder)object).append(list7);
        ((StringBuilder)object).append(", feedsUGCVideo=");
        object2 = uGCVideo;
        ((StringBuilder)object).append(uGCVideo);
        ((StringBuilder)object).append(", contentList=");
        object2 = list8;
        ((StringBuilder)object).append(list8);
        ((StringBuilder)object).append(", hashtagList=");
        object2 = list9;
        ((StringBuilder)object).append(list9);
        ((StringBuilder)object).append(", styleTemplate=");
        object2 = string6;
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", remindData=");
        object2 = memberRemindData;
        ((StringBuilder)object).append(memberRemindData);
        ((StringBuilder)object).append(", nonAdDelegate=");
        object2 = biddingNativeManager;
        ((StringBuilder)object).append(biddingNativeManager);
        ((StringBuilder)object).append(", md5=");
        object2 = string7;
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", ops=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", originalOperateItem=");
        object2 = operateItem;
        ((StringBuilder)object).append(operateItem);
        ((StringBuilder)object).append(", homePreferencesConfig=");
        object2 = homePreferencesConfig;
        ((StringBuilder)object).append(homePreferencesConfig);
        ((StringBuilder)object).append(", tvChannelItem=");
        object2 = tvChannelItem;
        ((StringBuilder)object).append(tvChannelItem);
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
        object2 = this.opId;
        parcel.writeString((String)object2);
        object2 = this.version;
        parcel.writeString((String)object2);
        object2 = this.enableDedup;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = (Integer)object2;
            parcel.writeInt(n10);
        }
        object2 = this.currentPage;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n10 = (Integer)object2;
            parcel.writeInt(n10);
        }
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
        object2 = this.feedsSubject;
        parcel.writeSerializable((Serializable)object2);
        object2 = this.page;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((SingleImagePage)object2).writeToParcel(parcel, n8);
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
        object2 = this.groups;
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
        object2 = this.postData;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (BffCommonOpData)object2.next();
                ((BffCommonOpData)object).writeToParcel(parcel, n8);
            }
        }
        object2 = this.feedsUGCVideo;
        parcel.writeSerializable((Serializable)object2);
        object2 = this.contentList;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Parcelable)object2.next();
                parcel.writeParcelable((Parcelable)object, n8);
            }
        }
        object2 = this.hashtagList;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Parcelable)object2.next();
                parcel.writeParcelable((Parcelable)object, n8);
            }
        }
        object2 = this.styleTemplate;
        parcel.writeString((String)object2);
        object2 = this.remindData;
        parcel.writeSerializable((Serializable)object2);
        object2 = this.md5;
        parcel.writeString((String)object2);
        object2 = this.ops;
        parcel.writeString((String)object2);
        object2 = this.originalOperateItem;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((OperateItem)object2).writeToParcel(parcel, n8);
        }
        object2 = this.tvChannelItem;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n11);
            ((TvChannelItem)object2).writeToParcel(parcel, n8);
        }
    }
}

