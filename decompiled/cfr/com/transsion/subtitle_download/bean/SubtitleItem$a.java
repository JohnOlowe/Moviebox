/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.subtitle_download.bean.SubtitleItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleItem$a
implements Parcelable.Creator {
    public final SubtitleItem a(Parcel object) {
        SubtitleItem subtitleItem;
        Object object2;
        Number number;
        Number number2;
        Long l8;
        Serializable serializable;
        Long l9;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Long l10 = null;
        if (n8 == 0) {
            l9 = null;
        } else {
            long l11 = ((Parcel)object).readLong();
            l9 = serializable = Long.valueOf(l11);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            l8 = null;
        } else {
            long l12 = ((Parcel)object).readLong();
            l8 = serializable = Long.valueOf(l12);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            number2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            number2 = serializable = Integer.valueOf(n8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            number = null;
        } else {
            n8 = ((Parcel)object).readInt();
            number = serializable = Integer.valueOf(n8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = n8;
            object2 = serializable;
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        serializable = subtitleItem;
        l10 = l9;
        l9 = l8;
        l8 = number2;
        number2 = number;
        number = object2;
        object2 = object;
        subtitleItem = new SubtitleItem(string2, string3, string4, string5, string6, l10, l9, (Integer)((Object)l8), (Integer)number2, (Integer)number, (Integer)object);
        return subtitleItem;
    }

    public final SubtitleItem[] b(int n8) {
        return new SubtitleItem[n8];
    }
}

