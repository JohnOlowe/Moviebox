/*
 * Decompiled with CFR 0.152.
 */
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
import com.transsion.baseui.widget.EditTextWithClear$a;

public class EditTextWithClear
extends AppCompatEditText
implements View.OnFocusChangeListener,
TextWatcher {
    private Drawable a;
    private boolean b = true;
    private boolean c = false;

    public EditTextWithClear(Context context) {
        this(context, null);
    }

    public EditTextWithClear(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842862);
    }

    public EditTextWithClear(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        this.init(context, attributeSet);
    }

    private void init(Context object, AttributeSet object2) {
        int n8;
        Object object3 = R$styleable.EditTextWithClear;
        object2 = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3);
        int n9 = R$styleable.EditTextWithClear_et_clear_ic;
        object3 = ((TypedArray)object2).getDrawable(n9);
        this.a = object3;
        n9 = R$styleable.EditTextWithClear_et_close_withoutfocus;
        this.c = n8 = ((TypedArray)object2).getBoolean(n9, false);
        object2 = this.a;
        if (object2 == null) {
            n8 = R$mipmap.ic_input_close;
            this.a = object = androidx.core.content.b.getDrawable((Context)object, n8);
        }
        object = this.a;
        n8 = ((Drawable)object).getIntrinsicWidth();
        n9 = this.a.getIntrinsicHeight();
        ((Drawable)object).setBounds(0, 0, n8, n9);
        this.setClearIconVisible(false);
        this.setOnFocusChangeListener(this);
        this.addTextChangedListener(this);
    }

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void hideClear() {
        this.setClearIconVisible(false);
        this.b = false;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onFocusChange(View view, boolean n8) {
        boolean bl = false;
        if (n8 != 0) {
            Editable editable = this.getText();
            n8 = editable.length();
            if (n8 > 0) {
                bl = true;
            }
            this.setClearIconVisible(bl);
        } else {
            this.setClearIconVisible(false);
        }
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        int n11 = charSequence.length();
        if (n11 > 0 && ((n11 = (int)(this.hasFocus() ? 1 : 0)) || (n11 = this.c))) {
            n11 = 1;
        } else {
            n11 = 0;
            charSequence = null;
        }
        this.setClearIconVisible(n11 != 0);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int n8;
        Object object = this.getCompoundDrawables();
        int n9 = 2;
        if ((object = object[n9]) != null && (n8 = motionEvent.getAction()) == (n9 = 1)) {
            float f9;
            double d9;
            n8 = this.getWidth();
            n9 = this.getPaddingRight();
            double d10 = n8 - n9;
            Drawable drawable2 = this.a;
            double d11 = (double)drawable2.getIntrinsicWidth() * 1.5;
            d10 -= d11;
            int n10 = this.getWidth();
            int n11 = this.getPaddingRight();
            d11 = n10 -= n11;
            Drawable drawable3 = this.a;
            int n12 = drawable3.getIntrinsicWidth();
            double d12 = n12;
            double d13 = 0.5;
            float f10 = motionEvent.getX();
            d12 = f10;
            double d14 = d12 - d10;
            n8 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
            if (n8 > 0 && (n8 = (int)((d9 = (d10 = (double)(f9 = motionEvent.getX())) - (d11 += (d12 *= d13))) == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1))) < 0) {
                object = "";
                this.setText((CharSequence)object);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionListener(EditTextWithClear$a editTextWithClear$a) {
    }

    protected void setClearIconVisible(boolean bl) {
        Drawable drawable2;
        if (bl && (bl = this.b)) {
            drawable2 = this.a;
        } else {
            bl = false;
            drawable2 = null;
        }
        Drawable drawable3 = this.getCompoundDrawables()[0];
        Drawable drawable4 = this.getCompoundDrawables()[1];
        Drawable drawable5 = this.getCompoundDrawables()[3];
        this.setCompoundDrawables(drawable3, drawable4, drawable2, drawable5);
    }

    public void showClear() {
        this.b = true;
        this.setClearIconVisible(false);
    }
}

