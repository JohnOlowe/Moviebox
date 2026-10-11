package com.transsion.baseui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.d;
import bk.h;
import com.blankj.utilcode.util.f0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.view.BLTextView;
import com.transsion.baseui.R$anim;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.R$mipmap;
import java.util.Locale;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/transsion/baseui/widget/ResourcesRequestView;", "Landroid/widget/FrameLayout;", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "d", "Landroid/view/animation/Animation;", "p0", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "onAnimationStart", "onAnimationRepeat", "count", "", "animated", "setCount", "(IZ)V", "", "title", "set", "(Ljava/lang/String;)V", "isGray", "setGray", "(Z)V", "Lbk/h;", "a", "Lbk/h;", "getMViewBinding", "()Lbk/h;", "setMViewBinding", "(Lbk/h;)V", "mViewBinding", "Landroid/view/animation/Animation;", "showTextAnim", "Landroidx/dynamicanimation/animation/d;", "c", "Landroidx/dynamicanimation/animation/d;", "springAnimation", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "numTextView", "Lcom/transsion/baseui/widget/DrawableCenterTextView;", "f", "Lcom/transsion/baseui/widget/DrawableCenterTextView;", "getIvCenterView", "()Lcom/transsion/baseui/widget/DrawableCenterTextView;", "setIvCenterView", "(Lcom/transsion/baseui/widget/DrawableCenterTextView;)V", "ivCenterView", "g", "Z", "isDirectionLtr", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ResourcesRequestView extends FrameLayout implements Animation.AnimationListener {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private h f52783a;

    /* renamed from: b  reason: collision with root package name */
    private Animation f52784b;

    /* renamed from: c  reason: collision with root package name */
    private d f52785c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f52786d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f52787e;

    /* renamed from: f  reason: collision with root package name */
    private DrawableCenterTextView f52788f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f52789g;

    /* compiled from: source */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ResourcesRequestView f52790a;

        a(ResourcesRequestView resourcesRequestView) {
            this.f52790a = resourcesRequestView;
        }

        public void onGlobalLayout() {
            DrawableCenterTextView drawableCenterTextView;
            h mViewBinding;
            TextView textView;
            h mViewBinding2;
            TextView textView2;
            DrawableCenterTextView drawableCenterTextView2;
            ViewTreeObserver viewTreeObserver;
            h mViewBinding3 = this.f52790a.getMViewBinding();
            if (!(mViewBinding3 == null || (drawableCenterTextView2 = mViewBinding3.f50352e) == null || (viewTreeObserver = drawableCenterTextView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            h mViewBinding4 = this.f52790a.getMViewBinding();
            if (mViewBinding4 != null) {
                drawableCenterTextView = mViewBinding4.f50352e;
            } else {
                drawableCenterTextView = null;
            }
            if (drawableCenterTextView != null && drawableCenterTextView.getMeasuredWidth() != 0) {
                TextPaint paint = drawableCenterTextView.getPaint();
                Intrinsics.e(paint);
                float measureText = paint.measureText(drawableCenterTextView.getText().toString());
                int compoundDrawablePadding = drawableCenterTextView.getCompoundDrawablePadding();
                Drawable[] compoundDrawables = drawableCenterTextView.getCompoundDrawables();
                Intrinsics.g(compoundDrawables, "getCompoundDrawables(...)");
                if (this.f52790a.f52789g) {
                    Drawable drawable = compoundDrawables[0];
                    if (drawable != null && (mViewBinding2 = this.f52790a.getMViewBinding()) != null && (textView2 = mViewBinding2.f50353f) != null) {
                        int intrinsicWidth = drawable.getIntrinsicWidth();
                        int i11 = (int) (((float) (compoundDrawablePadding + intrinsicWidth)) + measureText);
                        ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                        bVar.rightMargin = ((drawableCenterTextView.getMeasuredWidth() / 2) + (i11 / 2)) - (intrinsicWidth / 3);
                        textView2.setLayoutParams(bVar);
                        return;
                    }
                    return;
                }
                Drawable drawable2 = compoundDrawables[2];
                if (drawable2 != null && (mViewBinding = this.f52790a.getMViewBinding()) != null && (textView = mViewBinding.f50353f) != null) {
                    int intrinsicWidth2 = drawable2.getIntrinsicWidth();
                    int i12 = (int) (((float) (compoundDrawablePadding + intrinsicWidth2)) + measureText);
                    ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                    Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    bVar2.leftMargin = ((drawableCenterTextView.getMeasuredWidth() / 2) + (i12 / 2)) - (intrinsicWidth2 / 3);
                    textView.setLayoutParams(bVar2);
                }
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ResourcesRequestView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void b() {
        DrawableCenterTextView drawableCenterTextView;
        TextView textView;
        DrawableCenterTextView drawableCenterTextView2;
        ViewTreeObserver viewTreeObserver;
        Context context;
        int i11;
        View.inflate(getContext(), R$layout.resources_request, this);
        h a11 = h.a(this);
        this.f52783a = a11;
        TextView textView2 = null;
        if (a11 != null) {
            drawableCenterTextView = a11.f50352e;
        } else {
            drawableCenterTextView = null;
        }
        this.f52788f = drawableCenterTextView;
        if (a11 != null) {
            textView = a11.f50353f;
        } else {
            textView = null;
        }
        this.f52787e = textView;
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.num_text_enter);
        this.f52784b = loadAnimation;
        if (loadAnimation == null) {
            Intrinsics.z("showTextAnim");
            loadAnimation = null;
        }
        loadAnimation.setDuration(200);
        Animation animation = this.f52784b;
        if (animation == null) {
            Intrinsics.z("showTextAnim");
            animation = null;
        }
        animation.setAnimationListener(this);
        TextView textView3 = this.f52787e;
        if (textView3 != null) {
            c.h(textView3);
        }
        h hVar = this.f52783a;
        if (hVar != null) {
            textView2 = hVar.f50353f;
        }
        d dVar = new d(textView2, b.f10484n, 0.0f);
        dVar.n().d(0.75f);
        dVar.n().f(200.0f);
        this.f52785c = dVar;
        TextView textView4 = this.f52787e;
        if (textView4 != null) {
            if (this.f52789g) {
                context = textView4.getContext();
                i11 = R$drawable.bg_num_text_6dp_bottom_right;
            } else {
                context = textView4.getContext();
                i11 = R$drawable.bg_num_text_6dp_bottom_left;
            }
            textView4.setBackground(g.a.b(context, i11));
        }
        h hVar2 = this.f52783a;
        if (hVar2 != null && (drawableCenterTextView2 = hVar2.f50352e) != null && (viewTreeObserver = drawableCenterTextView2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void c(ResourcesRequestView resourcesRequestView) {
        if (resourcesRequestView.f52789g) {
            DrawableCenterTextView drawableCenterTextView = resourcesRequestView.f52788f;
            if (drawableCenterTextView != null) {
                drawableCenterTextView.setCompoundDrawablesWithIntrinsicBounds(R$mipmap.ic_alert, 0, 0, 0);
            }
        } else {
            DrawableCenterTextView drawableCenterTextView2 = resourcesRequestView.f52788f;
            if (drawableCenterTextView2 != null) {
                drawableCenterTextView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R$mipmap.ic_alert, 0);
            }
        }
        d dVar = resourcesRequestView.f52785c;
        d dVar2 = null;
        if (dVar == null) {
            Intrinsics.z("springAnimation");
            dVar = null;
        }
        dVar.l(0.0f);
        d dVar3 = resourcesRequestView.f52785c;
        if (dVar3 == null) {
            Intrinsics.z("springAnimation");
        } else {
            dVar2 = dVar3;
        }
        dVar2.i();
    }

    private final void d() {
        BLTextView bLTextView;
        TextView textView;
        h hVar = this.f52783a;
        if (!(hVar == null || (textView = hVar.f50349b) == null)) {
            c.g(textView);
        }
        h hVar2 = this.f52783a;
        if (hVar2 != null && (bLTextView = hVar2.f50350c) != null) {
            c.k(bLTextView);
        }
    }

    public static /* synthetic */ void setCount$default(ResourcesRequestView resourcesRequestView, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = true;
        }
        resourcesRequestView.setCount(i11, z10);
    }

    public final DrawableCenterTextView getIvCenterView() {
        return this.f52788f;
    }

    public final h getMViewBinding() {
        return this.f52783a;
    }

    public void onAnimationEnd(Animation animation) {
        d dVar = this.f52785c;
        d dVar2 = null;
        if (dVar == null) {
            Intrinsics.z("springAnimation");
            dVar = null;
        }
        dVar.l(1.0f);
        d dVar3 = this.f52785c;
        if (dVar3 == null) {
            Intrinsics.z("springAnimation");
        } else {
            dVar2 = dVar3;
        }
        dVar2.i();
        this.f52786d.postDelayed(new h(this), 100);
    }

    public void onAnimationStart(Animation animation) {
        TextView textView = this.f52787e;
        if (textView != null) {
            c.k(textView);
        }
        f0.b(100);
        if (this.f52789g) {
            DrawableCenterTextView drawableCenterTextView = this.f52788f;
            if (drawableCenterTextView != null) {
                drawableCenterTextView.setCompoundDrawablesWithIntrinsicBounds(R$mipmap.ic_alert_highlight, 0, 0, 0);
                return;
            }
            return;
        }
        DrawableCenterTextView drawableCenterTextView2 = this.f52788f;
        if (drawableCenterTextView2 != null) {
            drawableCenterTextView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R$mipmap.ic_alert_highlight, 0);
        }
    }

    public final void set(String str) {
        TextView textView;
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        h hVar = this.f52783a;
        if (hVar != null && (textView = hVar.f50351d) != null) {
            textView.setText(str);
        }
    }

    public final void setCount(int i11, boolean z10) {
        TextView textView = this.f52787e;
        if (textView != null) {
            textView.setText("+" + i11);
        }
        if (z10) {
            TextView textView2 = this.f52787e;
            if (textView2 != null) {
                Animation animation = this.f52784b;
                if (animation == null) {
                    Intrinsics.z("showTextAnim");
                    animation = null;
                }
                textView2.startAnimation(animation);
            }
            d();
        } else if (i11 == 0) {
            TextView textView3 = this.f52787e;
            if (textView3 != null) {
                c.h(textView3);
            }
        } else {
            TextView textView4 = this.f52787e;
            if (textView4 != null) {
                c.k(textView4);
            }
        }
    }

    public final void setIvCenterView(DrawableCenterTextView drawableCenterTextView) {
        this.f52788f = drawableCenterTextView;
    }

    public final void setMViewBinding(h hVar) {
        this.f52783a = hVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ResourcesRequestView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResourcesRequestView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f52786d = new Handler(Looper.getMainLooper());
        this.f52789g = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
        b();
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public final void setGray(boolean z10) {
    }
}
