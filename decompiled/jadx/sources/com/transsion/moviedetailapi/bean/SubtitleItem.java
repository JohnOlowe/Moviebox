package com.transsion.moviedetailapi.bean;

import com.google.gson.annotations.SerializedName;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.web.api.WebConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\b\u0018\u0000 N2\u00020\u0001:\u0001OBu\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010*\u001a\u0004\b.\u0010\u0013\"\u0004\b/\u0010-R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b0\u0010\u0013\"\u0004\b1\u0010-R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010*\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010*\u001a\u0004\b4\u0010\u0013\"\u0004\b5\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u00106\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u00109R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u00106\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u00109R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010?R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010<\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\bB\u0010\u001c\"\u0004\bC\u0010?R$\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010<\u001a\u0004\bD\u0010\u001c\"\u0004\bE\u0010?R$\u0010F\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010*\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010-R\"\u0010I\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bI\u0010K\"\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "Ljava/io/Serializable;", "", "id", "lan", "lanName", "name", "url", "", "size", "delay", "", "season", "episode", "downloads", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Long;", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getLan", "setLan", "getLanName", "setLanName", "getName", "setName", "getUrl", "setUrl", "Ljava/lang/Long;", "getSize", "setSize", "(Ljava/lang/Long;)V", "getDelay", "setDelay", "Ljava/lang/Integer;", "getSeason", "setSeason", "(Ljava/lang/Integer;)V", "getEpisode", "setEpisode", "getDownloads", "setDownloads", "getType", "setType", "fileId", "getFileId", "setFileId", "isOpenSubNewApi", "Z", "()Z", "setOpenSubNewApi", "(Z)V", "Companion", "a", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleItem implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private Long delay;
    private Integer downloads;
    private Integer episode;
    private String fileId;

    /* renamed from: id  reason: collision with root package name */
    private String f1991id;
    private boolean isOpenSubNewApi;
    @SerializedName(alternate = {"shortLanguage"}, value = "lan")
    private String lan;
    @SerializedName(alternate = {"language"}, value = "lanName")
    private String lanName;
    private String name;
    private Integer season;
    private Long size;
    private Integer type;
    private String url;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SubtitleBean b(a aVar, SubtitleItem subtitleItem, String str, String str2, int i11, int i12, int i13, Object obj) {
            String str3;
            String str4;
            int i14;
            int i15;
            if ((i13 & 2) != 0) {
                str3 = "";
            } else {
                str3 = str;
            }
            if ((i13 & 4) != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            if ((i13 & 8) != 0) {
                i14 = 0;
            } else {
                i14 = i11;
            }
            if ((i13 & 16) != 0) {
                i15 = 0;
            } else {
                i15 = i12;
            }
            return aVar.a(subtitleItem, str3, str4, i14, i15);
        }

        public final SubtitleBean a(SubtitleItem subtitleItem, String str, String str2, int i11, int i12) {
            int i13;
            String lanName;
            String str3;
            String str4;
            Intrinsics.h(subtitleItem, WebConstants.FIELD_ITEM);
            Intrinsics.h(str, "postId");
            Integer type = subtitleItem.getType();
            if (type != null) {
                i13 = type.intValue();
            } else {
                String lan = subtitleItem.getLan();
                if (lan == null || lan.length() <= 0 || (lanName = subtitleItem.getLanName()) == null || lanName.length() <= 0) {
                    i13 = 2;
                } else {
                    i13 = 1;
                }
            }
            int i14 = i13;
            String id2 = subtitleItem.getId();
            if (id2 == null && (id2 = subtitleItem.getUrl()) == null) {
                str3 = "";
            } else {
                str3 = id2;
            }
            String url = subtitleItem.getUrl();
            String lan2 = subtitleItem.getLan();
            String lanName2 = subtitleItem.getLanName();
            if (lanName2 == null) {
                str4 = "";
            } else {
                str4 = lanName2;
            }
            return new SubtitleBean(str3, str, url, "", lan2, str4, subtitleItem.getName(), subtitleItem.getSize(), subtitleItem.getDelay(), 0, i14, (String) null, str2, i11, i12, 0, 35328, (DefaultConstructorMarker) null);
        }

        private a() {
        }
    }

    public SubtitleItem(String str, String str2, String str3, String str4, String str5, Long l11, Long l12, Integer num, Integer num2, Integer num3, Integer num4) {
        this.f1991id = str;
        this.lan = str2;
        this.lanName = str3;
        this.name = str4;
        this.url = str5;
        this.size = l11;
        this.delay = l12;
        this.season = num;
        this.episode = num2;
        this.downloads = num3;
        this.type = num4;
    }

    public static /* synthetic */ SubtitleItem copy$default(SubtitleItem subtitleItem, String str, String str2, String str3, String str4, String str5, Long l11, Long l12, Integer num, Integer num2, Integer num3, Integer num4, int i11, Object obj) {
        SubtitleItem subtitleItem2 = subtitleItem;
        int i12 = i11;
        return subtitleItem.copy((i12 & 1) != 0 ? subtitleItem2.f1991id : str, (i12 & 2) != 0 ? subtitleItem2.lan : str2, (i12 & 4) != 0 ? subtitleItem2.lanName : str3, (i12 & 8) != 0 ? subtitleItem2.name : str4, (i12 & 16) != 0 ? subtitleItem2.url : str5, (i12 & 32) != 0 ? subtitleItem2.size : l11, (i12 & 64) != 0 ? subtitleItem2.delay : l12, (i12 & 128) != 0 ? subtitleItem2.season : num, (i12 & 256) != 0 ? subtitleItem2.episode : num2, (i12 & 512) != 0 ? subtitleItem2.downloads : num3, (i12 & 1024) != 0 ? subtitleItem2.type : num4);
    }

    public final String component1() {
        return this.f1991id;
    }

    public final Integer component10() {
        return this.downloads;
    }

    public final Integer component11() {
        return this.type;
    }

    public final String component2() {
        return this.lan;
    }

    public final String component3() {
        return this.lanName;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final Long component6() {
        return this.size;
    }

    public final Long component7() {
        return this.delay;
    }

    public final Integer component8() {
        return this.season;
    }

    public final Integer component9() {
        return this.episode;
    }

    public final SubtitleItem copy(String str, String str2, String str3, String str4, String str5, Long l11, Long l12, Integer num, Integer num2, Integer num3, Integer num4) {
        return new SubtitleItem(str, str2, str3, str4, str5, l11, l12, num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubtitleItem)) {
            return false;
        }
        SubtitleItem subtitleItem = (SubtitleItem) obj;
        if (Intrinsics.c(this.f1991id, subtitleItem.f1991id) && Intrinsics.c(this.lan, subtitleItem.lan) && Intrinsics.c(this.lanName, subtitleItem.lanName) && Intrinsics.c(this.name, subtitleItem.name) && Intrinsics.c(this.url, subtitleItem.url) && Intrinsics.c(this.size, subtitleItem.size) && Intrinsics.c(this.delay, subtitleItem.delay) && Intrinsics.c(this.season, subtitleItem.season) && Intrinsics.c(this.episode, subtitleItem.episode) && Intrinsics.c(this.downloads, subtitleItem.downloads) && Intrinsics.c(this.type, subtitleItem.type)) {
            return true;
        }
        return false;
    }

    public final Long getDelay() {
        return this.delay;
    }

    public final Integer getDownloads() {
        return this.downloads;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final String getId() {
        return this.f1991id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSeason() {
        return this.season;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        String str = this.f1991id;
        int i21 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i22 = i11 * 31;
        String str2 = this.lan;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str3 = this.lanName;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str4 = this.name;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str5 = this.url;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        Long l11 = this.size;
        if (l11 == null) {
            i16 = 0;
        } else {
            i16 = l11.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        Long l12 = this.delay;
        if (l12 == null) {
            i17 = 0;
        } else {
            i17 = l12.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        Integer num = this.season;
        if (num == null) {
            i18 = 0;
        } else {
            i18 = num.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        Integer num2 = this.episode;
        if (num2 == null) {
            i19 = 0;
        } else {
            i19 = num2.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        Integer num3 = this.downloads;
        if (num3 == null) {
            i20 = 0;
        } else {
            i20 = num3.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        Integer num4 = this.type;
        if (num4 != null) {
            i21 = num4.hashCode();
        }
        return i31 + i21;
    }

    public final boolean isOpenSubNewApi() {
        return this.isOpenSubNewApi;
    }

    public final void setDelay(Long l11) {
        this.delay = l11;
    }

    public final void setDownloads(Integer num) {
        this.downloads = num;
    }

    public final void setEpisode(Integer num) {
        this.episode = num;
    }

    public final void setFileId(String str) {
        this.fileId = str;
    }

    public final void setId(String str) {
        this.f1991id = str;
    }

    public final void setLan(String str) {
        this.lan = str;
    }

    public final void setLanName(String str) {
        this.lanName = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOpenSubNewApi(boolean z10) {
        this.isOpenSubNewApi = z10;
    }

    public final void setSeason(Integer num) {
        this.season = num;
    }

    public final void setSize(Long l11) {
        this.size = l11;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.f1991id;
        String str2 = this.lan;
        String str3 = this.lanName;
        String str4 = this.name;
        String str5 = this.url;
        Long l11 = this.size;
        Long l12 = this.delay;
        Integer num = this.season;
        Integer num2 = this.episode;
        Integer num3 = this.downloads;
        Integer num4 = this.type;
        return "SubtitleItem(id=" + str + ", lan=" + str2 + ", lanName=" + str3 + ", name=" + str4 + ", url=" + str5 + ", size=" + l11 + ", delay=" + l12 + ", season=" + num + ", episode=" + num2 + ", downloads=" + num3 + ", type=" + num4 + ")";
    }
}
