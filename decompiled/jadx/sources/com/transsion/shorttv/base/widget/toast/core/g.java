package com.transsion.shorttv.base.widget.toast.core;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.transsion.shorttv.base.widget.toast.core.a;
import gs.b;
import gs.c;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public class g extends Handler implements b {

    /* renamed from: e  reason: collision with root package name */
    public static final a f65191e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Application f65192a;

    /* renamed from: b  reason: collision with root package name */
    private a f65193b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference f65194c;

    /* renamed from: d  reason: collision with root package name */
    private c f65195d;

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
        this.f65195d = cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r4.getApplicationInfo().targetSdkVersion < 30) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gs.a c(android.app.Application r4) {
        /*
            r3 = this;
            com.transsion.shorttv.base.widget.toast.core.a r0 = r3.f65193b
            kotlin.jvm.internal.Intrinsics.e(r0)
            android.app.Activity r0 = r0.a()
            if (r0 == 0) goto L_0x0011
            com.transsion.shorttv.base.widget.toast.core.b r1 = new com.transsion.shorttv.base.widget.toast.core.b
            r1.<init>(r0)
            goto L_0x0022
        L_0x0011:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 != r1) goto L_0x001d
            com.transsion.shorttv.base.widget.toast.core.d r1 = new com.transsion.shorttv.base.widget.toast.core.d
            r1.<init>(r4)
            goto L_0x0022
        L_0x001d:
            com.transsion.shorttv.base.widget.toast.core.e r1 = new com.transsion.shorttv.base.widget.toast.core.e
            r1.<init>(r4)
        L_0x0022:
            boolean r0 = r1 instanceof com.transsion.shorttv.base.widget.toast.core.b
            if (r0 != 0) goto L_0x0037
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L_0x0037
            kotlin.jvm.internal.Intrinsics.e(r4)
            android.content.pm.ApplicationInfo r0 = r4.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            if (r0 >= r2) goto L_0x0076
        L_0x0037:
            gs.c r0 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r0)
            android.view.View r4 = r0.createView(r4)
            r1.setView(r4)
            gs.c r4 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r4)
            int r4 = r4.getGravity()
            gs.c r0 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r0)
            int r0 = r0.getXOffset()
            gs.c r2 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r2)
            int r2 = r2.getYOffset()
            r1.setGravity(r4, r0, r2)
            gs.c r4 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r4)
            float r4 = r4.getHorizontalMargin()
            gs.c r0 = r3.f65195d
            kotlin.jvm.internal.Intrinsics.e(r0)
            float r0 = r0.getVerticalMargin()
            r1.setMargin(r4, r0)
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.base.widget.toast.core.g.c(android.app.Application):gs.a");
    }

    public void handleMessage(Message message) {
        gs.a aVar;
        Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
        WeakReference weakReference = this.f65194c;
        if (weakReference != null) {
            Intrinsics.e(weakReference);
            aVar = (gs.a) weakReference.get();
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
                gs.a c11 = c(this.f65192a);
                this.f65194c = new WeakReference(c11);
                Intrinsics.e(c11);
                c11.setDuration(d(charSequence));
                c11.setText(charSequence);
                c11.show();
                b(new hs.a());
            }
        } else if (i11 == 2 && aVar != null) {
            aVar.cancel();
        }
    }

    public void registerStrategy(Application application) {
        this.f65192a = application;
        a.C0746a aVar = a.f65177b;
        Intrinsics.e(application);
        this.f65193b = aVar.a(application);
    }
}
