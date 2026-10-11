package com.transsion.baseui.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final String f52817a = f.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Context f52818b;

    /* renamed from: c  reason: collision with root package name */
    private View f52819c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f52820d = true;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f52821e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f52822f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f52823g;

    /* renamed from: h  reason: collision with root package name */
    private GestureDetector f52824h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public a f52825i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f52826j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public View f52827k;

    /* renamed from: l  reason: collision with root package name */
    private final GestureDetector.OnGestureListener f52828l = new c(this);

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
        final /* synthetic */ f f52829a;

        b(f fVar) {
            this.f52829a = fVar;
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f52829a.f52825i;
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
            a b11 = this.f52829a.f52825i;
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
        private float f52830a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f52831b;

        c(f fVar) {
            this.f52831b = fVar;
        }

        public boolean onDown(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            this.f52830a = motionEvent.getX();
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            return false;
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            a b11 = this.f52831b.f52825i;
            if (b11 != null) {
                b11.onLongPress(motionEvent);
            }
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            Intrinsics.h(motionEvent2, "e2");
            if (!this.f52831b.f52820d || motionEvent == null) {
                return false;
            }
            if (Math.abs(f11) <= Math.abs(f12)) {
                boolean unused = this.f52831b.f52821e;
            } else if (!this.f52831b.f52823g && !this.f52831b.f52822f) {
                this.f52831b.f52821e = true;
            }
            if (this.f52831b.f52821e) {
                a b11 = this.f52831b.f52825i;
                if (b11 != null) {
                    b11.b(motionEvent.getX(), motionEvent2.getX());
                }
            } else if (this.f52831b.f52826j) {
                f fVar = this.f52831b;
                View d11 = fVar.f52827k;
                Intrinsics.e(d11);
                if (fVar.p(d11, (int) this.f52830a)) {
                    this.f52831b.f52823g = true;
                    a b12 = this.f52831b.f52825i;
                    if (b12 != null) {
                        b12.c(motionEvent.getY(), motionEvent2.getY());
                    }
                } else {
                    f fVar2 = this.f52831b;
                    View d12 = fVar2.f52827k;
                    Intrinsics.e(d12);
                    if (fVar2.r(d12, (int) this.f52830a)) {
                        this.f52831b.f52822f = true;
                        a b13 = this.f52831b.f52825i;
                        if (b13 != null) {
                            b13.d(motionEvent.getY(), motionEvent2.getY());
                        }
                    }
                }
            } else if (this.f52831b.o((int) this.f52830a)) {
                this.f52831b.f52823g = true;
                a b14 = this.f52831b.f52825i;
                if (b14 != null) {
                    b14.c(motionEvent.getY(), motionEvent2.getY());
                }
            } else if (this.f52831b.q((int) this.f52830a)) {
                this.f52831b.f52822f = true;
                a b15 = this.f52831b.f52825i;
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

    public f(Context context, View view) {
        this.f52818b = context;
        this.f52819c = view;
        m();
    }

    private final void m() {
        this.f52824h = new GestureDetector(this.f52818b, this.f52828l);
        View view = this.f52819c;
        Intrinsics.e(view);
        view.setOnTouchListener(new e(this));
        GestureDetector gestureDetector = this.f52824h;
        Intrinsics.e(gestureDetector);
        gestureDetector.setOnDoubleTapListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final boolean n(f fVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            a aVar = fVar.f52825i;
            if (aVar != null) {
                aVar.e();
            }
            fVar.f52823g = false;
            fVar.f52822f = false;
            fVar.f52821e = false;
        }
        GestureDetector gestureDetector = fVar.f52824h;
        Intrinsics.e(gestureDetector);
        return gestureDetector.onTouchEvent(motionEvent);
    }

    public final void l(boolean z10) {
        this.f52820d = z10;
    }

    public final boolean o(int i11) {
        if (i11 < y.e() / 2) {
            return true;
        }
        return false;
    }

    public final boolean p(View view, int i11) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 < view.getMeasuredWidth() / 2) {
            return true;
        }
        return false;
    }

    public final boolean q(int i11) {
        if (i11 > y.e() / 2) {
            return true;
        }
        return false;
    }

    public final boolean r(View view, int i11) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 > view.getMeasuredWidth() / 2) {
            return true;
        }
        return false;
    }

    public final void s(a aVar) {
        this.f52825i = aVar;
    }
}
