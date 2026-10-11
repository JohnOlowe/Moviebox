/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import androidx.compose.foundation.e;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadListBean
implements Serializable {
    private String countryName;
    private Cover cover;
    private String description;
    private Integer durationSeconds;
    private transient int endPosition;
    private String genre;
    private String groupId;
    private List items;
    private transient boolean loadMore;
    private Pager pager;
    private Integer position;
    private String releaseDate;
    private Integer resolution;
    private ShortTVFavInfo shortTVFavInfo;
    private transient int startPosition;
    private String subjectId;
    private String subjectTitle;
    private int subjectType;
    private List tags;
    private String title;
    private Integer totalEpisode;

    public DownloadListBean(List list2, Pager pager, Cover cover, String string2, String string3, String string4, int n8, String string5, Integer n9, Integer n10, Integer n11, String string6, String string7, List list3, ShortTVFavInfo shortTVFavInfo, Integer n12, String string8, String string9, boolean bl, int n13, int n14) {
        this.items = list2;
        this.pager = pager;
        this.cover = cover;
        this.subjectId = string2;
        this.groupId = string3;
        this.title = string4;
        this.subjectType = n8;
        this.subjectTitle = string5;
        this.position = n9;
        this.totalEpisode = n10;
        this.resolution = n11;
        this.description = string6;
        this.genre = string7;
        this.tags = list3;
        this.shortTVFavInfo = shortTVFavInfo;
        this.durationSeconds = n12;
        this.releaseDate = string8;
        this.countryName = string9;
        this.loadMore = bl;
        this.startPosition = n13;
        this.endPosition = n14;
    }

    public /* synthetic */ DownloadListBean(List list2, Pager pager, Cover cover, String string2, String string3, String string4, int n8, String string5, Integer n9, Integer n10, Integer n11, String string6, String string7, List list3, ShortTVFavInfo shortTVFavInfo, Integer n12, String string8, String string9, boolean n13, int n14, int n15, int n16, DefaultConstructorMarker defaultConstructorMarker) {
        int n17 = n16;
        int n18 = n16 & 0x40;
        Integer n19 = 0;
        int n20 = n18 != 0 ? 0 : n8;
        n18 = n17 & 0x400;
        Integer n21 = n18 != 0 ? n19 : n11;
        n18 = n17 & 0x800;
        String string10 = n18 != 0 ? null : string6;
        n18 = n17 & 0x1000;
        String string11 = n18 != 0 ? null : string7;
        n18 = n17 & 0x2000;
        List list4 = n18 != 0 ? null : list3;
        n18 = n17 & 0x4000;
        ShortTVFavInfo shortTVFavInfo2 = n18 != 0 ? null : shortTVFavInfo;
        n18 = 0x8000 & n17;
        Integer n22 = n18 != 0 ? n19 : n12;
        n18 = 0x10000 & n17;
        String string12 = n18 != 0 ? null : string8;
        n18 = 0x20000 & n17;
        String string13 = n18 != 0 ? null : string9;
        n18 = 0x40000 & n17;
        int n23 = n18 != 0 ? (n18 = 1) : n13;
        n18 = 0x80000 & n17;
        int n24 = n18 != 0 ? 0 : n14;
        n18 = 0x100000;
        int n25 = (n17 &= n18) != 0 ? 0 : n15;
        this(list2, pager, cover, string2, string3, string4, n20, string5, n9, n10, n21, string10, string11, list4, shortTVFavInfo2, n22, string12, string13, n23 != 0, n24, n25);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ DownloadListBean copy$default(DownloadListBean downloadListBean, List list2, Pager pager, Cover cover, String string2, String string3, String string4, int n8, String string5, Integer n9, Integer n10, Integer n11, String string6, String string7, List list3, ShortTVFavInfo object, Integer object2, String object3, String object4, boolean bl, int n12, int n13, int n14, Object object5) {
        int n15;
        int n16;
        void var22_23;
        DownloadListBean downloadListBean2 = downloadListBean;
        int n17 = var22_23;
        int n18 = var22_23 & 1;
        List list4 = n18 != 0 ? downloadListBean.items : list2;
        int n19 = n17 & 2;
        Pager pager2 = n19 != 0 ? downloadListBean2.pager : pager;
        int n20 = n17 & 4;
        Cover cover2 = n20 != 0 ? downloadListBean2.cover : cover;
        int n21 = n17 & 8;
        String string8 = n21 != 0 ? downloadListBean2.subjectId : string2;
        int n22 = n17 & 0x10;
        String string9 = n22 != 0 ? downloadListBean2.groupId : string3;
        int n23 = n17 & 0x20;
        String string10 = n23 != 0 ? downloadListBean2.title : string4;
        int n24 = n17 & 0x40;
        n24 = n24 != 0 ? downloadListBean2.subjectType : n8;
        int n25 = n17 & 0x80;
        String string11 = n25 != 0 ? downloadListBean2.subjectTitle : string5;
        int n26 = n17 & 0x100;
        Integer n27 = n26 != 0 ? downloadListBean2.position : n9;
        int n28 = n17 & 0x200;
        Integer n29 = n28 != 0 ? downloadListBean2.totalEpisode : n10;
        int n30 = n17 & 0x400;
        Integer n31 = n30 != 0 ? downloadListBean2.resolution : n11;
        int n32 = n17 & 0x800;
        String string12 = n32 != 0 ? downloadListBean2.description : string6;
        int n33 = n17 & 0x1000;
        String string13 = n33 != 0 ? downloadListBean2.genre : string7;
        int n34 = n17 & 0x2000;
        Object object6 = n34 != 0 ? downloadListBean2.tags : list3;
        list3 = object6;
        n34 = n17 & 0x4000;
        object6 = n34 != 0 ? downloadListBean2.shortTVFavInfo : object;
        int n35 = n17 & 0x8000;
        object = object6;
        object6 = n35 != 0 ? downloadListBean2.durationSeconds : object2;
        n35 = n17 & 0x10000;
        object2 = object6;
        object6 = n35 != 0 ? downloadListBean2.releaseDate : object3;
        n35 = n17 & 0x20000;
        object3 = object6;
        object6 = n35 != 0 ? downloadListBean2.countryName : object4;
        n35 = n17 & 0x40000;
        object4 = object6;
        n34 = n35 != 0 ? (int)(downloadListBean2.loadMore ? 1 : 0) : (int)(bl ? 1 : 0);
        n35 = n17 & 0x80000;
        int n36 = n34;
        n34 = n35 != 0 ? downloadListBean2.startPosition : n16;
        n35 = 0x100000;
        n17 = (n17 &= n35) != 0 ? downloadListBean2.endPosition : n15;
        list2 = list4;
        pager = pager2;
        cover = cover2;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        n8 = n24;
        string5 = string11;
        n9 = n27;
        n10 = n29;
        n11 = n31;
        string6 = string12;
        string7 = string13;
        n16 = n34;
        n15 = n17;
        return downloadListBean.copy(list4, pager2, cover2, string8, string9, string10, n24, string11, n27, n29, n31, string12, string13, list3, (ShortTVFavInfo)object, (Integer)object2, (String)object3, (String)object4, n36 != 0, n34, n17);
    }

    public final List component1() {
        return this.items;
    }

    public final Integer component10() {
        return this.totalEpisode;
    }

    public final Integer component11() {
        return this.resolution;
    }

    public final String component12() {
        return this.description;
    }

    public final String component13() {
        return this.genre;
    }

    public final List component14() {
        return this.tags;
    }

    public final ShortTVFavInfo component15() {
        return this.shortTVFavInfo;
    }

    public final Integer component16() {
        return this.durationSeconds;
    }

    public final String component17() {
        return this.releaseDate;
    }

    public final String component18() {
        return this.countryName;
    }

    public final boolean component19() {
        return this.loadMore;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final int component20() {
        return this.startPosition;
    }

    public final int component21() {
        return this.endPosition;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.groupId;
    }

    public final String component6() {
        return this.title;
    }

    public final int component7() {
        return this.subjectType;
    }

    public final String component8() {
        return this.subjectTitle;
    }

    public final Integer component9() {
        return this.position;
    }

    public final DownloadListBean copy(List list2, Pager pager, Cover cover, String string2, String string3, String string4, int n8, String string5, Integer n9, Integer n10, Integer n11, String string6, String string7, List list3, ShortTVFavInfo shortTVFavInfo, Integer n12, String string8, String string9, boolean bl, int n13, int n14) {
        DownloadListBean downloadListBean = new DownloadListBean(list2, pager, cover, string2, string3, string4, n8, string5, n9, n10, n11, string6, string7, list3, shortTVFavInfo, n12, string8, string9, bl, n13, n14);
        return downloadListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DownloadListBean;
        if (n8 == 0) {
            return false;
        }
        object = (DownloadListBean)object;
        Object object2 = this.items;
        Object object3 = ((DownloadListBean)object).items;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.pager;
        object3 = ((DownloadListBean)object).pager;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((DownloadListBean)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.subjectId;
        object3 = ((DownloadListBean)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.groupId;
        object3 = ((DownloadListBean)object).groupId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((DownloadListBean)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.subjectType;
        int n9 = ((DownloadListBean)object).subjectType;
        if (n8 != n9) {
            return false;
        }
        object2 = this.subjectTitle;
        object3 = ((DownloadListBean)object).subjectTitle;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.position;
        object3 = ((DownloadListBean)object).position;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.totalEpisode;
        object3 = ((DownloadListBean)object).totalEpisode;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.resolution;
        object3 = ((DownloadListBean)object).resolution;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((DownloadListBean)object).description;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.genre;
        object3 = ((DownloadListBean)object).genre;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.tags;
        object3 = ((DownloadListBean)object).tags;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.shortTVFavInfo;
        object3 = ((DownloadListBean)object).shortTVFavInfo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.durationSeconds;
        object3 = ((DownloadListBean)object).durationSeconds;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((DownloadListBean)object).releaseDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.countryName;
        object3 = ((DownloadListBean)object).countryName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.loadMore ? 1 : 0;
        n9 = ((DownloadListBean)object).loadMore ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.startPosition;
        n9 = ((DownloadListBean)object).startPosition;
        if (n8 != n9) {
            return false;
        }
        n8 = this.endPosition;
        int n10 = ((DownloadListBean)object).endPosition;
        if (n8 != n10) {
            return false;
        }
        return bl;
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

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final int getEndPosition() {
        return this.endPosition;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final List getItems() {
        return this.items;
    }

    public final boolean getLoadMore() {
        return this.loadMore;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final ShortTVFavInfo getShortTVFavInfo() {
        return this.shortTVFavInfo;
    }

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectTitle() {
        return this.subjectTitle;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final List getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTotalEpisode() {
        return this.totalEpisode;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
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
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groupId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        n8 = this.subjectType;
        n9 = (n9 + n8) * 31;
        object = this.subjectTitle;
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
        object = this.totalEpisode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolution;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.genre;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tags;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.shortTVFavInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ShortTVFavInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationSeconds;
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
        object = this.countryName;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.loadMore);
        n9 = (n9 + n10) * 31;
        n10 = this.startPosition;
        n9 = (n9 + n10) * 31;
        n10 = this.endPosition;
        return n9 + n10;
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

    public final void setDurationSeconds(Integer n8) {
        this.durationSeconds = n8;
    }

    public final void setEndPosition(int n8) {
        this.endPosition = n8;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setLoadMore(boolean bl) {
        this.loadMore = bl;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setPosition(Integer n8) {
        this.position = n8;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setResolution(Integer n8) {
        this.resolution = n8;
    }

    public final void setShortTVFavInfo(ShortTVFavInfo shortTVFavInfo) {
        this.shortTVFavInfo = shortTVFavInfo;
    }

    public final void setStartPosition(int n8) {
        this.startPosition = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectTitle(String string2) {
        this.subjectTitle = string2;
    }

    public final void setSubjectType(int n8) {
        this.subjectType = n8;
    }

    public final void setTags(List list2) {
        this.tags = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTotalEpisode(Integer n8) {
        this.totalEpisode = n8;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.items;
        Pager pager = this.pager;
        Cover cover = this.cover;
        String string2 = this.subjectId;
        String string3 = this.groupId;
        String string4 = this.title;
        int n8 = this.subjectType;
        String string5 = this.subjectTitle;
        Integer n9 = this.position;
        Integer n10 = this.totalEpisode;
        Integer n11 = this.resolution;
        String string6 = this.description;
        String string7 = this.genre;
        List list2 = this.tags;
        ShortTVFavInfo shortTVFavInfo = this.shortTVFavInfo;
        Integer n12 = this.durationSeconds;
        String string8 = this.releaseDate;
        String string9 = this.countryName;
        boolean bl = this.loadMore;
        int n13 = this.startPosition;
        int n14 = this.endPosition;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("DownloadListBean(items=");
        ((StringBuilder)serializable).append(object);
        ((StringBuilder)serializable).append(", pager=");
        ((StringBuilder)serializable).append(pager);
        ((StringBuilder)serializable).append(", cover=");
        ((StringBuilder)serializable).append(cover);
        ((StringBuilder)serializable).append(", subjectId=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", groupId=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", title=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", subjectType=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", subjectTitle=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", position=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", totalEpisode=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", resolution=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", description=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", genre=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", tags=");
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", shortTVFavInfo=");
        object = shortTVFavInfo;
        ((StringBuilder)serializable).append(shortTVFavInfo);
        ((StringBuilder)serializable).append(", durationSeconds=");
        object = n12;
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", releaseDate=");
        object = string8;
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", countryName=");
        object = string9;
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", loadMore=");
        ((StringBuilder)serializable).append(bl);
        ((StringBuilder)serializable).append(", startPosition=");
        ((StringBuilder)serializable).append(n13);
        ((StringBuilder)serializable).append(", endPosition=");
        ((StringBuilder)serializable).append(n14);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

