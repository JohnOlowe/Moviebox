package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.shorttv.order.EnumPayChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003Jw\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0006\u00104\u001a\u000205J\u0013\u00106\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u000205HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u000205R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010#\"\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006@"}, d2 = {"Lcom/transsion/shorttv/order/bean/CreatePaynicornOrderReqBean;", "Landroid/os/Parcelable;", "projectName", "", "skuId", "userId", "cpFrontPage", "activityId", "ext", "extStrJson", "", "isDebug", "", "payChannel", "Lcom/transsion/shorttv/order/EnumPayChannel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/transsion/shorttv/order/EnumPayChannel;)V", "getProjectName", "()Ljava/lang/String;", "setProjectName", "(Ljava/lang/String;)V", "getSkuId", "setSkuId", "getUserId", "setUserId", "getCpFrontPage", "setCpFrontPage", "getActivityId", "setActivityId", "getExt", "setExt", "getExtStrJson", "()Ljava/util/Map;", "setExtStrJson", "(Ljava/util/Map;)V", "()Z", "setDebug", "(Z)V", "getPayChannel", "()Lcom/transsion/shorttv/order/EnumPayChannel;", "setPayChannel", "(Lcom/transsion/shorttv/order/EnumPayChannel;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CreatePaynicornOrderReqBean implements Parcelable {
    public static final Parcelable.Creator<CreatePaynicornOrderReqBean> CREATOR = new a();
    private String activityId;
    private String cpFrontPage;
    private String ext;
    private Map<String, String> extStrJson;
    private boolean isDebug;
    private EnumPayChannel payChannel;
    private String projectName;
    private String skuId;
    private String userId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CreatePaynicornOrderReqBean createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int readInt = parcel.readInt();
                linkedHashMap = new LinkedHashMap(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new CreatePaynicornOrderReqBean(readString, readString2, readString3, readString4, readString5, readString6, linkedHashMap, z10, EnumPayChannel.valueOf(parcel.readString()));
        }

        /* renamed from: b */
        public final CreatePaynicornOrderReqBean[] newArray(int i11) {
            return new CreatePaynicornOrderReqBean[i11];
        }
    }

    public CreatePaynicornOrderReqBean(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, boolean z10, EnumPayChannel enumPayChannel) {
        Intrinsics.h(str, "projectName");
        Intrinsics.h(str2, "skuId");
        Intrinsics.h(str3, "userId");
        Intrinsics.h(enumPayChannel, "payChannel");
        this.projectName = str;
        this.skuId = str2;
        this.userId = str3;
        this.cpFrontPage = str4;
        this.activityId = str5;
        this.ext = str6;
        this.extStrJson = map;
        this.isDebug = z10;
        this.payChannel = enumPayChannel;
    }

    public static /* synthetic */ CreatePaynicornOrderReqBean copy$default(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, String str, String str2, String str3, String str4, String str5, String str6, Map map, boolean z10, EnumPayChannel enumPayChannel, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Map map2;
        boolean z11;
        EnumPayChannel enumPayChannel2;
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean2 = createPaynicornOrderReqBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = createPaynicornOrderReqBean2.projectName;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            str8 = createPaynicornOrderReqBean2.skuId;
        } else {
            str8 = str2;
        }
        if ((i12 & 4) != 0) {
            str9 = createPaynicornOrderReqBean2.userId;
        } else {
            str9 = str3;
        }
        if ((i12 & 8) != 0) {
            str10 = createPaynicornOrderReqBean2.cpFrontPage;
        } else {
            str10 = str4;
        }
        if ((i12 & 16) != 0) {
            str11 = createPaynicornOrderReqBean2.activityId;
        } else {
            str11 = str5;
        }
        if ((i12 & 32) != 0) {
            str12 = createPaynicornOrderReqBean2.ext;
        } else {
            str12 = str6;
        }
        if ((i12 & 64) != 0) {
            map2 = createPaynicornOrderReqBean2.extStrJson;
        } else {
            map2 = map;
        }
        if ((i12 & 128) != 0) {
            z11 = createPaynicornOrderReqBean2.isDebug;
        } else {
            z11 = z10;
        }
        if ((i12 & 256) != 0) {
            enumPayChannel2 = createPaynicornOrderReqBean2.payChannel;
        } else {
            enumPayChannel2 = enumPayChannel;
        }
        return createPaynicornOrderReqBean.copy(str7, str8, str9, str10, str11, str12, map2, z11, enumPayChannel2);
    }

    public final String component1() {
        return this.projectName;
    }

    public final String component2() {
        return this.skuId;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.cpFrontPage;
    }

    public final String component5() {
        return this.activityId;
    }

    public final String component6() {
        return this.ext;
    }

    public final Map<String, String> component7() {
        return this.extStrJson;
    }

    public final boolean component8() {
        return this.isDebug;
    }

    public final EnumPayChannel component9() {
        return this.payChannel;
    }

    public final CreatePaynicornOrderReqBean copy(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map, boolean z10, EnumPayChannel enumPayChannel) {
        Intrinsics.h(str, "projectName");
        Intrinsics.h(str2, "skuId");
        Intrinsics.h(str3, "userId");
        EnumPayChannel enumPayChannel2 = enumPayChannel;
        Intrinsics.h(enumPayChannel2, "payChannel");
        return new CreatePaynicornOrderReqBean(str, str2, str3, str4, str5, str6, map, z10, enumPayChannel2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreatePaynicornOrderReqBean)) {
            return false;
        }
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean = (CreatePaynicornOrderReqBean) obj;
        if (Intrinsics.c(this.projectName, createPaynicornOrderReqBean.projectName) && Intrinsics.c(this.skuId, createPaynicornOrderReqBean.skuId) && Intrinsics.c(this.userId, createPaynicornOrderReqBean.userId) && Intrinsics.c(this.cpFrontPage, createPaynicornOrderReqBean.cpFrontPage) && Intrinsics.c(this.activityId, createPaynicornOrderReqBean.activityId) && Intrinsics.c(this.ext, createPaynicornOrderReqBean.ext) && Intrinsics.c(this.extStrJson, createPaynicornOrderReqBean.extStrJson) && this.isDebug == createPaynicornOrderReqBean.isDebug && this.payChannel == createPaynicornOrderReqBean.payChannel) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getCpFrontPage() {
        return this.cpFrontPage;
    }

    public final String getExt() {
        return this.ext;
    }

    public final Map<String, String> getExtStrJson() {
        return this.extStrJson;
    }

    public final EnumPayChannel getPayChannel() {
        return this.payChannel;
    }

    public final String getProjectName() {
        return this.projectName;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int hashCode = ((((this.projectName.hashCode() * 31) + this.skuId.hashCode()) * 31) + this.userId.hashCode()) * 31;
        String str = this.cpFrontPage;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = (hashCode + i11) * 31;
        String str2 = this.activityId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.ext;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Map<String, String> map = this.extStrJson;
        if (map != null) {
            i14 = map.hashCode();
        }
        return ((((i17 + i14) * 31) + e.a(this.isDebug)) * 31) + this.payChannel.hashCode();
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setCpFrontPage(String str) {
        this.cpFrontPage = str;
    }

    public final void setDebug(boolean z10) {
        this.isDebug = z10;
    }

    public final void setExt(String str) {
        this.ext = str;
    }

    public final void setExtStrJson(Map<String, String> map) {
        this.extStrJson = map;
    }

    public final void setPayChannel(EnumPayChannel enumPayChannel) {
        Intrinsics.h(enumPayChannel, "<set-?>");
        this.payChannel = enumPayChannel;
    }

    public final void setProjectName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.projectName = str;
    }

    public final void setSkuId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.skuId = str;
    }

    public final void setUserId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.userId = str;
    }

    public String toString() {
        String str = this.projectName;
        String str2 = this.skuId;
        String str3 = this.userId;
        String str4 = this.cpFrontPage;
        String str5 = this.activityId;
        String str6 = this.ext;
        Map<String, String> map = this.extStrJson;
        boolean z10 = this.isDebug;
        EnumPayChannel enumPayChannel = this.payChannel;
        return "CreatePaynicornOrderReqBean(projectName=" + str + ", skuId=" + str2 + ", userId=" + str3 + ", cpFrontPage=" + str4 + ", activityId=" + str5 + ", ext=" + str6 + ", extStrJson=" + map + ", isDebug=" + z10 + ", payChannel=" + enumPayChannel + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.projectName);
        parcel.writeString(this.skuId);
        parcel.writeString(this.userId);
        parcel.writeString(this.cpFrontPage);
        parcel.writeString(this.activityId);
        parcel.writeString(this.ext);
        Map<String, String> map = this.extStrJson;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeString((String) next.getKey());
                parcel.writeString((String) next.getValue());
            }
        }
        parcel.writeInt(this.isDebug ? 1 : 0);
        parcel.writeString(this.payChannel.name());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CreatePaynicornOrderReqBean(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.Map r20, boolean r21, com.transsion.shorttv.order.EnumPayChannel r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r17
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r8 = r2
            goto L_0x0013
        L_0x0011:
            r8 = r18
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r9 = r2
            goto L_0x001b
        L_0x0019:
            r9 = r19
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0021
            r10 = r2
            goto L_0x0023
        L_0x0021:
            r10 = r20
        L_0x0023:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x002a
            r1 = 0
            r11 = r1
            goto L_0x002c
        L_0x002a:
            r11 = r21
        L_0x002c:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0034
            com.transsion.shorttv.order.EnumPayChannel r0 = com.transsion.shorttv.order.EnumPayChannel.PAY_CHANNEL_PAYNICORN
            r12 = r0
            goto L_0x0036
        L_0x0034:
            r12 = r22
        L_0x0036:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, boolean, com.transsion.shorttv.order.EnumPayChannel, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
