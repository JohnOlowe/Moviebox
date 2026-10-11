/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.transsion.athena.athena;
import com.transsion.athena.athena$athena$athena;
import com.transsion.athena.data.TrackData;

public abstract class athena$athena
extends Binder
implements athena {
    public static final /* synthetic */ int a;

    public athena$athena() {
        this.attachInterface(this, "com.transsion.athena.IAthenaTrackInterface");
    }

    public static athena a(IBinder iBinder) {
        boolean bl;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterface = iBinder.queryLocalInterface("com.transsion.athena.IAthenaTrackInterface");
        if (iInterface != null && (bl = iInterface instanceof athena)) {
            return (athena)iInterface;
        }
        iInterface = new athena$athena$athena(iBinder);
        return iInterface;
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int n8, Parcel parcel, Parcel parcel2, int n9) {
        TrackData trackData;
        String string2 = "com.transsion.athena.IAthenaTrackInterface";
        int n10 = 1;
        if (n8 != n10) {
            int n11 = 1598968902;
            if (n8 != n11) {
                return super.onTransact(n8, parcel, parcel2, n9);
            }
            parcel2.writeString(string2);
            return n10;
        }
        parcel.enforceInterface(string2);
        String string3 = parcel.readString();
        n9 = parcel.readInt();
        if (n9 != 0) {
            trackData = (TrackData)TrackData.CREATOR.createFromParcel(parcel);
        } else {
            n9 = 0;
            trackData = null;
        }
        long l8 = parcel.readLong();
        this.a(string3, trackData, l8);
        parcel2.writeNoException();
        return n10;
    }
}

