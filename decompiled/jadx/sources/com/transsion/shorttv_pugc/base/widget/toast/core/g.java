package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.transsion.shorttv_pugc.base.widget.toast.core.a;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.b;
import lt.c;

/* compiled from: source */
public class g extends Handler implements b {

    /* renamed from: e  reason: collision with root package name */
    public static final a f66172e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Application f66173a;

    /* renamed from: b  reason: collision with root package name */
    private a f66174b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference f66175c;

    /* renamed from: d  reason: collision with root package name */
    private c f66176d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g() {
        super(Looper.getMainLooper());
    }

    private final int d(CharSequence charSequence) {
        if (charSequence.length() > 20) {
            return 1;
        }
        return 0;
    }

    public void a(CharSequence charSequence) {
        removeMessages(1);
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = charSequence;
        sendMessageDelayed(obtain, 200);
    }

    public void b(c cVar) {
        this.f66176d = cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r4.getApplicationInfo().targetSdkVersion < 30) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public lt.a c(android.app.Application r4) {
        /*
            r3 = this;
            com.transsion.shorttv_pugc.base.widget.toast.core.a r0 = r3.f66174b
            kotlin.jvm.internal.Intrinsics.e(r0)
            android.app.Activity r0 = r0.a()
            if (r0 == 0) goto L_0x0011
            com.transsion.shorttv_pugc.base.widget.toast.core.b r1 = new com.transsion.shorttv_pugc.base.widget.toast.core.b
            r1.<init>(r0)
            goto L_0x0022
        L_0x0011:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 != r1) goto L_0x001d
            com.transsion.shorttv_pugc.base.widget.toast.core.d r1 = new com.transsion.shorttv_pugc.base.widget.toast.core.d
            r1.<init>(r4)
            goto L_0x0022
        L_0x001d:
            com.transsion.shorttv_pugc.base.widget.toast.core.e r1 = new com.transsion.shorttv_pugc.base.widget.toast.core.e
            r1.<init>(r4)
        L_0x0022:
            boolean r0 = r1 instanceof com.transsion.shorttv_pugc.base.widget.toast.core.b
            if (r0 != 0) goto L_0x0037
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L_0x0037
            kotlin.jvm.internal.Intrinsics.e(r4)
            android.content.pm.ApplicationInfo r0 = r4.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 >= r2) goto L_0x0076
        L_0x0037:
            lt.c r0 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r0)
            android.view.View r4 = r0.createView(r4)
            r1.setView(r4)
            lt.c r4 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r4)
            int r4 = r4.getGravity()
            lt.c r0 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r0)
            int r0 = r0.getXOffset()
            lt.c r2 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r2)
            int r2 = r2.getYOffset()
            r1.setGravity(r4, r0, r2)
            lt.c r4 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r4)
            float r4 = r4.getHorizontalMargin()
            lt.c r0 = r3.f66176d
            kotlin.jvm.internal.Intrinsics.e(r0)
            float r0 = r0.getVerticalMargin()
            r1.setMargin(r4, r0)
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.base.widget.toast.core.g.c(android.app.Application):lt.a");
    }

    public void handleMessage(Message message) {
        lt.a aVar;
        Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
        WeakReference weakReference = this.f66175c;
        if (weakReference != null) {
            Intrinsics.e(weakReference);
            aVar = (lt.a) weakReference.get();
        } else {
            aVar = null;
        }
        int i11 = message.what;
        if (i11 == 1) {
            Object obj = message.obj;
            if (obj instanceof CharSequence) {
                Intrinsics.f(obj, "null cannot be cast to non-null type kotlin.CharSequence");
                CharSequence charSequence = (CharSequence) obj;
                if (aVar != null) {
                    aVar.cancel();
                }
                lt.a c11 = c(this.f66173a);
                this.f66175c = new WeakReference(c11);
                Intrinsics.e(c11);
                c11.setDuration(d(charSequence));
                c11.setText(charSequence);
                c11.show();
                b(new mt.a());
            }
        } else if (i11 == 2 && aVar != null) {
            aVar.cancel();
        }
    }

    public void registerStrategy(Application application) {
        this.f66173a = application;
        a.C0755a aVar = a.f66158b;
        Intrinsics.e(application);
        this.f66174b = aVar.a(application);
    }
}
