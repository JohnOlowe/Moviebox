package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bY\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010/J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010/J\t\u0010c\u001a\u00020\u0012HÆ\u0003J\t\u0010d\u001a\u00020\u0012HÆ\u0003J\t\u0010e\u001a\u00020\u0012HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003JÂ\u0001\u0010g\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010hJ\u0006\u0010i\u001a\u00020\u0003J\u0013\u0010j\u001a\u00020\u00122\b\u0010k\u001a\u0004\u0018\u00010lHÖ\u0003J\t\u0010m\u001a\u00020\u0003HÖ\u0001J\t\u0010n\u001a\u00020\u0005HÖ\u0001J\u0016\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\"\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0019\"\u0004\b4\u0010\u001bR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b5\u0010/\"\u0004\b6\u00101R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R\u001e\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R\u001e\u0010\u0015\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0019\"\u0004\b@\u0010\u001bR$\u0010A\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bB\u0010C\u001a\u0004\bA\u00108\"\u0004\bD\u0010:R$\u0010E\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bF\u0010C\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u0010\u001bR$\u0010I\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bJ\u0010C\u001a\u0004\bK\u0010\u0019\"\u0004\bL\u0010\u001bR$\u0010M\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bN\u0010C\u001a\u0004\bO\u0010\u0019\"\u0004\bP\u0010\u001bR$\u0010Q\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bR\u0010C\u001a\u0004\bQ\u00108\"\u0004\bS\u0010:R$\u0010T\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bU\u0010C\u001a\u0004\bT\u00108\"\u0004\bV\u0010:¨\u0006t"}, d2 = {"Lcom/transsion/baselib/db/notification/MsgBean;", "Landroid/os/Parcelable;", "id", "", "deeplink", "", "desc", "imageList", "messageId", "source", "style", "title", "type", "receiveTime", "", "msgStatus", "showTime", "forceShow", "", "hasScreenOn", "builtIn", "permanentMsgStatus", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILjava/lang/Long;ZZZI)V", "getId", "()I", "setId", "(I)V", "getDeeplink", "()Ljava/lang/String;", "setDeeplink", "(Ljava/lang/String;)V", "getDesc", "setDesc", "getImageList", "setImageList", "getMessageId", "setMessageId", "getSource", "setSource", "getStyle", "setStyle", "getTitle", "setTitle", "getType", "setType", "getReceiveTime", "()Ljava/lang/Long;", "setReceiveTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getMsgStatus", "setMsgStatus", "getShowTime", "setShowTime", "getForceShow", "()Z", "setForceShow", "(Z)V", "getHasScreenOn", "setHasScreenOn", "getBuiltIn", "setBuiltIn", "getPermanentMsgStatus", "setPermanentMsgStatus", "isPermanent", "isPermanent$annotations", "()V", "setPermanent", "triggerSource", "getTriggerSource$annotations", "getTriggerSource", "setTriggerSource", "permanentMsgPosition", "getPermanentMsgPosition$annotations", "getPermanentMsgPosition", "setPermanentMsgPosition", "permanentMsgSize", "getPermanentMsgSize$annotations", "getPermanentMsgSize", "setPermanentMsgSize", "isRefresh", "isRefresh$annotations", "setRefresh", "isFloat", "isFloat$annotations", "setFloat", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILjava/lang/Long;ZZZI)Lcom/transsion/baselib/db/notification/MsgBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MsgBean implements Parcelable {
    public static final Parcelable.Creator<MsgBean> CREATOR = new a();
    private boolean builtIn;
    private String deeplink;
    private String desc;
    private boolean forceShow;
    private boolean hasScreenOn;

    /* renamed from: id  reason: collision with root package name */
    private int f52352id;
    private String imageList;
    private boolean isFloat;
    private boolean isPermanent;
    private boolean isRefresh;
    private String messageId;
    private int msgStatus;
    private int permanentMsgPosition;
    private int permanentMsgSize;
    private int permanentMsgStatus;
    private Long receiveTime;
    private Long showTime;
    private String source;
    private String style;
    private String title;
    private int triggerSource;
    private String type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MsgBean createFromParcel(Parcel parcel) {
            Long l11;
            boolean z10;
            boolean z11;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            Long l12 = null;
            if (parcel.readInt() == 0) {
                l11 = null;
            } else {
                l11 = Long.valueOf(parcel.readLong());
            }
            int readInt2 = parcel.readInt();
            if (parcel.readInt() != 0) {
                l12 = Long.valueOf(parcel.readLong());
            }
            Long l13 = l12;
            boolean z12 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() == 0) {
                z12 = false;
            }
            return new MsgBean(readInt, readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, l11, readInt2, l13, z10, z11, z12, parcel.readInt());
        }

        /* renamed from: b */
        public final MsgBean[] newArray(int i11) {
            return new MsgBean[i11];
        }
    }

    public MsgBean() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, 0, (Long) null, false, false, false, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MsgBean copy$default(MsgBean msgBean, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l11, int i12, Long l12, boolean z10, boolean z11, boolean z12, int i13, int i14, Object obj) {
        int i15;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Long l13;
        int i16;
        Long l14;
        boolean z13;
        boolean z14;
        boolean z15;
        int i17;
        MsgBean msgBean2 = msgBean;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            i15 = msgBean2.f52352id;
        } else {
            i15 = i11;
        }
        if ((i18 & 2) != 0) {
            str9 = msgBean2.deeplink;
        } else {
            str9 = str;
        }
        if ((i18 & 4) != 0) {
            str10 = msgBean2.desc;
        } else {
            str10 = str2;
        }
        if ((i18 & 8) != 0) {
            str11 = msgBean2.imageList;
        } else {
            str11 = str3;
        }
        if ((i18 & 16) != 0) {
            str12 = msgBean2.messageId;
        } else {
            str12 = str4;
        }
        if ((i18 & 32) != 0) {
            str13 = msgBean2.source;
        } else {
            str13 = str5;
        }
        if ((i18 & 64) != 0) {
            str14 = msgBean2.style;
        } else {
            str14 = str6;
        }
        if ((i18 & 128) != 0) {
            str15 = msgBean2.title;
        } else {
            str15 = str7;
        }
        if ((i18 & 256) != 0) {
            str16 = msgBean2.type;
        } else {
            str16 = str8;
        }
        if ((i18 & 512) != 0) {
            l13 = msgBean2.receiveTime;
        } else {
            l13 = l11;
        }
        if ((i18 & 1024) != 0) {
            i16 = msgBean2.msgStatus;
        } else {
            i16 = i12;
        }
        if ((i18 & 2048) != 0) {
            l14 = msgBean2.showTime;
        } else {
            l14 = l12;
        }
        if ((i18 & 4096) != 0) {
            z13 = msgBean2.forceShow;
        } else {
            z13 = z10;
        }
        if ((i18 & 8192) != 0) {
            z14 = msgBean2.hasScreenOn;
        } else {
            z14 = z11;
        }
        boolean z16 = z14;
        if ((i18 & 16384) != 0) {
            z15 = msgBean2.builtIn;
        } else {
            z15 = z12;
        }
        if ((i18 & 32768) != 0) {
            i17 = msgBean2.permanentMsgStatus;
        } else {
            i17 = i13;
        }
        return msgBean.copy(i15, str9, str10, str11, str12, str13, str14, str15, str16, l13, i16, l14, z13, z16, z15, i17);
    }

    public final int component1() {
        return this.f52352id;
    }

    public final Long component10() {
        return this.receiveTime;
    }

    public final int component11() {
        return this.msgStatus;
    }

    public final Long component12() {
        return this.showTime;
    }

    public final boolean component13() {
        return this.forceShow;
    }

    public final boolean component14() {
        return this.hasScreenOn;
    }

    public final boolean component15() {
        return this.builtIn;
    }

    public final int component16() {
        return this.permanentMsgStatus;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.imageList;
    }

    public final String component5() {
        return this.messageId;
    }

    public final String component6() {
        return this.source;
    }

    public final String component7() {
        return this.style;
    }

    public final String component8() {
        return this.title;
    }

    public final String component9() {
        return this.type;
    }

    public final MsgBean copy(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l11, int i12, Long l12, boolean z10, boolean z11, boolean z12, int i13) {
        return new MsgBean(i11, str, str2, str3, str4, str5, str6, str7, str8, l11, i12, l12, z10, z11, z12, i13);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgBean)) {
            return false;
        }
        MsgBean msgBean = (MsgBean) obj;
        if (this.f52352id == msgBean.f52352id && Intrinsics.c(this.deeplink, msgBean.deeplink) && Intrinsics.c(this.desc, msgBean.desc) && Intrinsics.c(this.imageList, msgBean.imageList) && Intrinsics.c(this.messageId, msgBean.messageId) && Intrinsics.c(this.source, msgBean.source) && Intrinsics.c(this.style, msgBean.style) && Intrinsics.c(this.title, msgBean.title) && Intrinsics.c(this.type, msgBean.type) && Intrinsics.c(this.receiveTime, msgBean.receiveTime) && this.msgStatus == msgBean.msgStatus && Intrinsics.c(this.showTime, msgBean.showTime) && this.forceShow == msgBean.forceShow && this.hasScreenOn == msgBean.hasScreenOn && this.builtIn == msgBean.builtIn && this.permanentMsgStatus == msgBean.permanentMsgStatus) {
            return true;
        }
        return false;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getForceShow() {
        return this.forceShow;
    }

    public final boolean getHasScreenOn() {
        return this.hasScreenOn;
    }

    public final int getId() {
        return this.f52352id;
    }

    public final String getImageList() {
        return this.imageList;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final int getMsgStatus() {
        return this.msgStatus;
    }

    public final int getPermanentMsgPosition() {
        return this.permanentMsgPosition;
    }

    public final int getPermanentMsgSize() {
        return this.permanentMsgSize;
    }

    public final int getPermanentMsgStatus() {
        return this.permanentMsgStatus;
    }

    public final Long getReceiveTime() {
        return this.receiveTime;
    }

    public final Long getShowTime() {
        return this.showTime;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTriggerSource() {
        return this.triggerSource;
    }

    public final String getType() {
        return this.type;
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
        int i20 = this.f52352id * 31;
        String str = this.deeplink;
        int i21 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i22 = (i20 + i11) * 31;
        String str2 = this.desc;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str3 = this.imageList;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str4 = this.messageId;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str5 = this.source;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str6 = this.style;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        String str7 = this.title;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str8 = this.type;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        Long l11 = this.receiveTime;
        if (l11 == null) {
            i19 = 0;
        } else {
            i19 = l11.hashCode();
        }
        int i30 = (((i29 + i19) * 31) + this.msgStatus) * 31;
        Long l12 = this.showTime;
        if (l12 != null) {
            i21 = l12.hashCode();
        }
        return ((((((((i30 + i21) * 31) + e.a(this.forceShow)) * 31) + e.a(this.hasScreenOn)) * 31) + e.a(this.builtIn)) * 31) + this.permanentMsgStatus;
    }

    public final boolean isFloat() {
        return this.isFloat;
    }

    public final boolean isPermanent() {
        return this.isPermanent;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setFloat(boolean z10) {
        this.isFloat = z10;
    }

    public final void setForceShow(boolean z10) {
        this.forceShow = z10;
    }

    public final void setHasScreenOn(boolean z10) {
        this.hasScreenOn = z10;
    }

    public final void setId(int i11) {
        this.f52352id = i11;
    }

    public final void setImageList(String str) {
        this.imageList = str;
    }

    public final void setMessageId(String str) {
        this.messageId = str;
    }

    public final void setMsgStatus(int i11) {
        this.msgStatus = i11;
    }

    public final void setPermanent(boolean z10) {
        this.isPermanent = z10;
    }

    public final void setPermanentMsgPosition(int i11) {
        this.permanentMsgPosition = i11;
    }

    public final void setPermanentMsgSize(int i11) {
        this.permanentMsgSize = i11;
    }

    public final void setPermanentMsgStatus(int i11) {
        this.permanentMsgStatus = i11;
    }

    public final void setReceiveTime(Long l11) {
        this.receiveTime = l11;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }

    public final void setShowTime(Long l11) {
        this.showTime = l11;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTriggerSource(int i11) {
        this.triggerSource = i11;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        int i11 = this.f52352id;
        String str = this.deeplink;
        String str2 = this.desc;
        String str3 = this.imageList;
        String str4 = this.messageId;
        String str5 = this.source;
        String str6 = this.style;
        String str7 = this.title;
        String str8 = this.type;
        Long l11 = this.receiveTime;
        int i12 = this.msgStatus;
        Long l12 = this.showTime;
        boolean z10 = this.forceShow;
        boolean z11 = this.hasScreenOn;
        boolean z12 = this.builtIn;
        int i13 = this.permanentMsgStatus;
        return "MsgBean(id=" + i11 + ", deeplink=" + str + ", desc=" + str2 + ", imageList=" + str3 + ", messageId=" + str4 + ", source=" + str5 + ", style=" + str6 + ", title=" + str7 + ", type=" + str8 + ", receiveTime=" + l11 + ", msgStatus=" + i12 + ", showTime=" + l12 + ", forceShow=" + z10 + ", hasScreenOn=" + z11 + ", builtIn=" + z12 + ", permanentMsgStatus=" + i13 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.f52352id);
        parcel.writeString(this.deeplink);
        parcel.writeString(this.desc);
        parcel.writeString(this.imageList);
        parcel.writeString(this.messageId);
        parcel.writeString(this.source);
        parcel.writeString(this.style);
        parcel.writeString(this.title);
        parcel.writeString(this.type);
        Long l11 = this.receiveTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeInt(this.msgStatus);
        Long l12 = this.showTime;
        if (l12 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l12.longValue());
        }
        parcel.writeInt(this.forceShow ? 1 : 0);
        parcel.writeInt(this.hasScreenOn ? 1 : 0);
        parcel.writeInt(this.builtIn ? 1 : 0);
        parcel.writeInt(this.permanentMsgStatus);
    }

    public MsgBean(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Long l11, int i12, Long l12, boolean z10, boolean z11, boolean z12, int i13) {
        this.f52352id = i11;
        this.deeplink = str;
        this.desc = str2;
        this.imageList = str3;
        this.messageId = str4;
        this.source = str5;
        this.style = str6;
        this.title = str7;
        this.type = str8;
        this.receiveTime = l11;
        this.msgStatus = i12;
        this.showTime = l12;
        this.forceShow = z10;
        this.hasScreenOn = z11;
        this.builtIn = z12;
        this.permanentMsgStatus = i13;
        this.permanentMsgPosition = 1;
        this.permanentMsgSize = 1;
    }

    public static /* synthetic */ void getPermanentMsgPosition$annotations() {
    }

    public static /* synthetic */ void getPermanentMsgSize$annotations() {
    }

    public static /* synthetic */ void getTriggerSource$annotations() {
    }

    public static /* synthetic */ void isFloat$annotations() {
    }

    public static /* synthetic */ void isPermanent$annotations() {
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MsgBean(int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.Long r27, int r28, java.lang.Long r29, boolean r30, boolean r31, boolean r32, int r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r17 = this;
            r0 = r34
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r18
        L_0x000a:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0011
            r3 = r4
            goto L_0x0013
        L_0x0011:
            r3 = r19
        L_0x0013:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0019
            r5 = r4
            goto L_0x001b
        L_0x0019:
            r5 = r20
        L_0x001b:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0021
            r6 = r4
            goto L_0x0023
        L_0x0021:
            r6 = r21
        L_0x0023:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0029
            r7 = r4
            goto L_0x002b
        L_0x0029:
            r7 = r22
        L_0x002b:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0031
            r8 = r4
            goto L_0x0033
        L_0x0031:
            r8 = r23
        L_0x0033:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0039
            r9 = r4
            goto L_0x003b
        L_0x0039:
            r9 = r24
        L_0x003b:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0041
            r10 = r4
            goto L_0x0043
        L_0x0041:
            r10 = r25
        L_0x0043:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r4 = r26
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            r12 = 0
            if (r11 == 0) goto L_0x0055
            java.lang.Long r11 = java.lang.Long.valueOf(r12)
            goto L_0x0057
        L_0x0055:
            r11 = r27
        L_0x0057:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x005d
            r14 = 0
            goto L_0x005f
        L_0x005d:
            r14 = r28
        L_0x005f:
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L_0x0068
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            goto L_0x006a
        L_0x0068:
            r12 = r29
        L_0x006a:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L_0x0070
            r13 = 0
            goto L_0x0072
        L_0x0070:
            r13 = r30
        L_0x0072:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0078
            r15 = 0
            goto L_0x007a
        L_0x0078:
            r15 = r31
        L_0x007a:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0080
            r2 = 0
            goto L_0x0082
        L_0x0080:
            r2 = r32
        L_0x0082:
            r16 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r16
            if (r0 == 0) goto L_0x008b
            r0 = 0
            goto L_0x008d
        L_0x008b:
            r0 = r33
        L_0x008d:
            r18 = r17
            r19 = r1
            r20 = r3
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r4
            r28 = r11
            r29 = r14
            r30 = r12
            r31 = r13
            r32 = r15
            r33 = r2
            r34 = r0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.notification.MsgBean.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, int, java.lang.Long, boolean, boolean, boolean, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
