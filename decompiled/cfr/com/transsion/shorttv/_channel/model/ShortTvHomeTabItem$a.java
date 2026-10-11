/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvHomeTabItem;
import com.transsion.shorttv._channel.model.ShortTvNameImage;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvHomeTabItem$a
implements Parcelable.Creator {
    public final ShortTvHomeTabItem a(Parcel object) {
        ShortTvHomeTabItem shortTvHomeTabItem;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Object object4 = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n8);
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = ShortTvNameImage.CREATOR.createFromParcel((Parcel)object);
        }
        Object object6 = object2;
        object6 = (ShortTvNameImage)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = ShortTvNameImage.CREATOR;
            object4 = object2.createFromParcel((Parcel)object);
        }
        Object object7 = object4;
        object7 = (ShortTvNameImage)object4;
        object = ((Parcel)object).readString();
        object2 = shortTvHomeTabItem;
        object4 = object3;
        object3 = string3;
        string3 = string4;
        string4 = object5;
        object5 = object6;
        object6 = object7;
        object7 = object;
        shortTvHomeTabItem = new ShortTvHomeTabItem(string2, (Integer)object4, (String)object3, string3, string4, (ShortTvNameImage)object5, (ShortTvNameImage)object6, (String)object);
        return shortTvHomeTabItem;
    }

    public final ShortTvHomeTabItem[] b(int n8) {
        return new ShortTvHomeTabItem[n8];
    }
}

