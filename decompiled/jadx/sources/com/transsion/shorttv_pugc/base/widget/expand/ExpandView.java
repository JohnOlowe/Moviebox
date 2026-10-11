package com.transsion.shorttv_pugc.base.widget.expand;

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
import com.transsion.shorttv_pugc.base.widget.TnTextView;
import jt.d;

/* compiled from: source */
public class ExpandView extends TnTextView {
    public static final int STATE_EXPAND = 1;
    public static final int STATE_SHRINK = 0;
    private String A;
    private String B;
    private boolean C;

    /* renamed from: b  reason: collision with root package name */
    private String f66077b;

    /* renamed from: c  reason: collision with root package name */
    private String f66078c;

    /* renamed from: d  reason: collision with root package name */
    private String f66079d;

    /* renamed from: e  reason: collision with root package name */
    private String f66080e;

    /* renamed from: f  reason: collision with root package name */
    private String f66081f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f66082g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f66083h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f66084i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f66085j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f66086k;

    /* renamed from: l  reason: collision with root package name */
    private int f66087l;

    /* renamed from: m  reason: collision with root package name */
    private int f66088m;

    /* renamed from: n  reason: collision with root package name */
    private int f66089n;

    /* renamed from: o  reason: collision with root package name */
    private int f66090o;

    /* renamed from: p  reason: collision with root package name */
    private int f66091p;

    /* renamed from: q  reason: collision with root package name */
    private int f66092q;

    /* renamed from: r  reason: collision with root package name */
    private int f66093r;

    /* renamed from: s  reason: collision with root package name */
    private float f66094s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f66095t;

    /* renamed from: u  reason: collision with root package name */
    private ClickableSpan f66096u;

    /* renamed from: v  reason: collision with root package name */
    private jt.a f66097v;

    /* renamed from: w  reason: collision with root package name */
    private jt.a f66098w;

    /* renamed from: x  reason: collision with root package name */
    private Layout f66099x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f66100y;

    /* renamed from: z  reason: collision with root package name */
    private c f66101z;

    /* compiled from: source */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            ExpandView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ExpandView expandView = ExpandView.this;
            expandView.l(expandView.f66100y);
            ExpandView.this.f66086k = true;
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
        TextPaint paint = getPaint();
        String str = "";
        if (this.f66100y != null) {
            str = str + this.f66100y;
        }
        if (this.f66099x == null) {
            this.f66099x = new StaticLayout(str, paint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        int lineCount = this.f66099x.getLineCount();
        int i12 = this.f66087l;
        if (lineCount <= i12) {
            CharSequence charSequence = this.f66100y;
            if (charSequence == null) {
                charSequence = " ";
            }
            return n(new SpannableStringBuilder(charSequence));
        }
        int i13 = this.f66093r;
        int i14 = 0;
        if (i13 == 0) {
            int lineEnd = this.f66099x.getLineEnd(i12 - 1);
            this.f66099x.getLineStart(this.f66087l - 1);
            CharSequence charSequence2 = this.f66100y;
            if (charSequence2 != null && charSequence2.length() <= lineEnd) {
                lineEnd = this.f66100y.length() - 1;
            }
            CharSequence charSequence3 = this.f66100y;
            if (charSequence3 == null || lineEnd <= 0) {
                return charSequence3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((charSequence3.subSequence(0, Math.max(0, lineEnd - 3)).toString() + this.f66077b).replace("\n\n", "\n"));
            if (this.f66084i) {
                spannableStringBuilder.append(this.f66080e);
                spannableStringBuilder.append(this.f66078c);
                int length = (spannableStringBuilder.length() - this.f66080e.length()) - this.f66078c.length();
                int length2 = spannableStringBuilder.length();
                if (length >= 0) {
                    i14 = length;
                }
                spannableStringBuilder.setSpan(this.f66096u, i14, length2, 33);
                spannableStringBuilder.setSpan(this.f66098w, i14, length2, 33);
            }
            return n(spannableStringBuilder);
        } else if (i13 != 1 || !this.f66085j) {
            return n(new SpannableStringBuilder(this.f66100y));
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.f66100y);
            spannableStringBuilder2.append(this.f66081f).append(this.f66079d);
            int length3 = (spannableStringBuilder2.length() - this.f66081f.length()) - this.f66079d.length();
            int length4 = spannableStringBuilder2.length();
            if (length3 >= 0) {
                i14 = length3;
            }
            spannableStringBuilder2.setSpan(this.f66096u, i14, length4, 33);
            spannableStringBuilder2.setSpan(this.f66097v, i14, length4, 33);
            return n(spannableStringBuilder2);
        }
    }

    private void i() {
        int i11;
        int i12;
        if (this.f66094s == 0.0f) {
            this.f66094s = getTextSize();
        }
        boolean z10 = true;
        if (getLayoutDirection() != 1) {
            z10 = false;
        }
        Context context = getContext();
        if (this.f66095t) {
            i11 = R$mipmap.short_tv_ic_down_more;
        } else {
            i11 = -111;
        }
        this.f66098w = new jt.a(context, i11, this.f66088m, this.f66090o, this.f66094s, 0, z10);
        Context context2 = getContext();
        if (this.f66095t) {
            i12 = R$mipmap.short_tv_ic_up_hide;
        } else {
            i12 = -111;
        }
        this.f66097v = new jt.a(context2, i12, this.f66089n, this.f66091p, this.f66094s, 0, z10);
        setMovementMethod(new LinkMovementMethod());
        if (TextUtils.isEmpty(this.f66077b)) {
            this.f66077b = "...";
        }
        if (TextUtils.isEmpty(this.f66078c)) {
            this.f66078c = getResources().getString(R$string.short_tv_str_more);
        }
        if (TextUtils.isEmpty(this.f66079d)) {
            this.f66079d = "\n" + getResources().getString(R$string.short_tv_str_hide);
        }
        if (this.f66080e == null) {
            this.f66080e = "  ";
        }
        if (this.f66081f == null) {
            this.f66081f = "  ";
        }
        setOnClickListener(new jt.b(this));
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private void j(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            i();
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandView);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = obtainStyledAttributes.getIndex(i11);
            if (index == R$styleable.ExpandView_pop_hint_text_size) {
                this.f66094s = obtainStyledAttributes.getDimension(index, 0.0f);
            } else if (index == R$styleable.ExpandView_pop_reverse_Lines) {
                this.f66087l = obtainStyledAttributes.getInteger(index, 1);
            } else if (index == R$styleable.ExpandView_pop_ellipsis) {
                this.f66077b = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_expand_hint) {
                this.f66078c = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint) {
                this.f66079d = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_toggle_enabled) {
                this.f66082g = obtainStyledAttributes.getBoolean(index, this.f66082g);
            } else if (index == R$styleable.ExpandView_pop_show_expand_hint) {
                this.f66084i = obtainStyledAttributes.getBoolean(index, this.f66084i);
            } else if (index == R$styleable.ExpandView_pop_show_shrink_hint) {
                this.f66085j = obtainStyledAttributes.getBoolean(index, this.f66085j);
            } else if (index == R$styleable.ExpandView_pop_expand_hint_color) {
                this.f66088m = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint_color) {
                this.f66089n = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_expand_bg_Color) {
                this.f66090o = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_shrink_bg_color) {
                this.f66091p = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_Init_state) {
                this.f66093r = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_expand_gap) {
                this.f66080e = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_collapse_gap) {
                this.f66081f = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_hash_tag_color) {
                this.f66092q = obtainStyledAttributes.getInteger(index, this.f66092q);
            } else if (index == R$styleable.ExpandView_pop_show_hint_icon) {
                this.f66095t = obtainStyledAttributes.getBoolean(index, true);
            }
        }
        obtainStyledAttributes.recycle();
        i();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CharSequence m(CharSequence charSequence) {
        if (!this.f66083h) {
            return charSequence;
        }
        if (!TextUtils.equals(charSequence, this.f66100y)) {
            this.f66099x = null;
        }
        this.f66100y = charSequence;
        int layoutWidth = getLayoutWidth();
        if (layoutWidth > 0) {
            this.C = true;
            if (this.f66100y == null) {
                return charSequence;
            }
            return h(layoutWidth);
        }
        if (this.f66086k) {
            postDelayed(new d(this, charSequence), 100);
        }
        return null;
    }

    private void o() {
        if (getText().toString().contains(this.f66078c) || getText().toString().contains(this.f66079d)) {
            int i11 = this.f66093r;
            if (i11 == 0) {
                this.f66093r = 1;
                c cVar = this.f66101z;
                if (cVar != null) {
                    cVar.a(this);
                }
            } else if (i11 == 1) {
                this.f66093r = 0;
                c cVar2 = this.f66101z;
                if (cVar2 != null) {
                    cVar2.b(this);
                }
            }
            l(this.f66100y);
        }
    }

    public void addLegacyHashTag(String str, String str2) {
        this.B = str;
        this.A = str2;
    }

    public void changeLocal() {
        this.f66078c = getResources().getString(R$string.short_tv_str_more);
        this.f66079d = getResources().getString(R$string.short_tv_str_hide);
        super.changeLocal();
    }

    public int getExpandState() {
        return this.f66093r;
    }

    public boolean isOutLines() {
        Layout layout = this.f66099x;
        if (layout == null || layout.getLineCount() <= this.f66087l) {
            return false;
        }
        return true;
    }

    public boolean isSetTitleSuccess() {
        return this.C;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void reset() {
        this.f66093r = 0;
        c cVar = this.f66101z;
        if (cVar != null) {
            cVar.b(this);
        }
        l(this.f66100y);
    }

    public void setCollapseEnable(boolean z10) {
        this.f66083h = z10;
    }

    public void setExpandListener(c cVar) {
        this.f66101z = cVar;
    }

    /* renamed from: setTitle */
    public void l(CharSequence charSequence) {
        setTextAction(new jt.c(this, charSequence));
    }

    public ExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f66080e = "  ";
        this.f66081f = "  ";
        this.f66082g = false;
        this.f66083h = true;
        this.f66084i = true;
        this.f66085j = true;
        this.f66086k = false;
        this.f66087l = 1;
        this.f66088m = -1711276033;
        this.f66089n = -1711276033;
        this.f66090o = 0;
        this.f66091p = 0;
        this.f66092q = -1;
        this.f66093r = 0;
        this.f66095t = true;
        this.C = false;
        j(context, attributeSet);
    }

    public ExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f66080e = "  ";
        this.f66081f = "  ";
        this.f66082g = false;
        this.f66083h = true;
        this.f66084i = true;
        this.f66085j = true;
        this.f66086k = false;
        this.f66087l = 1;
        this.f66088m = -1711276033;
        this.f66089n = -1711276033;
        this.f66090o = 0;
        this.f66091p = 0;
        this.f66092q = -1;
        this.f66093r = 0;
        this.f66095t = true;
        this.C = false;
        j(context, attributeSet);
    }

    private CharSequence n(SpannableStringBuilder spannableStringBuilder) {
        return spannableStringBuilder;
    }

    public void setOnClickHashTagListener(b bVar) {
    }
}
