/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class AdvertisingIdClient$AdvertisingInterface
implements IInterface {
    private IBinder binder;

    public AdvertisingIdClient$AdvertisingInterface(IBinder iBinder) {
        this.binder = iBinder;
    }

    public IBinder asBinder() {
        return this.binder;
    }

    public String getId() {
        Parcel parcel = Parcel.obtain();
        Parcel parcel2 = Parcel.obtain();
        Object object = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
        try {
            parcel.writeInterfaceToken((String)object);
            object = this.binder;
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

    public boolean isLimitAdTrackingEnabled(boolean bl) {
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
        IBinder throwable = this.binder;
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
}

