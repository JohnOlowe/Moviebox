/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena;

import android.os.IBinder;
import android.os.Parcel;
import com.transsion.athena.athena;
import com.transsion.athena.athena$athena;
import com.transsion.athena.data.TrackData;

class athena$athena$athena
implements athena {
    private IBinder a;

    athena$athena$athena(IBinder iBinder) {
        this.a = iBinder;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string2, TrackData object, long l8) {
        Throwable throwable2;
        Parcel parcel;
        Parcel parcel2;
        block5: {
            int n8;
            block4: {
                block3: {
                    parcel2 = Parcel.obtain();
                    parcel = Parcel.obtain();
                    String string3 = "com.transsion.athena.IAthenaTrackInterface";
                    try {
                        parcel2.writeInterfaceToken(string3);
                        parcel2.writeString(string2);
                        n8 = 1;
                        string3 = null;
                        if (object == null) break block3;
                        parcel2.writeInt(n8);
                        ((TrackData)object).writeToParcel(parcel2, 0);
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                parcel2.writeInt(0);
            }
            parcel2.writeLong(l8);
            object = this.a;
            n8 = object.transact(n8, parcel2, parcel, 0) ? 1 : 0;
            if (n8 == 0) {
                n8 = athena$athena.a;
            }
            parcel.readException();
            parcel.recycle();
            parcel2.recycle();
            return;
        }
        parcel.recycle();
        parcel2.recycle();
        throw throwable2;
    }

    public IBinder asBinder() {
        return this.a;
    }
}

