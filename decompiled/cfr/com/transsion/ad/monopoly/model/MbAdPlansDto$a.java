/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.monopoly.model.MbAdPlansDto;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdPlansDto$a
implements Parcelable.Creator {
    public final MbAdPlansDto a(Parcel object) {
        MbAdPlansBean mbAdPlansBean;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            mbAdPlansBean = null;
        } else {
            mbAdPlansBean = (MbAdPlansBean)MbAdPlansBean.CREATOR.createFromParcel((Parcel)object);
        }
        mbAdPlansBean = mbAdPlansBean;
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        MbAdPlansDto mbAdPlansDto = new MbAdPlansDto(string2, mbAdPlansBean, string3, (String)object);
        return mbAdPlansDto;
    }

    public final MbAdPlansDto[] b(int n8) {
        return new MbAdPlansDto[n8];
    }
}

