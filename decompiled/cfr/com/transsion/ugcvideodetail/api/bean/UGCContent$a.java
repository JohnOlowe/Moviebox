/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class UGCContent$a
implements Parcelable.Creator {
    public final UGCContent a(Parcel object) {
        UGCContent uGCContent;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        Object object2 = ((Parcel)object).readSerializable();
        Serializable serializable = object2;
        serializable = (UGCVideo)object2;
        int n8 = ((Parcel)object).readInt();
        Object object3 = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = UGCCollection.CREATOR.createFromParcel((Parcel)object);
        }
        Object object4 = object2;
        object4 = (UGCCollection)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = UGCVerticalRank.CREATOR.createFromParcel((Parcel)object);
        }
        Object object5 = object2;
        object5 = (UGCVerticalRank)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = UGCVideoHashTag.CREATOR;
            object3 = object2.createFromParcel((Parcel)object);
        }
        object = object3;
        object = (UGCVideoHashTag)object3;
        object2 = uGCContent;
        object3 = object4;
        object4 = object5;
        object5 = object;
        uGCContent = new UGCContent(string2, (UGCVideo)serializable, (UGCCollection)object3, (UGCVerticalRank)object4, (UGCVideoHashTag)object);
        return uGCContent;
    }

    public final UGCContent[] b(int n8) {
        return new UGCContent[n8];
    }
}

