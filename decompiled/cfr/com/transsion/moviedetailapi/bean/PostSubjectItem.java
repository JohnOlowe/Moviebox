/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.text.TextUtils;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem$a;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PostSubjectItem
implements Serializable {
    public static final PostSubjectItem$a Companion;
    private Integer blur;
    private boolean builtIn;
    private String content;
    private String createdAt;
    private transient String distanceStr;
    private Group group;
    private Boolean hasLike;
    private CommentBean hotComment;
    private boolean isCache;
    private transient boolean isMore;
    private boolean isRoomCache;
    private boolean isRoomCacheListEnd;
    private boolean isRoomCacheListStart;
    private transient boolean isRoomList;
    private Boolean isSubjectRate;
    private String itemType;
    private Float lat;
    private Link link;
    private Float lon;
    private Media media;
    private transient BiddingNativeManager nonAdDelegate;
    private String ops;
    private String poiName;
    private String postId;
    private transient List roomList;
    private Stat stat;
    private Integer status;
    private Subject subject;
    private Integer subjectRate;
    private String title;
    private String tran_ops;
    private String updatedAt;
    private User user;

    static {
        PostSubjectItem$a postSubjectItem$a;
        Companion = postSubjectItem$a = new PostSubjectItem$a(null);
    }

    public PostSubjectItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, -1, 1, null);
    }

    public PostSubjectItem(String string2, String string3, Group group, Boolean bl, Boolean bl2, Link link, Media media, String string4, Stat stat, Integer n8, Subject subject, Integer n9, String string5, String string6, User user, String string7, String string8, Integer n10, String string9, boolean bl3, Float f9, Float f10, String string10, String string11, boolean bl4, List list2, boolean bl5, BiddingNativeManager biddingNativeManager, boolean bl6, boolean bl7, boolean bl8, boolean bl9, CommentBean commentBean) {
        this.content = string2;
        this.createdAt = string3;
        this.group = group;
        this.hasLike = bl;
        this.isSubjectRate = bl2;
        this.link = link;
        this.media = media;
        this.postId = string4;
        this.stat = stat;
        this.status = n8;
        this.subject = subject;
        this.subjectRate = n9;
        this.title = string5;
        this.updatedAt = string6;
        this.user = user;
        this.ops = string7;
        this.itemType = string8;
        this.blur = n10;
        this.tran_ops = string9;
        this.isCache = bl3;
        this.lon = f9;
        this.lat = f10;
        this.poiName = string10;
        this.distanceStr = string11;
        this.isRoomList = bl4;
        this.roomList = list2;
        this.isMore = bl5;
        this.nonAdDelegate = biddingNativeManager;
        this.builtIn = bl6;
        this.isRoomCacheListStart = bl7;
        this.isRoomCacheListEnd = bl8;
        this.isRoomCache = bl9;
        this.hotComment = commentBean;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PostSubjectItem(String object, String string2, Group object2, Boolean serializable, Boolean bl, Link serializable2, Media serializable3, String object3, Stat object4, Integer serializable4, Subject serializable5, Integer serializable6, String object5, String string3, User object6, String object7, String string4, Integer object8, String object9, boolean bl2, Float f9, Float f10, String object10, String string5, boolean bl3, List list2, boolean bl4, BiddingNativeManager biddingNativeManager, boolean bl5, boolean bl6, boolean bl7, boolean bl8, CommentBean commentBean, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var89_98;
        void var86_92;
        void var76_79;
        void var94_112;
        void var93_108;
        void var92_104;
        CommentBean commentBean2;
        BiddingNativeManager biddingNativeManager2;
        List list3;
        String string6;
        Object object11;
        Float f11;
        Float f12;
        Object string8;
        Object n10;
        String string9;
        Object string10;
        Object user;
        String string11;
        Object string12;
        Serializable n11;
        Serializable subject;
        Serializable n12;
        Object stat;
        Object string13;
        Serializable media;
        Serializable link;
        Boolean bl9;
        Serializable bl10;
        Object group;
        String string14;
        Object string15;
        int n13 = n8;
        int n14 = n8 & 1;
        if (n14 != 0) {
            n14 = 0;
            string15 = null;
        } else {
            string15 = object;
        }
        int n15 = n13 & 2;
        if (n15 != 0) {
            n15 = 0;
            string14 = null;
        } else {
            string14 = string2;
        }
        int n16 = n13 & 4;
        if (n16 != 0) {
            n16 = 0;
            group = null;
        } else {
            group = object2;
        }
        int n17 = n13 & 8;
        if (n17 != 0) {
            n17 = 0;
            bl10 = null;
        } else {
            bl10 = serializable;
        }
        int n18 = n13 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            bl9 = null;
        } else {
            bl9 = bl;
        }
        int n19 = n13 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            link = null;
        } else {
            link = serializable2;
        }
        int n20 = n13 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            media = null;
        } else {
            media = serializable3;
        }
        int n21 = n13 & 0x80;
        if (n21 != 0) {
            n21 = 0;
            string13 = null;
        } else {
            string13 = object3;
        }
        int n22 = n13 & 0x100;
        if (n22 != 0) {
            n22 = 0;
            stat = null;
        } else {
            stat = object4;
        }
        int n23 = n13 & 0x200;
        if (n23 != 0) {
            n23 = 0;
            n12 = null;
        } else {
            n12 = serializable4;
        }
        int n24 = n13 & 0x400;
        if (n24 != 0) {
            n24 = 0;
            subject = null;
        } else {
            subject = serializable5;
        }
        int n25 = n13 & 0x800;
        if (n25 != 0) {
            n25 = 0;
            n11 = null;
        } else {
            n11 = serializable6;
        }
        int n26 = n13 & 0x1000;
        if (n26 != 0) {
            n26 = 0;
            string12 = null;
        } else {
            string12 = object5;
        }
        int n27 = n13 & 0x2000;
        if (n27 != 0) {
            n27 = 0;
            string11 = null;
        } else {
            string11 = string3;
        }
        int n28 = n13 & 0x4000;
        if (n28 != 0) {
            n28 = 0;
            user = null;
        } else {
            user = object6;
        }
        int n29 = n13 & 0x8000;
        if (n29 != 0) {
            n29 = 0;
            string10 = null;
        } else {
            string10 = object7;
        }
        int n30 = n13 & 0x10000;
        if (n30 != 0) {
            n30 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n31 = n13 & 0x20000;
        if (n31 != 0) {
            n31 = 0;
            n10 = null;
        } else {
            n10 = object8;
        }
        int n32 = n13 & 0x40000;
        if (n32 != 0) {
            n32 = 0;
            string8 = null;
        } else {
            string8 = object9;
        }
        int bl11 = n13 & 0x80000;
        boolean bl12 = false;
        if (bl11 != 0) {
            boolean bl13 = false;
        } else {
            boolean bl14 = bl2;
        }
        int n33 = n13 & 0x100000;
        if (n33 != 0) {
            n33 = 0;
            f12 = null;
        } else {
            f12 = f9;
        }
        int n34 = n13 & 0x200000;
        if (n34 != 0) {
            n34 = 0;
            f11 = null;
        } else {
            f11 = f10;
        }
        int n35 = n13 & 0x400000;
        if (n35 != 0) {
            n35 = 0;
            object11 = null;
        } else {
            object11 = object10;
        }
        int n36 = n13 & 0x800000;
        if (n36 != 0) {
            n36 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        int n37 = n13 & 0x1000000;
        if (n37 != 0) {
            boolean bl15 = false;
        } else {
            boolean bl16 = bl3;
        }
        int n38 = n13 & 0x2000000;
        if (n38 != 0) {
            n38 = 0;
            list3 = null;
        } else {
            list3 = list2;
        }
        int n39 = n13 & 0x4000000;
        if (n39 != 0) {
            boolean bl17 = false;
        } else {
            boolean bl18 = bl4;
        }
        int n40 = n13 & 0x8000000;
        if (n40 != 0) {
            n40 = 0;
            biddingNativeManager2 = null;
        } else {
            biddingNativeManager2 = biddingNativeManager;
        }
        int n41 = n13 & 0x10000000;
        if (n41 != 0) {
            boolean bl19 = false;
        } else {
            boolean bl20 = bl5;
        }
        int n42 = n13 & 0x20000000;
        if (n42 != 0) {
            boolean bl21 = false;
        } else {
            boolean bl22 = bl6;
        }
        int n43 = n13 & 0x40000000;
        if (n43 != 0) {
            boolean bl23 = false;
        } else {
            boolean bl24 = bl7;
        }
        int n44 = -1 << -1;
        if ((n13 &= n44) == 0) {
            bl12 = bl8;
        }
        n13 = n9 & 1;
        if (n13 != 0) {
            n13 = 0;
            commentBean2 = null;
        } else {
            commentBean2 = commentBean;
        }
        object = this;
        string2 = string15;
        object2 = string14;
        serializable = group;
        bl = bl10;
        serializable2 = bl9;
        serializable3 = link;
        object3 = media;
        object4 = string13;
        serializable4 = stat;
        serializable5 = n12;
        serializable6 = subject;
        object5 = n11;
        string3 = string12;
        object6 = string11;
        object7 = user;
        string4 = string10;
        object8 = string9;
        object9 = n10;
        f10 = f12;
        object10 = f11;
        string5 = object11;
        bl6 = var92_104;
        bl7 = var93_108;
        bl8 = var94_112;
        this((String)string15, string14, (Group)group, (Boolean)bl10, bl9, (Link)link, (Media)media, (String)string13, (Stat)stat, (Integer)n12, (Subject)subject, (Integer)n11, (String)string12, string11, (User)user, (String)string10, string9, (Integer)n10, (String)string8, (boolean)var76_79, f12, f11, (String)object11, string6, (boolean)var86_92, list3, (boolean)var89_98, biddingNativeManager2, (boolean)var92_104, (boolean)var93_108, (boolean)var94_112, bl12, commentBean2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PostSubjectItem copy$default(PostSubjectItem postSubjectItem, String string2, String string3, Group group, Boolean bl, Boolean bl2, Link link, Media media, String string4, Stat stat, Integer n8, Subject subject, Integer n9, String string5, String string6, User object, String object2, String object3, Integer object4, String object5, boolean bl3, Float object6, Float object7, String object8, String object9, boolean bl4, List object10, boolean bl5, BiddingNativeManager object11, boolean bl6, boolean bl7, boolean bl8, boolean bl9, CommentBean commentBean, int n10, int n11, Object object12) {
        void var65_85;
        CommentBean commentBean2;
        void var35_36;
        void var65_82;
        void var65_79;
        void var65_76;
        void var65_73;
        void var65_70;
        void var34_35;
        PostSubjectItem postSubjectItem2 = postSubjectItem;
        int bl10 = var34_35;
        int n12 = var34_35 & 1;
        String string7 = n12 != 0 ? postSubjectItem.content : string2;
        int n13 = bl10 & 2;
        String string8 = n13 != 0 ? postSubjectItem2.createdAt : string3;
        int n14 = bl10 & 4;
        Group group2 = n14 != 0 ? postSubjectItem2.group : group;
        int n15 = bl10 & 8;
        Boolean bl11 = n15 != 0 ? postSubjectItem2.hasLike : bl;
        int n16 = bl10 & 0x10;
        Boolean bl12 = n16 != 0 ? postSubjectItem2.isSubjectRate : bl2;
        int n17 = bl10 & 0x20;
        Link link2 = n17 != 0 ? postSubjectItem2.link : link;
        int n18 = bl10 & 0x40;
        Media media2 = n18 != 0 ? postSubjectItem2.media : media;
        int n19 = bl10 & 0x80;
        String string9 = n19 != 0 ? postSubjectItem2.postId : string4;
        int n20 = bl10 & 0x100;
        Stat stat2 = n20 != 0 ? postSubjectItem2.stat : stat;
        int n21 = bl10 & 0x200;
        Integer n22 = n21 != 0 ? postSubjectItem2.status : n8;
        int n23 = bl10 & 0x400;
        Subject subject2 = n23 != 0 ? postSubjectItem2.subject : subject;
        int n24 = bl10 & 0x800;
        Integer n25 = n24 != 0 ? postSubjectItem2.subjectRate : n9;
        int n26 = bl10 & 0x1000;
        String string10 = n26 != 0 ? postSubjectItem2.title : string5;
        int n27 = bl10 & 0x2000;
        Object object13 = n27 != 0 ? postSubjectItem2.updatedAt : string6;
        string6 = object13;
        int n28 = bl10 & 0x4000;
        object13 = n28 != 0 ? postSubjectItem2.user : object;
        int n29 = bl10 & 0x8000;
        object = object13;
        object13 = n29 != 0 ? postSubjectItem2.ops : object2;
        n29 = bl10 & 0x10000;
        object2 = object13;
        object13 = n29 != 0 ? postSubjectItem2.itemType : object3;
        n29 = bl10 & 0x20000;
        object3 = object13;
        object13 = n29 != 0 ? postSubjectItem2.blur : object4;
        n29 = bl10 & 0x40000;
        object4 = object13;
        object13 = n29 != 0 ? postSubjectItem2.tran_ops : object5;
        n29 = bl10 & 0x80000;
        object5 = object13;
        if (n29 != 0) {
            boolean bl13 = postSubjectItem2.isCache;
        } else {
            boolean bl14 = bl3;
        }
        n29 = bl10 & 0x100000;
        bl3 = var65_70;
        object13 = n29 != 0 ? postSubjectItem2.lon : object6;
        n29 = bl10 & 0x200000;
        object6 = object13;
        object13 = n29 != 0 ? postSubjectItem2.lat : object7;
        n29 = bl10 & 0x400000;
        object7 = object13;
        object13 = n29 != 0 ? postSubjectItem2.poiName : object8;
        n29 = bl10 & 0x800000;
        object8 = object13;
        object13 = n29 != 0 ? postSubjectItem2.distanceStr : object9;
        n29 = bl10 & 0x1000000;
        object9 = object13;
        if (n29 != 0) {
            boolean bl15 = postSubjectItem2.isRoomList;
        } else {
            boolean bl16 = bl4;
        }
        n29 = bl10 & 0x2000000;
        bl4 = var65_73;
        object13 = n29 != 0 ? postSubjectItem2.roomList : object10;
        n29 = bl10 & 0x4000000;
        object10 = object13;
        if (n29 != 0) {
            boolean bl17 = postSubjectItem2.isMore;
        } else {
            boolean bl18 = bl5;
        }
        n29 = bl10 & 0x8000000;
        bl5 = var65_76;
        object13 = n29 != 0 ? postSubjectItem2.nonAdDelegate : object11;
        n29 = bl10 & 0x10000000;
        object11 = object13;
        if (n29 != 0) {
            boolean bl19 = postSubjectItem2.builtIn;
        } else {
            boolean bl20 = bl6;
        }
        n29 = bl10 & 0x20000000;
        bl6 = var65_79;
        if (n29 != 0) {
            boolean bl21 = postSubjectItem2.isRoomCacheListStart;
        } else {
            boolean bl22 = bl7;
        }
        n29 = bl10 & 0x40000000;
        bl7 = var65_82;
        if (n29 != 0) {
            boolean bl23 = postSubjectItem2.isRoomCacheListEnd;
        } else {
            boolean bl24 = bl8;
        }
        n29 = -1 << -1;
        bl10 = (bl10 &= n29) ? (int)postSubjectItem2.isRoomCache : (int)bl9;
        n29 = var35_36 & 1;
        int bl25 = bl10;
        CommentBean commentBean3 = n29 != 0 ? postSubjectItem2.hotComment : commentBean2;
        string2 = string7;
        string3 = string8;
        group = group2;
        bl = bl11;
        bl2 = bl12;
        link = link2;
        media = media2;
        string4 = string9;
        stat = stat2;
        n8 = n22;
        subject = subject2;
        n9 = n25;
        string5 = string10;
        bl8 = var65_85;
        commentBean2 = commentBean3;
        return postSubjectItem.copy(string7, string8, group2, bl11, bl12, link2, media2, string9, stat2, n22, subject2, n25, string10, string6, (User)object, (String)object2, (String)object3, (Integer)object4, (String)object5, bl3, (Float)object6, (Float)object7, (String)object8, (String)object9, bl4, (List)object10, bl5, (BiddingNativeManager)object11, bl6, bl7, (boolean)var65_85, (boolean)bl25, commentBean3);
    }

    public static /* synthetic */ Integer getCoverHeightWith$default(PostSubjectItem postSubjectItem, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        return postSubjectItem.getCoverHeightWith(n9 != 0);
    }

    public static /* synthetic */ String getCoverUrl$default(PostSubjectItem postSubjectItem, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        return postSubjectItem.getCoverUrl(bl);
    }

    public final String component1() {
        return this.content;
    }

    public final Integer component10() {
        return this.status;
    }

    public final Subject component11() {
        return this.subject;
    }

    public final Integer component12() {
        return this.subjectRate;
    }

    public final String component13() {
        return this.title;
    }

    public final String component14() {
        return this.updatedAt;
    }

    public final User component15() {
        return this.user;
    }

    public final String component16() {
        return this.ops;
    }

    public final String component17() {
        return this.itemType;
    }

    public final Integer component18() {
        return this.blur;
    }

    public final String component19() {
        return this.tran_ops;
    }

    public final String component2() {
        return this.createdAt;
    }

    public final boolean component20() {
        return this.isCache;
    }

    public final Float component21() {
        return this.lon;
    }

    public final Float component22() {
        return this.lat;
    }

    public final String component23() {
        return this.poiName;
    }

    public final String component24() {
        return this.distanceStr;
    }

    public final boolean component25() {
        return this.isRoomList;
    }

    public final List component26() {
        return this.roomList;
    }

    public final boolean component27() {
        return this.isMore;
    }

    public final BiddingNativeManager component28() {
        return this.nonAdDelegate;
    }

    public final boolean component29() {
        return this.builtIn;
    }

    public final Group component3() {
        return this.group;
    }

    public final boolean component30() {
        return this.isRoomCacheListStart;
    }

    public final boolean component31() {
        return this.isRoomCacheListEnd;
    }

    public final boolean component32() {
        return this.isRoomCache;
    }

    public final CommentBean component33() {
        return this.hotComment;
    }

    public final Boolean component4() {
        return this.hasLike;
    }

    public final Boolean component5() {
        return this.isSubjectRate;
    }

    public final Link component6() {
        return this.link;
    }

    public final Media component7() {
        return this.media;
    }

    public final String component8() {
        return this.postId;
    }

    public final Stat component9() {
        return this.stat;
    }

    public final PostSubjectItem copy(String string2, String string3, Group group, Boolean bl, Boolean bl2, Link link, Media media, String string4, Stat stat, Integer n8, Subject subject, Integer n9, String string5, String string6, User user, String string7, String string8, Integer n10, String string9, boolean bl3, Float f9, Float f10, String string10, String string11, boolean bl4, List list2, boolean bl5, BiddingNativeManager biddingNativeManager, boolean bl6, boolean bl7, boolean bl8, boolean bl9, CommentBean commentBean) {
        PostSubjectItem postSubjectItem = new PostSubjectItem(string2, string3, group, bl, bl2, link, media, string4, stat, n8, subject, n9, string5, string6, user, string7, string8, n10, string9, bl3, f9, f10, string10, string11, bl4, list2, bl5, biddingNativeManager, bl6, bl7, bl8, bl9, commentBean);
        return postSubjectItem;
    }

    public boolean equals(Object object) {
        boolean bl;
        boolean bl2;
        Object object2;
        boolean bl3 = true;
        if (this == object) {
            return bl3;
        }
        String string2 = null;
        if (object != null) {
            object2 = object.getClass();
        } else {
            bl2 = false;
            object2 = null;
        }
        bl2 = Intrinsics.c(PostSubjectItem.class, object2);
        if (!bl2) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
        object = (PostSubjectItem)object;
        object2 = this.postId;
        Object object3 = ((PostSubjectItem)object).postId;
        bl2 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        if (object2 != null) {
            object2 = ((Subject)object2).getSubjectId();
        } else {
            bl2 = false;
            object2 = null;
        }
        object3 = ((PostSubjectItem)object).subject;
        object3 = object3 != null ? ((Subject)object3).getSubjectId() : null;
        bl2 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl2) {
            return false;
        }
        object2 = this.group;
        if (object2 != null) {
            object2 = ((Group)object2).getGroupId();
        } else {
            bl2 = false;
            object2 = null;
        }
        object = ((PostSubjectItem)object).group;
        if (object != null) {
            string2 = ((Group)object).getGroupId();
        }
        if (!(bl = TextUtils.equals((CharSequence)object2, string2))) {
            return false;
        }
        return bl3;
    }

    public final Integer getBlur() {
        return this.blur;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getContent() {
        return this.content;
    }

    /*
     * Unable to fully structure code
     */
    public final Integer getCoverHeightWith(boolean var1_1) {
        block15: {
            block11: {
                block14: {
                    block12: {
                        block13: {
                            var2_2 = 0;
                            var3_3 = null;
                            var4_4 = 0;
                            var5_5 = this.media;
                            if (var5_5 == null) break block11;
                            var6_6 = var5_5.getMediaType();
                            var7_7 = "IMAGE";
                            if (var6_6 == null) {
                                var6_6 = var7_7;
                            }
                            if ((var8_8 = var6_6.hashCode()) == (var9_9 = 62628790)) break block12;
                            var9_9 = 69775675;
                            if (var8_8 == var9_9) break block13;
                            var2_2 = 81665115;
                            if (var8_8 == var2_2 && (var2_2 = (int)var6_6.equals(var3_3 = "VIDEO")) != 0) ** GOTO lbl-1000
                            ** GOTO lbl-1000
                        }
                        var10_10 = var6_6.equals(var7_7);
                        if (!var10_10 || (var5_5 = var5_5.getImage()) == null) ** GOTO lbl-1000
                        var6_6 = var5_5;
                        var6_6 = (Collection)var5_5;
                        var10_10 = var6_6.isEmpty();
                        if (var10_10) ** GOTO lbl-1000
                        var4_4 = ((Image)var5_5.get(0)).getHeight();
                        var3_3 = ((Image)var5_5.get(0)).getWidth();
                        break block14;
                    }
                    var3_3 = "AUDIO";
                    var2_2 = var6_6.equals(var3_3);
                    if (var2_2 == 0) lbl-1000:
                    // 4 sources

                    {
                        var3_3 = var4_4;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var3_3 = var5_5.getCover();
                        var4_4 = null;
                        if (var3_3 != null) {
                            var3_3 = var3_3.getHeight();
                        } else {
                            var2_2 = 0;
                            var3_3 = null;
                        }
                        var5_5 = var5_5.getCover();
                        var5_5 = var5_5 != null ? var5_5.getWidth() : null;
                        if (var3_3 != null && (var10_11 = var3_3.intValue()) != 0) {
                            var4_4 = var3_3;
                            var3_3 = var5_5;
                        } else {
                            var3_3 = this.subject;
                            if (var3_3 != null && (var3_3 = var3_3.getCover()) != null) {
                                var3_3 = var3_3.getHeight();
                            } else {
                                var2_2 = 0;
                                var3_3 = null;
                            }
                            var5_5 = this.subject;
                            if (var5_5 != null && (var5_5 = var5_5.getCover()) != null) {
                                var4_4 = var5_5.getWidth();
                            }
                            var11_12 = var4_4;
                            var4_4 = var3_3;
                            var3_3 = var11_12;
                        }
                    }
                }
                var11_12 = var4_4;
                var4_4 = var3_3;
                var3_3 = var11_12;
                break block15;
            }
            var3_3 = var4_4;
        }
        if (var1_1) {
            var4_4 = var3_3;
        }
        return var4_4;
    }

    /*
     * Unable to fully structure code
     */
    public final String getCoverUrl(boolean var1_1) {
        block17: {
            block15: {
                block16: {
                    var2_2 = this.media;
                    var3_3 = "";
                    if (var2_2 == null) ** GOTO lbl-1000
                    var4_4 = var2_2.getMediaType();
                    var5_5 = "IMAGE";
                    if (var4_4 == null) {
                        var4_4 = var5_5;
                    }
                    var6_6 = var4_4.hashCode();
                    var7_7 = 62628790;
                    var8_8 = null;
                    if (var6_6 == var7_7) break block15;
                    var7_7 = 69775675;
                    if (var6_6 == var7_7) break block16;
                    var9_9 = 81665115;
                    if (var6_6 == var9_9 && (var10_11 = var4_4.equals(var5_5 = "VIDEO"))) ** GOTO lbl-1000
                    ** GOTO lbl-1000
                }
                var10_12 = var4_4.equals(var5_5);
                if (!var10_12 || (var2_2 = var2_2.getImage()) == null) ** GOTO lbl-1000
                var4_4 = var2_2;
                var4_4 = (Collection)var2_2;
                var10_12 = var4_4.isEmpty();
                if (var10_12) ** GOTO lbl-1000
                var10_12 = false;
                var4_4 = null;
                var5_5 = ((Image)var2_2.get(0)).getFormat();
                var9_10 = TextUtils.equals((CharSequence)var5_5, var11_13 = "gif");
                if (var9_10) {
                    if ((var2_2 = ((Image)var2_2.get(0)).getGifBean()) != null) {
                        var8_8 = var2_2.getFirstFrameUrl();
                    }
                    var2_2 = var3_3;
                } else {
                    var5_5 = (Image)var2_2.get(0);
                    var8_8 = var5_5.getUrl();
                    var2_2 = ((Image)var2_2.get(0)).getThumbnail();
                }
                break block17;
            }
            var5_5 = "AUDIO";
            var10_11 = var4_4.equals(var5_5);
            if (var10_11) lbl-1000:
            // 2 sources

            {
                if ((var4_4 = var2_2.getCover()) != null) {
                    var4_4 = var4_4.getUrl();
                } else {
                    var10_11 = false;
                    var4_4 = null;
                }
                var2_2 = var2_2.getCover();
                var2_2 = var2_2 != null ? var2_2.getThumbnail() : null;
                var9_9 = (int)TextUtils.isEmpty((CharSequence)var4_4);
                if (var9_9 != 0) {
                    var2_2 = this.subject;
                    var2_2 = var2_2 != null && (var2_2 = var2_2.getCover()) != null ? var2_2.getUrl() : null;
                    var4_4 = this.subject;
                    if (var4_4 != null && (var4_4 = var4_4.getCover()) != null) {
                        var8_8 = var4_4.getThumbnail();
                    }
                    var12_14 = var8_8;
                    var8_8 = var2_2;
                    var2_2 = var12_14;
                } else {
                    var8_8 = var4_4;
                }
            } else lbl-1000:
            // 5 sources

            {
                var2_2 = var3_3;
                var8_8 = var3_3;
            }
        }
        if (var1_1) {
            if (var2_2 != null) {
                var3_3 = var2_2;
            }
        } else if (var8_8 != null) {
            var3_3 = var8_8;
        }
        return var3_3;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDistanceStr() {
        return this.distanceStr;
    }

    public final Group getGroup() {
        return this.group;
    }

    public final Boolean getHasLike() {
        return this.hasLike;
    }

    public final CommentBean getHotComment() {
        return this.hotComment;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Float getLat() {
        return this.lat;
    }

    public final Link getLink() {
        return this.link;
    }

    public final Float getLon() {
        return this.lon;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getRec_ops() {
        String string2 = this.ops;
        boolean bl = TextUtils.isEmpty(string2);
        string2 = bl ? this.tran_ops : this.ops;
        return string2;
    }

    public final List getRoomList() {
        return this.roomList;
    }

    public final Stat getStat() {
        return this.stat;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getSubjectRate() {
        return this.subjectRate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTran_ops() {
        return this.tran_ops;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int n8;
        String string2 = this.postId;
        if (string2 != null) {
            n8 = string2.hashCode();
        } else {
            n8 = 0;
            string2 = null;
        }
        return n8;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isMore() {
        return this.isMore;
    }

    public final boolean isRoomCache() {
        return this.isRoomCache;
    }

    public final boolean isRoomCacheListEnd() {
        return this.isRoomCacheListEnd;
    }

    public final boolean isRoomCacheListStart() {
        return this.isRoomCacheListStart;
    }

    public final boolean isRoomList() {
        return this.isRoomList;
    }

    public final Boolean isSubjectRate() {
        return this.isSubjectRate;
    }

    public final boolean isVideo() {
        Object object = this.media;
        object = object != null ? ((Media)object).getMediaType() : null;
        String string2 = MediaType.VIDEO.getValue();
        return Intrinsics.c(object, string2);
    }

    public final void setBlur(Integer n8) {
        this.blur = n8;
    }

    public final void setBuiltIn(boolean bl) {
        this.builtIn = bl;
    }

    public final void setCache(boolean bl) {
        this.isCache = bl;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setCreatedAt(String string2) {
        this.createdAt = string2;
    }

    public final void setDistanceStr(String string2) {
        this.distanceStr = string2;
    }

    public final void setGroup(Group group) {
        this.group = group;
    }

    public final void setHasLike(Boolean bl) {
        this.hasLike = bl;
    }

    public final void setHotComment(CommentBean commentBean) {
        this.hotComment = commentBean;
    }

    public final void setItemType(String string2) {
        this.itemType = string2;
    }

    public final void setLat(Float f9) {
        this.lat = f9;
    }

    public final void setLink(Link link) {
        this.link = link;
    }

    public final void setLon(Float f9) {
        this.lon = f9;
    }

    public final void setMedia(Media media) {
        this.media = media;
    }

    public final void setMore(boolean bl) {
        this.isMore = bl;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPoiName(String string2) {
        this.poiName = string2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setRoomCache(boolean bl) {
        this.isRoomCache = bl;
    }

    public final void setRoomCacheListEnd(boolean bl) {
        this.isRoomCacheListEnd = bl;
    }

    public final void setRoomCacheListStart(boolean bl) {
        this.isRoomCacheListStart = bl;
    }

    public final void setRoomList(List list2) {
        this.roomList = list2;
    }

    public final void setRoomList(boolean bl) {
        this.isRoomList = bl;
    }

    public final void setStat(Stat stat) {
        this.stat = stat;
    }

    public final void setStatus(Integer n8) {
        this.status = n8;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public final void setSubjectRate(Boolean bl) {
        this.isSubjectRate = bl;
    }

    public final void setSubjectRate(Integer n8) {
        this.subjectRate = n8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setTran_ops(String string2) {
        this.tran_ops = string2;
    }

    public final void setUpdatedAt(String string2) {
        this.updatedAt = string2;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.content;
        String string2 = this.createdAt;
        Group group = this.group;
        Boolean bl = this.hasLike;
        Boolean bl2 = this.isSubjectRate;
        Link link = this.link;
        Media media = this.media;
        String string3 = this.postId;
        Stat stat = this.stat;
        Integer n8 = this.status;
        Subject subject = this.subject;
        Integer n9 = this.subjectRate;
        String string4 = this.title;
        String string5 = this.updatedAt;
        User user = this.user;
        String string6 = this.ops;
        String string7 = this.itemType;
        Integer n10 = this.blur;
        String string8 = this.tran_ops;
        boolean bl3 = this.isCache;
        Float f9 = this.lon;
        Float f10 = this.lat;
        String string9 = this.poiName;
        String string10 = this.distanceStr;
        boolean bl4 = this.isRoomList;
        List list2 = this.roomList;
        boolean bl5 = this.isMore;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        boolean bl6 = this.builtIn;
        boolean bl7 = this.isRoomCacheListStart;
        boolean bl8 = this.isRoomCacheListEnd;
        boolean bl9 = this.isRoomCache;
        CommentBean commentBean = this.hotComment;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("PostSubjectItem(content=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", createdAt=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", group=");
        ((StringBuilder)serializable).append(group);
        ((StringBuilder)serializable).append(", hasLike=");
        ((StringBuilder)serializable).append(bl);
        ((StringBuilder)serializable).append(", isSubjectRate=");
        ((StringBuilder)serializable).append(bl2);
        ((StringBuilder)serializable).append(", link=");
        ((StringBuilder)serializable).append(link);
        ((StringBuilder)serializable).append(", media=");
        ((StringBuilder)serializable).append(media);
        ((StringBuilder)serializable).append(", postId=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", stat=");
        ((StringBuilder)serializable).append(stat);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", subject=");
        ((StringBuilder)serializable).append(subject);
        ((StringBuilder)serializable).append(", subjectRate=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", title=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", updatedAt=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", user=");
        object = user;
        ((StringBuilder)serializable).append(user);
        ((StringBuilder)serializable).append(", ops=");
        object = string6;
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", itemType=");
        object = string7;
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", blur=");
        object = n10;
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", tran_ops=");
        object = string8;
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", isCache=");
        ((StringBuilder)serializable).append(bl3);
        ((StringBuilder)serializable).append(", lon=");
        object = f9;
        ((StringBuilder)serializable).append(f9);
        ((StringBuilder)serializable).append(", lat=");
        object = f10;
        ((StringBuilder)serializable).append(f10);
        ((StringBuilder)serializable).append(", poiName=");
        object = string9;
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", distanceStr=");
        object = string10;
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", isRoomList=");
        ((StringBuilder)serializable).append(bl4);
        ((StringBuilder)serializable).append(", roomList=");
        object = list2;
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", isMore=");
        ((StringBuilder)serializable).append(bl5);
        ((StringBuilder)serializable).append(", nonAdDelegate=");
        object = biddingNativeManager;
        ((StringBuilder)serializable).append(biddingNativeManager);
        ((StringBuilder)serializable).append(", builtIn=");
        ((StringBuilder)serializable).append(bl6);
        ((StringBuilder)serializable).append(", isRoomCacheListStart=");
        ((StringBuilder)serializable).append(bl7);
        ((StringBuilder)serializable).append(", isRoomCacheListEnd=");
        ((StringBuilder)serializable).append(bl8);
        ((StringBuilder)serializable).append(", isRoomCache=");
        ((StringBuilder)serializable).append(bl9);
        ((StringBuilder)serializable).append(", hotComment=");
        object = commentBean;
        ((StringBuilder)serializable).append(commentBean);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

