/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.shorttv.order.EnumPayChannel;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean$a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CreatePaynicornOrderReqBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String activityId;
    private String cpFrontPage;
    private String ext;
    private Map extStrJson;
    private boolean isDebug;
    private EnumPayChannel payChannel;
    private String projectName;
    private String skuId;
    private String userId;

    static {
        CreatePaynicornOrderReqBean$a createPaynicornOrderReqBean$a = new CreatePaynicornOrderReqBean$a();
        CREATOR = createPaynicornOrderReqBean$a;
    }

    public CreatePaynicornOrderReqBean(String string2, String string3, String string4, String string5, String string6, String string7, Map map2, boolean bl, EnumPayChannel enumPayChannel) {
        Intrinsics.h(string2, "projectName");
        Intrinsics.h(string3, "skuId");
        Intrinsics.h(string4, "userId");
        Intrinsics.h((Object)enumPayChannel, "payChannel");
        this.projectName = string2;
        this.skuId = string3;
        this.userId = string4;
        this.cpFrontPage = string5;
        this.activityId = string6;
        this.ext = string7;
        this.extStrJson = map2;
        this.isDebug = bl;
        this.payChannel = enumPayChannel;
    }

    public /* synthetic */ CreatePaynicornOrderReqBean(String string2, String string3, String string4, String string5, String string6, String string7, Map map2, boolean bl, EnumPayChannel enumPayChannel, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        EnumPayChannel enumPayChannel2;
        boolean bl2;
        int n9 = n8;
        int n10 = n8 & 8;
        String string8 = n10 != 0 ? null : string5;
        n10 = n9 & 0x10;
        String string9 = n10 != 0 ? null : string6;
        n10 = n9 & 0x20;
        String string10 = n10 != 0 ? null : string7;
        n10 = n9 & 0x40;
        Map map3 = n10 != 0 ? null : map2;
        n10 = n9 & 0x80;
        if (n10 != 0) {
            n10 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        EnumPayChannel enumPayChannel3 = (n9 &= 0x100) != 0 ? (enumPayChannel2 = EnumPayChannel.PAY_CHANNEL_PAYNICORN) : enumPayChannel;
        this(string2, string3, string4, string8, string9, string10, map3, bl2, enumPayChannel3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ CreatePaynicornOrderReqBean copy$default(CreatePaynicornOrderReqBean createPaynicornOrderReqBean, String string2, String string3, String string4, String string5, String string6, String string7, Map map2, boolean bl, EnumPayChannel enumPayChannel, int n8, Object object) {
        void var28_31;
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean2 = createPaynicornOrderReqBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string8 = n10 != 0 ? createPaynicornOrderReqBean.projectName : string2;
        int n11 = n9 & 2;
        String string9 = n11 != 0 ? createPaynicornOrderReqBean2.skuId : string3;
        int n12 = n9 & 4;
        String string10 = n12 != 0 ? createPaynicornOrderReqBean2.userId : string4;
        int n13 = n9 & 8;
        String string11 = n13 != 0 ? createPaynicornOrderReqBean2.cpFrontPage : string5;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? createPaynicornOrderReqBean2.activityId : string6;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? createPaynicornOrderReqBean2.ext : string7;
        int n16 = n9 & 0x40;
        Map map3 = n16 != 0 ? createPaynicornOrderReqBean2.extStrJson : map2;
        int bl2 = n9 & 0x80;
        if (bl2 != 0) {
            boolean bl3 = createPaynicornOrderReqBean2.isDebug;
        } else {
            boolean bl4 = bl;
        }
        EnumPayChannel enumPayChannel2 = (n9 &= 0x100) != 0 ? createPaynicornOrderReqBean2.payChannel : enumPayChannel;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        string7 = string13;
        map2 = map3;
        bl = var28_31;
        enumPayChannel = enumPayChannel2;
        return createPaynicornOrderReqBean.copy(string8, string9, string10, string11, string12, string13, map3, (boolean)var28_31, enumPayChannel2);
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

    public final Map component7() {
        return this.extStrJson;
    }

    public final boolean component8() {
        return this.isDebug;
    }

    public final EnumPayChannel component9() {
        return this.payChannel;
    }

    public final CreatePaynicornOrderReqBean copy(String string2, String string3, String string4, String string5, String string6, String string7, Map map2, boolean bl, EnumPayChannel enumPayChannel) {
        Intrinsics.h(string2, "projectName");
        Intrinsics.h(string3, "skuId");
        Intrinsics.h(string4, "userId");
        Intrinsics.h((Object)enumPayChannel, "payChannel");
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean = new CreatePaynicornOrderReqBean(string2, string3, string4, string5, string6, string7, map2, bl, enumPayChannel);
        return createPaynicornOrderReqBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CreatePaynicornOrderReqBean;
        if (!bl2) {
            return false;
        }
        object = (CreatePaynicornOrderReqBean)object;
        Object object2 = this.projectName;
        Object object3 = ((CreatePaynicornOrderReqBean)object).projectName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        object3 = ((CreatePaynicornOrderReqBean)object).skuId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userId;
        object3 = ((CreatePaynicornOrderReqBean)object).userId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cpFrontPage;
        object3 = ((CreatePaynicornOrderReqBean)object).cpFrontPage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.activityId;
        object3 = ((CreatePaynicornOrderReqBean)object).activityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ext;
        object3 = ((CreatePaynicornOrderReqBean)object).ext;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extStrJson;
        object3 = ((CreatePaynicornOrderReqBean)object).extStrJson;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isDebug;
        boolean bl3 = ((CreatePaynicornOrderReqBean)object).isDebug;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.payChannel;
        object = ((CreatePaynicornOrderReqBean)object).payChannel;
        if (object2 != object) {
            return false;
        }
        return bl;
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

    public final Map getExtStrJson() {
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
        String string2 = this.projectName;
        int n8 = string2.hashCode() * 31;
        int n9 = this.skuId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.userId.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.cpFrontPage;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.activityId;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.ext;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.extStrJson;
        if (object != null) {
            n10 = object.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = e.a(this.isDebug);
        n8 = (n8 + n9) * 31;
        n9 = ((Object)((Object)this.payChannel)).hashCode();
        return n8 + n9;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public final void setActivityId(String string2) {
        this.activityId = string2;
    }

    public final void setCpFrontPage(String string2) {
        this.cpFrontPage = string2;
    }

    public final void setDebug(boolean bl) {
        this.isDebug = bl;
    }

    public final void setExt(String string2) {
        this.ext = string2;
    }

    public final void setExtStrJson(Map map2) {
        this.extStrJson = map2;
    }

    public final void setPayChannel(EnumPayChannel enumPayChannel) {
        Intrinsics.h((Object)enumPayChannel, "<set-?>");
        this.payChannel = enumPayChannel;
    }

    public final void setProjectName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.projectName = string2;
    }

    public final void setSkuId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.skuId = string2;
    }

    public final void setUserId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.userId = string2;
    }

    public String toString() {
        String string2 = this.projectName;
        String string3 = this.skuId;
        String string4 = this.userId;
        String string5 = this.cpFrontPage;
        String string6 = this.activityId;
        String string7 = this.ext;
        Map map2 = this.extStrJson;
        boolean bl = this.isDebug;
        EnumPayChannel enumPayChannel = this.payChannel;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreatePaynicornOrderReqBean(projectName=");
        stringBuilder.append(string2);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string3);
        stringBuilder.append(", userId=");
        stringBuilder.append(string4);
        stringBuilder.append(", cpFrontPage=");
        stringBuilder.append(string5);
        stringBuilder.append(", activityId=");
        stringBuilder.append(string6);
        stringBuilder.append(", ext=");
        stringBuilder.append(string7);
        stringBuilder.append(", extStrJson=");
        stringBuilder.append(map2);
        stringBuilder.append(", isDebug=");
        stringBuilder.append(bl);
        stringBuilder.append(", payChannel=");
        stringBuilder.append((Object)enumPayChannel);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.projectName;
        parcel.writeString((String)object);
        object = this.skuId;
        parcel.writeString((String)object);
        object = this.userId;
        parcel.writeString((String)object);
        object = this.cpFrontPage;
        parcel.writeString((String)object);
        object = this.activityId;
        parcel.writeString((String)object);
        object = this.ext;
        parcel.writeString((String)object);
        object = this.extStrJson;
        if (object == null) {
            n8 = 0;
            object = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.entrySet().iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                Object object2 = (Map.Entry)object.next();
                String string2 = (String)object2.getKey();
                parcel.writeString(string2);
                object2 = (String)object2.getValue();
                parcel.writeString((String)object2);
            }
        }
        n8 = this.isDebug ? 1 : 0;
        parcel.writeInt(n8);
        object = this.payChannel.name();
        parcel.writeString((String)object);
    }
}

