/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleDownloadTable$a
implements Parcelable.Creator {
    public final SubtitleDownloadTable a(Parcel parcel) {
        SubtitleDownloadTable subtitleDownloadTable;
        Number number;
        Long l8;
        Serializable serializable;
        Long l9;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int n9 = parcel.readInt();
        Long l10 = null;
        if (n9 == 0) {
            l9 = null;
        } else {
            long l11 = parcel.readLong();
            l9 = serializable = Long.valueOf(l11);
        }
        n9 = parcel.readInt();
        if (n9 == 0) {
            l8 = null;
        } else {
            long l12 = parcel.readLong();
            l8 = serializable = Long.valueOf(l12);
        }
        n9 = parcel.readInt();
        if (n9 == 0) {
            number = null;
        } else {
            n9 = parcel.readInt();
            number = serializable = Integer.valueOf(n9);
        }
        int n10 = parcel.readInt();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        int n11 = parcel.readInt();
        int n12 = parcel.readInt();
        int n13 = parcel.readInt();
        String string10 = parcel.readString();
        int n14 = parcel.readInt();
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        String string13 = parcel.readString();
        String string14 = parcel.readString();
        int n15 = parcel.readInt();
        String string15 = parcel.readString();
        String string16 = parcel.readString();
        String string17 = parcel.readString();
        serializable = subtitleDownloadTable;
        l10 = l9;
        l9 = l8;
        l8 = number;
        subtitleDownloadTable = new SubtitleDownloadTable(string2, n8, string3, string4, string5, string6, l10, l9, (Integer)number, n10, string7, string8, string9, n11, n12, n13, string10, n14, string11, string12, string13, string14, n15, string15, string16, string17);
        return subtitleDownloadTable;
    }

    public final SubtitleDownloadTable[] b(int n8) {
        return new SubtitleDownloadTable[n8];
    }
}

