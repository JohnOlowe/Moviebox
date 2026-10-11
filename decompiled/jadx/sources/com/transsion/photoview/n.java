package com.transsion.photoview;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.transsion.gslb.Utils;
import java.lang.ref.WeakReference;

/* compiled from: source */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final int f56794a;

    /* renamed from: b  reason: collision with root package name */
    private float f56795b;

    /* renamed from: c  reason: collision with root package name */
    private final int f56796c;

    /* renamed from: d  reason: collision with root package name */
    private float f56797d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    private final WeakReference f56798e;

    /* renamed from: f  reason: collision with root package name */
    private i f56799f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f56800g;

    /* renamed from: h  reason: collision with root package name */
    private int f56801h;

    public n(ImageView imageView) {
        this.f56798e = new WeakReference(imageView);
        int c11 = o.c(imageView.getContext());
        this.f56796c = c11;
        this.f56794a = (int) (((double) c11) * 0.15d);
        imageView.post(new m(this, imageView));
    }

    private void c(float f11, float f12) {
        ImageView imageView = (ImageView) this.f56798e.get();
        if (imageView != null) {
            if (Math.abs(f12) < ((float) this.f56796c) / 4.0f) {
                float abs = 1.0f - (Math.abs(f12) / ((float) this.f56796c));
                this.f56797d = 1.0f - (Math.abs(f12) / (((float) this.f56796c) / 3.0f));
                imageView.setScaleX(abs);
                imageView.setScaleY(abs);
                ((ViewGroup) imageView.getParent()).setBackgroundColor(f(this.f56797d));
            }
            imageView.setTranslationY(f12);
        }
    }

    private int f(float f11) {
        String str;
        int min = (int) (Math.min(1.0f, Math.max(0.0f, f11)) * 255.0f);
        if (min <= 102) {
            return this.f56801h;
        }
        String lowerCase = Integer.toHexString(min).toLowerCase();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Utils.SEPARATOR);
        if (lowerCase.length() < 2) {
            str = "0";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(lowerCase);
        sb2.append("000000");
        int parseColor = Color.parseColor(sb2.toString());
        this.f56801h = parseColor;
        return parseColor;
    }

    private void g() {
        ImageView imageView = (ImageView) this.f56798e.get();
        if (imageView != null) {
            i iVar = this.f56799f;
            if (iVar != null) {
                iVar.a();
            }
            try {
                ((Activity) imageView.getContext()).finish();
                ((Activity) imageView.getContext()).overridePendingTransition(0, 0);
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(ImageView imageView, ValueAnimator valueAnimator) {
        if (this.f56797d < valueAnimator.getAnimatedFraction()) {
            ((ViewGroup) imageView.getParent()).setBackgroundColor(f(valueAnimator.getAnimatedFraction()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(ImageView imageView) {
        ((ViewGroup) imageView.getParent()).setBackgroundColor(f(this.f56797d));
    }

    public void d() {
        ImageView imageView = (ImageView) this.f56798e.get();
        if (imageView != null && this.f56800g) {
            this.f56800g = false;
            if (Math.abs(this.f56795b) > ((float) this.f56794a)) {
                this.f56795b = 0.0f;
                g();
                return;
            }
            imageView.animate().setDuration(200).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setUpdateListener(new l(this, imageView)).start();
        }
    }

    public void e(float f11, float f12, float f13) {
        if (Math.abs(f11 - 1.0f) == 0.0f) {
            this.f56795b = f13;
            if (Math.abs(f13) > 50.0f) {
                this.f56800g = true;
                c(f12, this.f56795b);
            }
        }
    }

    public boolean h() {
        return this.f56800g;
    }

    public void k(i iVar) {
        this.f56799f = iVar;
    }
}
