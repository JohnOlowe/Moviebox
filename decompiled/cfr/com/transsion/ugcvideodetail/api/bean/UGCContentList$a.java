/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCContentList$a
implements Parcelable.Creator {
    public final UGCContentList a(Parcel object) {
        Intrinsics.h(object, "parcel");
        Pager pager = (Pager)((Parcel)object).readSerializable();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = UGCContent.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        UGCContentList uGCContentList = new UGCContentList(pager, (List)object);
        return uGCContentList;
    }

    public final UGCContentList[] b(int n8) {
        return new UGCContentList[n8];
    }
}

