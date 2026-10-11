package com.transsion.shorttv.base.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f65079a = e.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f65080b;

    /* renamed from: c  reason: collision with root package name */
    private View f65081c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f65082d = true;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f65083e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f65084f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f65085g;

    /* renamed from: h  reason: collision with root package name */
    private GestureDetector f65086h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public a f65087i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f65088j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public View f65089k;

    /* renamed from: l  reason: collision with root package name */
    private final GestureDetector.OnGestureListener f65090l = new c(this);

    /* compiled from: source */
    public interface a {
        void a();

        void b(float f11, float f12);

        void c(float f11, float f12);

        void d(float f11, float f12);

        void e();

        void onDoubleTap(MotionEvent motionEvent);

        void onLongPress(MotionEvent motionEvent);
    }

    /* compiled from: source */
    public static final class b implements GestureDetector.OnDoubleTapListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f65091a;

        b(e eVar) {
            this.f65091a = eVar;
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f65091a.f65087i;
            if (b11 == null) {
                return false;
            }
            b11.onDoubleTap(motionEvent);
            return false;
        }

        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            return false;
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f65091a.f65087i;
            if (b11 == null) {
                return false;
            }
            b11.a();
            return false;
        }
    }

    /* compiled from: source */
    public static final class c implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        private float f65092a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f65093b;

        c(e eVar) {
            this.f65093b = eVar;
        }

        public boolean onDown(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f65092a = motionEvent.getX();
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            return false;
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f65093b.f65087i;
            if (b11 != null) {
                b11.onLongPress(motionEvent);
            }
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            if (!this.f65093b.f65082d || motionEvent == null) {
                return false;
            }
            if (Math.abs(f11) <= Math.abs(f12)) {
                boolean unused = this.f65093b.f65083e;
            } else if (!this.f65093b.f65085g && !this.f65093b.f65084f) {
                this.f65093b.f65083e = true;
            }
            if (this.f65093b.f65083e) {
                a b11 = this.f65093b.f65087i;
                if (b11 != null) {
                    b11.b(motionEvent.getX(), motionEvent2.getX());
                }
            } else if (this.f65093b.f65088j) {
                e eVar = this.f65093b;
                View d11 = eVar.f65089k;
                Intrinsics.e(d11);
                if (eVar.o(d11, (int) this.f65092a)) {
                    this.f65093b.f65085g = true;
                    a b12 = this.f65093b.f65087i;
                    if (b12 != null) {
                        b12.c(motionEvent.getY(), motionEvent2.getY());
                    }
                } else {
                    e eVar2 = this.f65093b;
                    View d12 = eVar2.f65089k;
                    Intrinsics.e(d12);
                    if (eVar2.q(d12, (int) this.f65092a)) {
                        this.f65093b.f65084f = true;
                        a b13 = this.f65093b.f65087i;
                        if (b13 != null) {
                            b13.d(motionEvent.getY(), motionEvent2.getY());
                        }
                    }
                }
            } else if (this.f65093b.n((int) this.f65092a)) {
                this.f65093b.f65085g = true;
                a b14 = this.f65093b.f65087i;
                if (b14 != null) {
                    b14.c(motionEvent.getY(), motionEvent2.getY());
                }
            } else if (this.f65093b.p((int) this.f65092a)) {
                this.f65093b.f65084f = true;
                a b15 = this.f65093b.f65087i;
                if (b15 != null) {
                    b15.d(motionEvent.getY(), motionEvent2.getY());
                }
            }
            return true;
        }

        public void onShowPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            return false;
        }
    }

    public e(Context context, View view) {
        this.f65080b = context;
        this.f65081c = view;
        l();
    }

    private final void l() {
        this.f65086h = new GestureDetector(this.f65080b, this.f65090l);
        View view = this.f65081c;
        Intrinsics.e(view);
        view.setOnTouchListener(new d(this));
        GestureDetector gestureDetector = this.f65086h;
        Intrinsics.e(gestureDetector);
        gestureDetector.setOnDoubleTapListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final boolean m(e eVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            a aVar = eVar.f65087i;
            if (aVar != null) {
                aVar.e();
            }
            eVar.f65085g = false;
            eVar.f65084f = false;
            eVar.f65083e = false;
        }
        GestureDetector gestureDetector = eVar.f65086h;
        Intrinsics.e(gestureDetector);
        return gestureDetector.onTouchEvent(motionEvent);
    }

    public final boolean n(int i11) {
        if (i11 < y.e() / 2) {
            return true;
        }
        return false;
    }

    public final boolean o(View view, int i11) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 < view.getMeasuredWidth() / 2) {
            return true;
        }
        return false;
    }

    public final boolean p(int i11) {
        if (i11 > y.e() / 2) {
            return true;
        }
        return false;
    }

    public final boolean q(View view, int i11) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 > view.getMeasuredWidth() / 2) {
            return true;
        }
        return false;
    }

    public final void r(a aVar) {
        this.f65087i = aVar;
    }
}
