/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.text.TextUtils;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.ResourceDetectors;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import js.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public class Subject
extends a
implements Serializable {
    private Set adUnlockedEps;
    private String aka;
    private Long appointmentCnt;
    private boolean builtIn;
    private String category;
    private int coinPerEp;
    private String contentRating;
    private String corner;
    private transient boolean correlation;
    private String countryName;
    private Cover cover;
    private transient boolean coverCache;
    private transient boolean deleted;
    private String description;
    private SubjectDl download;
    private List dubs;
    private String duration;
    private Integer durationSeconds;
    private List explains;
    private String genre;
    private Boolean hasResource;
    private String imdbRate;
    private boolean isCache;
    private int isPaid;
    private String language;
    private Integer likeStatus;
    private transient long loadCoverDuration;
    private transient boolean loadCoverSuccess;
    private int miniTvType;
    private String mySeeTime;
    private int needPaid;
    private transient BiddingNativeManager nonAdDelegate;
    private String ops;
    private PlayUrl playUrl;
    private String postTitle;
    private String releaseDate;
    private List resourceDetectors;
    private String restrictLevel;
    private Integer seNum;
    private int season;
    private Integer seenStatus;
    private transient boolean series;
    private ShortTVFavInfo shortTVFavInfo;
    private ShortTVItem shortTVFirstEp;
    private transient boolean showTitle;
    private SkuInfo skuInfo;
    private List staffList;
    private Cover stills;
    private String subjectId;
    private Integer subjectType;
    private String subtitles;
    private String tag;
    private List tags;
    private String title;
    private int totalEpisode;
    private long totalSize;
    private Trailer trailer;
    private int unlockFrom;
    private List unlockType;
    private List unlockedEps;
    private Long viewers;
    private Long wantToSeeCount;

    public Subject() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, -1, -1 >>> 2, null);
    }

    public Subject(String string2, Integer n8, String string3, String string4, Cover cover, String string5, String string6, String string7, Integer n9, String string8, List list2, String string9, String string10, String string11, String string12, Integer n10, List list3, Long l8, Boolean bl, String string13, SubjectDl subjectDl, List list4, Cover cover2, Trailer trailer, boolean bl2, boolean bl3, BiddingNativeManager biddingNativeManager, String string14, Long l9, String string15, String string16, boolean bl4, boolean bl5, ShortTVItem shortTVItem, ShortTVFavInfo shortTVFavInfo, int n11, boolean bl6, boolean bl7, long l10, String string17, List list5, long l11, List list6, int n12, boolean bl8, Integer n13, int n14, String string18, List list7, String string19, String string20, Long l12, boolean bl9, Integer n15, PlayUrl playUrl, int n16, int n17, List list8, int n18, SkuInfo skuInfo, int n19, Set set) {
        Intrinsics.h(list8, "unlockType");
        Intrinsics.h(set, "adUnlockedEps");
        this.subjectId = string2;
        this.subjectType = n8;
        this.title = string3;
        this.countryName = string4;
        this.cover = cover;
        this.releaseDate = string5;
        this.description = string6;
        this.duration = string7;
        this.durationSeconds = n9;
        this.genre = string8;
        this.tags = list2;
        this.tag = string9;
        this.imdbRate = string10;
        this.language = string11;
        this.mySeeTime = string12;
        this.seenStatus = n10;
        this.staffList = list3;
        this.wantToSeeCount = l8;
        this.hasResource = bl;
        this.ops = string13;
        this.download = subjectDl;
        this.resourceDetectors = list4;
        this.stills = cover2;
        this.trailer = trailer;
        this.series = bl2;
        this.correlation = bl3;
        this.nonAdDelegate = biddingNativeManager;
        this.postTitle = string14;
        this.viewers = l9;
        this.contentRating = string15;
        this.category = string16;
        this.builtIn = bl4;
        this.isCache = bl5;
        this.shortTVFirstEp = shortTVItem;
        this.shortTVFavInfo = shortTVFavInfo;
        this.totalEpisode = n11;
        this.loadCoverSuccess = bl6;
        this.coverCache = bl7;
        this.loadCoverDuration = l10;
        this.aka = string17;
        this.explains = list5;
        this.totalSize = l11;
        this.unlockedEps = list6;
        this.coinPerEp = n12;
        this.deleted = bl8;
        this.seNum = n13;
        this.season = n14;
        this.subtitles = string18;
        this.dubs = list7;
        this.corner = string19;
        this.restrictLevel = string20;
        this.appointmentCnt = l12;
        this.showTitle = bl9;
        this.likeStatus = n15;
        this.playUrl = playUrl;
        this.miniTvType = n16;
        this.needPaid = n17;
        this.unlockType = list8;
        this.isPaid = n18;
        this.skuInfo = skuInfo;
        this.unlockFrom = n19;
        this.adUnlockedEps = set;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ Subject(String object, Integer object2, String object3, String string2, Cover object4, String object5, String string3, String string4, Integer object6, String object7, List object8, String object9, String string5, String string6, String string7, Integer object10, List object11, Long object12, Boolean comparable, String object13, SubjectDl object14, List object15, Cover object16, Trailer serializable, boolean bl, boolean bl2, BiddingNativeManager biddingNativeManager, String object17, Long object18, String object19, String string8, boolean bl3, boolean bl4, ShortTVItem shortTVItem, ShortTVFavInfo serializable2, int n8, boolean bl5, boolean bl6, long l8, String string9, List object20, long l9, List list2, int n9, boolean bl7, Integer n10, int n11, String string10, List object21, String object22, String string11, Long object23, boolean bl8, Integer n12, PlayUrl serializable3, int n13, int n14, List list3, int n15, SkuInfo skuInfo, int n16, Set set, int n17, int n18, DefaultConstructorMarker defaultConstructorMarker) {
        void var160_173;
        void var143_155;
        void var124_130;
        void var142_151;
        void var123_126;
        void var64_65;
        SkuInfo skuInfo2;
        void var61_62;
        void var60_61;
        int n19;
        void var58_59;
        Integer n20;
        PlayUrl playUrl;
        Integer n21;
        String string12;
        String string13;
        String string14;
        List list4;
        String string15;
        String string16;
        String string17;
        void var49_50;
        Integer n22;
        void var46_46;
        void var43_44;
        List list5;
        void var39_41;
        void var38_40;
        void var36_37;
        ShortTVItem shortTVItem2;
        ShortTVFavInfo shortTVFavInfo;
        ShortTVItem shortTVItem3;
        List list6;
        String string18;
        Object object24;
        Object object25;
        Object object26;
        BiddingNativeManager biddingNativeManager2;
        Serializable serializable4;
        Comparable<Boolean> comparable2;
        Comparable<Boolean> comparable3;
        Comparable<Boolean> comparable4;
        Comparable<Boolean> comparable5;
        Comparable<Boolean> comparable6;
        Object object27;
        Object object28;
        List list7;
        String string19;
        Object object29;
        Object object30;
        Object object31;
        String string20;
        String string21;
        Object object32;
        Object object33;
        String string22;
        Object object34;
        Object object35;
        void var66_67;
        int n23;
        int n24 = n23;
        int n25 = var66_67;
        int n26 = n23 & 1;
        if (n26 != 0) {
            n26 = 0;
            object35 = null;
        } else {
            object35 = object;
        }
        int n27 = n24 & 2;
        int n28 = 1;
        Object object36 = n27 != 0 ? Integer.valueOf(n28) : object2;
        int n29 = n24 & 4;
        if (n29 != 0) {
            n29 = 0;
            object34 = null;
        } else {
            object34 = object3;
        }
        int n30 = n24 & 8;
        if (n30 != 0) {
            n30 = 0;
            string22 = null;
        } else {
            string22 = string2;
        }
        int n31 = n24 & 0x10;
        if (n31 != 0) {
            n31 = 0;
            object33 = null;
        } else {
            object33 = object4;
        }
        int n32 = n24 & 0x20;
        if (n32 != 0) {
            n32 = 0;
            object32 = null;
        } else {
            object32 = object5;
        }
        int n33 = n24 & 0x40;
        if (n33 != 0) {
            n33 = 0;
            string21 = null;
        } else {
            string21 = string3;
        }
        int n34 = n24 & 0x80;
        if (n34 != 0) {
            n34 = 0;
            string20 = null;
        } else {
            string20 = string4;
        }
        int n35 = n24 & 0x100;
        int n36 = 0;
        String string23 = null;
        Object object37 = n35 != 0 ? Integer.valueOf(0) : object6;
        int n37 = n24 & 0x200;
        if (n37 != 0) {
            n37 = 0;
            object31 = null;
        } else {
            object31 = object7;
        }
        int n38 = n24 & 0x400;
        if (n38 != 0) {
            n38 = 0;
            object30 = null;
        } else {
            object30 = object8;
        }
        int n39 = n24 & 0x800;
        if (n39 != 0) {
            n39 = 0;
            object29 = null;
        } else {
            object29 = object9;
        }
        n28 = n24 & 0x1000;
        if (n28 != 0) {
            n28 = 0;
            string19 = null;
        } else {
            string19 = string5;
        }
        n36 = n24 & 0x2000;
        if (n36 != 0) {
            n36 = 0;
            string23 = null;
        } else {
            string23 = string6;
        }
        String string24 = string23;
        n36 = n24 & 0x4000;
        if (n36 != 0) {
            n36 = 0;
            string23 = null;
        } else {
            string23 = string7;
        }
        int n40 = 32768;
        int n41 = n24 & n40;
        if (n41 != 0) {
            n41 = 0;
            list7 = null;
            object28 = 0;
        } else {
            object28 = object10;
        }
        n41 = 65536;
        int n42 = n24 & n41;
        if (n42 != 0) {
            n42 = 0;
            object27 = null;
        } else {
            object27 = object11;
        }
        int n43 = 131072;
        int n44 = n24 & n43;
        long l10 = 0L;
        Object object38 = n44 != 0 ? Long.valueOf(l10) : object12;
        int n45 = 262144;
        int n46 = n24 & n45;
        if (n46 != 0) {
            n46 = 0;
            comparable6 = null;
        } else {
            comparable6 = comparable;
        }
        int n47 = n24 & 0x80000;
        if (n47 != 0) {
            n47 = 0;
            comparable5 = null;
        } else {
            comparable5 = object13;
        }
        int n48 = n24 & 0x100000;
        if (n48 != 0) {
            n48 = 0;
            comparable4 = null;
        } else {
            comparable4 = object14;
        }
        int n49 = n24 & 0x200000;
        if (n49 != 0) {
            n49 = 0;
            comparable3 = null;
        } else {
            comparable3 = object15;
        }
        int n50 = n24 & 0x400000;
        if (n50 != 0) {
            n50 = 0;
            comparable2 = null;
        } else {
            comparable2 = object16;
        }
        int n51 = n24 & 0x800000;
        if (n51 != 0) {
            n51 = 0;
            serializable4 = null;
        } else {
            serializable4 = serializable;
        }
        int n52 = n24 & 0x1000000;
        if (n52 != 0) {
            boolean bl9 = false;
        } else {
            boolean bl10 = bl;
        }
        int n53 = n24 & 0x2000000;
        if (n53 != 0) {
            boolean bl11 = false;
        } else {
            boolean bl12 = bl2;
        }
        int n54 = n24 & 0x4000000;
        if (n54 != 0) {
            n54 = 0;
            biddingNativeManager2 = null;
        } else {
            biddingNativeManager2 = biddingNativeManager;
        }
        int n55 = n24 & 0x8000000;
        if (n55 != 0) {
            n55 = 0;
            object26 = null;
        } else {
            object26 = object17;
        }
        int n56 = n24 & 0x10000000;
        if (n56 != 0) {
            n56 = 0;
            object25 = null;
        } else {
            object25 = object18;
        }
        int n57 = n24 & 0x20000000;
        if (n57 != 0) {
            n57 = 0;
            object24 = null;
        } else {
            object24 = object19;
        }
        int n58 = n24 & 0x40000000;
        if (n58 != 0) {
            n58 = 0;
            string18 = null;
        } else {
            string18 = string8;
        }
        int n59 = -1 << -1;
        if ((n24 &= n59) != 0) {
            n24 = 0;
            list6 = null;
        } else {
            n24 = bl3 ? 1 : 0;
        }
        n59 = n25 & 1;
        n59 = n59 != 0 ? 0 : (int)(bl4 ? 1 : 0);
        int n60 = n25 & 2;
        if (n60 != 0) {
            n60 = 0;
            shortTVItem3 = null;
        } else {
            void var34_35;
            shortTVItem3 = var34_35;
        }
        int n61 = n25 & 4;
        if (n61 != 0) {
            n61 = 0;
            shortTVFavInfo = null;
        } else {
            shortTVFavInfo = shortTVItem2;
        }
        int n62 = n25 & 8;
        n62 = n62 != 0 ? 0 : var36_37;
        int n63 = n25 & 0x10;
        if (n63 != 0) {
            boolean bl13 = false;
        } else {
            void var37_38;
            void var142_150 = var37_38;
        }
        int n64 = n25 & 0x20;
        if (n64 != 0) {
            boolean bl14 = false;
        } else {
            void var143_154 = var38_40;
        }
        int n65 = n25 & 0x40;
        long l11 = n65 != 0 ? l10 : var39_41;
        n23 = n24;
        n24 = n25 & 0x80;
        if (n24 != 0) {
            n24 = 0;
            list6 = null;
        } else {
            void var41_42;
            list6 = var41_42;
        }
        List list8 = list6;
        n24 = n25 & 0x100;
        if (n24 != 0) {
            n24 = 0;
            list6 = null;
        } else {
            list6 = list5;
        }
        List list9 = list6;
        n24 = n25 & 0x200;
        long l12 = n24 != 0 ? l10 : var43_44;
        n24 = n25 & 0x400;
        if (n24 != 0) {
            n24 = 0;
            list6 = null;
        } else {
            void var45_45;
            list6 = var45_45;
        }
        List list10 = list6;
        n24 = n25 & 0x800;
        n24 = n24 != 0 ? -1 : var46_46;
        int n66 = n24;
        n24 = n25 & 0x1000;
        if (n24 != 0) {
            n24 = 0;
            list6 = null;
        } else {
            void var47_47;
            n24 = var47_47;
        }
        int n67 = n24;
        n24 = n25 & 0x2000;
        if (n24 != 0) {
            n24 = 0;
            list6 = null;
            n22 = 0;
        } else {
            void var48_49;
            n22 = var48_49;
        }
        n24 = n25 & 0x4000;
        n24 = n24 != 0 ? 1 : var49_50;
        n40 = n25 & n40;
        if (n40 != 0) {
            n40 = 0;
            string17 = null;
        } else {
            void var50_51;
            string17 = var50_51;
        }
        n41 = n25 & n41;
        if (n41 != 0) {
            n41 = 0;
            list7 = null;
        } else {
            list7 = string16;
        }
        n43 = n25 & n43;
        if (n43 != 0) {
            n43 = 0;
            string15 = null;
        } else {
            string15 = list4;
        }
        n45 = n25 & n45;
        if (n45 != 0) {
            n45 = 0;
            string14 = null;
        } else {
            string14 = string13;
        }
        int n68 = n25 & 0x80000;
        Object object39 = n68 != 0 ? Long.valueOf(l10) : string12;
        int n69 = n25 & 0x100000;
        if (n69 != 0) {
            boolean bl15 = false;
        } else {
            void var55_56;
            void var160_172 = var55_56;
        }
        n68 = n25 & 0x200000;
        if (n68 != 0) {
            n68 = 0;
            n21 = 0;
        } else {
            void var56_57;
            n68 = 0;
            n21 = var56_57;
        }
        int n70 = n25 & 0x400000;
        if (n70 != 0) {
            n70 = 0;
            playUrl = null;
        } else {
            playUrl = n20;
        }
        int n71 = n25 & 0x800000;
        n71 = n71 != 0 ? 1 : var58_59;
        int n72 = n25 & 0x1000000;
        n72 = n72 != 0 ? 0 : n19;
        int n73 = n25 & 0x2000000;
        Object object40 = n73 != 0 ? CollectionsKt.l() : var60_61;
        int n74 = n25 & 0x4000000;
        n74 = n74 != 0 ? 0 : var61_62;
        int n75 = n25 & 0x8000000;
        if (n75 != 0) {
            n75 = 0;
            skuInfo2 = null;
        } else {
            void var62_63;
            skuInfo2 = var62_63;
        }
        int n76 = n25 & 0x10000000;
        if (n76 == 0) {
            void var63_64;
            n68 = var63_64;
        }
        n76 = 0x20000000;
        Object object41 = (n25 &= n76) != 0 ? new Object() : var64_65;
        object = this;
        object2 = object35;
        object3 = object36;
        string2 = object34;
        object4 = string22;
        object5 = object33;
        string3 = object32;
        string4 = string21;
        object6 = string20;
        object7 = object37;
        object8 = object31;
        object9 = object30;
        string5 = object29;
        string6 = string19;
        string7 = string24;
        object10 = string23;
        object11 = object28;
        object12 = object27;
        comparable = object38;
        object13 = comparable6;
        object14 = comparable5;
        object15 = comparable4;
        object16 = comparable3;
        serializable = comparable2;
        bl2 = var123_126;
        object17 = biddingNativeManager2;
        object18 = object26;
        object19 = object25;
        string8 = object24;
        int n77 = n23;
        shortTVItem2 = shortTVItem3;
        int n78 = n62;
        var38_40 = var142_151;
        list5 = list8;
        int n79 = n66;
        string16 = string17;
        list4 = list7;
        string13 = string15;
        string12 = string14;
        n20 = n21;
        n19 = n71;
        this((String)object35, (Integer)object36, (String)object34, string22, (Cover)object33, (String)object32, string21, string20, (Integer)object37, (String)object31, (List)object30, (String)object29, string19, string24, string23, (Integer)object28, (List)object27, (Long)object38, (Boolean)comparable6, (String)((Object)comparable5), (SubjectDl)((Object)comparable4), (List)((Object)comparable3), (Cover)((Object)comparable2), (Trailer)serializable4, (boolean)var123_126, (boolean)var124_130, biddingNativeManager2, (String)object26, (Long)object25, (String)object24, string18, n23 != 0, n59 != 0, shortTVItem3, shortTVFavInfo, n62, (boolean)var142_151, (boolean)var143_155, l11, (String)((Object)list8), list9, l12, list10, n66, n67 != 0, n22, n24, string17, list7, string15, string14, (Long)object39, (boolean)var160_173, n21, playUrl, n71, n72, (List)object40, n74, skuInfo2, n68, (Set)object41);
    }

    public static /* synthetic */ void getDownload$annotations() {
    }

    public static /* synthetic */ void getResourceDetectors$annotations() {
    }

    public final Subject copyData() {
        String string2 = this.subjectId;
        Integer n8 = this.subjectType;
        String string3 = this.title;
        String string4 = this.countryName;
        Cover cover = this.cover;
        String string5 = this.releaseDate;
        String string6 = this.description;
        String string7 = this.duration;
        Integer n9 = this.durationSeconds;
        String string8 = this.genre;
        List list2 = this.tags;
        String string9 = this.imdbRate;
        String string10 = this.language;
        String string11 = this.mySeeTime;
        Boolean bl = this.hasResource;
        String string12 = this.ops;
        SubjectDl subjectDl = this.download;
        List list3 = this.resourceDetectors;
        Cover cover2 = this.stills;
        Trailer trailer = this.trailer;
        boolean bl2 = this.builtIn;
        boolean bl3 = this.isCache;
        ShortTVItem shortTVItem = this.shortTVFirstEp;
        ShortTVFavInfo shortTVFavInfo = this.shortTVFavInfo;
        int n10 = this.totalEpisode;
        long l8 = this.totalSize;
        List list4 = this.unlockedEps;
        int n11 = this.coinPerEp;
        int n12 = this.miniTvType;
        int n13 = this.needPaid;
        List list5 = this.unlockType;
        int n14 = this.isPaid;
        SkuInfo skuInfo = this.skuInfo;
        int n15 = this.unlockFrom;
        Set set = CollectionsKt.V0(this.adUnlockedEps);
        Subject subject = new Subject(string2, n8, string3, string4, cover, string5, string6, string7, n9, string8, list2, null, string9, string10, string11, null, null, null, bl, string12, subjectDl, list3, cover2, trailer, false, false, null, null, null, null, null, bl2, bl3, shortTVItem, shortTVFavInfo, n10, false, false, 0L, null, null, l8, list4, n11, false, null, 0, null, null, null, null, null, false, null, null, n12, n13, list5, n14, skuInfo, n15, set, 2130937856, 8385008, null);
        return subject;
    }

    public final Set getAdUnlockedEps() {
        return this.adUnlockedEps;
    }

    public final String getAka() {
        return this.aka;
    }

    public final Long getAppointmentCnt() {
        return this.appointmentCnt;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getCategory() {
        return this.category;
    }

    public final int getCoinPerEp() {
        return this.coinPerEp;
    }

    public final String getContentRating() {
        return this.contentRating;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final boolean getCorrelation() {
        return this.correlation;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final boolean getCoverCache() {
        return this.coverCache;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final String getDescription() {
        return this.description;
    }

    public final SubjectDl getDownload() {
        return this.download;
    }

    public final List getDubs() {
        return this.dubs;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final List getExplains() {
        return this.explains;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final String getImdbRate() {
        return this.imdbRate;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Integer getLikeStatus() {
        return this.likeStatus;
    }

    public final long getLoadCoverDuration() {
        return this.loadCoverDuration;
    }

    public final boolean getLoadCoverSuccess() {
        return this.loadCoverSuccess;
    }

    public final int getMiniTvType() {
        return this.miniTvType;
    }

    public final String getMySeeTime() {
        return this.mySeeTime;
    }

    public final int getNeedPaid() {
        return this.needPaid;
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

    public final String getPostTitle() {
        return this.postTitle;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final long getResourceAboutDuration() {
        int n8;
        Integer n9 = this.durationSeconds;
        int n10 = 0;
        String string2 = null;
        if (n9 != null) {
            n8 = n9;
        } else {
            n8 = 0;
            Object var1_2 = null;
        }
        long l8 = 1000L;
        if (n8 > 0) {
            Integer n11 = this.durationSeconds;
            if (n11 == null) return (long)n10 * l8;
            n10 = n11;
            return (long)n10 * l8;
        }
        String string3 = this.duration;
        int n12 = 1;
        if (string3 == null) return 0L;
        n8 = string3.length();
        if (n8 > 0) {
            n8 = n12;
        } else {
            n8 = 0;
            Object var1_6 = null;
        }
        if (n8 != n12) return 0L;
        n8 = n12;
        if (n8 == 0) return 0L;
        Pattern pattern = Pattern.compile("[^0-9]+");
        String string4 = this.duration;
        Intrinsics.e(string4);
        string4 = ((Object)StringsKt.n1(string4)).toString();
        String[] stringArray = pattern.split(string4);
        int n13 = stringArray.length;
        int n14 = 2;
        String string5 = "get(...)";
        if (n13 == n14) {
            string2 = stringArray[0];
            Intrinsics.g(string2, string5);
            n10 = Integer.parseInt(string2);
            String string6 = stringArray[n12];
            Intrinsics.g(string6, string5);
            n8 = Integer.parseInt(string6);
        } else {
            n13 = stringArray.length;
            if (n13 == n12) {
                String string7 = stringArray[0];
                Intrinsics.g(string7, string5);
                n8 = Integer.parseInt(string7);
            } else {
                n8 = 0;
                Object var1_14 = null;
            }
        }
        n10 = (n10 * 60 + n8) * 60;
        return (long)n10 * l8;
    }

    public final ResourceDetectors getResourceDetector() {
        int n8;
        Subject subject = this;
        Object object = this.resourceDetectors;
        Object object2 = null;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            object = this.resourceDetectors;
            Iterator iterator = null;
            if (object != null) {
                object = (ResourceDetectors)object.get(0);
            } else {
                n8 = 0;
                object = null;
            }
            Object object3 = subject.resourceDetectors;
            if (object3 != null && (iterator = (ResourceDetectors)object3.get(0)) != null && (iterator = ((ResourceDetectors)((Object)iterator)).getResolutionList()) != null) {
                boolean bl;
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl = iterator.hasNext()) {
                    Object object4;
                    object3 = (DownloadItem)iterator.next();
                    Object object5 = ((DownloadItem)object3).getResourceId();
                    boolean bl2 = Intrinsics.c(object5, object4 = object != null ? ((ResourceDetectors)object).getResourceId() : null);
                    if (!bl2) continue;
                    object4 = object != null ? (object = ((ResourceDetectors)object).getType()) : null;
                    String string2 = ((DownloadItem)object3).getResourceId();
                    String string3 = ((DownloadItem)object3).getUploadBy();
                    String string4 = ((DownloadItem)object3).getUrl();
                    Long l8 = ((DownloadItem)object3).getSize();
                    String string5 = ((DownloadItem)object3).getSourceUrl();
                    String string6 = ((DownloadItem)object3).getPostId();
                    Integer n9 = ((DownloadItem)object3).getResolution();
                    int n10 = 2698;
                    Object var19_30 = null;
                    Object var20_32 = null;
                    Object var21_34 = null;
                    object5 = object;
                    object = new ResourceDetectors((Integer)object4, null, l8, null, string3, string5, string4, null, string2, null, string6, null, n9, n10, null);
                }
            }
        } else {
            n8 = this.isSeries();
            Object object6 = subject.download;
            Object object7 = object6 != null ? (object6 = ((SubjectDl)object6).getResourceId()) : null;
            object6 = subject.download;
            Object object8 = object6 != null ? (object6 = ((SubjectDl)object6).getUrl()) : null;
            object6 = subject.download;
            Object object9 = object6 != null ? (object6 = ((SubjectDl)object6).getSize()) : null;
            object6 = subject.download;
            Object object10 = object6 != null ? (object6 = ((SubjectDl)object6).getSourceUrl()) : null;
            object6 = subject.download;
            if (object6 != null) {
                object2 = ((SubjectDl)object6).getPostId();
            }
            String string7 = object2;
            Integer n11 = n8;
            int n12 = 6810;
            boolean bl = false;
            Object var9_13 = null;
            Object var14_22 = null;
            Object var13_20 = null;
            Object var11_16 = null;
            Object var16_26 = null;
            Object object11 = object2;
            object = object2 = new ResourceDetectors(n11, null, (Long)object9, null, null, (String)object10, (String)object8, null, (String)object7, null, string7, null, null, n12, null);
        }
        return object;
    }

    public final List getResourceDetectors() {
        return this.resourceDetectors;
    }

    public final String getRestrictLevel() {
        return this.restrictLevel;
    }

    public final Integer getSeNum() {
        return this.seNum;
    }

    public final int getSeason() {
        return this.season;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final boolean getSeries() {
        return this.series;
    }

    public final ShortTVFavInfo getShortTVFavInfo() {
        return this.shortTVFavInfo;
    }

    public final ShortTVItem getShortTVFirstEp() {
        return this.shortTVFirstEp;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final SkuInfo getSkuInfo() {
        return this.skuInfo;
    }

    public final List getStaffList() {
        return this.staffList;
    }

    public final Cover getStills() {
        return this.stills;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitles() {
        return this.subtitles;
    }

    public final String getTag() {
        return this.tag;
    }

    public final List getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalEpisode() {
        return this.totalEpisode;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public final Trailer getTrailer() {
        return this.trailer;
    }

    public final int getUnlockFrom() {
        return this.unlockFrom;
    }

    public final List getUnlockType() {
        return this.unlockType;
    }

    public final List getUnlockedEps() {
        return this.unlockedEps;
    }

    public final Long getViewers() {
        return this.viewers;
    }

    public final Long getWantToSeeCount() {
        return this.wantToSeeCount;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final int isPaid() {
        return this.isPaid;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isSeries() {
        boolean bl = this.series;
        if (bl) return true;
        Object object = this.download;
        if (object == null) return true;
        if (object != null) {
            object = ((SubjectDl)object).getUrl();
        } else {
            bl = false;
            object = null;
        }
        bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) return false;
        return true;
    }

    public final boolean isShortTV() {
        int n8;
        int n9;
        Integer n10 = this.subjectType;
        if (n10 != null && (n9 = n10.intValue()) == (n8 = 7)) {
            n9 = 1;
        } else {
            n9 = 0;
            n10 = null;
        }
        return n9 != 0;
    }

    public final void setAdUnlockedEps(Set set) {
        Intrinsics.h(set, "<set-?>");
        this.adUnlockedEps = set;
    }

    public final void setAka(String string2) {
        this.aka = string2;
    }

    public final void setAppointmentCnt(Long l8) {
        this.appointmentCnt = l8;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setCache(boolean bl) {
        this.isCache = bl;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setCoinPerEp(int n8) {
        this.coinPerEp = n8;
    }

    public final void setContentRating(String string2) {
        this.contentRating = string2;
    }

    public final void setCorner(String string2) {
        this.corner = string2;
    }

    public final void setCorrelation(boolean bl) {
        this.correlation = bl;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setCoverCache(boolean bl) {
        this.coverCache = bl;
    }

    public final void setDeleted(boolean bl) {
        this.deleted = bl;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDownload(SubjectDl subjectDl) {
        this.download = subjectDl;
    }

    public final void setDubs(List list2) {
        this.dubs = list2;
    }

    public final void setDuration(String string2) {
        this.duration = string2;
    }

    public final void setDurationSeconds(Integer n8) {
        this.durationSeconds = n8;
    }

    public final void setExplains(List list2) {
        this.explains = list2;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setHasResource(Boolean bl) {
        this.hasResource = bl;
    }

    public final void setImdbRate(String string2) {
        this.imdbRate = string2;
    }

    public final void setLanguage(String string2) {
        this.language = string2;
    }

    public final void setLikeStatus(Integer n8) {
        this.likeStatus = n8;
    }

    public final void setLoadCoverDuration(long l8) {
        this.loadCoverDuration = l8;
    }

    public final void setLoadCoverSuccess(boolean bl) {
        this.loadCoverSuccess = bl;
    }

    public final void setMiniTvType(int n8) {
        this.miniTvType = n8;
    }

    public final void setMySeeTime(String string2) {
        this.mySeeTime = string2;
    }

    public final void setNeedPaid(int n8) {
        this.needPaid = n8;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPaid(int n8) {
        this.isPaid = n8;
    }

    public final void setPlayUrl(PlayUrl playUrl) {
        this.playUrl = playUrl;
    }

    public final void setPostTitle(String string2) {
        this.postTitle = string2;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setResourceDetectors(List list2) {
        this.resourceDetectors = list2;
    }

    public final void setRestrictLevel(String string2) {
        this.restrictLevel = string2;
    }

    public final void setSeNum(Integer n8) {
        this.seNum = n8;
    }

    public final void setSeason(int n8) {
        this.season = n8;
    }

    public final void setSeenStatus(Integer n8) {
        this.seenStatus = n8;
    }

    public final void setSeries(boolean bl) {
        this.series = bl;
    }

    public final void setShortTVFavInfo(ShortTVFavInfo shortTVFavInfo) {
        this.shortTVFavInfo = shortTVFavInfo;
    }

    public final void setShortTVFirstEp(ShortTVItem shortTVItem) {
        this.shortTVFirstEp = shortTVItem;
    }

    public final void setShowTitle(boolean bl) {
        this.showTitle = bl;
    }

    public final void setSkuInfo(SkuInfo skuInfo) {
        this.skuInfo = skuInfo;
    }

    public final void setStaffList(List list2) {
        this.staffList = list2;
    }

    public final void setStills(Cover cover) {
        this.stills = cover;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public final void setSubtitles(String string2) {
        this.subtitles = string2;
    }

    public final void setTag(String string2) {
        this.tag = string2;
    }

    public final void setTags(List list2) {
        this.tags = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTotalEpisode(int n8) {
        this.totalEpisode = n8;
    }

    public final void setTotalSize(long l8) {
        this.totalSize = l8;
    }

    public final void setTrailer(Trailer trailer) {
        this.trailer = trailer;
    }

    public final void setUnlockFrom(int n8) {
        this.unlockFrom = n8;
    }

    public final void setUnlockType(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.unlockType = list2;
    }

    public final void setUnlockedEps(List list2) {
        this.unlockedEps = list2;
    }

    public final void setViewers(Long l8) {
        this.viewers = l8;
    }

    public final void setWantToSeeCount(Long l8) {
        this.wantToSeeCount = l8;
    }

    public final String toStringAboutLock() {
        String string2 = this.subjectId;
        int n8 = this.needPaid;
        int n9 = this.isPaid;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Subject(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", needPaid=");
        stringBuilder.append(n8);
        stringBuilder.append(", isPaid=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

