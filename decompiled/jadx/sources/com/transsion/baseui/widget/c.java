package com.transsion.baseui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.style.ImageSpan;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends ImageSpan {

    /* renamed from: a  reason: collision with root package name */
    private final int f52801a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference f52802b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakReference f52803c;

    /* renamed from: d  reason: collision with root package name */
    private Animatable f52804d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Rect f52805e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final Handler f52806f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Runnable f52807g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f52808h;

    /* renamed from: i  reason: collision with root package name */
    private final a f52809i;

    /* renamed from: j  reason: collision with root package name */
    private ViewTreeObserver f52810j;

    /* renamed from: k  reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f52811k;

    /* compiled from: source */
    public static final class a implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f52812a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f52813b;

        a(c cVar, TextView textView) {
            this.f52812a = cVar;
            this.f52813b = textView;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
            if (r0 == null) goto L_0x001c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final void b(com.transsion.baseui.widget.c r2, android.widget.TextView r3) {
            /*
                boolean r0 = r2.f52808h
                r1 = 0
                if (r0 == 0) goto L_0x000b
                r2.f52807g = r1
                return
            L_0x000b:
                android.graphics.Rect r0 = r2.f52805e
                if (r0 == 0) goto L_0x001c
                if (r3 == 0) goto L_0x0019
                r3.invalidate(r0)
                kotlin.Unit r0 = kotlin.Unit.f74408a
                goto L_0x001a
            L_0x0019:
                r0 = r1
            L_0x001a:
                if (r0 != 0) goto L_0x0023
            L_0x001c:
                if (r3 == 0) goto L_0x0023
                r3.invalidate()
                kotlin.Unit r3 = kotlin.Unit.f74408a
            L_0x0023:
                r2.f52807g = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.widget.c.a.b(com.transsion.baseui.widget.c, android.widget.TextView):void");
        }

        public void invalidateDrawable(Drawable drawable) {
            Intrinsics.h(drawable, "who");
            if (!this.f52812a.f52808h) {
                Runnable d11 = this.f52812a.f52807g;
                if (d11 != null) {
                    this.f52812a.f52806f.removeCallbacks(d11);
                }
                c cVar = this.f52812a;
                cVar.f52807g = new b(cVar, this.f52813b);
                Handler c11 = this.f52812a.f52806f;
                Runnable d12 = this.f52812a.f52807g;
                Intrinsics.e(d12);
                c11.postDelayed(d12, 16);
            }
        }

        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
            Intrinsics.h(drawable, "who");
            Intrinsics.h(runnable, "what");
        }

        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Intrinsics.h(drawable, "who");
            Intrinsics.h(runnable, "what");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(Drawable drawable, TextView textView, int i11, int i12) {
        super(drawable, i11);
        WeakReference weakReference;
        Intrinsics.h(drawable, "drawable");
        this.f52801a = i12;
        if (textView != null) {
            weakReference = new WeakReference(textView);
        } else {
            weakReference = null;
        }
        this.f52802b = weakReference;
        this.f52803c = new WeakReference(drawable);
        this.f52806f = new Handler(Looper.getMainLooper());
        a aVar = new a(this, textView);
        this.f52809i = aVar;
        this.f52811k = new a(this, textView);
        if (drawable instanceof Animatable) {
            this.f52804d = (Animatable) drawable;
            drawable.setCallback(aVar);
            l();
            j();
        }
    }

    private final void g(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (!Intrinsics.c(drawable.getCallback(), this.f52809i)) {
                drawable.setCallback(this.f52809i);
            }
            Animatable animatable = (Animatable) drawable;
            if (!animatable.isRunning()) {
                animatable.start();
            }
        }
    }

    private final TextView h() {
        WeakReference weakReference = this.f52802b;
        if (weakReference != null) {
            return (TextView) weakReference.get();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final boolean i(c cVar, TextView textView) {
        Drawable drawable = (Drawable) cVar.f52803c.get();
        if (!(drawable instanceof Animatable) || ((Animatable) drawable).isRunning() || cVar.f52808h || textView == null || textView.getVisibility() != 0 || !textView.isShown()) {
            return true;
        }
        cVar.g(drawable);
        return true;
    }

    private final void j() {
        ViewTreeObserver viewTreeObserver;
        TextView h11 = h();
        if (h11 != null && (viewTreeObserver = h11.getViewTreeObserver()) != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                this.f52810j = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.f52811k);
            }
        }
    }

    private final void l() {
        TextView h11;
        TextView h12;
        Drawable drawable = (Drawable) this.f52803c.get();
        if ((drawable instanceof Animatable) && (h11 = h()) != null && h11.getVisibility() == 0 && (h12 = h()) != null && h12.isShown()) {
            Animatable animatable = (Animatable) drawable;
            if (!animatable.isRunning()) {
                animatable.start();
            }
        }
    }

    private final void n() {
        ViewTreeObserver viewTreeObserver = this.f52810j;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this.f52811k);
            }
        }
        this.f52810j = null;
    }

    private final void o(float f11, int i11, int i12, int i13, Paint paint, Drawable drawable) {
        int i14;
        int verticalAlignment = getVerticalAlignment();
        if (verticalAlignment == 0) {
            i14 = i13 - drawable.getBounds().bottom;
        } else if (verticalAlignment != 1) {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i15 = fontMetricsInt.descent;
            i14 = ((i12 + i15) - ((i15 - fontMetricsInt.ascent) / 2)) - (drawable.getBounds().height() / 2);
        } else {
            i14 = (i12 - drawable.getBounds().bottom) + paint.getFontMetricsInt().descent;
        }
        int i16 = (int) f11;
        this.f52805e = new Rect(i16, i14, drawable.getBounds().width() + i16, drawable.getBounds().height() + i14);
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, Paint paint) {
        int i16;
        boolean z10;
        TextView h11;
        Canvas canvas2 = canvas;
        Intrinsics.h(canvas, "canvas");
        CharSequence charSequence2 = charSequence;
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.h(paint, "paint");
        Drawable drawable = (Drawable) this.f52803c.get();
        if (drawable != null) {
            if (this.f52808h) {
                o(f11, i13, i14, i15, paint, drawable);
                return;
            }
            o(f11, i13, i14, i15, paint, drawable);
            if (drawable instanceof Animatable) {
                TextView h12 = h();
                if (h12 == null || h12.getVisibility() != 0 || (h11 = h()) == null || !h11.isShown()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && !Intrinsics.c(drawable.getCallback(), this.f52809i)) {
                    drawable.setCallback(this.f52809i);
                }
                if (z10) {
                    Animatable animatable = (Animatable) drawable;
                    if (!animatable.isRunning()) {
                        animatable.start();
                    }
                }
                if (!z10) {
                    Animatable animatable2 = (Animatable) drawable;
                    if (animatable2.isRunning()) {
                        animatable2.stop();
                    }
                }
            }
            canvas.save();
            int verticalAlignment = getVerticalAlignment();
            if (verticalAlignment == 0) {
                i16 = i15 - drawable.getBounds().bottom;
            } else if (verticalAlignment != 1) {
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i17 = fontMetricsInt.descent;
                i16 = ((i14 + i17) - ((i17 - fontMetricsInt.ascent) / 2)) - (drawable.getBounds().height() / 2);
            } else {
                i16 = (i14 - drawable.getBounds().bottom) + paint.getFontMetricsInt().descent;
            }
            canvas.translate(f11, (float) i16);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    public int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.h(paint, "paint");
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        Drawable drawable = (Drawable) this.f52803c.get();
        if (drawable == null) {
            return 0;
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.g(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int verticalAlignment = getVerticalAlignment();
            if (verticalAlignment == 0 || verticalAlignment == 1) {
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
            } else {
                int height = bounds.height() / 2;
                int i13 = (fontMetricsInt2.descent - fontMetricsInt2.ascent) / 4;
                int i14 = (-height) - i13;
                fontMetricsInt.ascent = i14;
                fontMetricsInt.top = i14;
                int i15 = height - i13;
                fontMetricsInt.bottom = i15;
                fontMetricsInt.descent = i15;
            }
        }
        return bounds.right + this.f52801a;
    }

    public final void k() {
        this.f52808h = false;
        Drawable drawable = (Drawable) this.f52803c.get();
        if (drawable != null && !Intrinsics.c(drawable.getCallback(), this.f52809i)) {
            drawable.setCallback(this.f52809i);
        }
        l();
        j();
    }

    public final void m() {
        this.f52808h = true;
        Runnable runnable = this.f52807g;
        if (runnable != null) {
            this.f52806f.removeCallbacks(runnable);
            this.f52807g = null;
        }
        n();
        Animatable animatable = this.f52804d;
        if (animatable != null) {
            animatable.stop();
        }
        Drawable drawable = (Drawable) this.f52803c.get();
        if (drawable != null && Intrinsics.c(drawable.getCallback(), this.f52809i)) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }
}
