/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdPlansBean$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdPlansBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List adPlans;
    private final String adSceneConfigData;
    private final String countryCode;
    private CtxAttributeConfig ctxAttributeConfig;
    private String genre;
    private final Integer newUserAdShieldHour;
    private final Long userCreateTime;
    private final String version;
    private final String versionAdScene;

    static {
        MbAdPlansBean$a mbAdPlansBean$a = new MbAdPlansBean$a();
        CREATOR = mbAdPlansBean$a;
    }

    public MbAdPlansBean(String string2, List list2, CtxAttributeConfig ctxAttributeConfig, String string3, String string4, String string5, Long l8, Integer n8, String string6) {
        Intrinsics.h(string6, "countryCode");
        this.version = string2;
        this.adPlans = list2;
        this.ctxAttributeConfig = ctxAttributeConfig;
        this.genre = string3;
        this.versionAdScene = string4;
        this.adSceneConfigData = string5;
        this.userCreateTime = l8;
        this.newUserAdShieldHour = n8;
        this.countryCode = string6;
    }

    public /* synthetic */ MbAdPlansBean(String string2, List list2, CtxAttributeConfig ctxAttributeConfig, String string3, String string4, String string5, Long l8, Integer n8, String string6, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? null : string2;
        n11 = n10 & 2;
        List list3 = n11 != 0 ? null : list2;
        n11 = n10 & 4;
        CtxAttributeConfig ctxAttributeConfig2 = n11 != 0 ? null : ctxAttributeConfig;
        n11 = n10 & 8;
        String string8 = n11 != 0 ? null : string3;
        n11 = n10 & 0x10;
        String string9 = n11 != 0 ? null : string4;
        n11 = n10 & 0x20;
        String string10 = n11 != 0 ? null : string5;
        n11 = n10 & 0x40;
        Long l9 = n11 != 0 ? null : l8;
        Integer n12 = (n10 &= 0x80) != 0 ? null : n8;
        this(string7, list3, ctxAttributeConfig2, string8, string9, string10, l9, n12, string6);
    }

    public static /* synthetic */ MbAdPlansBean copy$default(MbAdPlansBean mbAdPlansBean, String string2, List list2, CtxAttributeConfig ctxAttributeConfig, String string3, String string4, String string5, Long l8, Integer n8, String string6, int n9, Object object) {
        MbAdPlansBean mbAdPlansBean2 = mbAdPlansBean;
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? mbAdPlansBean.version : string2;
        int n12 = n10 & 2;
        List list3 = n12 != 0 ? mbAdPlansBean2.adPlans : list2;
        int n13 = n10 & 4;
        CtxAttributeConfig ctxAttributeConfig2 = n13 != 0 ? mbAdPlansBean2.ctxAttributeConfig : ctxAttributeConfig;
        int n14 = n10 & 8;
        String string8 = n14 != 0 ? mbAdPlansBean2.genre : string3;
        int n15 = n10 & 0x10;
        String string9 = n15 != 0 ? mbAdPlansBean2.versionAdScene : string4;
        int n16 = n10 & 0x20;
        String string10 = n16 != 0 ? mbAdPlansBean2.adSceneConfigData : string5;
        int n17 = n10 & 0x40;
        Long l9 = n17 != 0 ? mbAdPlansBean2.userCreateTime : l8;
        int n18 = n10 & 0x80;
        Integer n19 = n18 != 0 ? mbAdPlansBean2.newUserAdShieldHour : n8;
        String string11 = (n10 &= 0x100) != 0 ? mbAdPlansBean2.countryCode : string6;
        string2 = string7;
        list2 = list3;
        ctxAttributeConfig = ctxAttributeConfig2;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        l8 = l9;
        n8 = n19;
        string6 = string11;
        return mbAdPlansBean.copy(string7, list3, ctxAttributeConfig2, string8, string9, string10, l9, n19, string11);
    }

    public final String component1() {
        return this.version;
    }

    public final List component2() {
        return this.adPlans;
    }

    public final CtxAttributeConfig component3() {
        return this.ctxAttributeConfig;
    }

    public final String component4() {
        return this.genre;
    }

    public final String component5() {
        return this.versionAdScene;
    }

    public final String component6() {
        return this.adSceneConfigData;
    }

    public final Long component7() {
        return this.userCreateTime;
    }

    public final Integer component8() {
        return this.newUserAdShieldHour;
    }

    public final String component9() {
        return this.countryCode;
    }

    public final MbAdPlansBean copy(String string2, List list2, CtxAttributeConfig ctxAttributeConfig, String string3, String string4, String string5, Long l8, Integer n8, String string6) {
        Intrinsics.h(string6, "countryCode");
        MbAdPlansBean mbAdPlansBean = new MbAdPlansBean(string2, list2, ctxAttributeConfig, string3, string4, string5, l8, n8, string6);
        return mbAdPlansBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MbAdPlansBean;
        if (!bl2) {
            return false;
        }
        object = (MbAdPlansBean)object;
        Object object2 = this.version;
        Object object3 = ((MbAdPlansBean)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adPlans;
        object3 = ((MbAdPlansBean)object).adPlans;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ctxAttributeConfig;
        object3 = ((MbAdPlansBean)object).ctxAttributeConfig;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genre;
        object3 = ((MbAdPlansBean)object).genre;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.versionAdScene;
        object3 = ((MbAdPlansBean)object).versionAdScene;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.adSceneConfigData;
        object3 = ((MbAdPlansBean)object).adSceneConfigData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userCreateTime;
        object3 = ((MbAdPlansBean)object).userCreateTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.newUserAdShieldHour;
        object3 = ((MbAdPlansBean)object).newUserAdShieldHour;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object = ((MbAdPlansBean)object).countryCode;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getAdPlans() {
        return this.adPlans;
    }

    public final String getAdSceneConfigData() {
        return this.adSceneConfigData;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final CtxAttributeConfig getCtxAttributeConfig() {
        return this.ctxAttributeConfig;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Integer getNewUserAdShieldHour() {
        return this.newUserAdShieldHour;
    }

    public final Long getUserCreateTime() {
        return this.userCreateTime;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVersionAdScene() {
        return this.versionAdScene;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.version;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.adPlans;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ctxAttributeConfig;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CtxAttributeConfig)object).hashCode();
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
        object = this.versionAdScene;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.adSceneConfigData;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.userCreateTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.newUserAdShieldHour;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.countryCode.hashCode();
        return n9 + n10;
    }

    public final void setCtxAttributeConfig(CtxAttributeConfig ctxAttributeConfig) {
        this.ctxAttributeConfig = ctxAttributeConfig;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public String toString() {
        String string2 = this.version;
        List list2 = this.adPlans;
        CtxAttributeConfig ctxAttributeConfig = this.ctxAttributeConfig;
        String string3 = this.genre;
        String string4 = this.versionAdScene;
        String string5 = this.adSceneConfigData;
        Long l8 = this.userCreateTime;
        Integer n8 = this.newUserAdShieldHour;
        String string6 = this.countryCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MbAdPlansBean(version=");
        stringBuilder.append(string2);
        stringBuilder.append(", adPlans=");
        stringBuilder.append(list2);
        stringBuilder.append(", ctxAttributeConfig=");
        stringBuilder.append(ctxAttributeConfig);
        stringBuilder.append(", genre=");
        stringBuilder.append(string3);
        stringBuilder.append(", versionAdScene=");
        stringBuilder.append(string4);
        stringBuilder.append(", adSceneConfigData=");
        stringBuilder.append(string5);
        stringBuilder.append(", userCreateTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", newUserAdShieldHour=");
        stringBuilder.append(n8);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.version;
        parcel.writeString((String)((Object)iterator));
        iterator = this.adPlans;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                AdPlans adPlans2 = (AdPlans)iterator.next();
                adPlans2.writeToParcel(parcel, n8);
            }
        }
        iterator = this.ctxAttributeConfig;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CtxAttributeConfig)((Object)iterator)).writeToParcel(parcel, n8);
        }
        Object object = this.genre;
        parcel.writeString((String)object);
        object = this.versionAdScene;
        parcel.writeString((String)object);
        object = this.adSceneConfigData;
        parcel.writeString((String)object);
        object = this.userCreateTime;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.newUserAdShieldHour;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.countryCode;
        parcel.writeString((String)object);
    }
}

