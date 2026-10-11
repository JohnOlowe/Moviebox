package com.transsion.core.deviceinfo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: source */
abstract class a {

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f53203a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f53204b;

        b(String str, boolean z10) {
            this.f53203a = str;
            this.f53204b = z10;
        }

        public String a() {
            return this.f53203a;
        }
    }

    /* compiled from: source */
    private static final class c implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        boolean f53205a;

        /* renamed from: b  reason: collision with root package name */
        private final LinkedBlockingQueue f53206b;

        private c() {
            this.f53205a = false;
            this.f53206b = new LinkedBlockingQueue(1);
        }

        public IBinder a() {
            if (!this.f53205a) {
                this.f53205a = true;
                return (IBinder) this.f53206b.take();
            }
            throw new IllegalStateException();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (this.f53206b.size() == 0) {
                    this.f53206b.put(iBinder);
                }
            } catch (Exception unused) {
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
            try {
                this.f53206b.clear();
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: source */
    private static final class d implements IInterface {

        /* renamed from: a  reason: collision with root package name */
        private IBinder f53207a;

        d(IBinder iBinder) {
            this.f53207a = iBinder;
        }

        public IBinder asBinder() {
            return this.f53207a;
        }

        public String getId() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f53207a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isLimitAdTrackingEnabled(boolean z10) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z11 = true;
                obtain.writeInt(z10 ? 1 : 0);
                this.f53207a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z11 = false;
                }
                return z11;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    static b a(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, cVar, 1)) {
                try {
                    d dVar = new d(cVar.a());
                    b bVar = new b(dVar.getId(), dVar.isLimitAdTrackingEnabled(true));
                    context.unbindService(cVar);
                    return bVar;
                } catch (Exception e11) {
                    throw e11;
                } catch (Throwable th2) {
                    context.unbindService(cVar);
                    throw th2;
                }
            } else {
                throw new IOException("Google Play connection failed");
            }
        } else {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }
}
