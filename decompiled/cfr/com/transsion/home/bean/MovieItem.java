/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PlayUrl;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MovieItem
implements Serializable {
    public static final int $stable = 8;
    private transient String channelId;
    private String corner;
    private String countryName;
    private Cover cover;
    private String description;
    private String duration;
    private String genre;
    private Boolean hasResource;
    private Integer haveSeenCount;
    private String imdbRatingValue;
    private String language;
    private String myScoreDate;
    private Integer myScoreValue;
    private transient BiddingNativeManager nonAdDelegate;
    private String ops;
    private PlayUrl playUrl;
    private List preVideoAddress;
    private Cover preVideoCover;
    private String releaseDate;
    private Integer seenStatus;
    private transient Map selectItems;
    private List staffList;
    private String subjectId;
    private Integer subjectType;
    private String title;
    private VipInfo vipInfo;
    private Integer wantToSeeCount;

    public MovieItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1 >>> 5, null);
    }

    public MovieItem(String string2, Cover cover, String string3, String string4, String string5, Integer n8, String string6, String string7, String string8, Integer n9, List list2, Cover cover2, String string9, Integer n10, List list3, String string10, Boolean bl, Integer n11, String string11, Integer n12, String string12, String string13, String string14, Map map2, BiddingNativeManager biddingNativeManager, PlayUrl playUrl, VipInfo vipInfo) {
        this.countryName = string2;
        this.cover = cover;
        this.description = string3;
        this.duration = string4;
        this.genre = string5;
        this.haveSeenCount = n8;
        this.imdbRatingValue = string6;
        this.language = string7;
        this.myScoreDate = string8;
        this.myScoreValue = n9;
        this.preVideoAddress = list2;
        this.preVideoCover = cover2;
        this.releaseDate = string9;
        this.seenStatus = n10;
        this.staffList = list3;
        this.subjectId = string10;
        this.hasResource = bl;
        this.subjectType = n11;
        this.title = string11;
        this.wantToSeeCount = n12;
        this.ops = string12;
        this.corner = string13;
        this.channelId = string14;
        this.selectItems = map2;
        this.nonAdDelegate = biddingNativeManager;
        this.playUrl = playUrl;
        this.vipInfo = vipInfo;
    }

    public /* synthetic */ MovieItem(String object, Cover object2, String object3, String string2, String string3, Integer object4, String object5, String string4, String string5, Integer object6, List object7, Cover object8, String object9, Integer object10, List object11, String object12, Boolean object13, Integer comparable, String object14, Integer object15, String object16, String string6, String string7, Map object17, BiddingNativeManager object18, PlayUrl object19, VipInfo serializable, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        VipInfo vipInfo;
        PlayUrl playUrl;
        BiddingNativeManager biddingNativeManager;
        Map map2;
        String string8;
        String string9;
        String string10;
        Integer n9;
        String string11;
        Integer n10;
        Boolean bl;
        String string12;
        List list2;
        Integer n11;
        String string13;
        Cover cover;
        List list3;
        Integer n12;
        String string14;
        String string15;
        String string16;
        Integer n13;
        String string17;
        String string18;
        String string19;
        Cover cover2;
        String string20;
        int n14 = n8;
        int n15 = n8 & 1;
        if (n15 != 0) {
            n15 = 0;
            string20 = null;
        } else {
            string20 = object;
        }
        int n16 = n14 & 2;
        if (n16 != 0) {
            n16 = 0;
            cover2 = null;
        } else {
            cover2 = object2;
        }
        int n17 = n14 & 4;
        if (n17 != 0) {
            n17 = 0;
            string19 = null;
        } else {
            string19 = object3;
        }
        int n18 = n14 & 8;
        if (n18 != 0) {
            n18 = 0;
            string18 = null;
        } else {
            string18 = string2;
        }
        int n19 = n14 & 0x10;
        if (n19 != 0) {
            n19 = 0;
            string17 = null;
        } else {
            string17 = string3;
        }
        int n20 = n14 & 0x20;
        if (n20 != 0) {
            n20 = 0;
            n13 = null;
        } else {
            n13 = object4;
        }
        int n21 = n14 & 0x40;
        if (n21 != 0) {
            n21 = 0;
            string16 = null;
        } else {
            string16 = object5;
        }
        int n22 = n14 & 0x80;
        if (n22 != 0) {
            n22 = 0;
            string15 = null;
        } else {
            string15 = string4;
        }
        int n23 = n14 & 0x100;
        if (n23 != 0) {
            n23 = 0;
            string14 = null;
        } else {
            string14 = string5;
        }
        int n24 = n14 & 0x200;
        if (n24 != 0) {
            n24 = 0;
            n12 = null;
        } else {
            n12 = object6;
        }
        int n25 = n14 & 0x400;
        if (n25 != 0) {
            n25 = 0;
            list3 = null;
        } else {
            list3 = object7;
        }
        int n26 = n14 & 0x800;
        if (n26 != 0) {
            n26 = 0;
            cover = null;
        } else {
            cover = object8;
        }
        int n27 = n14 & 0x1000;
        if (n27 != 0) {
            n27 = 0;
            string13 = null;
        } else {
            string13 = object9;
        }
        int n28 = n14 & 0x2000;
        if (n28 != 0) {
            n28 = 0;
            n11 = null;
        } else {
            n11 = object10;
        }
        int n29 = n14 & 0x4000;
        if (n29 != 0) {
            n29 = 0;
            list2 = null;
        } else {
            list2 = object11;
        }
        int n30 = n14 & 0x8000;
        if (n30 != 0) {
            n30 = 0;
            string12 = null;
        } else {
            string12 = object12;
        }
        int n31 = n14 & 0x10000;
        if (n31 != 0) {
            n31 = 0;
            bl = null;
        } else {
            bl = object13;
        }
        int n32 = n14 & 0x20000;
        if (n32 != 0) {
            n32 = 0;
            n10 = null;
        } else {
            n10 = comparable;
        }
        int n33 = n14 & 0x40000;
        if (n33 != 0) {
            n33 = 0;
            string11 = null;
        } else {
            string11 = object14;
        }
        int n34 = n14 & 0x80000;
        if (n34 != 0) {
            n34 = 0;
            n9 = null;
        } else {
            n9 = object15;
        }
        int n35 = n14 & 0x100000;
        if (n35 != 0) {
            n35 = 0;
            string10 = null;
        } else {
            string10 = object16;
        }
        int n36 = n14 & 0x200000;
        if (n36 != 0) {
            n36 = 0;
            string9 = null;
        } else {
            string9 = string6;
        }
        int n37 = n14 & 0x400000;
        if (n37 != 0) {
            n37 = 0;
            string8 = null;
        } else {
            string8 = string7;
        }
        int n38 = n14 & 0x800000;
        if (n38 != 0) {
            n38 = 0;
            map2 = null;
        } else {
            map2 = object17;
        }
        int n39 = n14 & 0x1000000;
        if (n39 != 0) {
            n39 = 0;
            biddingNativeManager = null;
        } else {
            biddingNativeManager = object18;
        }
        int n40 = n14 & 0x2000000;
        if (n40 != 0) {
            n40 = 0;
            playUrl = null;
        } else {
            playUrl = object19;
        }
        int n41 = 0x4000000;
        if ((n14 &= n41) != 0) {
            n14 = 0;
            vipInfo = null;
        } else {
            vipInfo = serializable;
        }
        object = this;
        object2 = string20;
        object3 = cover2;
        string2 = string19;
        string3 = string18;
        object4 = string17;
        object5 = n13;
        string4 = string16;
        string5 = string15;
        object6 = string14;
        object7 = n12;
        object8 = list3;
        object9 = cover;
        object10 = string13;
        object11 = n11;
        object12 = list2;
        object13 = string12;
        comparable = bl;
        object14 = n10;
        object15 = string11;
        object16 = n9;
        string6 = string10;
        string7 = string9;
        object17 = string8;
        object18 = map2;
        object19 = biddingNativeManager;
        serializable = playUrl;
        this(string20, cover2, string19, string18, string17, n13, string16, string15, string14, n12, list3, cover, string13, n11, list2, string12, bl, n10, string11, n9, string10, string9, string8, map2, biddingNativeManager, playUrl, vipInfo);
    }

    public static /* synthetic */ MovieItem copy$default(MovieItem movieItem, String string2, Cover cover, String string3, String string4, String string5, Integer n8, String string6, String string7, String string8, Integer n9, List list2, Cover cover2, String string9, Integer n10, List object, String object2, Boolean object3, Integer object4, String object5, Integer object6, String object7, String object8, String object9, Map object10, BiddingNativeManager object11, PlayUrl object12, VipInfo vipInfo, int n11, Object object13) {
        MovieItem movieItem2 = movieItem;
        int n12 = n11;
        int n13 = n11 & 1;
        String string10 = n13 != 0 ? movieItem.countryName : string2;
        int n14 = n12 & 2;
        Cover cover3 = n14 != 0 ? movieItem2.cover : cover;
        int n15 = n12 & 4;
        String string11 = n15 != 0 ? movieItem2.description : string3;
        int n16 = n12 & 8;
        String string12 = n16 != 0 ? movieItem2.duration : string4;
        int n17 = n12 & 0x10;
        String string13 = n17 != 0 ? movieItem2.genre : string5;
        int n18 = n12 & 0x20;
        Integer n19 = n18 != 0 ? movieItem2.haveSeenCount : n8;
        int n20 = n12 & 0x40;
        String string14 = n20 != 0 ? movieItem2.imdbRatingValue : string6;
        int n21 = n12 & 0x80;
        String string15 = n21 != 0 ? movieItem2.language : string7;
        int n22 = n12 & 0x100;
        String string16 = n22 != 0 ? movieItem2.myScoreDate : string8;
        int n23 = n12 & 0x200;
        Integer n24 = n23 != 0 ? movieItem2.myScoreValue : n9;
        int n25 = n12 & 0x400;
        List list3 = n25 != 0 ? movieItem2.preVideoAddress : list2;
        int n26 = n12 & 0x800;
        Cover cover4 = n26 != 0 ? movieItem2.preVideoCover : cover2;
        int n27 = n12 & 0x1000;
        String string17 = n27 != 0 ? movieItem2.releaseDate : string9;
        int n28 = n12 & 0x2000;
        Object object14 = n28 != 0 ? movieItem2.seenStatus : n10;
        n10 = object14;
        n28 = n12 & 0x4000;
        object14 = n28 != 0 ? movieItem2.staffList : object;
        int n29 = n12 & 0x8000;
        object = object14;
        object14 = n29 != 0 ? movieItem2.subjectId : object2;
        n29 = n12 & 0x10000;
        object2 = object14;
        object14 = n29 != 0 ? movieItem2.hasResource : object3;
        n29 = n12 & 0x20000;
        object3 = object14;
        object14 = n29 != 0 ? movieItem2.subjectType : object4;
        n29 = n12 & 0x40000;
        object4 = object14;
        object14 = n29 != 0 ? movieItem2.title : object5;
        n29 = n12 & 0x80000;
        object5 = object14;
        object14 = n29 != 0 ? movieItem2.wantToSeeCount : object6;
        n29 = n12 & 0x100000;
        object6 = object14;
        object14 = n29 != 0 ? movieItem2.ops : object7;
        n29 = n12 & 0x200000;
        object7 = object14;
        object14 = n29 != 0 ? movieItem2.corner : object8;
        n29 = n12 & 0x400000;
        object8 = object14;
        object14 = n29 != 0 ? movieItem2.channelId : object9;
        n29 = n12 & 0x800000;
        object9 = object14;
        object14 = n29 != 0 ? movieItem2.selectItems : object10;
        n29 = n12 & 0x1000000;
        object10 = object14;
        object14 = n29 != 0 ? movieItem2.nonAdDelegate : object11;
        n29 = n12 & 0x2000000;
        object11 = object14;
        object14 = n29 != 0 ? movieItem2.playUrl : object12;
        n29 = 0x4000000;
        VipInfo vipInfo2 = (n12 &= n29) != 0 ? movieItem2.vipInfo : vipInfo;
        string2 = string10;
        cover = cover3;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        n8 = n19;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        n9 = n24;
        list2 = list3;
        cover2 = cover4;
        string9 = string17;
        object12 = object14;
        vipInfo = vipInfo2;
        return movieItem.copy(string10, cover3, string11, string12, string13, n19, string14, string15, string16, n24, list3, cover4, string17, n10, (List)object, (String)object2, (Boolean)object3, (Integer)object4, (String)object5, (Integer)object6, (String)object7, (String)object8, (String)object9, (Map)object10, (BiddingNativeManager)object11, (PlayUrl)object14, vipInfo2);
    }

    public final String component1() {
        return this.countryName;
    }

    public final Integer component10() {
        return this.myScoreValue;
    }

    public final List component11() {
        return this.preVideoAddress;
    }

    public final Cover component12() {
        return this.preVideoCover;
    }

    public final String component13() {
        return this.releaseDate;
    }

    public final Integer component14() {
        return this.seenStatus;
    }

    public final List component15() {
        return this.staffList;
    }

    public final String component16() {
        return this.subjectId;
    }

    public final Boolean component17() {
        return this.hasResource;
    }

    public final Integer component18() {
        return this.subjectType;
    }

    public final String component19() {
        return this.title;
    }

    public final Cover component2() {
        return this.cover;
    }

    public final Integer component20() {
        return this.wantToSeeCount;
    }

    public final String component21() {
        return this.ops;
    }

    public final String component22() {
        return this.corner;
    }

    public final String component23() {
        return this.channelId;
    }

    public final Map component24() {
        return this.selectItems;
    }

    public final BiddingNativeManager component25() {
        return this.nonAdDelegate;
    }

    public final PlayUrl component26() {
        return this.playUrl;
    }

    public final VipInfo component27() {
        return this.vipInfo;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.duration;
    }

    public final String component5() {
        return this.genre;
    }

    public final Integer component6() {
        return this.haveSeenCount;
    }

    public final String component7() {
        return this.imdbRatingValue;
    }

    public final String component8() {
        return this.language;
    }

    public final String component9() {
        return this.myScoreDate;
    }

    public final MovieItem copy(String string2, Cover cover, String string3, String string4, String string5, Integer n8, String string6, String string7, String string8, Integer n9, List list2, Cover cover2, String string9, Integer n10, List list3, String string10, Boolean bl, Integer n11, String string11, Integer n12, String string12, String string13, String string14, Map map2, BiddingNativeManager biddingNativeManager, PlayUrl playUrl, VipInfo vipInfo) {
        MovieItem movieItem = new MovieItem(string2, cover, string3, string4, string5, n8, string6, string7, string8, n9, list2, cover2, string9, n10, list3, string10, bl, n11, string11, n12, string12, string13, string14, map2, biddingNativeManager, playUrl, vipInfo);
        return movieItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MovieItem;
        if (!bl2) {
            return false;
        }
        object = (MovieItem)object;
        Object object2 = this.countryName;
        Object object3 = ((MovieItem)object).countryName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((MovieItem)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((MovieItem)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((MovieItem)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genre;
        object3 = ((MovieItem)object).genre;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.haveSeenCount;
        object3 = ((MovieItem)object).haveSeenCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.imdbRatingValue;
        object3 = ((MovieItem)object).imdbRatingValue;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.language;
        object3 = ((MovieItem)object).language;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myScoreDate;
        object3 = ((MovieItem)object).myScoreDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.myScoreValue;
        object3 = ((MovieItem)object).myScoreValue;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.preVideoAddress;
        object3 = ((MovieItem)object).preVideoAddress;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.preVideoCover;
        object3 = ((MovieItem)object).preVideoCover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((MovieItem)object).releaseDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.seenStatus;
        object3 = ((MovieItem)object).seenStatus;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staffList;
        object3 = ((MovieItem)object).staffList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((MovieItem)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasResource;
        object3 = ((MovieItem)object).hasResource;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((MovieItem)object).subjectType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((MovieItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.wantToSeeCount;
        object3 = ((MovieItem)object).wantToSeeCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((MovieItem)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.corner;
        object3 = ((MovieItem)object).corner;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.channelId;
        object3 = ((MovieItem)object).channelId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.selectItems;
        object3 = ((MovieItem)object).selectItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nonAdDelegate;
        object3 = ((MovieItem)object).nonAdDelegate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.playUrl;
        object3 = ((MovieItem)object).playUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipInfo;
        object = ((MovieItem)object).vipInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final Integer getHaveSeenCount() {
        return this.haveSeenCount;
    }

    public final String getImdbRatingValue() {
        return this.imdbRatingValue;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getMyScoreDate() {
        return this.myScoreDate;
    }

    public final Integer getMyScoreValue() {
        return this.myScoreValue;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final PlayUrl getPlayUrl() {
        return this.playUrl;
    }

    public final List getPreVideoAddress() {
        return this.preVideoAddress;
    }

    public final Cover getPreVideoCover() {
        return this.preVideoCover;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final Map getSelectItems() {
        return this.selectItems;
    }

    public final List getStaffList() {
        return this.staffList;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public final Integer getWantToSeeCount() {
        return this.wantToSeeCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.countryName;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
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
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genre;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.haveSeenCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.imdbRatingValue;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.language;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myScoreDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.myScoreValue;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.preVideoAddress;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.preVideoCover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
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
        object = this.seenStatus;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staffList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.hasResource;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjectType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.wantToSeeCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.channelId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.selectItems;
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
        object = this.playUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PlayUrl)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipInfo;
        if (object != null) {
            n10 = ((VipInfo)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setChannelId(String string2) {
        this.channelId = string2;
    }

    public final void setCorner(String string2) {
        this.corner = string2;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDuration(String string2) {
        this.duration = string2;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setHasResource(Boolean bl) {
        this.hasResource = bl;
    }

    public final void setHaveSeenCount(Integer n8) {
        this.haveSeenCount = n8;
    }

    public final void setImdbRatingValue(String string2) {
        this.imdbRatingValue = string2;
    }

    public final void setLanguage(String string2) {
        this.language = string2;
    }

    public final void setMyScoreDate(String string2) {
        this.myScoreDate = string2;
    }

    public final void setMyScoreValue(Integer n8) {
        this.myScoreValue = n8;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPlayUrl(PlayUrl playUrl) {
        this.playUrl = playUrl;
    }

    public final void setPreVideoAddress(List list2) {
        this.preVideoAddress = list2;
    }

    public final void setPreVideoCover(Cover cover) {
        this.preVideoCover = cover;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setSeenStatus(Integer n8) {
        this.seenStatus = n8;
    }

    public final void setSelectItems(Map map2) {
        this.selectItems = map2;
    }

    public final void setStaffList(List list2) {
        this.staffList = list2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public final void setWantToSeeCount(Integer n8) {
        this.wantToSeeCount = n8;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.countryName;
        Cover cover = this.cover;
        String string2 = this.description;
        String string3 = this.duration;
        String string4 = this.genre;
        Integer n8 = this.haveSeenCount;
        String string5 = this.imdbRatingValue;
        String string6 = this.language;
        String string7 = this.myScoreDate;
        Integer n9 = this.myScoreValue;
        List list2 = this.preVideoAddress;
        Cover cover2 = this.preVideoCover;
        String string8 = this.releaseDate;
        Integer n10 = this.seenStatus;
        List list3 = this.staffList;
        String string9 = this.subjectId;
        Boolean bl = this.hasResource;
        Integer n11 = this.subjectType;
        String string10 = this.title;
        Integer n12 = this.wantToSeeCount;
        String string11 = this.ops;
        String string12 = this.corner;
        String string13 = this.channelId;
        Map map2 = this.selectItems;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        PlayUrl playUrl = this.playUrl;
        VipInfo vipInfo = this.vipInfo;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("MovieItem(countryName=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", cover=");
        ((StringBuilder)serializable).append(cover);
        ((StringBuilder)serializable).append(", description=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", duration=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", genre=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", haveSeenCount=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", imdbRatingValue=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", language=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", myScoreDate=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", myScoreValue=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", preVideoAddress=");
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", preVideoCover=");
        ((StringBuilder)serializable).append(cover2);
        ((StringBuilder)serializable).append(", releaseDate=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", seenStatus=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", staffList=");
        object = list3;
        ((StringBuilder)serializable).append(list3);
        ((StringBuilder)serializable).append(", subjectId=");
        object = string9;
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", hasResource=");
        object = bl;
        ((StringBuilder)serializable).append(bl);
        ((StringBuilder)serializable).append(", subjectType=");
        object = n11;
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", title=");
        object = string10;
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", wantToSeeCount=");
        object = n12;
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", ops=");
        object = string11;
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", corner=");
        object = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", channelId=");
        object = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", selectItems=");
        object = map2;
        ((StringBuilder)serializable).append(map2);
        ((StringBuilder)serializable).append(", nonAdDelegate=");
        object = biddingNativeManager;
        ((StringBuilder)serializable).append(biddingNativeManager);
        ((StringBuilder)serializable).append(", playUrl=");
        object = playUrl;
        ((StringBuilder)serializable).append(playUrl);
        ((StringBuilder)serializable).append(", vipInfo=");
        object = vipInfo;
        ((StringBuilder)serializable).append(vipInfo);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

