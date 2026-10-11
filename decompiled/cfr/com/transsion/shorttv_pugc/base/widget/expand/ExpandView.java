/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.expand;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.TnTextView;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView$a;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView$b;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView$c;
import jt.a;
import jt.b;
import jt.c;
import jt.d;

public class ExpandView
extends TnTextView {
    public static final int STATE_EXPAND = 1;
    public static final int STATE_SHRINK;
    private String A;
    private String B;
    private boolean C;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private float s;
    private boolean t;
    private ClickableSpan u;
    private a v;
    private a w;
    private Layout x;
    private CharSequence y;
    private ExpandView$c z;

    public ExpandView(Context context) {
        this(context, null);
    }

    public ExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int n8;
        boolean bl;
        String string2;
        this.e = string2 = "  ";
        this.f = string2;
        this.g = false;
        this.h = bl = true;
        this.i = bl;
        this.j = bl;
        this.k = false;
        this.l = bl ? 1 : 0;
        this.m = n8 = -1711276033;
        this.n = n8;
        this.o = 0;
        this.p = 0;
        this.q = -1;
        this.r = 0;
        this.t = bl;
        this.C = false;
        this.j(context, attributeSet);
    }

    public ExpandView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        int n9;
        boolean bl;
        String string2;
        this.e = string2 = "  ";
        this.f = string2;
        this.g = false;
        this.h = bl = true;
        this.i = bl;
        this.j = bl;
        this.k = false;
        this.l = bl ? 1 : 0;
        this.m = n9 = -1711276033;
        this.n = n9;
        this.o = 0;
        this.p = 0;
        this.q = -1;
        this.r = 0;
        this.t = bl;
        this.C = false;
        this.j(context, attributeSet);
    }

    public static /* synthetic */ void c(ExpandView expandView, CharSequence charSequence) {
        expandView.l(charSequence);
    }

    public static /* synthetic */ CharSequence d(ExpandView expandView, CharSequence charSequence) {
        return expandView.m(charSequence);
    }

    public static /* synthetic */ void e(ExpandView expandView, View view) {
        expandView.k(view);
    }

    static /* bridge */ /* synthetic */ CharSequence f(ExpandView expandView) {
        return expandView.y;
    }

    static /* bridge */ /* synthetic */ void g(ExpandView expandView, boolean bl) {
        expandView.k = bl;
    }

    private int getLayoutWidth() {
        int n8;
        int n9;
        Layout layout2 = this.getLayout();
        if (layout2 != null) {
            n9 = layout2.getWidth();
        } else {
            n9 = 0;
            layout2 = null;
        }
        if (n9 <= 0 && (n8 = this.getWidth()) != 0) {
            n9 = this.getWidth();
            n8 = this.getPaddingLeft();
            n9 -= n8;
            n8 = this.getPaddingRight();
            n9 -= n8;
        }
        return n9;
    }

    private CharSequence h(int n8) {
        int n9;
        Object object;
        int n10;
        TextPaint textPaint = this.getPaint();
        Object object2 = this.y;
        Object object3 = "";
        if (object2 != null) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            object3 = this.y;
            ((StringBuilder)object2).append(object3);
            object3 = object2 = ((StringBuilder)object2).toString();
        }
        if ((object2 = this.x) == null) {
            StaticLayout staticLayout;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            boolean bl = true;
            float f9 = 1.0f;
            object2 = staticLayout;
            n10 = n8;
            staticLayout = new StaticLayout((CharSequence)object3, textPaint, n8, alignment, f9, 0.0f, bl);
            this.x = staticLayout;
        }
        if ((n8 = ((Layout)(object = this.x)).getLineCount()) <= (n9 = this.l)) {
            object2 = this.y;
            if (object2 == null) {
                object2 = " ";
            }
            object = new SpannableStringBuilder((CharSequence)object2);
            return this.n((SpannableStringBuilder)object);
        }
        n8 = this.r;
        int n11 = 33;
        int n12 = 0;
        textPaint = null;
        n10 = 1;
        if (n8 != 0) {
            if (n8 != n10 || (n8 = (int)(this.j ? 1 : 0)) == 0) {
                object2 = this.y;
                object = new SpannableStringBuilder((CharSequence)object2);
                return this.n((SpannableStringBuilder)object);
            }
            object2 = this.y;
            object = new SpannableStringBuilder((CharSequence)object2);
            object2 = this.f;
            object2 = ((SpannableStringBuilder)object).append((CharSequence)object2);
            String string2 = this.d;
            ((SpannableStringBuilder)object2).append(string2);
            n9 = ((SpannableStringBuilder)object).length();
            n10 = this.f.length();
            n9 -= n10;
            string2 = this.d;
            n10 = string2.length();
            n9 -= n10;
            n10 = ((SpannableStringBuilder)object).length();
            if (n9 >= 0) {
                n12 = n9;
            }
            object2 = this.u;
            ((SpannableStringBuilder)object).setSpan(object2, n12, n10, n11);
            object2 = this.v;
            ((SpannableStringBuilder)object).setSpan(object2, n12, n10, n11);
            return this.n((SpannableStringBuilder)object);
        }
        object = this.x;
        n8 = ((Layout)object).getLineEnd(n9 -= n10);
        object2 = this.x;
        int n13 = this.l - n10;
        ((Layout)object2).getLineStart(n13);
        object2 = this.y;
        if (object2 != null && (n9 = object2.length()) <= n8) {
            object = this.y;
            n8 = object.length() - n10;
        }
        if ((object2 = this.y) != null && n8 > 0) {
            n8 += -3;
            n8 = Math.max(0, n8);
            object = object2.subSequence(0, n8).toString();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            object = this.b;
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            String string3 = "\n";
            object = ((String)object).replace("\n\n", string3);
            object2 = new SpannableStringBuilder((CharSequence)object);
            n8 = this.i ? 1 : 0;
            if (n8 != 0) {
                object = this.e;
                ((SpannableStringBuilder)object2).append((CharSequence)object);
                object = this.c;
                ((SpannableStringBuilder)object2).append((CharSequence)object);
                n8 = ((SpannableStringBuilder)object2).length();
                n10 = this.e.length();
                n8 -= n10;
                string3 = this.c;
                n10 = string3.length();
                n8 -= n10;
                n10 = ((SpannableStringBuilder)object2).length();
                if (n8 >= 0) {
                    n12 = n8;
                }
                object = this.u;
                ((SpannableStringBuilder)object2).setSpan(object, n12, n10, n11);
                object = this.w;
                ((SpannableStringBuilder)object2).setSpan(object, n12, n10, n11);
            }
            return this.n((SpannableStringBuilder)object2);
        }
        return object2;
    }

    private void i() {
        float f9 = this.s;
        int n8 = 0;
        Object object = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 == false) {
            this.s = f9 = this.getTextSize();
        }
        if ((f11 = (float)this.getLayoutDirection()) != (n8 = 1)) {
            n8 = 0;
            object = null;
        }
        Context context = this.getContext();
        int n9 = this.t;
        int n10 = -111;
        int n11 = n9 != 0 ? (n9 = R$mipmap.short_tv_ic_down_more) : n10;
        int n12 = this.m;
        int n13 = this.o;
        float f12 = this.s;
        Object object2 = new a(context, n11, n12, n13, f12, 0, n8 != 0);
        this.w = object2;
        context = this.getContext();
        n9 = this.t ? 1 : 0;
        n11 = n9 != 0 ? (n9 = R$mipmap.short_tv_ic_up_hide) : n10;
        n12 = this.n;
        n13 = this.p;
        f12 = this.s;
        object2 = new a(context, n11, n12, n13, f12, 0, n8 != 0);
        this.v = object2;
        object2 = new LinkMovementMethod();
        this.setMovementMethod((MovementMethod)object2);
        object2 = this.b;
        f11 = (float)TextUtils.isEmpty((CharSequence)object2);
        if (f11 != false) {
            this.b = object2 = "...";
        }
        if ((f11 = (float)TextUtils.isEmpty((CharSequence)(object2 = this.c))) != false) {
            object2 = this.getResources();
            n8 = R$string.short_tv_str_more;
            this.c = object2 = ((Resources)object2).getString(n8);
        }
        if ((f11 = (float)TextUtils.isEmpty((CharSequence)(object2 = this.d))) != false) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("\n");
            object = this.getResources();
            n9 = R$string.short_tv_str_hide;
            object = ((Resources)object).getString(n9);
            ((StringBuilder)object2).append((String)object);
            this.d = object2 = ((StringBuilder)object2).toString();
        }
        object2 = this.e;
        object = "  ";
        if (object2 == null) {
            this.e = object;
        }
        if ((object2 = this.f) == null) {
            this.f = object;
        }
        object2 = new b(this);
        this.setOnClickListener((View.OnClickListener)object2);
        object2 = this.getViewTreeObserver();
        object = new ExpandView$a(this);
        ((ViewTreeObserver)object2).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object);
    }

    private void j(Context object, AttributeSet attributeSet) {
        if (attributeSet == null) {
            this.i();
            return;
        }
        int[] nArray = R$styleable.ExpandView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        int n8 = ((TypedArray)object).getIndexCount();
        nArray = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            String string2;
            int n9;
            int n10 = ((TypedArray)object).getIndex(i8);
            if (n10 == (n9 = R$styleable.ExpandView_pop_hint_text_size)) {
                float f9;
                n9 = 0;
                this.s = f9 = ((TypedArray)object).getDimension(n10, 0.0f);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_reverse_Lines;
            boolean bl = true;
            if (n10 == n9) {
                this.l = n10 = ((TypedArray)object).getInteger(n10, bl ? 1 : 0);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_ellipsis;
            if (n10 == n9) {
                this.b = string2 = ((TypedArray)object).getString(n10);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_expand_hint;
            if (n10 == n9) {
                this.c = string2 = ((TypedArray)object).getString(n10);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_shrink_hint;
            if (n10 == n9) {
                this.d = string2 = ((TypedArray)object).getString(n10);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_toggle_enabled;
            if (n10 == n9) {
                n9 = this.g ? 1 : 0;
                n10 = ((TypedArray)object).getBoolean(n10, n9 != 0) ? 1 : 0;
                this.g = n10;
                continue;
            }
            n9 = R$styleable.ExpandView_pop_show_expand_hint;
            if (n10 == n9) {
                n9 = this.i ? 1 : 0;
                n10 = ((TypedArray)object).getBoolean(n10, n9 != 0) ? 1 : 0;
                this.i = n10;
                continue;
            }
            n9 = R$styleable.ExpandView_pop_show_shrink_hint;
            if (n10 == n9) {
                n9 = this.j ? 1 : 0;
                n10 = ((TypedArray)object).getBoolean(n10, n9 != 0) ? 1 : 0;
                this.j = n10;
                continue;
            }
            n9 = R$styleable.ExpandView_pop_expand_hint_color;
            int n11 = -1711276033;
            if (n10 == n9) {
                this.m = n10 = ((TypedArray)object).getInteger(n10, n11);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_shrink_hint_color;
            if (n10 == n9) {
                this.n = n10 = ((TypedArray)object).getInteger(n10, n11);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_expand_bg_Color;
            if (n10 == n9) {
                this.o = n10 = ((TypedArray)object).getInteger(n10, 0);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_shrink_bg_color;
            if (n10 == n9) {
                this.p = n10 = ((TypedArray)object).getInteger(n10, 0);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_Init_state;
            if (n10 == n9) {
                this.r = n10 = ((TypedArray)object).getInteger(n10, 0);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_expand_gap;
            if (n10 == n9) {
                this.e = string2 = ((TypedArray)object).getString(n10);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_collapse_gap;
            if (n10 == n9) {
                this.f = string2 = ((TypedArray)object).getString(n10);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_hash_tag_color;
            if (n10 == n9) {
                n9 = this.q;
                this.q = n10 = ((TypedArray)object).getInteger(n10, n9);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_show_hint_icon;
            if (n10 != n9) continue;
            n10 = ((TypedArray)object).getBoolean(n10, bl) ? 1 : 0;
            this.t = n10;
        }
        ((TypedArray)object).recycle();
        this.i();
    }

    private /* synthetic */ void k(View view) {
        this.o();
    }

    private /* synthetic */ void l(CharSequence charSequence) {
        this.setTitle(charSequence);
    }

    private /* synthetic */ CharSequence m(CharSequence charSequence) {
        int n8 = this.h;
        if (n8 != 0) {
            Object object = this.y;
            n8 = TextUtils.equals(charSequence, (CharSequence)object);
            boolean bl = false;
            CharSequence charSequence2 = null;
            if (n8 == 0) {
                this.x = null;
            }
            this.y = charSequence;
            n8 = this.getLayoutWidth();
            if (n8 > 0) {
                this.C = bl = true;
                charSequence2 = this.y;
                if (charSequence2 != null) {
                    charSequence = this.h(n8);
                }
                return charSequence;
            }
            n8 = this.k ? 1 : 0;
            if (n8 != 0) {
                object = new d(this, charSequence);
                long l8 = 100;
                this.postDelayed((Runnable)object, l8);
            }
            return null;
        }
        return charSequence;
    }

    private CharSequence n(SpannableStringBuilder spannableStringBuilder) {
        return spannableStringBuilder;
    }

    private void o() {
        boolean bl;
        String string2;
        Object object = this.getText().toString();
        boolean n8 = ((String)object).contains(string2 = this.c);
        if (n8 || (bl = ((String)(object = this.getText().toString())).contains(string2 = this.d))) {
            int n9 = this.r;
            int n10 = 1;
            if (n9 != 0) {
                if (n9 == n10) {
                    boolean bl2 = false;
                    this.r = 0;
                    object = this.z;
                    if (object != null) {
                        object.b(this);
                    }
                }
            } else {
                this.r = n10;
                object = this.z;
                if (object != null) {
                    object.a(this);
                }
            }
            object = this.y;
            this.setTitle((CharSequence)object);
        }
    }

    public void addLegacyHashTag(String string2, String string3) {
        this.B = string2;
        this.A = string3;
    }

    public void changeLocal() {
        Object object = this.getResources();
        int n8 = R$string.short_tv_str_more;
        this.c = object = ((Resources)object).getString(n8);
        object = this.getResources();
        n8 = R$string.short_tv_str_hide;
        this.d = object = ((Resources)object).getString(n8);
        super.changeLocal();
    }

    public int getExpandState() {
        return this.r;
    }

    public boolean isOutLines() {
        int n8;
        int n9;
        Layout layout2 = this.x;
        boolean bl = false;
        if (layout2 != null && (n9 = layout2.getLineCount()) > (n8 = this.l)) {
            bl = true;
        }
        return bl;
    }

    public boolean isSetTitleSuccess() {
        return this.C;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void reset() {
        this.r = 0;
        Object object = this.z;
        if (object != null) {
            object.b(this);
        }
        object = this.y;
        this.setTitle((CharSequence)object);
    }

    public void setCollapseEnable(boolean bl) {
        this.h = bl;
    }

    public void setExpandListener(ExpandView$c expandView$c) {
        this.z = expandView$c;
    }

    public void setOnClickHashTagListener(ExpandView$b expandView$b) {
    }

    public void setTitle(CharSequence charSequence) {
        c c9 = new c(this, charSequence);
        this.setTextAction(c9);
    }
}

