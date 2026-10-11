package com.transsion.shorttv.base.widget.expand;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv.base.widget.TnTextView;
import es.d;

/* compiled from: source */
public class ExpandView extends TnTextView {
    public static final int STATE_EXPAND = 1;
    public static final int STATE_SHRINK = 0;
    private String A;
    private String B;

    /* renamed from: b  reason: collision with root package name */
    private String f65094b;

    /* renamed from: c  reason: collision with root package name */
    private String f65095c;

    /* renamed from: d  reason: collision with root package name */
    private String f65096d;

    /* renamed from: e  reason: collision with root package name */
    private String f65097e;

    /* renamed from: f  reason: collision with root package name */
    private String f65098f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f65099g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f65100h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f65101i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f65102j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f65103k;

    /* renamed from: l  reason: collision with root package name */
    private int f65104l;

    /* renamed from: m  reason: collision with root package name */
    private int f65105m;

    /* renamed from: n  reason: collision with root package name */
    private int f65106n;

    /* renamed from: o  reason: collision with root package name */
    private int f65107o;

    /* renamed from: p  reason: collision with root package name */
    private int f65108p;

    /* renamed from: q  reason: collision with root package name */
    private int f65109q;

    /* renamed from: r  reason: collision with root package name */
    private int f65110r;

    /* renamed from: s  reason: collision with root package name */
    private float f65111s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f65112t;

    /* renamed from: u  reason: collision with root package name */
    private ClickableSpan f65113u;

    /* renamed from: v  reason: collision with root package name */
    private es.a f65114v;

    /* renamed from: w  reason: collision with root package name */
    private es.a f65115w;

    /* renamed from: x  reason: collision with root package name */
    private Layout f65116x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f65117y;

    /* renamed from: z  reason: collision with root package name */
    private c f65118z;

    /* compiled from: source */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            ExpandView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ExpandView expandView = ExpandView.this;
            expandView.setTitle(expandView.f65117y);
            ExpandView.this.f65103k = true;
        }
    }

    /* compiled from: source */
    public interface b {
    }

    /* compiled from: source */
    public interface c {
        void a(ExpandView expandView);

        void b(ExpandView expandView);
    }

    public ExpandView(Context context) {
        this(context, (AttributeSet) null);
    }

    private int getLayoutWidth() {
        int i11;
        Layout layout = getLayout();
        if (layout != null) {
            i11 = layout.getWidth();
        } else {
            i11 = 0;
        }
        if (i11 > 0 || getWidth() == 0) {
            return i11;
        }
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private CharSequence h(int i11) {
        String str;
        TextPaint paint = getPaint();
        if (this.f65117y != null) {
            str = "" + this.f65117y;
        } else {
            str = "";
        }
        if (this.f65116x == null) {
            this.f65116x = new StaticLayout(str, paint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        int lineCount = this.f65116x.getLineCount();
        int i12 = this.f65104l;
        if (lineCount <= i12) {
            CharSequence charSequence = this.f65117y;
            if (charSequence == null) {
                charSequence = " ";
            }
            return o(new SpannableStringBuilder(charSequence));
        }
        int i13 = this.f65110r;
        int i14 = 0;
        if (i13 == 0) {
            int i15 = i(str, paint, this.f65116x.getLineStart(this.f65104l - 1), this.f65116x.getLineEnd(i12 - 1), i11);
            CharSequence charSequence2 = this.f65117y;
            if (charSequence2 != null && charSequence2.length() <= i15) {
                i15 = this.f65117y.length() - 1;
            }
            CharSequence charSequence3 = this.f65117y;
            if (charSequence3 == null || i15 <= 0) {
                return charSequence3;
            }
            SpannableStringBuilder append = new SpannableStringBuilder(charSequence3.subSequence(0, i15)).append(this.f65094b);
            if (this.f65101i) {
                append.append(this.f65097e);
                append.append(this.f65095c);
                int length = (append.length() - this.f65097e.length()) - this.f65095c.length();
                int length2 = append.length();
                if (length >= 0) {
                    i14 = length;
                }
                append.setSpan(this.f65113u, i14, length2, 33);
                append.setSpan(this.f65115w, i14, length2, 33);
            }
            return o(append);
        } else if (i13 != 1 || !this.f65102j) {
            return o(new SpannableStringBuilder(this.f65117y));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f65117y);
            spannableStringBuilder.append(this.f65098f).append(this.f65096d);
            int length3 = (spannableStringBuilder.length() - this.f65098f.length()) - this.f65096d.length();
            int length4 = spannableStringBuilder.length();
            if (length3 >= 0) {
                i14 = length3;
            }
            spannableStringBuilder.setSpan(this.f65113u, i14, length4, 33);
            spannableStringBuilder.setSpan(this.f65114v, i14, length4, 33);
            return o(spannableStringBuilder);
        }
    }

    private int i(String str, TextPaint textPaint, int i11, int i12, int i13) {
        String str2;
        es.a aVar = this.f65115w;
        String str3 = this.f65094b;
        if (this.f65101i) {
            str2 = this.f65095c + this.f65097e;
        } else {
            str2 = "";
        }
        return textPaint.breakText(str, i11, i12, true, (float) (i13 - aVar.e(textPaint, str3, str2)), (float[]) null) + i11;
    }

    private void j() {
        int i11;
        int i12;
        if (this.f65111s == 0.0f) {
            this.f65111s = getTextSize();
        }
        boolean z10 = true;
        if (getLayoutDirection() != 1) {
            z10 = false;
        }
        Context context = getContext();
        if (this.f65112t) {
            i11 = R$mipmap.short_tv_ic_down_more;
        } else {
            i11 = -111;
        }
        this.f65115w = new es.a(context, i11, this.f65105m, this.f65107o, this.f65111s, 6, z10, 8);
        Context context2 = getContext();
        if (this.f65112t) {
            i12 = R$mipmap.short_tv_ic_up_hide;
        } else {
            i12 = -111;
        }
        this.f65114v = new es.a(context2, i12, this.f65106n, this.f65108p, this.f65111s, 6, z10, 8);
        setMovementMethod(new LinkMovementMethod());
        if (TextUtils.isEmpty(this.f65094b)) {
            this.f65094b = "...";
        }
        if (TextUtils.isEmpty(this.f65095c)) {
            this.f65095c = getResources().getString(R$string.short_tv_str_more);
        }
        if (TextUtils.isEmpty(this.f65096d)) {
            this.f65096d = getResources().getString(R$string.short_tv_str_hide);
        }
        if (this.f65097e == null) {
            this.f65097e = "  ";
        }
        if (this.f65098f == null) {
            this.f65098f = "  ";
        }
        setOnClickListener(new es.c(this));
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private void k(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            j();
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = obtainStyledAttributes.getIndex(i11);
            if (index == R$styleable.ExpandView_pop_hint_text_size) {
                this.f65111s = obtainStyledAttributes.getDimension(index, 0.0f);
            } else if (index == R$styleable.ExpandView_pop_reverse_Lines) {
                this.f65104l = obtainStyledAttributes.getInteger(index, 1);
            } else if (index == R$styleable.ExpandView_pop_ellipsis) {
                this.f65094b = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_expand_hint) {
                this.f65095c = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint) {
                this.f65096d = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_toggle_enabled) {
                this.f65099g = obtainStyledAttributes.getBoolean(index, this.f65099g);
            } else if (index == R$styleable.ExpandView_pop_show_expand_hint) {
                this.f65101i = obtainStyledAttributes.getBoolean(index, this.f65101i);
            } else if (index == R$styleable.ExpandView_pop_show_shrink_hint) {
                this.f65102j = obtainStyledAttributes.getBoolean(index, this.f65102j);
            } else if (index == R$styleable.ExpandView_pop_expand_hint_color) {
                this.f65105m = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint_color) {
                this.f65106n = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_expand_bg_Color) {
                this.f65107o = obtainStyledAttributes.getInteger(index, 872415231);
            } else if (index == R$styleable.ExpandView_pop_shrink_bg_color) {
                this.f65108p = obtainStyledAttributes.getInteger(index, 872415231);
            } else if (index == R$styleable.ExpandView_pop_Init_state) {
                this.f65110r = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_expand_gap) {
                this.f65097e = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_collapse_gap) {
                this.f65098f = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_hash_tag_color) {
                this.f65109q = obtainStyledAttributes.getInteger(index, this.f65109q);
            } else if (index == R$styleable.ExpandView_pop_show_hint_icon) {
                this.f65112t = obtainStyledAttributes.getBoolean(index, true);
            }
        }
        obtainStyledAttributes.recycle();
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        p();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(CharSequence charSequence) {
        if (this.f65103k) {
            setTitle(charSequence);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CharSequence n(CharSequence charSequence) {
        if (!this.f65100h) {
            return charSequence;
        }
        if (!TextUtils.equals(charSequence, this.f65117y)) {
            this.f65116x = null;
        }
        this.f65117y = charSequence;
        int layoutWidth = getLayoutWidth();
        if (layoutWidth <= 0) {
            postDelayed(new d(this, charSequence), 200);
            return null;
        } else if (this.f65117y == null) {
            return charSequence;
        } else {
            return h(layoutWidth);
        }
    }

    private void p() {
        if (getText().toString().contains(this.f65095c) || getText().toString().contains(this.f65096d)) {
            int i11 = this.f65110r;
            if (i11 == 0) {
                this.f65110r = 1;
                c cVar = this.f65118z;
                if (cVar != null) {
                    cVar.a(this);
                }
            } else if (i11 == 1) {
                this.f65110r = 0;
                c cVar2 = this.f65118z;
                if (cVar2 != null) {
                    cVar2.b(this);
                }
            }
            setTitle(this.f65117y);
        }
    }

    public void addLegacyHashTag(String str, String str2) {
        this.B = str;
        this.A = str2;
    }

    public void changeLocal() {
        this.f65095c = getResources().getString(R$string.short_tv_str_more);
        this.f65096d = getResources().getString(R$string.short_tv_str_hide);
        super.changeLocal();
    }

    public int getExpandState() {
        return this.f65110r;
    }

    public boolean isOutLines() {
        Layout layout = this.f65116x;
        if (layout == null || layout.getLineCount() <= this.f65104l) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void reset() {
        this.f65110r = 0;
        c cVar = this.f65118z;
        if (cVar != null) {
            cVar.b(this);
        }
        setTitle(this.f65117y);
    }

    public void setCollapseEnable(boolean z10) {
        this.f65100h = z10;
    }

    public void setExpandListener(c cVar) {
        this.f65118z = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        setTextAction(new es.b(this, charSequence));
    }

    public ExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65097e = "  ";
        this.f65098f = "  ";
        this.f65099g = false;
        this.f65100h = true;
        this.f65101i = true;
        this.f65102j = true;
        this.f65103k = false;
        this.f65104l = 1;
        this.f65105m = -1711276033;
        this.f65106n = -1711276033;
        this.f65107o = 872415231;
        this.f65108p = 872415231;
        this.f65109q = -1;
        this.f65110r = 0;
        this.f65112t = true;
        k(context, attributeSet);
    }

    public ExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65097e = "  ";
        this.f65098f = "  ";
        this.f65099g = false;
        this.f65100h = true;
        this.f65101i = true;
        this.f65102j = true;
        this.f65103k = false;
        this.f65104l = 1;
        this.f65105m = -1711276033;
        this.f65106n = -1711276033;
        this.f65107o = 872415231;
        this.f65108p = 872415231;
        this.f65109q = -1;
        this.f65110r = 0;
        this.f65112t = true;
        k(context, attributeSet);
    }

    private CharSequence o(SpannableStringBuilder spannableStringBuilder) {
        return spannableStringBuilder;
    }

    public void setOnClickHashTagListener(b bVar) {
    }
}
