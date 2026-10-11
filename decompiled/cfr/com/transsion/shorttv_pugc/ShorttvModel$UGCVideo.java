/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo$a;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoResourceInfo;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.GifBean;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private ShorttvModel$UGCVideoCollection belongToCollection;
    private transient boolean builtIn;
    private String category;
    private String corner;
    private List country;
    private Cover cover;
    private ShorttvModel$UGCVideoCreator creator;
    private String description;
    private Long duration;
    private long durationMillis;
    private String epTitle;
    private List genres;
    private List hashTags;
    private ShorttvModel$UGCVideoInteractiveInfo interactiveInfo;
    private transient boolean isSelected;
    private String ops;
    private transient int playListPosition;
    private String playUrl;
    private Long publishTime;
    private String releaseDate;
    private ShorttvModel$UGCVideoResourceInfo resourceInfo;
    private int restrictKid;
    private List streams;
    private String subjectId;
    private String title;
    private String ugcVideoId;
    private String watchNum;

    static {
        ShorttvModel$UGCVideo$a shorttvModel$UGCVideo$a = new ShorttvModel$UGCVideo$a();
        CREATOR = shorttvModel$UGCVideo$a;
    }

    public ShorttvModel$UGCVideo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, false, 0xFFFFFF, null);
    }

    public ShorttvModel$UGCVideo(String string2, String string3, String string4, List list2, Cover cover, String string5, Long l8, String string6, String string7, Long l9, String string8, List list3, ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator, ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo, ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection, String string9, List list4, String string10, ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo, String string11, int n8, boolean bl, List list5, boolean bl2) {
        this.ugcVideoId = string2;
        this.title = string3;
        this.description = string4;
        this.hashTags = list2;
        this.cover = cover;
        this.corner = string5;
        this.duration = l8;
        this.watchNum = string6;
        this.releaseDate = string7;
        this.publishTime = l9;
        this.category = string8;
        this.genres = list3;
        this.creator = shorttvModel$UGCVideoCreator;
        this.interactiveInfo = shorttvModel$UGCVideoInteractiveInfo;
        this.belongToCollection = shorttvModel$UGCVideoCollection;
        this.ops = string9;
        this.country = list4;
        this.subjectId = string10;
        this.resourceInfo = shorttvModel$UGCVideoResourceInfo;
        this.epTitle = string11;
        this.restrictKid = n8;
        this.builtIn = bl;
        this.streams = list5;
        this.isSelected = bl2;
        this.playListPosition = -1;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ShorttvModel$UGCVideo(String object, String string2, String string3, List object2, Cover object3, String object4, Long object5, String object6, String string4, Long object7, String object8, List object9, ShorttvModel$UGCVideoCreator object10, ShorttvModel$UGCVideoInteractiveInfo serializable, ShorttvModel$UGCVideoCollection object11, String object12, List object13, String object14, ShorttvModel$UGCVideoResourceInfo object15, String object16, int n8, boolean bl, List list2, boolean bl2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var71_75;
        List list3;
        Object object17;
        Object object18;
        Object object19;
        Object object20;
        Object object21;
        Object object22;
        Serializable serializable2;
        Object object23;
        Object object24;
        Object object25;
        String string5;
        Object object26;
        Object object27;
        Object object28;
        Object object29;
        String string6;
        String string7;
        Object object30;
        void var25_26;
        int n10 = var25_26;
        int n11 = var25_26 & 1;
        if (n11 != 0) {
            n11 = 0;
            object30 = null;
        } else {
            object30 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            object29 = null;
        } else {
            object29 = object2;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            object28 = null;
        } else {
            object28 = object3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            object27 = null;
        } else {
            object27 = object4;
        }
        int n17 = n10 & 0x40;
        long l8 = 0L;
        Object object31 = n17 != 0 ? Long.valueOf(l8) : object5;
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            object26 = null;
        } else {
            object26 = object6;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        int n20 = n10 & 0x200;
        Object object32 = n20 != 0 ? Long.valueOf(l8) : object7;
        int n21 = n10 & 0x400;
        if (n21 != 0) {
            n21 = 0;
            object25 = null;
        } else {
            object25 = object8;
        }
        n20 = n10 & 0x800;
        if (n20 != 0) {
            n20 = 0;
            object24 = null;
        } else {
            object24 = object9;
        }
        int n22 = n10 & 0x1000;
        if (n22 != 0) {
            n22 = 0;
            object23 = null;
        } else {
            object23 = object10;
        }
        int n23 = n10 & 0x2000;
        if (n23 != 0) {
            n23 = 0;
            serializable2 = null;
        } else {
            serializable2 = serializable;
        }
        int n24 = n10 & 0x4000;
        if (n24 != 0) {
            n24 = 0;
            object22 = null;
        } else {
            object22 = object11;
        }
        int n25 = n10 & 0x8000;
        if (n25 != 0) {
            n25 = 0;
            object21 = null;
        } else {
            object21 = object12;
        }
        int n26 = n10 & 0x10000;
        if (n26 != 0) {
            n26 = 0;
            object20 = null;
        } else {
            object20 = object13;
        }
        int n27 = n10 & 0x20000;
        if (n27 != 0) {
            n27 = 0;
            object19 = null;
        } else {
            object19 = object14;
        }
        int n28 = n10 & 0x40000;
        if (n28 != 0) {
            n28 = 0;
            object18 = null;
        } else {
            object18 = object15;
        }
        int n29 = n10 & 0x80000;
        if (n29 != 0) {
            n29 = 0;
            object17 = null;
        } else {
            object17 = object16;
        }
        int n30 = n10 & 0x100000;
        boolean bl3 = false;
        n30 = n30 != 0 ? 0 : n8;
        int n31 = n10 & 0x200000;
        if (n31 != 0) {
            boolean bl4 = false;
        } else {
            boolean bl5 = bl;
        }
        int n32 = n10 & 0x400000;
        if (n32 != 0) {
            n32 = 0;
            list3 = null;
        } else {
            void var23_24;
            list3 = var23_24;
        }
        int n33 = 0x800000;
        if ((n10 &= n33) == 0) {
            void var24_25;
            bl3 = var24_25;
        }
        object = this;
        string2 = object30;
        string3 = string7;
        object2 = string6;
        object3 = object29;
        object4 = object28;
        object5 = object27;
        object6 = object31;
        string4 = object26;
        object7 = string5;
        object8 = object32;
        object9 = object25;
        object10 = object24;
        serializable = object23;
        object11 = serializable2;
        object12 = object22;
        object13 = object21;
        object14 = object20;
        object15 = object19;
        object16 = object18;
        int n34 = n30;
        boolean bl6 = bl3;
        this((String)object30, string7, string6, (List)object29, (Cover)object28, (String)object27, (Long)object31, (String)object26, string5, (Long)object32, (String)object25, (List)object24, (ShorttvModel$UGCVideoCreator)object23, (ShorttvModel$UGCVideoInteractiveInfo)serializable2, (ShorttvModel$UGCVideoCollection)object22, (String)object21, (List)object20, (String)object19, (ShorttvModel$UGCVideoResourceInfo)object18, (String)object17, n30, (boolean)var71_75, list3, bl3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ ShorttvModel$UGCVideo copy$default(ShorttvModel$UGCVideo shorttvModel$UGCVideo, String string2, String string3, String string4, List list2, Cover cover, String string5, Long l8, String string6, String string7, Long l9, String string8, List list3, ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator, ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo, ShorttvModel$UGCVideoCollection object, String object2, List object3, String object4, ShorttvModel$UGCVideoResourceInfo object5, String object6, int n8, boolean bl, List object7, boolean bl2, int n9, Object object8) {
        void var24_25;
        Object object9;
        void var25_27;
        ShorttvModel$UGCVideo shorttvModel$UGCVideo2 = shorttvModel$UGCVideo;
        int bl3 = var25_27;
        int n10 = var25_27 & 1;
        String string9 = n10 != 0 ? shorttvModel$UGCVideo.ugcVideoId : string2;
        int n11 = bl3 & 2;
        String string10 = n11 != 0 ? shorttvModel$UGCVideo2.title : string3;
        int n12 = bl3 & 4;
        String string11 = n12 != 0 ? shorttvModel$UGCVideo2.description : string4;
        int n13 = bl3 & 8;
        List list4 = n13 != 0 ? shorttvModel$UGCVideo2.hashTags : list2;
        int n14 = bl3 & 0x10;
        Cover cover2 = n14 != 0 ? shorttvModel$UGCVideo2.cover : cover;
        int n15 = bl3 & 0x20;
        String string12 = n15 != 0 ? shorttvModel$UGCVideo2.corner : string5;
        int n16 = bl3 & 0x40;
        Long l10 = n16 != 0 ? shorttvModel$UGCVideo2.duration : l8;
        int n17 = bl3 & 0x80;
        String string13 = n17 != 0 ? shorttvModel$UGCVideo2.watchNum : string6;
        int n18 = bl3 & 0x100;
        String string14 = n18 != 0 ? shorttvModel$UGCVideo2.releaseDate : string7;
        int n19 = bl3 & 0x200;
        Long l11 = n19 != 0 ? shorttvModel$UGCVideo2.publishTime : l9;
        int n20 = bl3 & 0x400;
        String string15 = n20 != 0 ? shorttvModel$UGCVideo2.category : string8;
        int n21 = bl3 & 0x800;
        List list5 = n21 != 0 ? shorttvModel$UGCVideo2.genres : list3;
        int n22 = bl3 & 0x1000;
        ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator2 = n22 != 0 ? shorttvModel$UGCVideo2.creator : shorttvModel$UGCVideoCreator;
        boolean bl4 = bl3 & 0x2000;
        Object object10 = bl4 ? shorttvModel$UGCVideo2.interactiveInfo : shorttvModel$UGCVideoInteractiveInfo;
        shorttvModel$UGCVideoInteractiveInfo = object10;
        bl4 = bl3 & 0x4000;
        object10 = bl4 ? shorttvModel$UGCVideo2.belongToCollection : object;
        int n23 = bl3 & 0x8000;
        object = object10;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.ops : object2;
        n23 = bl3 & 0x10000;
        object2 = object10;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.country : object3;
        n23 = bl3 & 0x20000;
        object3 = object10;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.subjectId : object4;
        n23 = bl3 & 0x40000;
        object4 = object10;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.resourceInfo : object5;
        n23 = bl3 & 0x80000;
        object5 = object10;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.epTitle : object6;
        n23 = bl3 & 0x100000;
        object6 = object10;
        bl4 = n23 != 0 ? shorttvModel$UGCVideo2.restrictKid : n8;
        n23 = bl3 & 0x200000;
        n8 = bl4;
        bl4 = n23 != 0 ? (boolean)shorttvModel$UGCVideo2.builtIn : (boolean)bl;
        n23 = bl3 & 0x400000;
        boolean bl5 = bl4;
        object10 = n23 != 0 ? shorttvModel$UGCVideo2.streams : object9;
        n23 = 0x800000;
        bl3 = (bl3 &= n23) ? (int)shorttvModel$UGCVideo2.isSelected : var24_25;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        list2 = list4;
        cover = cover2;
        string5 = string12;
        l8 = l10;
        string6 = string13;
        string7 = string14;
        l9 = l11;
        string8 = string15;
        list3 = list5;
        shorttvModel$UGCVideoCreator = shorttvModel$UGCVideoCreator2;
        object9 = object10;
        int bl6 = bl3;
        return shorttvModel$UGCVideo.copy(string9, string10, string11, list4, cover2, string12, l10, string13, string14, l11, string15, list5, shorttvModel$UGCVideoCreator2, shorttvModel$UGCVideoInteractiveInfo, (ShorttvModel$UGCVideoCollection)object, (String)object2, (List)object3, (String)object4, (ShorttvModel$UGCVideoResourceInfo)object5, (String)object6, n8 ? 1 : 0, bl5, (List)object10, (boolean)bl3);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final Long component10() {
        return this.publishTime;
    }

    public final String component11() {
        return this.category;
    }

    public final List component12() {
        return this.genres;
    }

    public final ShorttvModel$UGCVideoCreator component13() {
        return this.creator;
    }

    public final ShorttvModel$UGCVideoInteractiveInfo component14() {
        return this.interactiveInfo;
    }

    public final ShorttvModel$UGCVideoCollection component15() {
        return this.belongToCollection;
    }

    public final String component16() {
        return this.ops;
    }

    public final List component17() {
        return this.country;
    }

    public final String component18() {
        return this.subjectId;
    }

    public final ShorttvModel$UGCVideoResourceInfo component19() {
        return this.resourceInfo;
    }

    public final String component2() {
        return this.title;
    }

    public final String component20() {
        return this.epTitle;
    }

    public final int component21() {
        return this.restrictKid;
    }

    public final boolean component22() {
        return this.builtIn;
    }

    public final List component23() {
        return this.streams;
    }

    public final boolean component24() {
        return this.isSelected;
    }

    public final String component3() {
        return this.description;
    }

    public final List component4() {
        return this.hashTags;
    }

    public final Cover component5() {
        return this.cover;
    }

    public final String component6() {
        return this.corner;
    }

    public final Long component7() {
        return this.duration;
    }

    public final String component8() {
        return this.watchNum;
    }

    public final String component9() {
        return this.releaseDate;
    }

    public final ShorttvModel$UGCVideo copy(String string2, String string3, String string4, List list2, Cover cover, String string5, Long l8, String string6, String string7, Long l9, String string8, List list3, ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator, ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo, ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection, String string9, List list4, String string10, ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo, String string11, int n8, boolean bl, List list5, boolean bl2) {
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = new ShorttvModel$UGCVideo(string2, string3, string4, list2, cover, string5, l8, string6, string7, l9, string8, list3, shorttvModel$UGCVideoCreator, shorttvModel$UGCVideoInteractiveInfo, shorttvModel$UGCVideoCollection, string9, list4, string10, shorttvModel$UGCVideoResourceInfo, string11, n8, bl, list5, bl2);
        return shorttvModel$UGCVideo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShorttvModel$UGCVideo;
        if (n8 == 0) {
            return false;
        }
        object = (ShorttvModel$UGCVideo)object;
        Object object2 = this.ugcVideoId;
        Object object3 = ((ShorttvModel$UGCVideo)object).ugcVideoId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((ShorttvModel$UGCVideo)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((ShorttvModel$UGCVideo)object).description;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.hashTags;
        object3 = ((ShorttvModel$UGCVideo)object).hashTags;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((ShorttvModel$UGCVideo)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.corner;
        object3 = ((ShorttvModel$UGCVideo)object).corner;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.duration;
        object3 = ((ShorttvModel$UGCVideo)object).duration;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.watchNum;
        object3 = ((ShorttvModel$UGCVideo)object).watchNum;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((ShorttvModel$UGCVideo)object).releaseDate;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.publishTime;
        object3 = ((ShorttvModel$UGCVideo)object).publishTime;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.category;
        object3 = ((ShorttvModel$UGCVideo)object).category;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.genres;
        object3 = ((ShorttvModel$UGCVideo)object).genres;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.creator;
        object3 = ((ShorttvModel$UGCVideo)object).creator;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.interactiveInfo;
        object3 = ((ShorttvModel$UGCVideo)object).interactiveInfo;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.belongToCollection;
        object3 = ((ShorttvModel$UGCVideo)object).belongToCollection;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object3 = ((ShorttvModel$UGCVideo)object).ops;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.country;
        object3 = ((ShorttvModel$UGCVideo)object).country;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((ShorttvModel$UGCVideo)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.resourceInfo;
        object3 = ((ShorttvModel$UGCVideo)object).resourceInfo;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.epTitle;
        object3 = ((ShorttvModel$UGCVideo)object).epTitle;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.restrictKid;
        int n9 = ((ShorttvModel$UGCVideo)object).restrictKid;
        if (n8 != n9) {
            return false;
        }
        n8 = this.builtIn ? 1 : 0;
        n9 = ((ShorttvModel$UGCVideo)object).builtIn ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.streams;
        object3 = ((ShorttvModel$UGCVideo)object).streams;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isSelected ? 1 : 0;
        int n10 = ((ShorttvModel$UGCVideo)object).isSelected;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final ShorttvModel$UGCVideoCollection getBelongToCollection() {
        return this.belongToCollection;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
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

    public final Cover getCover() {
        return this.cover;
    }

    public final ShorttvModel$UGCVideoCreator getCreator() {
        return this.creator;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final long getDurationMillis() {
        return this.durationMillis;
    }

    public final int getEp() {
        return this.videoUGCPosition();
    }

    public final String getEpTitle() {
        return this.epTitle;
    }

    public final List getGenres() {
        return this.genres;
    }

    public final List getHashTags() {
        return this.hashTags;
    }

    public final ShorttvModel$UGCVideoInteractiveInfo getInteractiveInfo() {
        return this.interactiveInfo;
    }

    public final String getOps() {
        return this.ops;
    }

    public final int getPlayListPosition() {
        return this.playListPosition;
    }

    public final String getPlayUrl() {
        Object object = this.playUrl;
        if (object == null) {
            object = this.streams;
            object = object != null && (object = (ShorttvModel$StreamInfo)CollectionsKt.k0((List)object)) != null ? ((ShorttvModel$StreamInfo)object).getUrl() : null;
            this.playUrl = object;
        }
        return this.playUrl;
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final ShorttvModel$UGCVideoResourceInfo getResourceInfo() {
        return this.resourceInfo;
    }

    public final int getRestrictKid() {
        return this.restrictKid;
    }

    public final List getStreams() {
        return this.streams;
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
        object = this.hashTags;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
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
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.releaseDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.publishTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.creator;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShorttvModel$UGCVideoCreator)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.interactiveInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShorttvModel$UGCVideoInteractiveInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.belongToCollection;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShorttvModel$UGCVideoCollection)object).hashCode();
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
        object = this.country;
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
        object = this.resourceInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShorttvModel$UGCVideoResourceInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.epTitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.restrictKid;
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.builtIn);
        n9 = (n9 + n8) * 31;
        object = this.streams;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.isSelected);
        return n9 + n10;
    }

    public final boolean isDataNotComplete() {
        boolean bl;
        String string2 = this.ugcVideoId;
        if (string2 != null && (bl = string2.length())) {
            bl = false;
            string2 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public boolean isVideoPlaying() {
        return this.isSelected;
    }

    public final void overrideCoverByFirstImage(ShorttvModel$FirstImage object) {
        if (object != null) {
            int n8;
            Object object2;
            Cover cover = this.cover;
            if (cover != null) {
                object2 = ((ShorttvModel$FirstImage)object).getUrl();
                cover.setUrl((String)object2);
            }
            if ((cover = this.cover) != null) {
                object2 = ((ShorttvModel$FirstImage)object).getThumbnail();
                cover.setThumbnail((String)object2);
            }
            if ((cover = this.cover) != null) {
                n8 = ((ShorttvModel$FirstImage)object).getHeight();
                object2 = n8;
                cover.setHeight((Integer)object2);
            }
            if ((cover = this.cover) != null) {
                n8 = ((ShorttvModel$FirstImage)object).getWidth();
                object2 = n8;
                cover.setWidth((Integer)object2);
            }
            if ((cover = this.cover) != null) {
                object2 = ((ShorttvModel$FirstImage)object).getFormat();
                cover.setFormat((String)object2);
            }
            if ((cover = this.cover) != null) {
                n8 = ((ShorttvModel$FirstImage)object).getSize();
                object2 = n8;
                cover.setSize((Integer)object2);
            }
            if ((cover = this.cover) != null) {
                object2 = ((ShorttvModel$FirstImage)object).getAverageHueDark();
                cover.setAverageHueDark((String)object2);
            }
            if ((cover = this.cover) != null) {
                object2 = ((ShorttvModel$FirstImage)object).getAverageHueLight();
                cover.setAverageHueLight((String)object2);
            }
            if ((cover = this.cover) != null) {
                object = ((ShorttvModel$FirstImage)object).getGif();
                cover.setGifBean((GifBean)object);
            }
        }
    }

    public final void setBelongToCollection(ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection) {
        this.belongToCollection = shorttvModel$UGCVideoCollection;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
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

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setCreator(ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator) {
        this.creator = shorttvModel$UGCVideoCreator;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setDurationMillis(long l8) {
        this.durationMillis = l8;
    }

    public final void setEpTitle(String string2) {
        this.epTitle = string2;
    }

    public final void setGenres(List list2) {
        this.genres = list2;
    }

    public final void setHashTags(List list2) {
        this.hashTags = list2;
    }

    public final void setInteractiveInfo(ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo) {
        this.interactiveInfo = shorttvModel$UGCVideoInteractiveInfo;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPlayListPosition(int n8) {
        this.playListPosition = n8;
    }

    public final void setPlayUrl(String string2) {
        this.playUrl = string2;
    }

    public final void setPublishTime(Long l8) {
        this.publishTime = l8;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setResourceInfo(ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo) {
        this.resourceInfo = shorttvModel$UGCVideoResourceInfo;
    }

    public final void setRestrictKid(int n8) {
        this.restrictKid = n8;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setStreams(List list2) {
        this.streams = list2;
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

    public void setVideoIsPlaying(boolean bl) {
        this.isSelected = bl;
    }

    public final void setWatchNum(String string2) {
        this.watchNum = string2;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.ugcVideoId;
        String string2 = this.title;
        String string3 = this.description;
        List list2 = this.hashTags;
        Cover cover = this.cover;
        String string4 = this.corner;
        Long l8 = this.duration;
        String string5 = this.watchNum;
        String string6 = this.releaseDate;
        Long l9 = this.publishTime;
        String string7 = this.category;
        List list3 = this.genres;
        ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator = this.creator;
        ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo = this.interactiveInfo;
        ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection = this.belongToCollection;
        String string8 = this.ops;
        List list4 = this.country;
        String string9 = this.subjectId;
        ShorttvModel$UGCVideoResourceInfo shorttvModel$UGCVideoResourceInfo = this.resourceInfo;
        String string10 = this.epTitle;
        int n8 = this.restrictKid;
        boolean bl = this.builtIn;
        List list5 = this.streams;
        boolean bl2 = this.isSelected;
        object = new StringBuilder();
        ((StringBuilder)object).append("UGCVideo(ugcVideoId=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", title=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", description=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", hashTags=");
        ((StringBuilder)object).append(list2);
        ((StringBuilder)object).append(", cover=");
        ((StringBuilder)object).append(cover);
        ((StringBuilder)object).append(", corner=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", duration=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", watchNum=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", releaseDate=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", publishTime=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", category=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", genres=");
        ((StringBuilder)object).append(list3);
        ((StringBuilder)object).append(", creator=");
        ((StringBuilder)object).append(shorttvModel$UGCVideoCreator);
        ((StringBuilder)object).append(", interactiveInfo=");
        ((StringBuilder)object).append(shorttvModel$UGCVideoInteractiveInfo);
        ((StringBuilder)object).append(", belongToCollection=");
        object2 = shorttvModel$UGCVideoCollection;
        ((StringBuilder)object).append(shorttvModel$UGCVideoCollection);
        ((StringBuilder)object).append(", ops=");
        object2 = string8;
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", country=");
        object2 = list4;
        ((StringBuilder)object).append(list4);
        ((StringBuilder)object).append(", subjectId=");
        object2 = string9;
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", resourceInfo=");
        object2 = shorttvModel$UGCVideoResourceInfo;
        ((StringBuilder)object).append(shorttvModel$UGCVideoResourceInfo);
        ((StringBuilder)object).append(", epTitle=");
        object2 = string10;
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", restrictKid=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", builtIn=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", streams=");
        object2 = list5;
        ((StringBuilder)object).append(list5);
        ((StringBuilder)object).append(", isSelected=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public String videoCorner() {
        return this.corner;
    }

    public String videoCoverUrl() {
        Object object = this.cover;
        object = object != null ? ((Cover)object).getUrl() : null;
        return object;
    }

    public Long videoDuration() {
        return this.duration;
    }

    public String videoThumbnail() {
        Object object = this.cover;
        object = object != null ? ((Cover)object).getThumbnail() : null;
        return object;
    }

    public String videoTitle() {
        return this.title;
    }

    public String videoUGCId() {
        return this.ugcVideoId;
    }

    public int videoUGCPosition() {
        Object object = this.belongToCollection;
        int n8 = object != null && (object = ((ShorttvModel$UGCVideoCollection)object).getPosition()) != null ? (Integer)object : this.playListPosition;
        return n8;
    }

    public String videoUGCType() {
        return this.category;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        long l8;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.ugcVideoId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.description;
        parcel.writeString((String)((Object)iterator));
        iterator = this.hashTags;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                ShorttvModel$UGCVideoHasTag shorttvModel$UGCVideoHasTag = (ShorttvModel$UGCVideoHasTag)iterator.next();
                shorttvModel$UGCVideoHasTag.writeToParcel(parcel, n8);
            }
        }
        iterator = this.cover;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.corner;
        parcel.writeString((String)((Object)iterator));
        iterator = this.duration;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)((Object)iterator);
            parcel.writeLong(l8);
        }
        iterator = this.watchNum;
        parcel.writeString((String)((Object)iterator));
        iterator = this.releaseDate;
        parcel.writeString((String)((Object)iterator));
        iterator = this.publishTime;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)((Object)iterator);
            parcel.writeLong(l8);
        }
        iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.genres;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.creator;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.interactiveInfo;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.belongToCollection;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ShorttvModel$UGCVideoCollection)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
        iterator = this.country;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.subjectId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.resourceInfo;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.epTitle;
        parcel.writeString((String)((Object)iterator));
        int n11 = this.restrictKid;
        parcel.writeInt(n11);
        n11 = this.builtIn ? 1 : 0;
        parcel.writeInt(n11);
        iterator = this.streams;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                ShorttvModel$StreamInfo shorttvModel$StreamInfo = (ShorttvModel$StreamInfo)iterator.next();
                shorttvModel$StreamInfo.writeToParcel(parcel, n8);
            }
        }
        n8 = this.isSelected ? 1 : 0;
        parcel.writeInt(n8);
    }
}

