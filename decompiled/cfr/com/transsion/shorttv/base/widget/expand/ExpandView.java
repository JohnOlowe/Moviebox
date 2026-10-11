/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget.expand;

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
import com.transsion.shorttv.base.widget.TnTextView;
import com.transsion.shorttv.base.widget.expand.ExpandView$a;
import com.transsion.shorttv.base.widget.expand.ExpandView$b;
import com.transsion.shorttv.base.widget.expand.ExpandView$c;
import es.a;
import es.b;
import es.c;
import es.d;

public class ExpandView
extends TnTextView {
    public static final int STATE_EXPAND = 1;
    public static final int STATE_SHRINK;
    private String A;
    private String B;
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
        this.o = n8 = 0x33FFFFFF;
        this.p = n8;
        this.q = -1;
        this.r = 0;
        this.t = bl;
        this.k(context, attributeSet);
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
        this.o = n9 = 0x33FFFFFF;
        this.p = n9;
        this.q = -1;
        this.r = 0;
        this.t = bl;
        this.k(context, attributeSet);
    }

    public static /* synthetic */ void c(ExpandView expandView, CharSequence charSequence) {
        expandView.m(charSequence);
    }

    public static /* synthetic */ void d(ExpandView expandView, View view) {
        expandView.l(view);
    }

    public static /* synthetic */ CharSequence e(ExpandView expandView, CharSequence charSequence) {
        return expandView.n(charSequence);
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
        CharSequence charSequence;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        Object object;
        TextPaint textPaint = this.getPaint();
        Object object2 = this.y;
        Object object3 = "";
        if (object2 != null) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            object3 = this.y;
            ((StringBuilder)object2).append(object3);
            object = object2 = ((StringBuilder)object2).toString();
        } else {
            object = object3;
        }
        object2 = this.x;
        if (object2 == null) {
            StaticLayout staticLayout;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            n13 = 0;
            n12 = 1;
            float f9 = 1.0f;
            object2 = staticLayout;
            object3 = object;
            n11 = n8;
            staticLayout = new StaticLayout((CharSequence)object, textPaint, n8, alignment, f9, 0.0f, n12 != 0);
            this.x = staticLayout;
        }
        if ((n10 = ((Layout)(object2 = this.x)).getLineCount()) <= (n9 = this.l)) {
            object2 = this.y;
            if (object2 == null) {
                object2 = " ";
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)object2);
            return this.o(spannableStringBuilder);
        }
        n10 = this.r;
        n13 = 0;
        n12 = 33;
        int n14 = 1;
        if (n10 != 0) {
            if (n10 != n14 || (n8 = (int)(this.j ? 1 : 0)) == 0) {
                object2 = this.y;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)object2);
                return this.o(spannableStringBuilder);
            }
            object2 = this.y;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence)object2);
            object2 = this.f;
            object2 = spannableStringBuilder.append((CharSequence)object2);
            object3 = this.d;
            ((SpannableStringBuilder)object2).append((CharSequence)object3);
            n10 = spannableStringBuilder.length();
            n9 = this.f.length();
            n10 -= n9;
            object3 = this.d;
            n9 = ((String)object3).length();
            n10 -= n9;
            n9 = spannableStringBuilder.length();
            if (n10 >= 0) {
                n13 = n10;
            }
            object2 = this.u;
            spannableStringBuilder.setSpan(object2, n13, n9, n12);
            object2 = this.v;
            spannableStringBuilder.setSpan(object2, n13, n9, n12);
            return this.o(spannableStringBuilder);
        }
        object2 = this.x;
        int n15 = ((Layout)object2).getLineEnd(n9 -= n14);
        object2 = this.x;
        n9 = this.l - n14;
        n11 = ((Layout)object2).getLineStart(n9);
        object2 = this;
        object3 = object;
        n8 = this.i((String)object, textPaint, n11, n15, n8);
        object2 = this.y;
        if (object2 != null && (n10 = object2.length()) <= n8) {
            charSequence = this.y;
            n8 = charSequence.length() - n14;
        }
        if ((object2 = this.y) != null && n8 > 0) {
            charSequence = object2.subSequence(0, n8);
            object2 = new SpannableStringBuilder(charSequence);
            charSequence = this.b;
            charSequence = ((SpannableStringBuilder)object2).append(charSequence);
            n10 = this.i ? 1 : 0;
            if (n10 != 0) {
                object2 = this.e;
                ((SpannableStringBuilder)charSequence).append((CharSequence)object2);
                object2 = this.c;
                ((SpannableStringBuilder)charSequence).append((CharSequence)object2);
                n10 = ((SpannableStringBuilder)charSequence).length();
                n9 = this.e.length();
                n10 -= n9;
                object3 = this.c;
                n9 = ((String)object3).length();
                n10 -= n9;
                n9 = ((SpannableStringBuilder)charSequence).length();
                if (n10 >= 0) {
                    n13 = n10;
                }
                object2 = this.u;
                ((SpannableStringBuilder)charSequence).setSpan(object2, n13, n9, n12);
                object2 = this.w;
                ((SpannableStringBuilder)charSequence).setSpan(object2, n13, n9, n12);
            }
            return this.o((SpannableStringBuilder)charSequence);
        }
        return object2;
    }

    private int i(String string2, TextPaint textPaint, int n8, int n9, int n10) {
        CharSequence charSequence;
        Object object = this.w;
        String string3 = this.b;
        int n11 = this.i;
        if (n11 != 0) {
            charSequence = new StringBuilder();
            String string4 = this.c;
            ((StringBuilder)charSequence).append(string4);
            string4 = this.e;
            ((StringBuilder)charSequence).append(string4);
            charSequence = ((StringBuilder)charSequence).toString();
        } else {
            charSequence = "";
        }
        int n12 = ((a)object).e(textPaint, string3, charSequence);
        float f9 = n10 - n12;
        object = textPaint;
        string3 = string2;
        n11 = n8;
        return textPaint.breakText(string2, n8, n9, true, f9, null) + n8;
    }

    private void j() {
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
        int n14 = 6;
        int n15 = 8;
        Object object2 = new a(context, n11, n12, n13, f12, n14, n8 != 0, n15);
        this.w = object2;
        context = this.getContext();
        n9 = this.t ? 1 : 0;
        n11 = n9 != 0 ? (n9 = R$mipmap.short_tv_ic_up_hide) : n10;
        n12 = this.n;
        n13 = this.p;
        f12 = this.s;
        n14 = 6;
        n15 = 8;
        object2 = new a(context, n11, n12, n13, f12, n14, n8 != 0, n15);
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
            object2 = this.getResources();
            n8 = R$string.short_tv_str_hide;
            this.d = object2 = ((Resources)object2).getString(n8);
        }
        object2 = this.e;
        object = "  ";
        if (object2 == null) {
            this.e = object;
        }
        if ((object2 = this.f) == null) {
            this.f = object;
        }
        object2 = new c(this);
        this.setOnClickListener((View.OnClickListener)object2);
        object2 = this.getViewTreeObserver();
        object = new ExpandView$a(this);
        ((ViewTreeObserver)object2).addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener)object);
    }

    private void k(Context object, AttributeSet attributeSet) {
        if (attributeSet == null) {
            this.j();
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
            n11 = 0x33FFFFFF;
            if (n10 == n9) {
                this.o = n10 = ((TypedArray)object).getInteger(n10, n11);
                continue;
            }
            n9 = R$styleable.ExpandView_pop_shrink_bg_color;
            if (n10 == n9) {
                this.p = n10 = ((TypedArray)object).getInteger(n10, n11);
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
        this.j();
    }

    private /* synthetic */ void l(View view) {
        this.p();
    }

    private /* synthetic */ void m(CharSequence charSequence) {
        boolean bl = this.k;
        if (bl) {
            this.setTitle(charSequence);
        }
    }

    private /* synthetic */ CharSequence n(CharSequence charSequence) {
        int n8 = this.h;
        if (n8 != 0) {
            Object object = this.y;
            n8 = TextUtils.equals(charSequence, (CharSequence)object);
            CharSequence charSequence2 = null;
            if (n8 == 0) {
                this.x = null;
            }
            this.y = charSequence;
            n8 = this.getLayoutWidth();
            if (n8 > 0) {
                charSequence2 = this.y;
                if (charSequence2 != null) {
                    charSequence = this.h(n8);
                }
                return charSequence;
            }
            object = new d(this, charSequence);
            this.postDelayed((Runnable)object, 200L);
            return null;
        }
        return charSequence;
    }

    private CharSequence o(SpannableStringBuilder spannableStringBuilder) {
        return spannableStringBuilder;
    }

    private void p() {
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
        b b9 = new b(this, charSequence);
        this.setTextAction(b9);
    }
}

