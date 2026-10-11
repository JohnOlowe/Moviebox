/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.LiveListItem;
import com.transsion.shorttv_pugc.bean.TeamInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class LiveListItem$a
implements Parcelable.Creator {
    public final LiveListItem a(Parcel object) {
        LiveListItem liveListItem;
        Object object2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        Object object3 = ((Parcel)object).readSerializable();
        Serializable serializable = object3;
        serializable = (Image)object3;
        int n8 = ((Parcel)object).readInt();
        Object object4 = null;
        if (n8 == 0) {
            object2 = null;
        } else {
            long l8 = ((Parcel)object).readLong();
            object2 = object3 = Long.valueOf(l8);
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = TeamInfo.CREATOR.createFromParcel((Parcel)object);
        }
        Object object6 = object3;
        object6 = (TeamInfo)object3;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object3 = TeamInfo.CREATOR;
            object4 = object3.createFromParcel((Parcel)object);
        }
        Object object7 = object4;
        object7 = (TeamInfo)object4;
        object = ((Parcel)object).readString();
        object3 = liveListItem;
        object4 = object2;
        object2 = string3;
        string3 = string4;
        string4 = object5;
        object5 = object6;
        object6 = object7;
        object7 = object;
        liveListItem = new LiveListItem(string2, (Image)serializable, (Long)object4, (String)object2, string3, string4, (TeamInfo)object5, (TeamInfo)object6, (String)object);
        return liveListItem;
    }

    public final LiveListItem[] b(int n8) {
        return new LiveListItem[n8];
    }
}

