/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.subtitle_download.bean.SubtitleItem;
import com.transsion.subtitle_download.bean.SubtitleListBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleListBean$a
implements Parcelable.Creator {
    public final SubtitleListBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = SubtitleItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        SubtitleListBean subtitleListBean = new SubtitleListBean(string2, (List)object);
        return subtitleListBean;
    }

    public final SubtitleListBean[] b(int n8) {
        return new SubtitleListBean[n8];
    }
}

