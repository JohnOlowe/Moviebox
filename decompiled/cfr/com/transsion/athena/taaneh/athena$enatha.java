/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

final class athena$enatha
implements IInterface {
    private IBinder a;

    athena$enatha(IBinder iBinder) {
        this.a = iBinder;
    }

    public String a() {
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

    boolean a(boolean bl) {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        String string2 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
        try {
            parcel.writeInterfaceToken(string2);
        }
        catch (Throwable throwable) {
            parcel2.recycle();
            parcel.recycle();
            throw throwable;
        }
        parcel.writeInt(bl ? 1 : 0);
        IBinder throwable = this.a;
        int n8 = 2;
        boolean bl2 = false;
        throwable.transact(n8, parcel, parcel2, 0);
        parcel2.readException();
        int n9 = parcel2.readInt();
        if (n9 != 0) {
            bl2 = true;
        }
        parcel2.recycle();
        parcel.recycle();
        return bl2;
    }

    public IBinder asBinder() {
        return this.a;
    }
}

