package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\u0006J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b#\u0010\u0017\"\u0004\b$\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013¨\u0006A"}, d2 = {"Lcom/transsion/home/tv/bean/StreamItem;", "Landroid/os/Parcelable;", "streamId", "", "channelId", "status", "", "name", "url", "urlType", "streamType", "sort", "createTimeUnix", "updateTimeUnix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getStreamId", "()Ljava/lang/String;", "setStreamId", "(Ljava/lang/String;)V", "getChannelId", "setChannelId", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getName", "setName", "getUrl", "setUrl", "getUrlType", "setUrlType", "getStreamType", "setStreamType", "getSort", "setSort", "getCreateTimeUnix", "setCreateTimeUnix", "getUpdateTimeUnix", "setUpdateTimeUnix", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/home/tv/bean/StreamItem;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StreamItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<StreamItem> CREATOR = new a();
    private String channelId;
    private String createTimeUnix;
    private String name;
    private Integer sort;
    private Integer status;
    private String streamId;
    private Integer streamType;
    private String updateTimeUnix;
    private String url;
    private String urlType;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final StreamItem createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            return new StreamItem(readString, readString2, num, readString3, readString4, readString5, num2, num3, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final StreamItem[] newArray(int i11) {
            return new StreamItem[i11];
        }
    }

    public StreamItem() {
        this((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1023, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ StreamItem copy$default(StreamItem streamItem, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        Integer num4;
        String str10;
        String str11;
        String str12;
        Integer num5;
        Integer num6;
        String str13;
        String str14;
        StreamItem streamItem2 = streamItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = streamItem2.streamId;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = streamItem2.channelId;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            num4 = streamItem2.status;
        } else {
            num4 = num;
        }
        if ((i12 & 8) != 0) {
            str10 = streamItem2.name;
        } else {
            str10 = str3;
        }
        if ((i12 & 16) != 0) {
            str11 = streamItem2.url;
        } else {
            str11 = str4;
        }
        if ((i12 & 32) != 0) {
            str12 = streamItem2.urlType;
        } else {
            str12 = str5;
        }
        if ((i12 & 64) != 0) {
            num5 = streamItem2.streamType;
        } else {
            num5 = num2;
        }
        if ((i12 & 128) != 0) {
            num6 = streamItem2.sort;
        } else {
            num6 = num3;
        }
        if ((i12 & 256) != 0) {
            str13 = streamItem2.createTimeUnix;
        } else {
            str13 = str6;
        }
        if ((i12 & 512) != 0) {
            str14 = streamItem2.updateTimeUnix;
        } else {
            str14 = str7;
        }
        return streamItem.copy(str8, str9, num4, str10, str11, str12, num5, num6, str13, str14);
    }

    public final String component1() {
        return this.streamId;
    }

    public final String component10() {
        return this.updateTimeUnix;
    }

    public final String component2() {
        return this.channelId;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.urlType;
    }

    public final Integer component7() {
        return this.streamType;
    }

    public final Integer component8() {
        return this.sort;
    }

    public final String component9() {
        return this.createTimeUnix;
    }

    public final StreamItem copy(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, String str7) {
        return new StreamItem(str, str2, num, str3, str4, str5, num2, num3, str6, str7);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamItem)) {
            return false;
        }
        StreamItem streamItem = (StreamItem) obj;
        if (Intrinsics.c(this.streamId, streamItem.streamId) && Intrinsics.c(this.channelId, streamItem.channelId) && Intrinsics.c(this.status, streamItem.status) && Intrinsics.c(this.name, streamItem.name) && Intrinsics.c(this.url, streamItem.url) && Intrinsics.c(this.urlType, streamItem.urlType) && Intrinsics.c(this.streamType, streamItem.streamType) && Intrinsics.c(this.sort, streamItem.sort) && Intrinsics.c(this.createTimeUnix, streamItem.createTimeUnix) && Intrinsics.c(this.updateTimeUnix, streamItem.updateTimeUnix)) {
            return true;
        }
        return false;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCreateTimeUnix() {
        return this.createTimeUnix;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStreamId() {
        return this.streamId;
    }

    public final Integer getStreamType() {
        return this.streamType;
    }

    public final String getUpdateTimeUnix() {
        return this.updateTimeUnix;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlType() {
        return this.urlType;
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
        String str = this.streamId;
        int i20 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i21 = i11 * 31;
        String str2 = this.channelId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        Integer num = this.status;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        String str3 = this.name;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        String str4 = this.url;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        String str5 = this.urlType;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        Integer num2 = this.streamType;
        if (num2 == null) {
            i17 = 0;
        } else {
            i17 = num2.hashCode();
        }
        int i27 = (i26 + i17) * 31;
        Integer num3 = this.sort;
        if (num3 == null) {
            i18 = 0;
        } else {
            i18 = num3.hashCode();
        }
        int i28 = (i27 + i18) * 31;
        String str6 = this.createTimeUnix;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int i29 = (i28 + i19) * 31;
        String str7 = this.updateTimeUnix;
        if (str7 != null) {
            i20 = str7.hashCode();
        }
        return i29 + i20;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setCreateTimeUnix(String str) {
        this.createTimeUnix = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setStreamId(String str) {
        this.streamId = str;
    }

    public final void setStreamType(Integer num) {
        this.streamType = num;
    }

    public final void setUpdateTimeUnix(String str) {
        this.updateTimeUnix = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlType(String str) {
        this.urlType = str;
    }

    public String toString() {
        String str = this.streamId;
        String str2 = this.channelId;
        Integer num = this.status;
        String str3 = this.name;
        String str4 = this.url;
        String str5 = this.urlType;
        Integer num2 = this.streamType;
        Integer num3 = this.sort;
        String str6 = this.createTimeUnix;
        String str7 = this.updateTimeUnix;
        return "StreamItem(streamId=" + str + ", channelId=" + str2 + ", status=" + num + ", name=" + str3 + ", url=" + str4 + ", urlType=" + str5 + ", streamType=" + num2 + ", sort=" + num3 + ", createTimeUnix=" + str6 + ", updateTimeUnix=" + str7 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.streamId);
        parcel.writeString(this.channelId);
        Integer num = this.status;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.name);
        parcel.writeString(this.url);
        parcel.writeString(this.urlType);
        Integer num2 = this.streamType;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.sort;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.createTimeUnix);
        parcel.writeString(this.updateTimeUnix);
    }

    public StreamItem(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, String str7) {
        this.streamId = str;
        this.channelId = str2;
        this.status = num;
        this.name = str3;
        this.url = str4;
        this.urlType = str5;
        this.streamType = num2;
        this.sort = num3;
        this.createTimeUnix = str6;
        this.updateTimeUnix = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ StreamItem(java.lang.String r12, java.lang.String r13, java.lang.Integer r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.String r20, java.lang.String r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r11 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r12
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r13
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r14
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r15
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0027
        L_0x0025:
            r6 = r16
        L_0x0027:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002d
            r7 = r2
            goto L_0x002f
        L_0x002d:
            r7 = r17
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = r2
            goto L_0x0037
        L_0x0035:
            r8 = r18
        L_0x0037:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003d
            r9 = r2
            goto L_0x003f
        L_0x003d:
            r9 = r19
        L_0x003f:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0045
            r10 = r2
            goto L_0x0047
        L_0x0045:
            r10 = r20
        L_0x0047:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r2 = r21
        L_0x004e:
            r12 = r11
            r13 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.bean.StreamItem.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
