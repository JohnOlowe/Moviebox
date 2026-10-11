package com.transsion.postdetail.util;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public View f59058a;

    /* renamed from: b  reason: collision with root package name */
    private int f59059b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public a f59060c;

    /* renamed from: d  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f59061d = new b(this);

    /* compiled from: source */
    public interface a {
        void a(int i11);

        void b(int i11);
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f59062a;

        b(m mVar) {
            this.f59062a = mVar;
        }

        public void onGlobalLayout() {
            if (this.f59062a.f59058a == null) {
                View b11 = this.f59062a.f59058a;
                Intrinsics.e(b11);
                b11.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                return;
            }
            Rect rect = new Rect();
            View b12 = this.f59062a.f59058a;
            Intrinsics.e(b12);
            b12.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            if (this.f59062a.c() == 0) {
                this.f59062a.e(height);
            } else if (this.f59062a.c() != height) {
                if (this.f59062a.c() - height > 200) {
                    if (this.f59062a.f59060c != null) {
                        a a11 = this.f59062a.f59060c;
                        Intrinsics.e(a11);
                        a11.b(this.f59062a.c() - height);
                    }
                    this.f59062a.e(height);
                } else if (height - this.f59062a.c() > 200) {
                    if (this.f59062a.f59060c != null) {
                        a a12 = this.f59062a.f59060c;
                        Intrinsics.e(a12);
                        a12.a(height - this.f59062a.c());
                    }
                    this.f59062a.e(height);
                }
            }
        }
    }

    public final int c() {
        return this.f59059b;
    }

    public final void d(Activity activity, a aVar) {
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Window window;
        this.f59060c = aVar;
        if (activity == null || (window = activity.getWindow()) == null) {
            view = null;
        } else {
            view = window.getDecorView();
        }
        this.f59058a = view;
        if (aVar == null) {
            if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.f59061d);
            }
        } else if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f59061d);
        }
    }

    public final void e(int i11) {
        this.f59059b = i11;
    }
}
