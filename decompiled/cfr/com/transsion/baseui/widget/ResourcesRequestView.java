/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.dynamicanimation.animation.b;
import androidx.dynamicanimation.animation.c;
import androidx.dynamicanimation.animation.d;
import androidx.dynamicanimation.animation.e;
import com.blankj.utilcode.util.f0;
import com.transsion.baseui.R$anim;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.widget.DrawableCenterTextView;
import com.transsion.baseui.widget.ResourcesRequestView$a;
import com.transsion.baseui.widget.h;
import g.a;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesRequestView
extends FrameLayout
implements Animation.AnimationListener {
    public static final int $stable = 8;
    private bk.h a;
    private Animation b;
    private d c;
    private final Handler d;
    private TextView e;
    private DrawableCenterTextView f;
    private boolean g;

    public ResourcesRequestView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ResourcesRequestView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ResourcesRequestView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        object2 = Looper.getMainLooper();
        this.d = object = new Handler((Looper)object2);
        object = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale((Locale)object);
        if (n9 == 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object = null;
        }
        this.g = n9;
        this.b();
    }

    public static /* synthetic */ void a(ResourcesRequestView resourcesRequestView) {
        ResourcesRequestView.c(resourcesRequestView);
    }

    public static final /* synthetic */ boolean access$isDirectionLtr$p(ResourcesRequestView resourcesRequestView) {
        return resourcesRequestView.g;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void b() {
        float f9;
        int n8;
        Object object;
        Object object2 = this.getContext();
        int n9 = R$layout.resources_request;
        View.inflate((Context)object2, n9, this);
        this.a = object2 = bk.h.a(this);
        n9 = 0;
        Object object3 = null;
        if (object2 != null) {
            object = ((bk.h)object2).e;
        } else {
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        this.f = object;
        object2 = object2 != null ? ((bk.h)object2).f : null;
        this.e = object2;
        object2 = this.getContext();
        n8 = R$anim.num_text_enter;
        this.b = object2 = AnimationUtils.loadAnimation((Context)object2, n8);
        object = "showTextAnim";
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        long l8 = 200L;
        ((Animation)object2).setDuration(l8);
        object2 = this.b;
        if (object2 == null) {
            Intrinsics.z((String)object);
            object2 = null;
        }
        ((Animation)object2).setAnimationListener(this);
        object2 = this.e;
        if (object2 != null) {
            jg.c.h((View)object2);
        }
        if ((object2 = this.a) != null) {
            object3 = ((bk.h)object2).f;
        }
        object = androidx.dynamicanimation.animation.b.n;
        object2 = new d(object3, (c)object, 0.0f);
        ((d)object2).n().d(0.75f);
        object3 = ((d)object2).n();
        n8 = 1128792064;
        f9 = 200.0f;
        ((e)object3).f(f9);
        this.c = object2;
        object2 = this.e;
        if (object2 != null) {
            n9 = this.g ? 1 : 0;
            if (n9 != 0) {
                object3 = ((View)object2).getContext();
                n8 = R$drawable.bg_num_text_6dp_bottom_right;
            } else {
                object3 = ((View)object2).getContext();
                n8 = R$drawable.bg_num_text_6dp_bottom_left;
            }
            object3 = g.a.b((Context)object3, n8);
            ((View)object2).setBackground((Drawable)object3);
        }
        if ((object2 = this.a) != null && (object2 = ((bk.h)object2).e) != null && (object2 = ((View)object2).getViewTreeObserver()) != null) {
            object3 = new ResourcesRequestView$a(this);
            ((ViewTreeObserver)object2).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object3);
        }
    }

    private static final void c(ResourcesRequestView object) {
        Object object2;
        boolean bl = ((ResourcesRequestView)object).g;
        Object object3 = null;
        if (bl) {
            object2 = ((ResourcesRequestView)object).f;
            if (object2 != null) {
                int n8 = R$mipmap.ic_alert;
                ((AppCompatTextView)object2).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
            }
        } else {
            object2 = ((ResourcesRequestView)object).f;
            if (object2 != null) {
                int n9 = R$mipmap.ic_alert;
                ((AppCompatTextView)object2).setCompoundDrawablesWithIntrinsicBounds(0, 0, n9, 0);
            }
        }
        object2 = ((ResourcesRequestView)object).c;
        object3 = null;
        String string2 = "springAnimation";
        if (object2 == null) {
            Intrinsics.z(string2);
            bl = false;
            object2 = null;
        }
        ((d)object2).l(0.0f);
        object = ((ResourcesRequestView)object).c;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        ((d)object3).i();
    }

    private final void d() {
        Object object = this.a;
        if (object != null && (object = ((bk.h)object).b) != null) {
            jg.c.g((View)object);
        }
        if ((object = this.a) != null && (object = ((bk.h)object).c) != null) {
            jg.c.k((View)object);
        }
    }

    public static /* synthetic */ void setCount$default(ResourcesRequestView resourcesRequestView, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = true;
        }
        resourcesRequestView.setCount(n8, bl);
    }

    public final DrawableCenterTextView getIvCenterView() {
        return this.f;
    }

    public final bk.h getMViewBinding() {
        return this.a;
    }

    public void onAnimationEnd(Animation object) {
        object = this.c;
        Object object2 = null;
        String string2 = "springAnimation";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        float f9 = 1.0f;
        ((d)object).l(f9);
        object = this.c;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        ((d)object2).i();
        object = this.d;
        object2 = new h(this);
        ((Handler)object).postDelayed((Runnable)object2, 100);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation object) {
        object = this.e;
        if (object != null) {
            jg.c.k((View)object);
        }
        long l8 = 100;
        f0.b(l8);
        boolean bl = this.g;
        if (bl) {
            object = this.f;
            if (object != null) {
                int n8 = R$mipmap.ic_alert_highlight;
                ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
            }
        } else {
            object = this.f;
            if (object != null) {
                int n9 = R$mipmap.ic_alert_highlight;
                ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, n9, 0);
            }
        }
    }

    public final void set(String string2) {
        Intrinsics.h(string2, "title");
        Object object = this.a;
        if (object != null && (object = ((bk.h)object).d) != null) {
            ((TextView)object).setText(string2);
        }
    }

    public final void setCount(int n8, boolean bl) {
        TextView textView = this.e;
        if (textView != null) {
            CharSequence charSequence = new StringBuilder();
            String string2 = "+";
            charSequence.append(string2);
            charSequence.append(n8);
            charSequence = charSequence.toString();
            textView.setText(charSequence);
        }
        if (!bl) {
            if (n8 == 0) {
                TextView textView2 = this.e;
                if (textView2 != null) {
                    jg.c.h(textView2);
                }
            } else {
                TextView textView3 = this.e;
                if (textView3 != null) {
                    jg.c.k(textView3);
                }
            }
            return;
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            Animation animation = this.b;
            if (animation == null) {
                Intrinsics.z("showTextAnim");
                bl = false;
                animation = null;
            }
            textView4.startAnimation(animation);
        }
        this.d();
    }

    public final void setGray(boolean bl) {
    }

    public final void setIvCenterView(DrawableCenterTextView drawableCenterTextView) {
        this.f = drawableCenterTextView;
    }

    public final void setMViewBinding(bk.h h9) {
        this.a = h9;
    }
}

