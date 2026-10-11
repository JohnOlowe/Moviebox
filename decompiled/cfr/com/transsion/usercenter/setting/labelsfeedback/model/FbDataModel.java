/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.therouter.TheRouter;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel$a;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class FbDataModel
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final FBContact contact;
    private String content;
    private String imagePath;
    private Integer innerSelectedIndex;
    private transient List options;
    private final String pageName;
    private Integer selectedId;
    private Integer selectedIndex;
    private final String subjectId;
    private String tempBucket;
    private final FbTvData tv;
    private final String ugcVideoId;

    static {
        FbDataModel$a fbDataModel$a = new FbDataModel$a();
        CREATOR = fbDataModel$a;
    }

    public FbDataModel(FbTvData object, String string2, String string3, FBContact fBContact, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(fBContact, "contact");
        this.tv = object;
        this.pageName = string2;
        this.subjectId = string3;
        this.contact = fBContact;
        this.selectedIndex = n8;
        this.selectedId = n9;
        this.innerSelectedIndex = n10;
        this.content = string4;
        this.imagePath = string5;
        this.ugcVideoId = string6;
        this.tempBucket = string7;
        this.options = object = CollectionsKt.l();
    }

    public /* synthetic */ FbDataModel(FbTvData fbTvData, String string2, String string3, FBContact fBContact, Integer n8, Integer n9, Integer n10, String string4, String string5, String string6, String string7, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11;
        int n13 = n11 & 0x10;
        Integer n14 = n13 != 0 ? null : n8;
        n13 = n12 & 0x20;
        Integer n15 = n13 != 0 ? null : n9;
        n13 = n12 & 0x40;
        Integer n16 = n13 != 0 ? null : n10;
        n13 = n12 & 0x80;
        String string8 = n13 != 0 ? null : string4;
        n13 = n12 & 0x100;
        String string9 = n13 != 0 ? null : string5;
        n13 = n12 & 0x200;
        String string10 = n13 != 0 ? null : string6;
        String string11 = (n12 &= 0x400) != 0 ? null : string7;
        this(fbTvData, string2, string3, fBContact, n14, n15, n16, string8, string9, string10, string11);
    }

    public static /* synthetic */ void getOptions$annotations() {
    }

    public final int describeContents() {
        return 0;
    }

    public final void fillOption(List object) {
        Intrinsics.h(object, "options");
        this.options = object;
        int n8 = 0;
        Object object2 = new Object[]{};
        Object object3 = ILoginApi.class;
        object2 = (ILoginApi)TheRouter.d(object3, (Object[])object2);
        if (object2 != null && (object3 = this.contact.getCountry()) == null) {
            object3 = this.contact;
            object2 = object2.e();
            ((FBContact)object3).setCountry((Country)object2);
        }
        if ((object2 = this.selectedIndex) != null) {
            n8 = ((Number)object2).intValue();
            object = (FbOption)object.get(n8);
            object2 = this.innerSelectedIndex;
            ((FbOption)object).setSelectedIndex((Integer)object2);
        }
    }

    public final boolean getCanSubmit() {
        int n8;
        Object object = this.content;
        boolean bl = false;
        if (object != null) {
            n8 = ((String)object).length();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 > 0 || (object = this.selectedId) != null) {
            bl = true;
        }
        return bl;
    }

    public final FBContact getContact() {
        return this.contact;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final Integer getInnerSelectedIndex() {
        return this.innerSelectedIndex;
    }

    public final List getOptions() {
        return this.options;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final Integer getSelectedId() {
        return this.selectedId;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public final Integer getTips() {
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            return R$string.user_setting_feedback_upload_fail;
        }
        object = this.contact;
        bl = ((FBContact)object).getNeedCountry();
        if (bl) {
            return R$string.feedback_please_input_country_code;
        }
        return null;
    }

    public final FbTvData getTv() {
        return this.tv;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setImagePath(String string2) {
        this.imagePath = string2;
    }

    public final void setInnerSelectedIndex(Integer n8) {
        this.innerSelectedIndex = n8;
    }

    public final void setOptions(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.options = list2;
    }

    public final void setSelectedId(Integer n8) {
        this.selectedId = n8;
    }

    public final void setSelectedIndex(Integer n8) {
        this.selectedIndex = n8;
    }

    public final void setTempBucket(String string2) {
        this.tempBucket = string2;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.tv;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((FbTvData)object).writeToParcel(parcel, n8);
        }
        object = this.pageName;
        parcel.writeString((String)object);
        object = this.subjectId;
        parcel.writeString((String)object);
        object = this.contact;
        ((FBContact)object).writeToParcel(parcel, n8);
        Object object2 = this.selectedIndex;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.selectedId;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.innerSelectedIndex;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object2;
            parcel.writeInt(n8);
        }
        object2 = this.content;
        parcel.writeString((String)object2);
        object2 = this.imagePath;
        parcel.writeString((String)object2);
        object2 = this.ugcVideoId;
        parcel.writeString((String)object2);
        object2 = this.tempBucket;
        parcel.writeString((String)object2);
    }
}

