/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEditBar
extends FrameLayout {
    private RelativeLayout a;
    private TextView b;
    private TextView c;
    private ImageView d;
    private View e;

    public ProfileEditBar(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 0, 14, null);
    }

    public ProfileEditBar(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 0, 12, null);
    }

    public ProfileEditBar(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, n8, 0, 8, null);
    }

    public ProfileEditBar(Context object, AttributeSet object2, int n8, int n9) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8, n9);
        Object object3 = LayoutInflater.from((Context)object);
        n9 = R$layout.view_profile_edit_info_bar;
        object3 = ((LayoutInflater)object3).inflate(n9, (ViewGroup)this);
        Object object4 = R$styleable.profileEditView;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object4);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n10 = R$id.rlLayout;
        this.a = object2 = (RelativeLayout)((View)object3).findViewById(n10);
        n10 = R$id.tv_profileleft;
        this.b = object2 = (TextView)((View)object3).findViewById(n10);
        n10 = R$id.tv_profileright;
        this.c = object2 = (TextView)((View)object3).findViewById(n10);
        n10 = R$id.iv_profile_more;
        this.d = object2 = (ImageView)((View)object3).findViewById(n10);
        n10 = R$id.view_line;
        this.e = object2 = ((View)object3).findViewById(n10);
        n10 = R$styleable.profileEditView_left_text;
        n10 = ((TypedArray)object).hasValue(n10) ? 1 : 0;
        n8 = 0;
        object3 = null;
        if (n10 != 0) {
            n10 = R$styleable.profileEditView_left_text;
            if ((n10 = ((TypedArray)object).getResourceId(n10, 0)) > 0 && (object4 = (Object)this.b) != null) {
                ((TextView)object4).setText(n10);
            }
        }
        n10 = R$styleable.profileEditView_right_text;
        if ((n10 = (int)(((TypedArray)object).hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.profileEditView_right_text;
            if ((n10 = ((TypedArray)object).getResourceId(n10, 0)) > 0 && (object4 = this.c) != null) {
                ((TextView)object4).setText(n10);
            }
        }
        n10 = R$styleable.profileEditView_right_icon;
        if ((n10 = (int)(((TypedArray)object).hasValue(n10) ? 1 : 0)) != 0) {
            n10 = R$styleable.profileEditView_right_icon;
            int n11 = ((TypedArray)object).getResourceId(n10, 0);
            if (n11 > 0) {
                object2 = this.d;
                if (object2 != null) {
                    ((ImageView)object2).setVisibility(0);
                }
                if ((object2 = this.d) != null) {
                    ((ImageView)object2).setImageResource(n11);
                }
            } else {
                object = this.d;
                if (object != null) {
                    n10 = 8;
                    ((ImageView)object).setVisibility(n10);
                }
            }
        }
    }

    public /* synthetic */ ProfileEditBar(Context context, AttributeSet attributeSet, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            attributeSet = null;
        }
        if ((n11 = n10 & 4) != 0) {
            n8 = 0;
        }
        if ((n10 &= 8) != 0) {
            n9 = 0;
        }
        this(context, attributeSet, n8, n9);
    }

    public final String getBtnTextValue() {
        Object object = this.c;
        object = object != null ? ((TextView)object).getText() : null;
        return String.valueOf(object);
    }

    public final String getSetValue() {
        Object object = this.c;
        object = object != null ? ((TextView)object).getText() : null;
        object = String.valueOf(object);
        Object object2 = this.getContext();
        int n8 = R$string.profile_empty_select;
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = ((Context)object2).getString(n8)));
        if (bl) {
            object = "";
        }
        return object;
    }

    public final boolean isEmpty() {
        boolean bl;
        Object object = this.c;
        if (object != null) {
            object = ((TextView)object).getText();
        } else {
            bl = false;
            object = null;
        }
        object = String.valueOf(object);
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (!bl2) {
            Object object2 = this.getContext();
            int n8 = R$string.profile_empty_select;
            bl = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = ((Context)object2).getString(n8)));
            if (!bl) {
                return false;
            }
        }
        return true;
    }

    public final void setBtnLeft(String string2) {
        Intrinsics.h(string2, "text");
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(string2);
        }
    }

    public final void setBtnRight(String object) {
        Object object2 = "text";
        Intrinsics.h(object, (String)object2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            object2 = this.c;
            if (object2 != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
        } else {
            object = this.c;
            if (object != null) {
                object2 = this.getContext();
                int n8 = R$string.profile_empty_select;
                object2 = ((Context)object2).getString(n8);
                ((TextView)object).setText((CharSequence)object2);
            }
        }
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "listener");
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(onClickListener);
        }
    }

    public final void setRightIcon(int n8) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(n8);
        }
    }
}

