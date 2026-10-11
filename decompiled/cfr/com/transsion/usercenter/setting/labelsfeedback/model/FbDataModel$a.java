/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import kotlin.jvm.internal.Intrinsics;

public final class FbDataModel$a
implements Parcelable.Creator {
    public final FbDataModel a(Parcel object) {
        FbDataModel fbDataModel;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        FbTvData fbTvData = null;
        if (n8 == 0) {
            n8 = 0;
            object5 = null;
        } else {
            object5 = FbTvData.CREATOR.createFromParcel((Parcel)object);
        }
        Object object6 = object5;
        object6 = (FbTvData)object5;
        String string2 = ((Parcel)object).readString();
        Object object7 = ((Parcel)object).readString();
        Object object8 = object5 = FBContact.CREATOR.createFromParcel((Parcel)object);
        object8 = (FBContact)object5;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object4 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object4 = object5 = Integer.valueOf(n8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = object5 = Integer.valueOf(n8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = object5 = Integer.valueOf(n8);
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Object object9 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object5 = fbDataModel;
        fbTvData = object6;
        object6 = string2;
        string2 = object7;
        object7 = object8;
        object8 = object4;
        object4 = object3;
        object3 = object2;
        object2 = string3;
        string3 = string4;
        string4 = object9;
        object9 = object;
        fbDataModel = new FbDataModel(fbTvData, (String)object6, string2, (FBContact)object7, (Integer)object8, (Integer)object4, (Integer)object3, (String)object2, string3, string4, (String)object);
        return fbDataModel;
    }

    public final FbDataModel[] b(int n8) {
        return new FbDataModel[n8];
    }
}

