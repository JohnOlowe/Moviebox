/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.player.mediasession.MediaItem;
import kotlin.jvm.internal.Intrinsics;

public final class MediaItem$b
implements Parcelable.Creator {
    public final MediaItem a(Parcel parcel) {
        MediaItem mediaItem;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Long l8;
        Object object5 = parcel;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n8 = parcel.readInt();
        Long l9 = null;
        if (!n8) {
            l8 = null;
        } else {
            long l10 = parcel.readLong();
            object4 = l10;
            l8 = object4;
        }
        n8 = parcel.readInt();
        if (!n8) {
            object3 = null;
        } else {
            long l11 = parcel.readLong();
            object3 = object4 = Long.valueOf(l11);
        }
        Object object6 = parcel.readString();
        object4 = MediaItem.class;
        Object object7 = ((Class)object4).getClassLoader();
        object7 = (PendingIntent)((Parcel)object5).readParcelable((ClassLoader)object7);
        object4 = ((Class)object4).getClassLoader();
        Object object8 = object4 = ((Parcel)object5).readParcelable((ClassLoader)object4);
        object8 = (Intent)object4;
        String string5 = parcel.readString();
        Object object9 = parcel.readString();
        n8 = parcel.readInt();
        int n9 = 0;
        int n10 = 1;
        if (!n8) {
            object2 = null;
        } else {
            n8 = parcel.readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object2 = object4 = Boolean.valueOf(n8 != 0);
        }
        String string6 = parcel.readString();
        n8 = parcel.readInt();
        if (!n8) {
            n10 = 0;
            object = null;
        } else {
            n8 = parcel.readInt();
            if (n8) {
                n9 = n10;
            }
            object = object4 = Boolean.valueOf(n9 != 0);
        }
        object5 = parcel.readString();
        object4 = mediaItem;
        l9 = l8;
        l8 = object3;
        object3 = object6;
        object6 = object7;
        object7 = object8;
        object8 = string5;
        string5 = object9;
        object9 = object2;
        object2 = object5;
        mediaItem = new MediaItem(string2, string3, string4, l9, l8, (String)object3, (PendingIntent)object6, (Intent)object7, (String)object8, string5, (Boolean)object9, string6, (Boolean)object, (String)object5);
        return mediaItem;
    }

    public final MediaItem[] b(int n8) {
        return new MediaItem[n8];
    }
}

