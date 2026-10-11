package com.transsion.ugcvideodetail.widget.expand;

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
import uv.d;

/* compiled from: source */
public class UGCImmExpandView extends TnTextView {
    public static final int STATE_EXPAND = 1;
    public static final int STATE_SHRINK = 0;
    private String A;
    private boolean B;

    /* renamed from: b  reason: collision with root package name */
    private String f68694b;

    /* renamed from: c  reason: collision with root package name */
    private String f68695c;

    /* renamed from: d  reason: collision with root package name */
    private String f68696d;

    /* renamed from: e  reason: collision with root package name */
    private String f68697e;

    /* renamed from: f  reason: collision with root package name */
    private String f68698f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f68699g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f68700h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f68701i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f68702j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f68703k;

    /* renamed from: l  reason: collision with root package name */
    private int f68704l;

    /* renamed from: m  reason: collision with root package name */
    private int f68705m;

    /* renamed from: n  reason: collision with root package name */
    private int f68706n;

    /* renamed from: o  reason: collision with root package name */
    private int f68707o;

    /* renamed from: p  reason: collision with root package name */
    private int f68708p;

    /* renamed from: q  reason: collision with root package name */
    private int f68709q;

    /* renamed from: r  reason: collision with root package name */
    private int f68710r;

    /* renamed from: s  reason: collision with root package name */
    private float f68711s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f68712t;

    /* renamed from: u  reason: collision with root package name */
    private ClickableSpan f68713u;

    /* renamed from: v  reason: collision with root package name */
    private uv.a f68714v;

    /* renamed from: w  reason: collision with root package name */
    private uv.a f68715w;

    /* renamed from: x  reason: collision with root package name */
    private Layout f68716x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f68717y;

    /* renamed from: z  reason: collision with root package name */
    private String f68718z;

    /* compiled from: source */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            UGCImmExpandView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            UGCImmExpandView uGCImmExpandView = UGCImmExpandView.this;
            uGCImmExpandView.l(uGCImmExpandView.f68717y);
            UGCImmExpandView.this.f68703k = true;
        }
    }

    /* compiled from: source */
    public interface b {
    }

    /* compiled from: source */
    public interface c {
    }

    public UGCImmExpandView(Context context) {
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
        if (this.f68717y != null) {
            str = str + this.f68717y;
        }
        if (this.f68716x == null) {
            this.f68716x = new StaticLayout(str, paint, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        int lineCount = this.f68716x.getLineCount();
        int i12 = this.f68704l;
        if (lineCount <= i12) {
            CharSequence charSequence = this.f68717y;
            if (charSequence == null) {
                charSequence = " ";
            }
            return n(new SpannableStringBuilder(charSequence));
        }
        int i13 = this.f68710r;
        int i14 = 0;
        if (i13 == 0) {
            int lineEnd = this.f68716x.getLineEnd(i12 - 1);
            this.f68716x.getLineStart(this.f68704l - 1);
            CharSequence charSequence2 = this.f68717y;
            if (charSequence2 != null && charSequence2.length() <= lineEnd) {
                lineEnd = this.f68717y.length() - 1;
            }
            CharSequence charSequence3 = this.f68717y;
            if (charSequence3 == null || lineEnd <= 0) {
                return charSequence3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((charSequence3.subSequence(0, Math.max(0, lineEnd - 3)).toString() + this.f68694b).replace("\n\n", "\n"));
            if (this.f68701i) {
                spannableStringBuilder.append(this.f68697e);
                spannableStringBuilder.append(this.f68695c);
                int length = (spannableStringBuilder.length() - this.f68697e.length()) - this.f68695c.length();
                int length2 = spannableStringBuilder.length();
                if (length >= 0) {
                    i14 = length;
                }
                spannableStringBuilder.setSpan(this.f68713u, i14, length2, 33);
                spannableStringBuilder.setSpan(this.f68715w, i14, length2, 33);
            }
            return n(spannableStringBuilder);
        } else if (i13 != 1 || !this.f68702j) {
            return n(new SpannableStringBuilder(this.f68717y));
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.f68717y);
            spannableStringBuilder2.append(this.f68698f).append(this.f68696d);
            int length3 = (spannableStringBuilder2.length() - this.f68698f.length()) - this.f68696d.length();
            int length4 = spannableStringBuilder2.length();
            if (length3 >= 0) {
                i14 = length3;
            }
            spannableStringBuilder2.setSpan(this.f68713u, i14, length4, 33);
            spannableStringBuilder2.setSpan(this.f68714v, i14, length4, 33);
            return n(spannableStringBuilder2);
        }
    }

    private void i() {
        int i11;
        int i12;
        if (this.f68711s == 0.0f) {
            this.f68711s = getTextSize();
        }
        boolean z10 = true;
        if (getLayoutDirection() != 1) {
            z10 = false;
        }
        Context context = getContext();
        if (this.f68712t) {
            i11 = R$mipmap.short_tv_ic_down_more;
        } else {
            i11 = -111;
        }
        this.f68715w = new uv.a(context, i11, this.f68705m, this.f68707o, this.f68711s, 0, z10);
        Context context2 = getContext();
        if (this.f68712t) {
            i12 = R$mipmap.short_tv_ic_up_hide;
        } else {
            i12 = -111;
        }
        this.f68714v = new uv.a(context2, i12, this.f68706n, this.f68708p, this.f68711s, 0, z10);
        setMovementMethod(new LinkMovementMethod());
        if (TextUtils.isEmpty(this.f68694b)) {
            this.f68694b = "...";
        }
        if (TextUtils.isEmpty(this.f68695c)) {
            this.f68695c = getResources().getString(R$string.short_tv_str_more);
        }
        if (TextUtils.isEmpty(this.f68696d)) {
            this.f68696d = "\n" + getResources().getString(R$string.short_tv_str_hide);
        }
        if (this.f68697e == null) {
            this.f68697e = "  ";
        }
        if (this.f68698f == null) {
            this.f68698f = "  ";
        }
        setOnClickListener(new uv.c(this));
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
                this.f68711s = obtainStyledAttributes.getDimension(index, 0.0f);
            } else if (index == R$styleable.ExpandView_pop_reverse_Lines) {
                this.f68704l = obtainStyledAttributes.getInteger(index, 1);
            } else if (index == R$styleable.ExpandView_pop_ellipsis) {
                this.f68694b = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_expand_hint) {
                this.f68695c = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint) {
                this.f68696d = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_toggle_enabled) {
                this.f68699g = obtainStyledAttributes.getBoolean(index, this.f68699g);
            } else if (index == R$styleable.ExpandView_pop_show_expand_hint) {
                this.f68701i = obtainStyledAttributes.getBoolean(index, this.f68701i);
            } else if (index == R$styleable.ExpandView_pop_show_shrink_hint) {
                this.f68702j = obtainStyledAttributes.getBoolean(index, this.f68702j);
            } else if (index == R$styleable.ExpandView_pop_expand_hint_color) {
                this.f68705m = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_shrink_hint_color) {
                this.f68706n = obtainStyledAttributes.getInteger(index, -1711276033);
            } else if (index == R$styleable.ExpandView_pop_expand_bg_Color) {
                this.f68707o = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_shrink_bg_color) {
                this.f68708p = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_Init_state) {
                this.f68710r = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.ExpandView_pop_expand_gap) {
                this.f68697e = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_collapse_gap) {
                this.f68698f = obtainStyledAttributes.getString(index);
            } else if (index == R$styleable.ExpandView_pop_hash_tag_color) {
                this.f68709q = obtainStyledAttributes.getInteger(index, this.f68709q);
            } else if (index == R$styleable.ExpandView_pop_show_hint_icon) {
                this.f68712t = obtainStyledAttributes.getBoolean(index, true);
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
        if (!this.f68700h) {
            return charSequence;
        }
        if (!TextUtils.equals(charSequence, this.f68717y)) {
            this.f68716x = null;
        }
        this.f68717y = charSequence;
        int layoutWidth = getLayoutWidth();
        if (layoutWidth > 0) {
            this.B = true;
            if (this.f68717y == null) {
                return charSequence;
            }
            return h(layoutWidth);
        }
        if (this.f68703k) {
            postDelayed(new d(this, charSequence), 100);
        }
        return null;
    }

    private void o() {
        if (getText().toString().contains(this.f68695c) || getText().toString().contains(this.f68696d)) {
            int i11 = this.f68710r;
            if (i11 == 0) {
                this.f68710r = 1;
            } else if (i11 == 1) {
                this.f68710r = 0;
            }
            l(this.f68717y);
        }
    }

    public void addLegacyHashTag(String str, String str2) {
        this.A = str;
        this.f68718z = str2;
    }

    public void changeLocal() {
        this.f68695c = getResources().getString(R$string.short_tv_str_more);
        this.f68696d = getResources().getString(R$string.short_tv_str_hide);
        super.changeLocal();
    }

    public int getExpandState() {
        return this.f68710r;
    }

    public boolean isOutLines() {
        Layout layout = this.f68716x;
        if (layout == null || layout.getLineCount() <= this.f68704l) {
            return false;
        }
        return true;
    }

    public boolean isSetTitleSuccess() {
        return this.B;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void reset() {
        this.f68710r = 0;
        l(this.f68717y);
    }

    public void setCollapseEnable(boolean z10) {
        this.f68700h = z10;
    }

    /* renamed from: setTitle */
    public void l(CharSequence charSequence) {
        setTextAction(new uv.b(this, charSequence));
    }

    public UGCImmExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68697e = "  ";
        this.f68698f = "  ";
        this.f68699g = false;
        this.f68700h = true;
        this.f68701i = true;
        this.f68702j = true;
        this.f68703k = false;
        this.f68704l = 1;
        this.f68705m = -1711276033;
        this.f68706n = -1711276033;
        this.f68707o = 0;
        this.f68708p = 0;
        this.f68709q = -1;
        this.f68710r = 0;
        this.f68712t = true;
        this.B = false;
        j(context, attributeSet);
    }

    public UGCImmExpandView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68697e = "  ";
        this.f68698f = "  ";
        this.f68699g = false;
        this.f68700h = true;
        this.f68701i = true;
        this.f68702j = true;
        this.f68703k = false;
        this.f68704l = 1;
        this.f68705m = -1711276033;
        this.f68706n = -1711276033;
        this.f68707o = 0;
        this.f68708p = 0;
        this.f68709q = -1;
        this.f68710r = 0;
        this.f68712t = true;
        this.B = false;
        j(context, attributeSet);
    }

    private CharSequence n(SpannableStringBuilder spannableStringBuilder) {
        return spannableStringBuilder;
    }

    public void setExpandListener(c cVar) {
    }

    public void setOnClickHashTagListener(b bVar) {
    }
}
