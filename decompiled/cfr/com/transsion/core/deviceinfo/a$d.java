/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.deviceinfo;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

final class a$d
implements IInterface {
    private IBinder a;

    a$d(IBinder iBinder) {
        this.a = iBinder;
    }

    public IBinder asBinder() {
        return this.a;
    }

    public String getId() {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        Object object = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
        try {
            parcel.writeInterfaceToken((String)object);
            object = this.a;
            int n8 = 1;
            object.transact(n8, parcel, parcel2, 0);
            parcel2.readException();
            object = parcel2.readString();
            return object;
        }
        finally {
            parcel2.recycle();
            parcel.recycle();
        }
    }

    boolean isLimitAdTrackingEnabled(boolean bl) {
        boolean bl2;
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        String string2 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
        try {
            parcel.writeInterfaceToken(string2);
            bl2 = true;
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel.writeInt(bl ? 1 : 0);
        IBinder throwable = this.a;
        int n8 = 2;
        throwable.transact(n8, parcel, parcel2, 0);
        parcel2.readException();
        int n9 = parcel2.readInt();
        if (n9 == 0) {
            bl2 = false;
            string2 = null;
        }
        parcel2.recycle();
        parcel.recycle();
        return bl2;
    }
}

