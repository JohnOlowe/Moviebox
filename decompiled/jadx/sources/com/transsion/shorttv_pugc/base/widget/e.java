package com.transsion.shorttv_pugc.base.widget;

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
    private final String f66062a = e.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f66063b;

    /* renamed from: c  reason: collision with root package name */
    private View f66064c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f66065d = true;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f66066e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f66067f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f66068g;

    /* renamed from: h  reason: collision with root package name */
    private GestureDetector f66069h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public a f66070i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f66071j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public View f66072k;

    /* renamed from: l  reason: collision with root package name */
    private final GestureDetector.OnGestureListener f66073l = new c(this);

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
        final /* synthetic */ e f66074a;

        b(e eVar) {
            this.f66074a = eVar;
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f66074a.f66070i;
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
            a b11 = this.f66074a.f66070i;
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
        private float f66075a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f66076b;

        c(e eVar) {
            this.f66076b = eVar;
        }

        public boolean onDown(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f66075a = motionEvent.getX();
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            return false;
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f66076b.f66070i;
            if (b11 != null) {
                b11.onLongPress(motionEvent);
            }
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            if (!this.f66076b.f66065d || motionEvent == null) {
                return false;
            }
            if (Math.abs(f11) <= Math.abs(f12)) {
                boolean unused = this.f66076b.f66066e;
            } else if (!this.f66076b.f66068g && !this.f66076b.f66067f) {
                this.f66076b.f66066e = true;
            }
            if (this.f66076b.f66066e) {
                a b11 = this.f66076b.f66070i;
                if (b11 != null) {
                    b11.b(motionEvent.getX(), motionEvent2.getX());
                }
            } else if (this.f66076b.f66071j) {
                e eVar = this.f66076b;
                View d11 = eVar.f66072k;
                Intrinsics.e(d11);
                if (eVar.o(d11, (int) this.f66075a)) {
                    this.f66076b.f66068g = true;
                    a b12 = this.f66076b.f66070i;
                    if (b12 != null) {
                        b12.c(motionEvent.getY(), motionEvent2.getY());
                    }
                } else {
                    e eVar2 = this.f66076b;
                    View d12 = eVar2.f66072k;
                    Intrinsics.e(d12);
                    if (eVar2.q(d12, (int) this.f66075a)) {
                        this.f66076b.f66067f = true;
                        a b13 = this.f66076b.f66070i;
                        if (b13 != null) {
                            b13.d(motionEvent.getY(), motionEvent2.getY());
                        }
                    }
                }
            } else if (this.f66076b.n((int) this.f66075a)) {
                this.f66076b.f66068g = true;
                a b14 = this.f66076b.f66070i;
                if (b14 != null) {
                    b14.c(motionEvent.getY(), motionEvent2.getY());
                }
            } else if (this.f66076b.p((int) this.f66075a)) {
                this.f66076b.f66067f = true;
                a b15 = this.f66076b.f66070i;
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
        this.f66063b = context;
        this.f66064c = view;
        l();
    }

    private final void l() {
        this.f66069h = new GestureDetector(this.f66063b, this.f66073l);
        View view = this.f66064c;
        Intrinsics.e(view);
        view.setOnTouchListener(new d(this));
        GestureDetector gestureDetector = this.f66069h;
        Intrinsics.e(gestureDetector);
        gestureDetector.setOnDoubleTapListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final boolean m(e eVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            a aVar = eVar.f66070i;
            if (aVar != null) {
                aVar.e();
            }
            eVar.f66068g = false;
            eVar.f66067f = false;
            eVar.f66066e = false;
        }
        GestureDetector gestureDetector = eVar.f66069h;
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
        this.f66070i = aVar;
    }
}
