/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.jvm.internal.Intrinsics;

public final class AdMaterialList$b
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final AdMaterialList a(Parcel parcel) {
        AdMaterialList adMaterialList2;
        void var12_24;
        void var11_17;
        float f9;
        Object object;
        Object object2 = parcel;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        int n8 = parcel.readInt();
        Object var12_22 = null;
        if (n8 == 0) {
            boolean bl = false;
            object = null;
            f9 = 0.0f;
        } else {
            object = MbAdImage.CREATOR.createFromParcel(parcel);
        }
        Parcelable parcelable = object;
        parcelable = (MbAdImage)object;
        int n9 = parcel.readInt();
        if (n9 == 0) {
            boolean bl = false;
            object = null;
            f9 = 0.0f;
        } else {
            object = MbAdVideo.CREATOR.createFromParcel((Parcel)object2);
        }
        MbAdImage mbAdImage = object;
        MbAdVideo mbAdVideo = (MbAdVideo)object;
        int n10 = parcel.readInt();
        if (n10 != 0) {
            boolean bl = true;
            f9 = Float.MIN_VALUE;
        } else {
            boolean bl = false;
            f9 = 0.0f;
            object = null;
        }
        void var17_31 = var11_17;
        int n11 = parcel.readInt();
        if (n11 == 0) {
            boolean bl = false;
            object = null;
            f9 = 0.0f;
        } else {
            object = RecommendInfo.CREATOR.createFromParcel((Parcel)object2);
        }
        MbAdImage mbAdImage2 = object;
        RecommendInfo recommendInfo = (RecommendInfo)object;
        int n12 = parcel.readInt();
        if (n12 != 0) {
            object = PsLinkAdPlan.CREATOR;
            Object t8 = object.createFromParcel((Parcel)object2);
        }
        Object object3 = var12_24;
        object3 = (PsLinkAdPlan)var12_24;
        object2 = parcel.readString();
        object = adMaterialList2;
        MbAdImage mbAdImage3 = parcelable;
        parcelable = mbAdVideo;
        RecommendInfo recommendInfo2 = recommendInfo;
        PsLinkAdPlan psLinkAdPlan = object3;
        object3 = object2;
        return new AdMaterialList(string2, string3, string4, string5, string6, string7, string8, mbAdImage3, mbAdVideo, (boolean)var17_31, recommendInfo2, psLinkAdPlan, (String)object2);
    }

    public final AdMaterialList[] b(int n8) {
        return new AdMaterialList[n8];
    }
}

