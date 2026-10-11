/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import ak.l;
import android.content.Context;
import android.content.res.Resources;
import com.transsion.baseui.R$plurals;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lj.i1;

public class UGCVideo
implements Serializable,
i1 {
    private UGCVideoBelongToCollection belongToCollection;
    private transient boolean builtIn;
    private UGCVideoCategory cateLev1;
    private UGCVideoCategory cateLev2;
    private UGCVideoCategory cateLev3;
    private UGCVideoCategory cateLev4;
    private String category;
    private String corner;
    private List country;
    private Cover cover;
    private Cover coverVertical;
    private UGCVideoCreator creator;
    private UGCVideoDescImage descImage;
    private String description;
    private Integer downloadStyle;
    private Long duration;
    private String epTitle;
    private List hashTags;
    private UGCVideoInteractiveInfo interactiveInfo;
    private transient boolean isSelected;
    private String ops;
    private transient int playListPosition;
    private Long publishTime;
    private String releaseDate;
    private int restrictKid;
    private List searchWord;
    private String subjectId;
    private String title;
    private String ugcVideoId;
    private String videoStyle;
    private String watchNum;

    public UGCVideo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, -1 >>> 3, null);
    }

    public UGCVideo(String string2, String string3, String string4, List list2, Cover cover, Cover cover2, String string5, Long l8, String string6, String string7, Long l9, String string8, UGCVideoCreator uGCVideoCreator, UGCVideoInteractiveInfo uGCVideoInteractiveInfo, UGCVideoBelongToCollection uGCVideoBelongToCollection, String string9, String string10, List list3, UGCVideoDescImage uGCVideoDescImage, String string11, String string12, List list4, Integer n8, int n9, boolean bl, UGCVideoCategory uGCVideoCategory, UGCVideoCategory uGCVideoCategory2, UGCVideoCategory uGCVideoCategory3, UGCVideoCategory uGCVideoCategory4) {
        this.ugcVideoId = string2;
        this.title = string3;
        this.description = string4;
        this.hashTags = list2;
        this.cover = cover;
        this.coverVertical = cover2;
        this.corner = string5;
        this.duration = l8;
        this.watchNum = string6;
        this.releaseDate = string7;
        this.publishTime = l9;
        this.category = string8;
        this.creator = uGCVideoCreator;
        this.interactiveInfo = uGCVideoInteractiveInfo;
        this.belongToCollection = uGCVideoBelongToCollection;
        this.ops = string9;
        this.subjectId = string10;
        this.country = list3;
        this.descImage = uGCVideoDescImage;
        this.epTitle = string11;
        this.videoStyle = string12;
        this.searchWord = list4;
        this.downloadStyle = n8;
        this.restrictKid = n9;
        this.builtIn = bl;
        this.cateLev1 = uGCVideoCategory;
        this.cateLev2 = uGCVideoCategory2;
        this.cateLev3 = uGCVideoCategory3;
        this.cateLev4 = uGCVideoCategory4;
        this.playListPosition = -1;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UGCVideo(String object, String string2, String string3, List object2, Cover object3, Cover cover, String object4, Long object5, String object6, String string4, Long object7, String object8, UGCVideoCreator object9, UGCVideoInteractiveInfo serializable, UGCVideoBelongToCollection serializable2, String object10, String string5, List object11, UGCVideoDescImage object12, String object13, String string6, List object14, Integer object15, int n8, boolean bl, UGCVideoCategory uGCVideoCategory, UGCVideoCategory uGCVideoCategory2, UGCVideoCategory uGCVideoCategory3, UGCVideoCategory uGCVideoCategory4, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        UGCVideoCategory uGCVideoCategory5;
        UGCVideoCategory uGCVideoCategory6;
        UGCVideoCategory uGCVideoCategory7;
        UGCVideoCategory uGCVideoCategory8;
        UGCVideoCategory uGCVideoCategory9;
        UGCVideoCategory uGCVideoCategory10;
        UGCVideoCategory uGCVideoCategory11;
        Object object16;
        Object object17;
        String string7;
        Object object18;
        Object object19;
        Object object20;
        String string8;
        Object object21;
        Serializable serializable3;
        Serializable serializable4;
        Object object22;
        Object object23;
        String string9;
        Object object24;
        Object object25;
        Cover cover2;
        Object object26;
        Object object27;
        String string10;
        String string11;
        Object object28;
        void var30_31;
        int n10 = var30_31;
        int n11 = var30_31 & 1;
        if (n11 != 0) {
            n11 = 0;
            object28 = null;
        } else {
            object28 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string11 = null;
        } else {
            string11 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = string3;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            object27 = null;
        } else {
            object27 = object2;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            object26 = null;
        } else {
            object26 = object3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            cover2 = null;
        } else {
            cover2 = cover;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            object25 = null;
        } else {
            object25 = object4;
        }
        int n18 = n10 & 0x80;
        long l8 = 0L;
        Object object29 = n18 != 0 ? Long.valueOf(l8) : object5;
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            object24 = null;
        } else {
            object24 = object6;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n21 = n10 & 0x400;
        Object object30 = n21 != 0 ? Long.valueOf(l8) : object7;
        int n22 = n10 & 0x800;
        if (n22 != 0) {
            n22 = 0;
            object23 = null;
        } else {
            object23 = object8;
        }
        n21 = n10 & 0x1000;
        if (n21 != 0) {
            n21 = 0;
            object22 = null;
        } else {
            object22 = object9;
        }
        int n23 = n10 & 0x2000;
        if (n23 != 0) {
            n23 = 0;
            serializable4 = null;
        } else {
            serializable4 = serializable;
        }
        int n24 = n10 & 0x4000;
        if (n24 != 0) {
            n24 = 0;
            serializable3 = null;
        } else {
            serializable3 = serializable2;
        }
        int n25 = n10 & 0x8000;
        if (n25 != 0) {
            n25 = 0;
            object21 = null;
        } else {
            object21 = object10;
        }
        int n26 = n10 & 0x10000;
        if (n26 != 0) {
            n26 = 0;
            string8 = null;
        } else {
            string8 = string5;
        }
        int n27 = n10 & 0x20000;
        if (n27 != 0) {
            n27 = 0;
            object20 = null;
        } else {
            object20 = object11;
        }
        int n28 = n10 & 0x40000;
        if (n28 != 0) {
            n28 = 0;
            object19 = null;
        } else {
            object19 = object12;
        }
        int n29 = n10 & 0x80000;
        if (n29 != 0) {
            n29 = 0;
            object18 = null;
        } else {
            object18 = object13;
        }
        int n30 = n10 & 0x100000;
        if (n30 != 0) {
            n30 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        int n31 = n10 & 0x200000;
        if (n31 != 0) {
            n31 = 0;
            object17 = null;
        } else {
            object17 = object14;
        }
        int n32 = n10 & 0x400000;
        if (n32 != 0) {
            n32 = 0;
            object16 = null;
        } else {
            object16 = object15;
        }
        int n33 = n10 & 0x800000;
        boolean bl2 = false;
        n33 = n33 != 0 ? 0 : n8;
        int n34 = n10 & 0x1000000;
        if (n34 == 0) {
            bl2 = bl;
        }
        n34 = n10 & 0x2000000;
        if (n34 != 0) {
            n34 = 0;
            uGCVideoCategory11 = null;
        } else {
            void var26_27;
            uGCVideoCategory11 = var26_27;
        }
        int n35 = n10 & 0x4000000;
        if (n35 != 0) {
            n35 = 0;
            uGCVideoCategory10 = null;
        } else {
            uGCVideoCategory10 = uGCVideoCategory9;
        }
        int n36 = n10 & 0x8000000;
        if (n36 != 0) {
            n36 = 0;
            uGCVideoCategory8 = null;
        } else {
            uGCVideoCategory8 = uGCVideoCategory7;
        }
        int n37 = 0x10000000;
        if ((n10 &= n37) != 0) {
            n10 = 0;
            uGCVideoCategory6 = null;
        } else {
            uGCVideoCategory6 = uGCVideoCategory5;
        }
        object = this;
        string2 = object28;
        string3 = string11;
        object2 = string10;
        object3 = object27;
        cover = object26;
        object4 = cover2;
        object5 = object25;
        object6 = object29;
        string4 = object24;
        object7 = string9;
        object8 = object30;
        object9 = object23;
        serializable = object22;
        serializable2 = serializable4;
        object10 = serializable3;
        string5 = object21;
        object11 = string8;
        object12 = object20;
        object13 = object19;
        string6 = object18;
        object14 = string7;
        object15 = object17;
        int n38 = n33;
        uGCVideoCategory9 = uGCVideoCategory11;
        uGCVideoCategory7 = uGCVideoCategory10;
        uGCVideoCategory5 = uGCVideoCategory8;
        this((String)object28, string11, string10, (List)object27, (Cover)object26, cover2, (String)object25, (Long)object29, (String)object24, string9, (Long)object30, (String)object23, (UGCVideoCreator)object22, (UGCVideoInteractiveInfo)serializable4, (UGCVideoBelongToCollection)serializable3, (String)object21, string8, (List)object20, (UGCVideoDescImage)object19, (String)object18, string7, (List)object17, (Integer)object16, n33, bl2, uGCVideoCategory11, uGCVideoCategory10, uGCVideoCategory8, uGCVideoCategory6);
    }

    public final UGCVideoBelongToCollection getBelongToCollection() {
        return this.belongToCollection;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final UGCVideoCategory getCateLev1() {
        return this.cateLev1;
    }

    public final UGCVideoCategory getCateLev2() {
        return this.cateLev2;
    }

    public final UGCVideoCategory getCateLev3() {
        return this.cateLev3;
    }

    public final UGCVideoCategory getCateLev4() {
        return this.cateLev4;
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

    public final Cover getCoverVertical() {
        return this.coverVertical;
    }

    public final UGCVideoCreator getCreator() {
        return this.creator;
    }

    public final UGCVideoDescImage getDescImage() {
        return this.descImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getDownloadStyle() {
        return this.downloadStyle;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getEpTitle() {
        return this.epTitle;
    }

    public final List getFilteredHashTags() {
        Object object = this.hashTags;
        if (object != null) {
            boolean bl;
            object = (Iterable)object;
            ArrayList arrayList = new ArrayList();
            object = object.iterator();
            while (bl = object.hasNext()) {
                int n8;
                Object e9 = object.next();
                Object object2 = e9;
                object2 = ((UGCVideoHashTag)e9).getTitle();
                if (object2 == null || (n8 = object2.length()) == 0) continue;
                arrayList.add(e9);
            }
            object = CollectionsKt.U0(arrayList);
        } else {
            object = null;
        }
        return object;
    }

    public final List getHashTags() {
        return this.hashTags;
    }

    public final UGCVideoInteractiveInfo getInteractiveInfo() {
        return this.interactiveInfo;
    }

    public final String getOps() {
        return this.ops;
    }

    public final int getPlayListPosition() {
        return this.playListPosition;
    }

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final int getRestrictKid() {
        return this.restrictKid;
    }

    public final List getSearchWord() {
        return this.searchWord;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String getTimeOrCount(Context object) {
        Object object2 = "context";
        Intrinsics.h(object, (String)object2);
        int n8 = this.isEducation();
        if (n8 != 0 || (n8 = this.isShortTv()) != 0 || (n8 = this.isTV()) != 0) {
            object2 = this.belongToCollection;
            if (object2 != null && (object2 = ((UGCVideoBelongToCollection)object2).getVideoNum()) != null) {
                n8 = (Integer)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            if (n8 > 0) {
                object2 = this.belongToCollection;
                if (object2 != null && (object2 = ((UGCVideoBelongToCollection)object2).getVideoNum()) != null) {
                    n8 = (Integer)object2;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                object = ((Context)object).getResources();
                int n9 = R$plurals.videos_count_text;
                Integer n10 = n8;
                int n11 = 1;
                Object[] objectArray = new Object[n11];
                objectArray[0] = n10;
                object = ((Resources)object).getQuantityString(n9, n8, objectArray);
                Intrinsics.e(object);
                return object;
            }
        }
        if ((object = this.duration) != null) {
            long l8 = (Long)object;
            int n12 = (int)l8;
            object = n12;
            return TimeUtilKt.a((Integer)object);
        } else {
            boolean bl = false;
            object = null;
        }
        return TimeUtilKt.a((Integer)object);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getVideoStyle() {
        return this.videoStyle;
    }

    public final String getWatchNum() {
        return this.watchNum;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isCollection() {
        Object object = this.belongToCollection;
        if (object == null) return 0 != 0;
        if (object == null) return 0 != 0;
        object = ((UGCVideoBelongToCollection)object).getCollectionId();
        if (object == null) return 0 != 0;
        int n8 = object.length();
        if (n8 != 0) return 1 != 0;
        return 0 != 0;
    }

    public final boolean isEducation() {
        String string2 = this.category;
        String string3 = UGCVideoType.EDUCATION.getValue();
        return Intrinsics.c(string2, string3);
    }

    public final boolean isFamilyModeIntercept() {
        int n8;
        int n9 = l.a();
        if (n9 == 0 || (n9 = this.restrictKid) != (n8 = 1)) {
            n8 = 0;
        }
        return n8 != 0;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isShortTv() {
        String string2 = this.category;
        String string3 = UGCVideoType.SHORT_TV.getValue();
        return Intrinsics.c(string2, string3);
    }

    public final boolean isTV() {
        String string2 = this.category;
        String string3 = UGCVideoType.TV.getValue();
        return Intrinsics.c(string2, string3);
    }

    public final boolean isVerticalImmStyle() {
        String string2 = this.videoStyle;
        String string3 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
        return Intrinsics.c(string2, string3);
    }

    public boolean isVideoPlaying() {
        return this.isSelected;
    }

    public final void setBelongToCollection(UGCVideoBelongToCollection uGCVideoBelongToCollection) {
        this.belongToCollection = uGCVideoBelongToCollection;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setCateLev1(UGCVideoCategory uGCVideoCategory) {
        this.cateLev1 = uGCVideoCategory;
    }

    public final void setCateLev2(UGCVideoCategory uGCVideoCategory) {
        this.cateLev2 = uGCVideoCategory;
    }

    public final void setCateLev3(UGCVideoCategory uGCVideoCategory) {
        this.cateLev3 = uGCVideoCategory;
    }

    public final void setCateLev4(UGCVideoCategory uGCVideoCategory) {
        this.cateLev4 = uGCVideoCategory;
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

    public final void setCoverVertical(Cover cover) {
        this.coverVertical = cover;
    }

    public final void setCreator(UGCVideoCreator uGCVideoCreator) {
        this.creator = uGCVideoCreator;
    }

    public final void setDescImage(UGCVideoDescImage uGCVideoDescImage) {
        this.descImage = uGCVideoDescImage;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDownloadStyle(Integer n8) {
        this.downloadStyle = n8;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEpTitle(String string2) {
        this.epTitle = string2;
    }

    public final void setHashTags(List list2) {
        this.hashTags = list2;
    }

    public final void setInteractiveInfo(UGCVideoInteractiveInfo uGCVideoInteractiveInfo) {
        this.interactiveInfo = uGCVideoInteractiveInfo;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPlayListPosition(int n8) {
        this.playListPosition = n8;
    }

    public final void setPublishTime(Long l8) {
        this.publishTime = l8;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setRestrictKid(int n8) {
        this.restrictKid = n8;
    }

    public final void setSearchWord(List list2) {
        this.searchWord = list2;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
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

    public final void setVideoStyle(String string2) {
        this.videoStyle = string2;
    }

    public final void setWatchNum(String string2) {
        this.watchNum = string2;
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

    public String videoEpTitle() {
        return this.epTitle;
    }

    public Void videoResourceId() {
        return null;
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
        Serializable serializable = this.belongToCollection;
        int n8 = serializable != null && (serializable = ((UGCVideoBelongToCollection)serializable).getPosition()) != null ? (Integer)serializable : this.playListPosition;
        return n8;
    }

    public String videoUGCType() {
        return this.category;
    }

    public String videoUGCWatchNum() {
        return this.watchNum;
    }
}

