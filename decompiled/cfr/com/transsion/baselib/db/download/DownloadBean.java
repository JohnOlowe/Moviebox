/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import ak.g;
import ak.i;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.hisavana.common.interfacz.TAdListener;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadException$a;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.player.orplayer.f;
import java.io.File;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import k1.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lj.i1;
import lj.m0;

public class DownloadBean
implements n6.a,
i1 {
    public static final int AUDIO = 1;
    public static final DownloadBean$a Companion;
    public static final int DOWNLOAD_ERROR_MAX_COUNT = 15;
    public static final int INNER = 1;
    public static final int MOVIE = 2;
    public static final int OUTSIDE = 2;
    public static final int PATH_TYPE_ALBUM = 3;
    public static final int PATH_TYPE_BM_INNER = 1;
    public static final int PATH_TYPE_SDCARD = 2;
    public static final int POST = 9;
    public static final int READ = 2;
    public static final int SERVER_AUDIO = 4;
    public static final int SERVER_EDUCATION = 5;
    public static final int SERVER_MOVIE = 1;
    public static final int SERVER_MUSIC = 6;
    public static final int SERVER_SHORT_TV = 7;
    public static final int SERVER_TV = 2;
    public static final int SERVER_VSHOW = 3;
    public static final int SHORT_TV = 8;
    public static final int STATUS_AD_ITEM = 13;
    public static final int STATUS_ALL_EP_BTN = 14;
    public static final int STATUS_COMPLETED = 5;
    public static final int STATUS_COMPLETED_REMOVED = 57;
    public static final int STATUS_DOWNLOADING = 2;
    public static final int STATUS_ERROR = 6;
    public static final int STATUS_HIDE_MORE = 12;
    public static final int STATUS_NONE = 0;
    public static final int STATUS_PATH = 15;
    public static final int STATUS_PAUSED = 4;
    public static final int STATUS_PREPARE_DOWNLOAD = 1;
    public static final int STATUS_REMOVED = 7;
    public static final int STATUS_SERIES = 10;
    public static final int STATUS_TITLE = 11;
    public static final int STATUS_WAIT = 3;
    public static final int TRANSFER_RECEIVED = 3;
    public static final int TV = 3;
    public static final int TYPE_EDUCATION = 5;
    public static final int TYPE_MUSIC = 6;
    public static final int TYPE_STREAM = 7;
    public static final int UNREAD = 1;
    private TAdListener adProvide;
    private f audioListener;
    private int audioStatus;
    private String averageHueLight;
    private int count;
    private String countryName;
    private String cover;
    private long createAt;
    private long currentDownloadSpeed;
    private String currentDubLanCode;
    private String currentDubLanName;
    private long currentOffset;
    private int downloadErrorCount;
    private long downloadHeaderSize;
    private m0 downloadListener;
    private List downloadRanges;
    private Long duration;
    private int ep;
    private String epNameLocal;
    private int epse;
    private int errorCount;
    private DownloadException exception;
    private int fileType;
    private String genre;
    private String groupId;
    private String imdbRate;
    private int index;
    private boolean isAutoPause;
    private boolean isCheck;
    private boolean isClosedTransferFailed;
    private boolean isDownloadingPlay;
    private boolean isFroYouList;
    private boolean isMore;
    private boolean isPlaying;
    private boolean isPreDownload;
    private boolean isQuitDPRestart;
    private int isRead;
    private boolean isSeriesAllCheck;
    private boolean isStartRequested;
    private boolean isStream;
    private boolean isStreamVideoDetail;
    private boolean isTransferFailed;
    private int itemType;
    private String kidId;
    private Long lastAdEndTimeStamp;
    private Long lastAdStartTimeStamp;
    private String lastPageFrom;
    private long lastPlayTimeStamp;
    private long lastProgress;
    private int multiresolution;
    private String name;
    private String ops;
    private String originData;
    private String pageFrom;
    private String path;
    private String playingUrl;
    private int position;
    private String postId;
    private int preErrorCode;
    private int preStatus;
    private volatile long progress;
    private boolean reDownload;
    private long readProgress;
    private String releaseDate;
    private int reportStatus;
    private int requestNewSourceCount;
    private Integer requireMemberType;
    private int resolution;
    private String resourceId;
    private int resourcePosition;
    private int restartDownloadCount;
    private String restrictLevel;
    private String rootPath;
    private int rootPathType;
    private int se;
    private Integer seNum;
    private List seriesList;
    private long sessionTime;
    private Long size;
    private String sizeFormat;
    private String sourceUrl;
    private int status;
    private Integer subjectDurationSeconds;
    private String subjectId;
    private String subjectName;
    private int subjectType;
    private String subtitleIdType;
    private List subtitleList;
    private String subtitleSelectId;
    private int subtitleStarted;
    private String subtitles;
    private int supportRanges;
    private String taskId;
    private String thumbnail;
    private String titleNameLocal;
    private String titleNameReLocal;
    private int totalEpisode;
    private String totalTitleNameLocal;
    private int type;
    private Integer ugcCateLev1Id;
    private Integer ugcCateLev2Id;
    private Integer ugcCateLev3Id;
    private Integer ugcCateLev4Id;
    private String ugcVideoCollectionId;
    private String ugcVideoCollectionName;
    private String ugcVideoEpTitle;
    private String ugcVideoId;
    private boolean ugcVideoIsVertical;
    private String ugcVideoName;
    private String ugcVideoParentTrackId;
    private String ugcVideoParentVideoId;
    private Integer ugcVideoPosition;
    private String ugcVideoTrackId;
    private String ugcVideoType;
    private Long updateTimeStamp;
    private String uploadBy;
    private String url;
    private long urlCreateAt;
    private int videoHeight;
    private int videoWidth;
    private VipInfo vipInfo;
    private TAdditionalListener wrapNativeManager;

    static {
        DownloadBean$a downloadBean$a;
        Companion = downloadBean$a = new DownloadBean$a(null);
    }

    public DownloadBean(String string2, String string3, String string4, String string5, Long l8, String string6, String string7, String string8, Long l9, Long l10, long l11, int n8, int n9, int n10, long l12, long l13, int n11, int n12, int n13, int n14, int n15, int n16, int n17, int n18, int n19, int n20, int n21, String string9, String string10, String string11, String string12, long l14, int n22, int n23, String string13, String string14, long l15, String string15, String string16, long l16, int n24, long l17, String string17, int n25, String string18, String string19, boolean bl, boolean bl2, int n26, String string20, Integer n27, String string21, String string22, String string23, String string24, String string25, String string26, Integer n28, String string27, String string28, Long l18, Long l19, String string29, String string30, String string31, String string32, String string33, Integer n29, String string34, Integer n30, Integer n31, Integer n32, Integer n33, String string35, String string36, String string37, String string38, boolean bl3, String string39, String string40) {
        Serializable serializable;
        Object object = string2;
        Intrinsics.h(string2, "url");
        this.url = string2;
        object = string3;
        this.resourceId = string3;
        object = string4;
        this.name = string4;
        object = string5;
        this.cover = string5;
        object = l8;
        this.size = l8;
        object = string6;
        this.postId = string6;
        object = string7;
        this.sizeFormat = string7;
        object = string8;
        this.path = string8;
        object = l9;
        this.duration = l9;
        object = l10;
        this.updateTimeStamp = l10;
        this.progress = l11;
        int n34 = n8;
        this.supportRanges = n8;
        n34 = n9;
        this.status = n9;
        n34 = n10;
        this.type = n10;
        this.readProgress = l12;
        this.createAt = l13;
        n34 = n11;
        this.isRead = n11;
        n34 = n12;
        this.epse = n12;
        n34 = n13;
        this.ep = n13;
        n34 = n14;
        this.se = n14;
        n34 = n15;
        this.resolution = n15;
        n34 = n16;
        this.resourcePosition = n16;
        n34 = n17;
        this.multiresolution = n17;
        n34 = n18;
        this.videoWidth = n18;
        n34 = n19;
        this.videoHeight = n19;
        n34 = n20;
        this.downloadErrorCount = n20;
        n34 = n21;
        this.subtitleStarted = n21;
        object = string9;
        this.subjectId = string9;
        object = string10;
        this.pageFrom = string10;
        object = string11;
        this.lastPageFrom = string11;
        object = string12;
        this.subjectName = string12;
        this.lastPlayTimeStamp = l14;
        n34 = n22;
        this.fileType = n22;
        n34 = n23;
        this.totalEpisode = n23;
        object = string13;
        this.uploadBy = string13;
        object = string14;
        this.sourceUrl = string14;
        this.urlCreateAt = l15;
        object = string15;
        this.subtitleSelectId = string15;
        object = string16;
        this.taskId = string16;
        this.sessionTime = l16;
        n34 = n24;
        this.reportStatus = n24;
        this.downloadHeaderSize = l17;
        object = string17;
        this.rootPath = string17;
        n34 = n25;
        this.rootPathType = n25;
        object = string18;
        this.thumbnail = string18;
        object = string19;
        this.averageHueLight = string19;
        n34 = bl ? 1 : 0;
        this.isTransferFailed = bl;
        n34 = bl2 ? 1 : 0;
        this.isClosedTransferFailed = bl2;
        n34 = n26;
        this.subjectType = n26;
        object = string20;
        this.genre = string20;
        object = n27;
        this.subjectDurationSeconds = n27;
        object = string21;
        this.currentDubLanName = string21;
        object = string22;
        this.currentDubLanCode = string22;
        object = string23;
        this.ops = string23;
        object = string24;
        this.restrictLevel = string24;
        object = string25;
        this.releaseDate = string25;
        object = string26;
        this.countryName = string26;
        object = n28;
        this.seNum = n28;
        object = string27;
        this.subtitles = string27;
        object = string28;
        this.imdbRate = string28;
        object = l18;
        this.lastAdStartTimeStamp = l18;
        object = l19;
        this.lastAdEndTimeStamp = l19;
        object = string29;
        this.subtitleIdType = string29;
        object = string30;
        this.ugcVideoCollectionId = string30;
        object = string31;
        this.ugcVideoId = string31;
        object = string32;
        this.ugcVideoName = string32;
        object = string33;
        this.ugcVideoCollectionName = string33;
        object = n29;
        this.ugcVideoPosition = n29;
        object = string34;
        this.ugcVideoType = string34;
        object = n30;
        this.ugcCateLev1Id = n30;
        object = n31;
        this.ugcCateLev2Id = n31;
        object = n32;
        this.ugcCateLev3Id = n32;
        object = n33;
        this.ugcCateLev4Id = n33;
        object = string35;
        this.ugcVideoTrackId = string35;
        object = string36;
        this.ugcVideoParentVideoId = string36;
        object = string37;
        this.ugcVideoParentTrackId = string37;
        object = string38;
        this.ugcVideoEpTitle = string38;
        n34 = bl3 ? 1 : 0;
        this.ugcVideoIsVertical = bl3;
        object = string39;
        this.originData = string39;
        object = string40;
        this.kidId = string40;
        object = new CopyOnWriteArrayList();
        this.downloadRanges = object;
        this.groupId = object = "";
        this.subtitleList = serializable = new Serializable();
        this.seriesList = serializable;
        this.preErrorCode = -1;
        serializable = 0;
        this.requireMemberType = serializable;
        this.playingUrl = object;
        this.isSeriesAllCheck = true;
        this.itemType = n34 = this.status;
    }

    public /* synthetic */ DownloadBean(String string2, String string3, String string4, String string5, Long l8, String string6, String string7, String string8, Long l9, Long l10, long l11, int n8, int n9, int n10, long l12, long l13, int n11, int n12, int n13, int n14, int n15, int n16, int n17, int n18, int n19, int n20, int n21, String string9, String string10, String string11, String string12, long l14, int n22, int n23, String string13, String string14, long l15, String string15, String string16, long l16, int n24, long l17, String string17, int n25, String string18, String string19, boolean n26, boolean bl, int n27, String string20, Integer n28, String string21, String string22, String string23, String string24, String string25, String string26, Integer n29, String string27, String string28, Long l18, Long l19, String string29, String string30, String string31, String string32, String string33, Integer n30, String string34, Integer n31, Integer n32, Integer n33, Integer n34, String string35, String string36, String string37, String string38, boolean bl2, String string39, String string40, int n35, int n36, int n37, DefaultConstructorMarker defaultConstructorMarker) {
        String string41;
        Object object;
        String string42;
        boolean bl3;
        String string43;
        long l20;
        Long l21;
        Long l22;
        int n38 = n35;
        int n39 = n36;
        int n40 = n37;
        int n41 = n35 & 0x20;
        String string44 = "";
        String string45 = n41 != 0 ? string44 : string6;
        n41 = n38 & 0x40;
        String string46 = n41 != 0 ? string44 : string7;
        n41 = n38 & 0x80;
        String string47 = n41 != 0 ? string44 : string8;
        n41 = n38 & 0x100;
        long l23 = 0L;
        Long l24 = n41 != 0 ? (l22 = Long.valueOf(l23)) : l9;
        n41 = n38 & 0x200;
        if (n41 != 0) {
            long l25 = System.currentTimeMillis();
            l21 = l22 = Long.valueOf(l25);
        } else {
            l21 = l10;
        }
        n41 = n38 & 0x400;
        long l26 = n41 != 0 ? l23 : l11;
        n41 = n38 & 0x800;
        int n42 = n41 != 0 ? 0 : n8;
        n41 = n38 & 0x1000;
        int n43 = n41 != 0 ? 0 : n9;
        n41 = n38 & 0x2000;
        int n44 = n41 != 0 ? (n41 = 2) : n10;
        n41 = n38 & 0x4000;
        long l27 = n41 != 0 ? l23 : l12;
        n41 = 32768;
        int n45 = n38 & n41;
        long l28 = n45 != 0 ? (l20 = System.currentTimeMillis()) : l13;
        n45 = 65536;
        int n46 = n38 & n45;
        int n47 = 1;
        int n48 = n46 != 0 ? n47 : n11;
        n46 = 131072;
        int n49 = n38 & n46;
        n49 = n49 != 0 ? 0 : n12;
        int n50 = 262144;
        int n51 = n38 & n50;
        n51 = n51 != 0 ? 0 : n13;
        int n52 = 524288;
        int n53 = n38 & n52;
        n53 = n53 != 0 ? 0 : n14;
        int n54 = 0x100000;
        int n55 = n38 & n54;
        n55 = n55 != 0 ? 0 : n15;
        int n56 = n38 & 0x200000;
        n56 = n56 != 0 ? 0 : n16;
        int n57 = n38 & 0x400000;
        n57 = n57 != 0 ? 0 : n17;
        int n58 = n38 & 0x800000;
        n58 = n58 != 0 ? 0 : n18;
        int n59 = n38 & 0x1000000;
        if (n59 != 0) {
            n59 = 0;
            string43 = null;
        } else {
            n59 = n19;
        }
        int n60 = n38 & 0x2000000;
        n60 = n60 != 0 ? 0 : n20;
        int n61 = n38 & 0x4000000;
        n61 = n61 != 0 ? 0 : n21;
        int n62 = n38 & 0x8000000;
        String string48 = n62 != 0 ? string44 : string9;
        int n63 = n38 & 0x10000000;
        String string49 = n63 != 0 ? string44 : string10;
        int n64 = n38 & 0x20000000;
        String string50 = n64 != 0 ? string44 : string11;
        int n65 = n38 & 0x40000000;
        String string51 = n65 != 0 ? string44 : string12;
        int n66 = -1 << -1;
        long l29 = (n38 &= n66) != 0 ? l23 : l14;
        n38 = n39 & 1;
        n38 = n38 != 0 ? n47 : n22;
        int n67 = n39 & 2;
        n67 = n67 != 0 ? n47 : n23;
        int n68 = n39 & 4;
        String string52 = n68 != 0 ? string44 : string13;
        int n69 = n39 & 8;
        String string53 = n69 != 0 ? string44 : string14;
        int n70 = n39 & 0x10;
        long l30 = n70 != 0 ? l23 : l15;
        int n71 = n39 & 0x20;
        String string54 = n71 != 0 ? string44 : string15;
        int n72 = n39 & 0x40;
        String string55 = n72 != 0 ? string44 : string16;
        int n73 = n39 & 0x80;
        long l31 = n73 != 0 ? 0L : l16;
        n73 = n39 & 0x100;
        int n74 = n73 != 0 ? 0 : n24;
        n73 = n39 & 0x200;
        long l32 = n73 != 0 ? 0L : l17;
        n73 = n39 & 0x400;
        String string56 = n73 != 0 ? string44 : string17;
        n73 = n39 & 0x800;
        int n75 = n73 != 0 ? n47 : n25;
        n73 = n39 & 0x1000;
        String string57 = n73 != 0 ? string44 : string18;
        n73 = n39 & 0x2000;
        String string58 = n73 != 0 ? null : string19;
        n73 = n39 & 0x4000;
        int n76 = n73 != 0 ? 0 : n26;
        n73 = n39 & n41;
        if (n73 != 0) {
            bl3 = false;
            string42 = null;
        } else {
            bl3 = bl;
        }
        n73 = n39 & n45;
        int n77 = n73 != 0 ? n47 : n27;
        n73 = n39 & n46;
        String string59 = n73 != 0 ? null : string20;
        n73 = n39 & n50;
        Object object2 = n73 != 0 ? (object = Integer.valueOf(0)) : n28;
        n73 = n39 & n52;
        String string60 = n73 != 0 ? null : string21;
        n73 = n39 & n54;
        String string61 = n73 != 0 ? null : string22;
        n73 = 0x200000 & n39;
        if (n73 == 0) {
            string44 = string23;
        }
        n73 = 0x400000 & n39;
        String string62 = n73 != 0 ? null : string24;
        n73 = 0x800000 & n39;
        String string63 = n73 != 0 ? null : string25;
        n73 = 0x1000000 & n39;
        Object object3 = n73 != 0 ? null : string26;
        n73 = 0x2000000 & n39;
        Object object4 = n73 != 0 ? (object = Integer.valueOf(0)) : n29;
        n73 = 0x4000000 & n39;
        String string64 = n73 != 0 ? null : string27;
        n73 = 0x8000000 & n39;
        Object object5 = n73 != 0 ? null : string28;
        n73 = 0x10000000 & n39;
        Long l33 = n73 != 0 ? null : l18;
        n73 = 0x20000000 & n39;
        Object object6 = n73 != 0 ? null : l19;
        n73 = 0x40000000 & n39;
        String string65 = n73 != 0 ? null : string29;
        n73 = -1 << -1;
        if ((n39 &= n73) != 0) {
            n39 = 0;
            string41 = null;
        } else {
            string41 = string30;
        }
        n73 = n40 & 1;
        String string66 = n73 != 0 ? null : string31;
        n73 = n40 & 2;
        String string67 = n73 != 0 ? null : string32;
        n73 = n40 & 4;
        String string68 = n73 != 0 ? null : string33;
        n73 = n40 & 8;
        Integer n78 = n73 != 0 ? null : n30;
        n73 = n40 & 0x10;
        String string69 = n73 != 0 ? null : string34;
        n73 = n40 & 0x20;
        Integer n79 = n73 != 0 ? null : n31;
        n73 = n40 & 0x40;
        Integer n80 = n73 != 0 ? null : n32;
        n73 = n40 & 0x80;
        Integer n81 = n73 != 0 ? null : n33;
        n73 = n40 & 0x100;
        Integer n82 = n73 != 0 ? null : n34;
        n73 = n40 & 0x200;
        String string70 = n73 != 0 ? null : string35;
        n73 = n40 & 0x400;
        String string71 = n73 != 0 ? null : string36;
        n73 = n40 & 0x800;
        String string72 = n73 != 0 ? null : string37;
        n73 = n40 & 0x1000;
        String string73 = n73 != 0 ? null : string38;
        n73 = n40 & 0x2000;
        boolean bl4 = n73 != 0 ? false : bl2;
        n73 = n40 & 0x4000;
        String string74 = n73 != 0 ? null : string39;
        String string75 = (n40 &= n41) != 0 ? null : string40;
        object = this;
        n50 = n51;
        n51 = n53;
        n52 = n55;
        n53 = n56;
        n54 = n57;
        n55 = n58;
        n56 = n59;
        n57 = n60;
        n58 = n61;
        string43 = string48;
        string48 = string51;
        n65 = n38;
        n66 = n67;
        String string76 = string56;
        string56 = string57;
        int n83 = n76;
        n76 = n77;
        string42 = string59;
        Integer n84 = object2;
        string59 = string60;
        object2 = string61;
        string60 = string44;
        string61 = string62;
        string62 = string63;
        string63 = object3;
        object3 = object4;
        object4 = string64;
        string64 = object5;
        object5 = l33;
        l33 = object6;
        object6 = string65;
        string65 = string41;
        this(string2, string3, string4, string5, l8, string45, string46, string47, l24, l21, l26, n42, n43, n44, l27, l28, n48, n49, n50, n51, n52, n53, n54, n55, n59, n60, n61, string43, string49, string50, string51, l29, n38, n67, string52, string53, l30, string54, string55, l31, n74, l32, string76, n75, string57, string58, n83 != 0, bl3, n77, string42, n84, string59, (String)object2, string44, string61, string62, string63, (Integer)object3, (String)object4, string64, (Long)object5, l33, (String)object6, string41, string66, string67, string68, n78, string69, n79, n80, n81, n82, string70, string71, string72, string73, bl4, string74, string75);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ String getEpTitleName$default(DownloadBean object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            return ((DownloadBean)object).getEpTitleName(n9 != 0);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEpTitleName");
        throw object;
    }

    public static /* synthetic */ void getPreStatus$annotations() {
    }

    public boolean equals(Object object) {
        Class<?> clazz;
        Object object2;
        boolean bl;
        if (this == object) {
            return true;
        }
        if (object != null && (bl = Intrinsics.c(object2 = this.getClass(), clazz = object.getClass()))) {
            object = (DownloadBean)object;
            object2 = this.resourceId;
            object = ((DownloadBean)object).resourceId;
            return StringsKt.I((String)object2, (String)object, false, 2, null);
        }
        return false;
    }

    public final TAdListener getAdProvide() {
        return this.adProvide;
    }

    public final f getAudioListener() {
        return this.audioListener;
    }

    public final int getAudioStatus() {
        return this.audioStatus;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final boolean getCanPlay() {
        int n8;
        int n9 = this.status;
        n9 = n9 != 0 && n9 != (n8 = 7) ? 1 : 0;
        return n9 != 0;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCover() {
        return this.cover;
    }

    public final long getCreateAt() {
        return this.createAt;
    }

    public final String getCreateAtFormat() {
        String string2 = c0.h(this.createAt);
        Intrinsics.g(string2, "millis2String(...)");
        return string2;
    }

    public final long getCurrentDownloadSpeed() {
        return this.currentDownloadSpeed;
    }

    public final String getCurrentDubLanCode() {
        return this.currentDubLanCode;
    }

    public final String getCurrentDubLanName() {
        return this.currentDubLanName;
    }

    public final long getCurrentOffset() {
        return this.currentOffset;
    }

    public final int getDownloadErrorCount() {
        return this.downloadErrorCount;
    }

    public final long getDownloadHeaderSize() {
        return this.downloadHeaderSize;
    }

    public final m0 getDownloadListener() {
        return this.downloadListener;
    }

    public final List getDownloadRanges() {
        return this.downloadRanges;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getEpName() {
        int n8;
        String string2 = this.ugcVideoId;
        String string3 = "";
        if (string2 == null || (n8 = string2.length()) == 0) {
            string2 = this.epNameLocal;
            if (string2 != null && (n8 = string2.length()) > 0) {
                string3 = this.epNameLocal;
                Intrinsics.e(string3);
            } else {
                int n9;
                n8 = this.isSeries() ? 1 : 0;
                if (n8 != 0 && (n8 = this.status) != (n9 = 10)) {
                    n8 = this.ep;
                    if (n8 > 0) {
                        int n10 = this.se;
                        n9 = this.type;
                        Integer n11 = n9;
                        this.epNameLocal = string3 = i.b(n8, n10, n11);
                        Intrinsics.e(string3);
                    } else {
                        n8 = this.epse;
                        boolean bl = this.isVideo();
                        this.epNameLocal = string3 = i.c(n8, bl);
                        Intrinsics.e(string3);
                    }
                }
            }
        }
        return string3;
    }

    public final String getEpTitleName(boolean bl) {
        String string2;
        int n8 = this.subjectType;
        int n9 = 5;
        if (n8 == n9) {
            int n10 = this.ep;
            String string6 = i.d(this.name);
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Lesson ";
            stringBuilder.append(string3);
            stringBuilder.append(n10);
            stringBuilder.append(string6);
            string2 = stringBuilder.toString();
        } else if (bl) {
            string2 = this.getEpName();
            String string4 = i.d(this.name);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string4);
            string2 = stringBuilder.toString();
        } else {
            int n11 = this.ep;
            string2 = i.a(n11);
            String string5 = i.d(this.name);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string5);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public final int getEpse() {
        return this.epse;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final DownloadException getException() {
        return this.exception;
    }

    public final String getFileName() {
        String string2;
        int n8;
        int n9 = this.isSeries();
        CharSequence charSequence = "P";
        CharSequence charSequence2 = "_";
        String string3 = "";
        if ((n9 != 0 || (n9 = this.status) == (n8 = 10)) && (string2 = this.subjectName) != null && (n9 = string2.length()) > 0) {
            string2 = this.subjectName;
            if (string2 == null) {
                string2 = string3;
            }
            if ((n8 = this.resolution) > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)charSequence2);
                stringBuilder.append(n8);
                stringBuilder.append((String)charSequence);
                charSequence = stringBuilder.toString();
            } else {
                charSequence = string3;
            }
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append(string2);
            ((StringBuilder)charSequence2).append((String)charSequence);
            string2 = ((StringBuilder)charSequence2).toString();
        } else {
            n9 = this.resolution;
            if (n9 > 0 && (string2 = this.subjectName) != null && (n9 = string2.length()) > 0) {
                string2 = this.subjectName;
                n8 = this.resolution;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append((String)charSequence2);
                stringBuilder.append(n8);
                stringBuilder.append((String)charSequence);
                string2 = stringBuilder.toString();
            } else {
                string2 = this.name;
                if (string2 == null) {
                    string2 = string3;
                }
            }
        }
        charSequence = this.getEpName();
        int n10 = charSequence.length();
        if (n10 > 0) {
            charSequence = this.getEpName();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append(" ");
            ((StringBuilder)charSequence2).append((String)charSequence);
            string3 = ((StringBuilder)charSequence2).toString();
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(string3);
        return StringsKt.Q(((StringBuilder)charSequence).toString(), " ", "_", false, 4, null);
    }

    public final int getFileType() {
        return this.fileType;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getImdbRate() {
        return this.imdbRate;
    }

    public final int getIndex() {
        return this.index;
    }

    public int getItemType() {
        return this.itemType;
    }

    public final String getKidId() {
        return this.kidId;
    }

    public final Long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final Long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final String getLastPageFrom() {
        return this.lastPageFrom;
    }

    public final long getLastPlayTimeStamp() {
        return this.lastPlayTimeStamp;
    }

    public final long getLastProgress() {
        return this.lastProgress;
    }

    public final int getMultiresolution() {
        return this.multiresolution;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getOriginData() {
        return this.originData;
    }

    public final String getPageFrom() {
        return this.pageFrom;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPlayingUrl() {
        return this.playingUrl;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostIdNotNull() {
        String string2 = this.postId;
        if (string2 == null && (string2 = this.resourceId) == null) {
            int n8 = this.url.hashCode();
            string2 = String.valueOf(n8);
        }
        return string2;
    }

    public final int getPreErrorCode() {
        return this.preErrorCode;
    }

    public final int getPreStatus() {
        return this.preStatus;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final boolean getReDownload() {
        return this.reDownload;
    }

    public final long getReadProgress() {
        return this.readProgress;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final int getReportStatus() {
        return this.reportStatus;
    }

    public final int getRequestNewSourceCount() {
        return this.requestNewSourceCount;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getResourcePosition() {
        return this.resourcePosition;
    }

    public final int getRestartDownloadCount() {
        return this.restartDownloadCount;
    }

    public final String getRestrictLevel() {
        return this.restrictLevel;
    }

    public final String getRootPath() {
        return this.rootPath;
    }

    public final int getRootPathType() {
        return this.rootPathType;
    }

    public final int getSe() {
        return this.se;
    }

    public final Integer getSeNum() {
        return this.seNum;
    }

    public final List getSeriesList() {
        return this.seriesList;
    }

    public final long getSessionTime() {
        return this.sessionTime;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSizeFormat() {
        return this.sizeFormat;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Integer getSubjectDurationSeconds() {
        return this.subjectDurationSeconds;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubjectName() {
        return this.subjectName;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitleIdType() {
        return this.subtitleIdType;
    }

    public final List getSubtitleList() {
        return this.subtitleList;
    }

    public final String getSubtitleResId() {
        String string2;
        boolean bl = this.isUGCVideo();
        String string3 = "_";
        if (bl) {
            string2 = this.ugcVideoId;
            String string4 = this.subtitleIdType;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string3);
            stringBuilder.append(string4);
            string2 = stringBuilder.toString();
        } else {
            string2 = this.subjectId;
            int n8 = this.se;
            int n9 = this.ep;
            int n10 = this.isStream;
            n10 = n10 != 0 ? 2 : 1;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            stringBuilder.append("_en_");
            stringBuilder.append(n10);
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final int getSubtitleStarted() {
        return this.subtitleStarted;
    }

    public final String getSubtitles() {
        return this.subtitles;
    }

    public final int getSupportRanges() {
        return this.supportRanges;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String getTitleName() {
        String string2;
        String string3;
        block7: {
            block8: {
                block10: {
                    block11: {
                        int n8;
                        int n9;
                        block5: {
                            block9: {
                                block6: {
                                    string3 = this.titleNameLocal;
                                    string2 = "";
                                    if (string3 != null && (n9 = string3.length()) > 0) {
                                        string3 = this.titleNameLocal;
                                        if (string3 != null) return string3;
                                        return string2;
                                    }
                                    n9 = this.isUGCVideo() ? 1 : 0;
                                    n8 = 10;
                                    if (n9 == 0) break block5;
                                    n9 = this.status;
                                    if (n9 != n8 || (string3 = this.ugcVideoCollectionName) == null || (n9 = string3.length()) == 0) break block6;
                                    string3 = this.ugcVideoCollectionName;
                                    if (string3 != null) break block7;
                                    break block8;
                                }
                                string3 = this.ugcVideoName;
                                if (string3 == null) break block9;
                                n8 = StringsKt.q0(string3) ? 1 : 0;
                                if (n8 != 0) {
                                    n9 = 0;
                                    string3 = null;
                                }
                                if (string3 != null) break block7;
                            }
                            if ((string3 = this.name) != null) break block7;
                            break block8;
                        }
                        n9 = this.isSeries() ? 1 : 0;
                        if (n9 != 0 || (n9 = this.status) == n8 && (string3 = this.subjectName) != null && (n9 = string3.length()) > 0) break block10;
                        n9 = this.resolution;
                        if (n9 <= 0 || (string3 = this.subjectName) == null || (n9 = string3.length()) <= 0) break block11;
                        n9 = this.resolution;
                        String string4 = this.subjectName;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n9);
                        stringBuilder.append("P ");
                        stringBuilder.append(string4);
                        string3 = stringBuilder.toString();
                        break block7;
                    }
                    string3 = this.name;
                    if (string3 != null) break block7;
                    break block8;
                }
                string3 = this.subjectName;
                if (string3 != null) break block7;
            }
            string3 = string2;
        }
        this.titleNameLocal = string3;
        if (string3 == null) return string2;
        return string3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String getTitleNameAppendResolution() {
        String string2;
        String string3;
        block9: {
            String string4;
            StringBuilder stringBuilder;
            int n8;
            block12: {
                block10: {
                    block13: {
                        int n9;
                        block7: {
                            block11: {
                                block8: {
                                    string3 = this.titleNameReLocal;
                                    string2 = "";
                                    if (string3 != null && (n9 = string3.length()) > 0) {
                                        string3 = this.titleNameReLocal;
                                        if (string3 != null) return string3;
                                        return string2;
                                    }
                                    n9 = this.isUGCVideo() ? 1 : 0;
                                    n8 = 10;
                                    if (n9 == 0) break block7;
                                    n9 = this.status;
                                    if (n9 != n8 || (string3 = this.ugcVideoCollectionName) == null || (n9 = string3.length()) == 0) break block8;
                                    string3 = this.ugcVideoCollectionName;
                                    if (string3 != null) break block9;
                                    break block10;
                                }
                                string3 = this.ugcVideoName;
                                if (string3 == null) break block11;
                                n8 = StringsKt.q0(string3) ? 1 : 0;
                                if (n8 != 0) {
                                    n9 = 0;
                                    string3 = null;
                                }
                                if (string3 != null) break block9;
                            }
                            if ((string3 = this.name) != null) break block9;
                            break block10;
                        }
                        n9 = this.isSeries() ? 1 : 0;
                        if (n9 != 0 || (n9 = this.status) == n8 && (string3 = this.subjectName) != null && (n9 = string3.length()) > 0) break block12;
                        n9 = this.resolution;
                        if (n9 <= 0 || (string3 = this.subjectName) == null || (n9 = string3.length()) <= 0) break block13;
                        n9 = this.resolution;
                        String string5 = this.subjectName;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(n9);
                        stringBuilder2.append("P ");
                        stringBuilder2.append(string5);
                        string3 = stringBuilder2.toString();
                        break block9;
                    }
                    string3 = this.name;
                    if (string3 != null) break block9;
                }
                string3 = string2;
                break block9;
            }
            string3 = this.subjectName;
            if (string3 == null) {
                string3 = string2;
            }
            if ((n8 = this.resolution) > 0) {
                stringBuilder = new StringBuilder();
                String string6 = " ";
                stringBuilder.append(string6);
                stringBuilder.append(n8);
                stringBuilder.append("P");
                string4 = stringBuilder.toString();
            } else {
                string4 = string2;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(string4);
            string3 = stringBuilder.toString();
        }
        this.titleNameReLocal = string3;
        if (string3 == null) return string2;
        return string3;
    }

    public final int getTotalEpisode() {
        return this.totalEpisode;
    }

    public final String getTotalTitleName() {
        int n8;
        String string2 = this.totalTitleNameLocal;
        if (string2 != null && (n8 = string2.length()) > 0) {
            string2 = this.totalTitleNameLocal;
            Intrinsics.e(string2);
        } else {
            string2 = this.getTitleName();
            String string3 = this.getEpName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" ");
            stringBuilder.append(string3);
            this.totalTitleNameLocal = string2 = stringBuilder.toString();
            Intrinsics.e(string2);
        }
        return string2;
    }

    public final int getType() {
        return this.type;
    }

    public final Integer getUgcCateLev1Id() {
        return this.ugcCateLev1Id;
    }

    public final Integer getUgcCateLev2Id() {
        return this.ugcCateLev2Id;
    }

    public final Integer getUgcCateLev3Id() {
        return this.ugcCateLev3Id;
    }

    public final Integer getUgcCateLev4Id() {
        return this.ugcCateLev4Id;
    }

    public final String getUgcVideoCollectionId() {
        return this.ugcVideoCollectionId;
    }

    public final String getUgcVideoCollectionName() {
        return this.ugcVideoCollectionName;
    }

    public final String getUgcVideoEpTitle() {
        return this.ugcVideoEpTitle;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final boolean getUgcVideoIsVertical() {
        return this.ugcVideoIsVertical;
    }

    public final String getUgcVideoName() {
        return this.ugcVideoName;
    }

    public final String getUgcVideoParentTrackId() {
        return this.ugcVideoParentTrackId;
    }

    public final String getUgcVideoParentVideoId() {
        return this.ugcVideoParentVideoId;
    }

    public final Integer getUgcVideoPosition() {
        return this.ugcVideoPosition;
    }

    public final String getUgcVideoTrackId() {
        return this.ugcVideoTrackId;
    }

    public final String getUgcVideoType() {
        return this.ugcVideoType;
    }

    public final Long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getUrlCreateAt() {
        return this.urlCreateAt;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public final TAdditionalListener getWrapNativeManager() {
        return this.wrapNativeManager;
    }

    public int hashCode() {
        int n8;
        String string2 = this.resourceId;
        if (string2 != null) {
            n8 = string2.hashCode();
        } else {
            n8 = 0;
            string2 = null;
        }
        return n8;
    }

    public final boolean is4xxError() {
        int n8;
        DownloadException downloadException = this.exception;
        boolean bl = false;
        if (downloadException != null) {
            n8 = downloadException.getResponseCode();
        } else {
            n8 = 0;
            downloadException = null;
        }
        int n9 = 400;
        if (n9 <= n8 && n8 < (n9 = 500)) {
            bl = true;
        }
        return bl;
    }

    public final boolean isAllFileExist() {
        int n8;
        block3: {
            n8 = this.status;
            int n9 = 10;
            if (n8 == n9) {
                Iterator iterator = this.seriesList.iterator();
                while (n9 = iterator.hasNext()) {
                    DownloadBean downloadBean = (DownloadBean)iterator.next();
                    n9 = downloadBean.isFileExist();
                    if (!n9) continue;
                    n8 = 1;
                    break block3;
                }
                n8 = 0;
                iterator = null;
            } else {
                n8 = this.isFileExist() ? 1 : 0;
            }
        }
        return n8 != 0;
    }

    public final boolean isAutoPause() {
        return this.isAutoPause;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isCNDError() {
        boolean bl;
        block8: {
            block7: {
                void var5_8;
                int n8;
                Object object = DownloadException.Companion;
                DownloadException downloadException = this.exception;
                bl = false;
                if (downloadException != null) {
                    n8 = downloadException.getCode();
                } else {
                    n8 = 0;
                    downloadException = null;
                }
                boolean n9 = ((DownloadException$a)object).c(n8);
                if (n9) break block7;
                object = this.exception;
                if (object != null) {
                    int n10 = ((DownloadException)object).getResponseCode();
                } else {
                    boolean bl2 = false;
                    object = null;
                }
                n8 = 500;
                if (n8 > var5_8 || var5_8 >= (n8 = 600)) break block8;
            }
            bl = true;
        }
        return bl;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final boolean isClosedTransferFailed() {
        return this.isClosedTransferFailed;
    }

    public final boolean isCompleted() {
        int n8 = this.status;
        int n9 = 5;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isDownloadInSDCard() {
        int n8 = this.rootPathType;
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isDownloading() {
        int n8;
        int n9 = this.status;
        int n10 = 1;
        if (n9 != n10 && n9 != (n8 = 2)) {
            n10 = 0;
        }
        return n10 != 0;
    }

    public final boolean isDownloadingPlay() {
        return this.isDownloadingPlay;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isFileExist() {
        long l8;
        Object object = this.path;
        boolean bl = false;
        Uri uri = null;
        if (object == null) return bl;
        int n8 = object.length();
        if (n8 == 0) return bl;
        object = this.path;
        Intrinsics.e(object);
        boolean bl2 = false;
        String string2 = null;
        String string3 = "content";
        n8 = StringsKt.W((String)object, string3, false, 2, null) ? 1 : 0;
        boolean bl3 = true;
        if (n8 != 0) {
            object = Utils.a();
            uri = Uri.parse(this.path);
            if ((object = a.g((Context)object, uri)) == null) return bl3;
            return ((a)object).e();
        }
        string2 = this.path;
        Intrinsics.e(string2);
        object = new File(string2);
        bl2 = ((File)object).exists();
        if (!bl2) return bl;
        long l9 = ((File)object).length();
        long l10 = l9 - (l8 = 0L);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 <= 0) return bl;
        return bl3;
    }

    public final boolean isFroYouList() {
        return this.isFroYouList;
    }

    public final boolean isInnerRes() {
        int n8 = this.fileType;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public final boolean isInnerSubjectRes() {
        int n8;
        block6: {
            block5: {
                int n9 = this.fileType;
                n8 = 1;
                if (n9 != n8) break block5;
                Object object = this.resourceId;
                if (object != null) {
                    object = StringsKt.x((String)object);
                } else {
                    n9 = 0;
                    object = null;
                }
                if (object != null) break block6;
            }
            n8 = 0;
        }
        return n8 != 0;
    }

    public final boolean isMore() {
        return this.isMore;
    }

    public final boolean isMultiresolution() {
        int n8 = this.multiresolution;
        n8 = n8 > 0 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isMusic() {
        boolean bl;
        String string2 = this.ugcVideoId;
        if (string2 != null && (bl = string2.length())) {
            string2 = this.ugcVideoType;
            String string3 = "Music";
            bl = Intrinsics.c(string2, string3);
        } else {
            bl = this.type;
            boolean bl2 = 6 != 0;
            if (bl == bl2) {
                bl = true;
            } else {
                bl = false;
                string2 = null;
            }
        }
        return bl;
    }

    public final boolean isNoNetError() {
        Object object = this.exception;
        object = object != null ? ((Throwable)object).getMessage() : null;
        return Intrinsics.c(object, "noNetWork");
    }

    public final boolean isOutside() {
        int n8 = this.fileType;
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isPause() {
        int n8 = this.status;
        int n9 = 4;
        n8 = n8 != n9 && n8 != (n9 = 6) && n8 != (n9 = 7) && n8 != (n9 = 3) ? 0 : 1;
        return n8 != 0;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final boolean isPreDownload() {
        return this.isPreDownload;
    }

    public final boolean isQuitDPRestart() {
        return this.isQuitDPRestart;
    }

    public final int isRead() {
        return this.isRead;
    }

    public final boolean isRemoved() {
        int n8 = this.status;
        int n9 = 7;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isSaved() {
        boolean bl;
        block4: {
            long l8;
            long l9;
            long l10;
            StringBuilder stringBuilder;
            char c9;
            String string2;
            int n8;
            String string3;
            block6: {
                block5: {
                    string3 = this.path;
                    bl = false;
                    if (string3 == null || (n8 = string3.length()) == 0) break block4;
                    string3 = this.path;
                    if (string3 == null) break block5;
                    string2 = "/";
                    c9 = '\u0002';
                    stringBuilder = null;
                    if ((string3 = StringsKt.f1(string3, string2, null, c9, null)) != null) break block6;
                }
                string3 = "";
            }
            string2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
            c9 = File.separatorChar;
            stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(c9);
            stringBuilder.append("MovieBox");
            string2 = stringBuilder.toString();
            File file = new File(string2, string3);
            n8 = file.exists() ? 1 : 0;
            if (n8 != 0 && (n8 = (int)((l10 = (l9 = file.length()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > 0) {
                bl = true;
            }
        }
        return bl;
    }

    public final boolean isSeries() {
        int n8 = this.epse;
        int n9 = 1;
        if (n8 <= 0 && (n8 = this.ep) <= 0 && (n8 = this.totalEpisode) <= n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public final boolean isSeriesAllCheck() {
        return this.isSeriesAllCheck;
    }

    public final boolean isSeriesCollection() {
        int n8 = this.status;
        int n9 = 10;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isShorts() {
        int n8 = this.type;
        int n9 = 9;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isShotTV() {
        String string2;
        String string3;
        int n8 = this.subjectType;
        int n9 = 7;
        if (n8 != n9 && !(n8 = Intrinsics.c(string3 = this.ugcVideoType, string2 = "ShortTV"))) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = 1;
        }
        return n8 != 0;
    }

    public final boolean isStartRequested() {
        return this.isStartRequested;
    }

    public final boolean isStream() {
        return this.isStream;
    }

    public final boolean isStreamVideoDetail() {
        return this.isStreamVideoDetail;
    }

    public final boolean isSupportRanges() {
        int n8 = this.supportRanges;
        n8 = n8 == 0 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isTransferFailed() {
        return this.isTransferFailed;
    }

    public final boolean isUGCVideo() {
        boolean bl;
        Object object = this.ugcVideoId;
        if (object != null && (bl = object.length()) || (bl = (boolean)((g)(object = g.a)).b()) && !(bl = this.isInnerRes())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final boolean isUnable() {
        int n8;
        int n9 = this.status;
        n9 = n9 != 0 && n9 != (n8 = 7) ? 1 : 0;
        return n9 != 0;
    }

    public final boolean isVideo() {
        DownloadBean$a downloadBean$a = Companion;
        int n8 = this.type;
        return downloadBean$a.b(n8);
    }

    public boolean isVideoPlaying() {
        return this.isPlaying;
    }

    public final void setAdProvide(TAdListener tAdListener) {
        this.adProvide = tAdListener;
    }

    public final void setAudioListener(f f9) {
        this.audioListener = f9;
    }

    public final void setAudioStatus(int n8) {
        this.audioStatus = n8;
    }

    public final void setAutoPause(boolean bl) {
        this.isAutoPause = bl;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setCheck(boolean bl) {
        this.isCheck = bl;
    }

    public final void setClosedTransferFailed(boolean bl) {
        this.isClosedTransferFailed = bl;
    }

    public final void setCount(int n8) {
        this.count = n8;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCover(String string2) {
        this.cover = string2;
    }

    public final void setCreateAt(long l8) {
        this.createAt = l8;
    }

    public final void setCurrentDownloadSpeed(long l8) {
        this.currentDownloadSpeed = l8;
    }

    public final void setCurrentDubLanCode(String string2) {
        this.currentDubLanCode = string2;
    }

    public final void setCurrentDubLanName(String string2) {
        this.currentDubLanName = string2;
    }

    public final void setCurrentOffset(long l8) {
        this.currentOffset = l8;
    }

    public final void setDownloadErrorCount(int n8) {
        this.downloadErrorCount = n8;
    }

    public final void setDownloadHeaderSize(long l8) {
        this.downloadHeaderSize = l8;
    }

    public final void setDownloadListener(m0 m02) {
        this.downloadListener = m02;
    }

    public final void setDownloadRanges(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.downloadRanges = list2;
    }

    public final void setDownloadingPlay(boolean bl) {
        this.isDownloadingPlay = bl;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setEpse(int n8) {
        this.epse = n8;
    }

    public final void setErrorCount(int n8) {
        this.errorCount = n8;
    }

    public final void setException(DownloadException downloadException) {
        this.exception = downloadException;
    }

    public final void setFileType(int n8) {
        this.fileType = n8;
    }

    public final void setFroYouList(boolean bl) {
        this.isFroYouList = bl;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setGroupId(String string2) {
        this.groupId = string2;
    }

    public final void setImdbRate(String string2) {
        this.imdbRate = string2;
    }

    public final void setIndex(int n8) {
        this.index = n8;
    }

    public void setItemType(int n8) {
        this.itemType = n8;
    }

    public final void setKidId(String string2) {
        this.kidId = string2;
    }

    public final void setLastAdEndTimeStamp(Long l8) {
        this.lastAdEndTimeStamp = l8;
    }

    public final void setLastAdStartTimeStamp(Long l8) {
        this.lastAdStartTimeStamp = l8;
    }

    public final void setLastPageFrom(String string2) {
        this.lastPageFrom = string2;
    }

    public final void setLastPlayTimeStamp(long l8) {
        this.lastPlayTimeStamp = l8;
    }

    public final void setLastProgress(long l8) {
        this.lastProgress = l8;
    }

    public final void setMore(boolean bl) {
        this.isMore = bl;
    }

    public final void setMultiresolution(int n8) {
        this.multiresolution = n8;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setOriginData(String string2) {
        this.originData = string2;
    }

    public final void setPageFrom(String string2) {
        this.pageFrom = string2;
    }

    public final void setPath(String string2) {
        this.path = string2;
    }

    public final void setPlaying(boolean bl) {
        this.isPlaying = bl;
    }

    public final void setPlayingUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.playingUrl = string2;
    }

    public final void setPosition(int n8) {
        this.position = n8;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setPreDownload(boolean bl) {
        this.isPreDownload = bl;
    }

    public final void setPreErrorCode(int n8) {
        this.preErrorCode = n8;
    }

    public final void setPreStatus(int n8) {
        this.preStatus = n8;
    }

    public final void setProgress(long l8) {
        this.progress = l8;
    }

    public final void setQuitDPRestart(boolean bl) {
        this.isQuitDPRestart = bl;
    }

    public final void setReDownload(boolean bl) {
        this.reDownload = bl;
    }

    public final void setRead(int n8) {
        this.isRead = n8;
    }

    public final void setReadProgress(long l8) {
        this.readProgress = l8;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setReportStatus(int n8) {
        this.reportStatus = n8;
    }

    public final void setRequestNewSourceCount(int n8) {
        this.requestNewSourceCount = n8;
    }

    public final void setRequireMemberType(Integer n8) {
        this.requireMemberType = n8;
    }

    public final void setResolution(int n8) {
        this.resolution = n8;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setResourcePosition(int n8) {
        this.resourcePosition = n8;
    }

    public final void setRestartDownloadCount(int n8) {
        this.restartDownloadCount = n8;
    }

    public final void setRestrictLevel(String string2) {
        this.restrictLevel = string2;
    }

    public final void setRootPath(String string2) {
        this.rootPath = string2;
    }

    public final void setRootPathType(int n8) {
        this.rootPathType = n8;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSeNum(Integer n8) {
        this.seNum = n8;
    }

    public final void setSeriesAllCheck(boolean bl) {
        this.isSeriesAllCheck = bl;
    }

    public final void setSeriesList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.seriesList = list2;
    }

    public final void setSessionTime(long l8) {
        this.sessionTime = l8;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setSizeFormat(String string2) {
        this.sizeFormat = string2;
    }

    public final void setSourceUrl(String string2) {
        this.sourceUrl = string2;
    }

    public final void setStartRequested(boolean bl) {
        this.isStartRequested = bl;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setStream(boolean bl) {
        this.isStream = bl;
    }

    public final void setStreamVideoDetail(boolean bl) {
        this.isStreamVideoDetail = bl;
    }

    public final void setSubjectDurationSeconds(Integer n8) {
        this.subjectDurationSeconds = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubjectName(String string2) {
        this.subjectName = string2;
    }

    public final void setSubjectType(int n8) {
        this.subjectType = n8;
    }

    public final void setSubtitleIdType(String string2) {
        this.subtitleIdType = string2;
    }

    public final void setSubtitleList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.subtitleList = list2;
    }

    public final void setSubtitleSelectId(String string2) {
        this.subtitleSelectId = string2;
    }

    public final void setSubtitleStarted(int n8) {
        this.subtitleStarted = n8;
    }

    public final void setSubtitles(String string2) {
        this.subtitles = string2;
    }

    public final void setSupportRanges(int n8) {
        this.supportRanges = n8;
    }

    public final void setSupportRanges(boolean bl) {
        this.supportRanges = (bl ^= true) ? 1 : 0;
    }

    public final void setTaskId(String string2) {
        this.taskId = string2;
    }

    public final void setThumbnail(String string2) {
        this.thumbnail = string2;
    }

    public final void setTotalEpisode(int n8) {
        this.totalEpisode = n8;
    }

    public final void setTransferFailed(boolean bl) {
        this.isTransferFailed = bl;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setUgcCateLev1Id(Integer n8) {
        this.ugcCateLev1Id = n8;
    }

    public final void setUgcCateLev2Id(Integer n8) {
        this.ugcCateLev2Id = n8;
    }

    public final void setUgcCateLev3Id(Integer n8) {
        this.ugcCateLev3Id = n8;
    }

    public final void setUgcCateLev4Id(Integer n8) {
        this.ugcCateLev4Id = n8;
    }

    public final void setUgcVideoCollectionId(String string2) {
        this.ugcVideoCollectionId = string2;
    }

    public final void setUgcVideoCollectionName(String string2) {
        this.ugcVideoCollectionName = string2;
    }

    public final void setUgcVideoEpTitle(String string2) {
        this.ugcVideoEpTitle = string2;
    }

    public final void setUgcVideoId(String string2) {
        this.ugcVideoId = string2;
    }

    public final void setUgcVideoIsVertical(boolean bl) {
        this.ugcVideoIsVertical = bl;
    }

    public final void setUgcVideoName(String string2) {
        this.ugcVideoName = string2;
    }

    public final void setUgcVideoParentTrackId(String string2) {
        this.ugcVideoParentTrackId = string2;
    }

    public final void setUgcVideoParentVideoId(String string2) {
        this.ugcVideoParentVideoId = string2;
    }

    public final void setUgcVideoPosition(Integer n8) {
        this.ugcVideoPosition = n8;
    }

    public final void setUgcVideoTrackId(String string2) {
        this.ugcVideoTrackId = string2;
    }

    public final void setUgcVideoType(String string2) {
        this.ugcVideoType = string2;
    }

    public final void setUpdateTimeStamp(Long l8) {
        this.updateTimeStamp = l8;
    }

    public final void setUploadBy(String string2) {
        this.uploadBy = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public final void setUrlCreateAt(long l8) {
        this.urlCreateAt = l8;
    }

    public final void setVideoHeight(int n8) {
        this.videoHeight = n8;
    }

    public void setVideoIsPlaying(boolean bl) {
        this.isPlaying = bl;
    }

    public final void setVideoWidth(int n8) {
        this.videoWidth = n8;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public final void setWrapNativeManager(TAdditionalListener tAdditionalListener) {
        this.wrapNativeManager = tAdditionalListener;
    }

    public String videoCorner() {
        return null;
    }

    public String videoCoverUrl() {
        return this.cover;
    }

    public Long videoDuration() {
        Long l8 = this.duration;
        if (l8 != null) {
            long l9 = l8;
            long l10 = 1000L;
            l8 = l9 /= l10;
        } else {
            l8 = null;
        }
        return l8;
    }

    public String videoEpTitle() {
        return this.ugcVideoEpTitle;
    }

    public String videoResourceId() {
        return this.resourceId;
    }

    public String videoThumbnail() {
        return this.thumbnail;
    }

    public String videoTitle() {
        return this.getTitleName();
    }

    public String videoUGCId() {
        String string2 = this.ugcVideoId;
        if (string2 == null) {
            string2 = this.resourceId;
        }
        return string2;
    }

    public int videoUGCPosition() {
        Integer n8 = this.ugcVideoPosition;
        int n9 = n8 != null ? n8 : 1;
        return n9;
    }

    public String videoUGCType() {
        return this.ugcVideoType;
    }

    public String videoUGCWatchNum() {
        return null;
    }
}

