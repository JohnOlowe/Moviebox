package com.transsion.mpush.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 n2\u00020\u0001:\u0001nBÏ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050OJ\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u000fHÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u000fHÆ\u0003J\t\u0010]\u001a\u00020\u0013HÆ\u0003J\t\u0010^\u001a\u00020\u0013HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0013HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003JÑ\u0001\u0010b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0006\u0010c\u001a\u00020\u0003J\u0013\u0010d\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010fHÖ\u0003J\t\u0010g\u001a\u00020\u0003HÖ\u0001J\t\u0010h\u001a\u00020\u0005HÖ\u0001J\u0016\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R \u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010\u001dR\u001e\u0010\u0011\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R \u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u001e\u0010\u0016\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010;\"\u0004\bC\u0010=R\u001e\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001b\"\u0004\bE\u0010\u001dR$\u0010F\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bG\u0010H\u001a\u0004\bI\u0010\u001b\"\u0004\bJ\u0010\u001dR$\u0010K\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bL\u0010H\u001a\u0004\bK\u0010;\"\u0004\bM\u0010=¨\u0006o"}, d2 = {"Lcom/transsion/mpush/api/LocalPushMessage;", "Landroid/os/Parcelable;", "id", "", "messageId", "", "title", "desc", "deeplink", "imageList", "pushTime", "source", "style", "type", "receiveTime", "", "msgStatus", "showTime", "forceShow", "", "hasScreenOn", "extraMap", "builtIn", "permanentMsgStatus", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIJZZLjava/lang/String;ZI)V", "getId", "()I", "setId", "(I)V", "getMessageId", "()Ljava/lang/String;", "setMessageId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDesc", "setDesc", "getDeeplink", "setDeeplink", "getImageList", "setImageList", "getPushTime", "setPushTime", "getSource", "setSource", "getStyle", "setStyle", "getType", "setType", "getReceiveTime", "()J", "setReceiveTime", "(J)V", "getMsgStatus", "setMsgStatus", "getShowTime", "setShowTime", "getForceShow", "()Z", "setForceShow", "(Z)V", "getHasScreenOn", "setHasScreenOn", "getExtraMap", "setExtraMap", "getBuiltIn", "setBuiltIn", "getPermanentMsgStatus", "setPermanentMsgStatus", "triggerSource", "getTriggerSource$annotations", "()V", "getTriggerSource", "setTriggerSource", "isRefresh", "isRefresh$annotations", "setRefresh", "getImageArray", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalPushMessage implements Parcelable {
    public static final Parcelable.Creator<LocalPushMessage> CREATOR = new Creator();
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String NATIVE_LOCAL = "3";
    public static final String NATIVE_STANDARD = "3";
    public static final int STATUS_CLICKED = 2;
    public static final int STATUS_SHOWN = 1;
    public static final int STATUS_UNSHOW = 0;
    public static final String STYLE_HOR_TYPE = "101";
    public static final String STYLE_VERTICAL_TYPE = "102";
    private boolean builtIn;
    @SerializedName(alternate = {"deepLink", "deep_link"}, value = "deeplink")
    private String deeplink;
    private String desc;
    private String extraMap;
    private boolean forceShow;
    private boolean hasScreenOn;

    /* renamed from: id  reason: collision with root package name */
    private int f56366id;
    @SerializedName(alternate = {"image", "image_list"}, value = "imageList")
    private String imageList;
    private boolean isRefresh;
    private String messageId;
    private int msgStatus;
    private int permanentMsgStatus;
    private String pushTime;
    private long receiveTime;
    private long showTime;
    private String source;
    private String style;
    private String title;
    private int triggerSource;
    private String type;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\t8\u0006XT¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/transsion/mpush/api/LocalPushMessage$Companion;", "", "<init>", "()V", "STATUS_UNSHOW", "", "STATUS_SHOWN", "STATUS_CLICKED", "STYLE_HOR_TYPE", "", "STYLE_VERTICAL_TYPE", "NATIVE_LOCAL", "NATIVE_STANDARD", "getNATIVE_STANDARD$annotations", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Deprecated
        public static /* synthetic */ void getNATIVE_STANDARD$annotations() {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Creator implements Parcelable.Creator<LocalPushMessage> {
        public final LocalPushMessage createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new LocalPushMessage(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.readInt());
        }

        public final LocalPushMessage[] newArray(int i11) {
            return new LocalPushMessage[i11];
        }
    }

    public LocalPushMessage() {
        this(0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, false, false, (String) null, false, 0, 262143, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LocalPushMessage copy$default(LocalPushMessage localPushMessage, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j11, int i12, long j12, boolean z10, boolean z11, String str10, boolean z12, int i13, int i14, Object obj) {
        LocalPushMessage localPushMessage2 = localPushMessage;
        int i15 = i14;
        return localPushMessage.copy((i15 & 1) != 0 ? localPushMessage2.f56366id : i11, (i15 & 2) != 0 ? localPushMessage2.messageId : str, (i15 & 4) != 0 ? localPushMessage2.title : str2, (i15 & 8) != 0 ? localPushMessage2.desc : str3, (i15 & 16) != 0 ? localPushMessage2.deeplink : str4, (i15 & 32) != 0 ? localPushMessage2.imageList : str5, (i15 & 64) != 0 ? localPushMessage2.pushTime : str6, (i15 & 128) != 0 ? localPushMessage2.source : str7, (i15 & 256) != 0 ? localPushMessage2.style : str8, (i15 & 512) != 0 ? localPushMessage2.type : str9, (i15 & 1024) != 0 ? localPushMessage2.receiveTime : j11, (i15 & 2048) != 0 ? localPushMessage2.msgStatus : i12, (i15 & 4096) != 0 ? localPushMessage2.showTime : j12, (i15 & 8192) != 0 ? localPushMessage2.forceShow : z10, (i15 & 16384) != 0 ? localPushMessage2.hasScreenOn : z11, (i15 & 32768) != 0 ? localPushMessage2.extraMap : str10, (i15 & 65536) != 0 ? localPushMessage2.builtIn : z12, (i15 & 131072) != 0 ? localPushMessage2.permanentMsgStatus : i13);
    }

    public final int component1() {
        return this.f56366id;
    }

    public final String component10() {
        return this.type;
    }

    public final long component11() {
        return this.receiveTime;
    }

    public final int component12() {
        return this.msgStatus;
    }

    public final long component13() {
        return this.showTime;
    }

    public final boolean component14() {
        return this.forceShow;
    }

    public final boolean component15() {
        return this.hasScreenOn;
    }

    public final String component16() {
        return this.extraMap;
    }

    public final boolean component17() {
        return this.builtIn;
    }

    public final int component18() {
        return this.permanentMsgStatus;
    }

    public final String component2() {
        return this.messageId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.desc;
    }

    public final String component5() {
        return this.deeplink;
    }

    public final String component6() {
        return this.imageList;
    }

    public final String component7() {
        return this.pushTime;
    }

    public final String component8() {
        return this.source;
    }

    public final String component9() {
        return this.style;
    }

    public final LocalPushMessage copy(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j11, int i12, long j12, boolean z10, boolean z11, String str10, boolean z12, int i13) {
        return new LocalPushMessage(i11, str, str2, str3, str4, str5, str6, str7, str8, str9, j11, i12, j12, z10, z11, str10, z12, i13);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalPushMessage)) {
            return false;
        }
        LocalPushMessage localPushMessage = (LocalPushMessage) obj;
        if (this.f56366id == localPushMessage.f56366id && Intrinsics.c(this.messageId, localPushMessage.messageId) && Intrinsics.c(this.title, localPushMessage.title) && Intrinsics.c(this.desc, localPushMessage.desc) && Intrinsics.c(this.deeplink, localPushMessage.deeplink) && Intrinsics.c(this.imageList, localPushMessage.imageList) && Intrinsics.c(this.pushTime, localPushMessage.pushTime) && Intrinsics.c(this.source, localPushMessage.source) && Intrinsics.c(this.style, localPushMessage.style) && Intrinsics.c(this.type, localPushMessage.type) && this.receiveTime == localPushMessage.receiveTime && this.msgStatus == localPushMessage.msgStatus && this.showTime == localPushMessage.showTime && this.forceShow == localPushMessage.forceShow && this.hasScreenOn == localPushMessage.hasScreenOn && Intrinsics.c(this.extraMap, localPushMessage.extraMap) && this.builtIn == localPushMessage.builtIn && this.permanentMsgStatus == localPushMessage.permanentMsgStatus) {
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

    public final String getExtraMap() {
        return this.extraMap;
    }

    public final boolean getForceShow() {
        return this.forceShow;
    }

    public final boolean getHasScreenOn() {
        return this.hasScreenOn;
    }

    public final int getId() {
        return this.f56366id;
    }

    public final List<String> getImageArray() {
        String str;
        String str2 = this.imageList;
        if (str2 != null) {
            str = StringsKt.n1(str2).toString();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String str3 = str;
        if (str3.length() == 0) {
            return CollectionsKt.l();
        }
        Iterable<String> split = new Regex(",(?=\\s*https?://)").split(str3, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(split, 10));
        for (String n12 : split) {
            arrayList.add(StringsKt.n1(n12).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() > 1 || !StringsKt.c0(str3, ",", false, 2, (Object) null)) {
            return arrayList2;
        }
        if (StringsKt.W(str3, "http://", false, 2, (Object) null) || StringsKt.W(str3, "https://", false, 2, (Object) null)) {
            return CollectionsKt.e(str3);
        }
        Iterable<String> S0 = StringsKt.S0(str3, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.v(S0, 10));
        for (String n13 : S0) {
            arrayList3.add(StringsKt.n1(n13).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object next2 : arrayList3) {
            if (((String) next2).length() > 0) {
                arrayList4.add(next2);
            }
        }
        return arrayList4;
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

    public final int getPermanentMsgStatus() {
        return this.permanentMsgStatus;
    }

    public final String getPushTime() {
        return this.pushTime;
    }

    public final long getReceiveTime() {
        return this.receiveTime;
    }

    public final long getShowTime() {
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
        int i20 = this.f56366id * 31;
        String str = this.messageId;
        int i21 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i22 = (i20 + i11) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        String str3 = this.desc;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        String str4 = this.deeplink;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        String str5 = this.imageList;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        String str6 = this.pushTime;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        String str7 = this.source;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        String str8 = this.style;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        String str9 = this.type;
        if (str9 == null) {
            i19 = 0;
        } else {
            i19 = str9.hashCode();
        }
        int a11 = (((((((((((i29 + i19) * 31) + s.a(this.receiveTime)) * 31) + this.msgStatus) * 31) + s.a(this.showTime)) * 31) + e.a(this.forceShow)) * 31) + e.a(this.hasScreenOn)) * 31;
        String str10 = this.extraMap;
        if (str10 != null) {
            i21 = str10.hashCode();
        }
        return ((((a11 + i21) * 31) + e.a(this.builtIn)) * 31) + this.permanentMsgStatus;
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

    public final void setExtraMap(String str) {
        this.extraMap = str;
    }

    public final void setForceShow(boolean z10) {
        this.forceShow = z10;
    }

    public final void setHasScreenOn(boolean z10) {
        this.hasScreenOn = z10;
    }

    public final void setId(int i11) {
        this.f56366id = i11;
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

    public final void setPermanentMsgStatus(int i11) {
        this.permanentMsgStatus = i11;
    }

    public final void setPushTime(String str) {
        this.pushTime = str;
    }

    public final void setReceiveTime(long j11) {
        this.receiveTime = j11;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }

    public final void setShowTime(long j11) {
        this.showTime = j11;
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
        int i11 = this.f56366id;
        String str = this.messageId;
        String str2 = this.title;
        String str3 = this.desc;
        String str4 = this.deeplink;
        String str5 = this.imageList;
        String str6 = this.pushTime;
        String str7 = this.source;
        String str8 = this.style;
        String str9 = this.type;
        long j11 = this.receiveTime;
        int i12 = this.msgStatus;
        long j12 = this.showTime;
        boolean z10 = this.forceShow;
        boolean z11 = this.hasScreenOn;
        String str10 = this.extraMap;
        boolean z12 = this.builtIn;
        int i13 = this.permanentMsgStatus;
        return "LocalPushMessage(id=" + i11 + ", messageId=" + str + ", title=" + str2 + ", desc=" + str3 + ", deeplink=" + str4 + ", imageList=" + str5 + ", pushTime=" + str6 + ", source=" + str7 + ", style=" + str8 + ", type=" + str9 + ", receiveTime=" + j11 + ", msgStatus=" + i12 + ", showTime=" + j12 + ", forceShow=" + z10 + ", hasScreenOn=" + z11 + ", extraMap=" + str10 + ", builtIn=" + z12 + ", permanentMsgStatus=" + i13 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.f56366id);
        parcel.writeString(this.messageId);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.deeplink);
        parcel.writeString(this.imageList);
        parcel.writeString(this.pushTime);
        parcel.writeString(this.source);
        parcel.writeString(this.style);
        parcel.writeString(this.type);
        parcel.writeLong(this.receiveTime);
        parcel.writeInt(this.msgStatus);
        parcel.writeLong(this.showTime);
        parcel.writeInt(this.forceShow ? 1 : 0);
        parcel.writeInt(this.hasScreenOn ? 1 : 0);
        parcel.writeString(this.extraMap);
        parcel.writeInt(this.builtIn ? 1 : 0);
        parcel.writeInt(this.permanentMsgStatus);
    }

    public LocalPushMessage(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j11, int i12, long j12, boolean z10, boolean z11, String str10, boolean z12, int i13) {
        this.f56366id = i11;
        this.messageId = str;
        this.title = str2;
        this.desc = str3;
        this.deeplink = str4;
        this.imageList = str5;
        this.pushTime = str6;
        this.source = str7;
        this.style = str8;
        this.type = str9;
        this.receiveTime = j11;
        this.msgStatus = i12;
        this.showTime = j12;
        this.forceShow = z10;
        this.hasScreenOn = z11;
        this.extraMap = str10;
        this.builtIn = z12;
        this.permanentMsgStatus = i13;
    }

    public static /* synthetic */ void getTriggerSource$annotations() {
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LocalPushMessage(int r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, long r32, int r34, long r35, boolean r37, boolean r38, java.lang.String r39, boolean r40, int r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
            r21 = this;
            r0 = r42
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r22
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r23
        L_0x0012:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x0018
            r5 = 0
            goto L_0x001a
        L_0x0018:
            r5 = r24
        L_0x001a:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0020
            r6 = 0
            goto L_0x0022
        L_0x0020:
            r6 = r25
        L_0x0022:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0028
            r7 = 0
            goto L_0x002a
        L_0x0028:
            r7 = r26
        L_0x002a:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0030
            r8 = 0
            goto L_0x0032
        L_0x0030:
            r8 = r27
        L_0x0032:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0038
            r9 = 0
            goto L_0x003a
        L_0x0038:
            r9 = r28
        L_0x003a:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0040
            r10 = 0
            goto L_0x0042
        L_0x0040:
            r10 = r29
        L_0x0042:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0048
            r11 = 0
            goto L_0x004a
        L_0x0048:
            r11 = r30
        L_0x004a:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0050
            r12 = 0
            goto L_0x0052
        L_0x0050:
            r12 = r31
        L_0x0052:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            r14 = 0
            if (r13 == 0) goto L_0x005b
            r16 = r14
            goto L_0x005d
        L_0x005b:
            r16 = r32
        L_0x005d:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0063
            r13 = 0
            goto L_0x0065
        L_0x0063:
            r13 = r34
        L_0x0065:
            r2 = r0 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r14 = r35
        L_0x006c:
            r2 = r0 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L_0x0072
            r2 = 0
            goto L_0x0074
        L_0x0072:
            r2 = r37
        L_0x0074:
            r4 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L_0x007a
            r4 = 0
            goto L_0x007c
        L_0x007a:
            r4 = r38
        L_0x007c:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x0086
            r18 = 0
            goto L_0x0088
        L_0x0086:
            r18 = r39
        L_0x0088:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x0091
            r19 = 0
            goto L_0x0093
        L_0x0091:
            r19 = r40
        L_0x0093:
            r20 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r20
            if (r0 == 0) goto L_0x009b
            r0 = 0
            goto L_0x009d
        L_0x009b:
            r0 = r41
        L_0x009d:
            r22 = r21
            r23 = r1
            r24 = r3
            r25 = r5
            r26 = r6
            r27 = r7
            r28 = r8
            r29 = r9
            r30 = r10
            r31 = r11
            r32 = r12
            r33 = r16
            r35 = r13
            r36 = r14
            r38 = r2
            r39 = r4
            r40 = r18
            r41 = r19
            r42 = r0
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r35, r36, r38, r39, r40, r41, r42)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.api.LocalPushMessage.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, long, boolean, boolean, java.lang.String, boolean, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
