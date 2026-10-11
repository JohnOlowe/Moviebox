package com.transsion.baseui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.b;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$styleable;

/* compiled from: source */
public class EditTextWithClear extends AppCompatEditText implements View.OnFocusChangeListener, TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f52739a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f52740b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f52741c;

    /* compiled from: source */
    public interface a {
    }

    public EditTextWithClear(Context context) {
        this(context, (AttributeSet) null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.EditTextWithClear);
        this.f52739a = obtainStyledAttributes.getDrawable(R$styleable.EditTextWithClear_et_clear_ic);
        this.f52741c = obtainStyledAttributes.getBoolean(R$styleable.EditTextWithClear_et_close_withoutfocus, false);
        if (this.f52739a == null) {
            this.f52739a = b.getDrawable(context, R$mipmap.ic_input_close);
        }
        Drawable drawable = this.f52739a;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f52739a.getIntrinsicHeight());
        setClearIconVisible(false);
        setOnFocusChangeListener(this);
        addTextChangedListener(this);
    }

    public void hideClear() {
        setClearIconVisible(false);
        this.f52740b = false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onFocusChange(View view, boolean z10) {
        boolean z11 = false;
        if (z10) {
            if (getText().length() > 0) {
                z11 = true;
            }
            setClearIconVisible(z11);
            return;
        }
        setClearIconVisible(false);
    }

    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        boolean z10;
        if (charSequence.length() <= 0 || (!hasFocus() && !this.f52741c)) {
            z10 = false;
        } else {
            z10 = true;
        }
        setClearIconVisible(z10);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getCompoundDrawables()[2] != null && motionEvent.getAction() == 1) {
            double width = ((double) (getWidth() - getPaddingRight())) - (((double) this.f52739a.getIntrinsicWidth()) * 1.5d);
            double width2 = ((double) (getWidth() - getPaddingRight())) + (((double) this.f52739a.getIntrinsicWidth()) * 0.5d);
            if (((double) motionEvent.getX()) > width && ((double) motionEvent.getX()) < width2) {
                setText("");
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void setClearIconVisible(boolean z10) {
        Drawable drawable;
        if (!z10 || !this.f52740b) {
            drawable = null;
        } else {
            drawable = this.f52739a;
        }
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], drawable, getCompoundDrawables()[3]);
    }

    public void showClear() {
        this.f52740b = true;
        setClearIconVisible(false);
    }

    public EditTextWithClear(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842862);
    }

    public EditTextWithClear(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f52740b = true;
        this.f52741c = false;
        init(context, attributeSet);
    }

    public void afterTextChanged(Editable editable) {
    }

    public void setActionListener(a aVar) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
