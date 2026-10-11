package com.transsion.athena;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.transsion.athena.data.TrackData;

/* compiled from: source */
public interface athena extends IInterface {
    void a(String str, TrackData trackData, long j11) throws RemoteException;

    /* renamed from: com.transsion.athena.athena$athena  reason: collision with other inner class name */
    /* compiled from: source */
    public static abstract class C0661athena extends Binder implements athena {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f51872a = 0;

        /* renamed from: com.transsion.athena.athena$athena$athena  reason: collision with other inner class name */
        /* compiled from: source */
        private static class C0662athena implements athena {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f51873a;

            C0662athena(IBinder iBinder) {
                this.f51873a = iBinder;
            }

            public void a(String str, TrackData trackData, long j11) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.athena.IAthenaTrackInterface");
                    obtain.writeString(str);
                    if (trackData != null) {
                        obtain.writeInt(1);
                        trackData.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j11);
                    if (!this.f51873a.transact(1, obtain, obtain2, 0)) {
                        int i11 = C0661athena.f51872a;
                    }
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th2) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th2;
                }
            }

            public IBinder asBinder() {
                return this.f51873a;
            }
        }

        public C0661athena() {
            attachInterface(this, "com.transsion.athena.IAthenaTrackInterface");
        }

        public static athena a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.transsion.athena.IAthenaTrackInterface");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof athena)) {
                return new C0662athena(iBinder);
            }
            return (athena) queryLocalInterface;
        }

        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            TrackData trackData;
            if (i11 == 1) {
                parcel.enforceInterface("com.transsion.athena.IAthenaTrackInterface");
                String readString = parcel.readString();
                if (parcel.readInt() != 0) {
                    trackData = TrackData.CREATOR.createFromParcel(parcel);
                } else {
                    trackData = null;
                }
                a(readString, trackData, parcel.readLong());
                parcel2.writeNoException();
                return true;
            } else if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            } else {
                parcel2.writeString("com.transsion.athena.IAthenaTrackInterface");
                return true;
            }
        }

        public IBinder asBinder() {
            return this;
        }
    }
}
