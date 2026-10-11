package com.transsion.usercenter.edit.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/transsion/usercenter/edit/widget/ProfileEditBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "text", "", "setBtnLeft", "(Ljava/lang/String;)V", "setBtnRight", "getBtnTextValue", "()Ljava/lang/String;", "getSetValue", "", "isEmpty", "()Z", "resId", "setRightIcon", "(I)V", "Landroid/view/View$OnClickListener;", "listener", "setClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/widget/RelativeLayout;", "a", "Landroid/widget/RelativeLayout;", "rlLayout", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "tvLeft", "c", "tvRight", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "ivMore", "Landroid/view/View;", "e", "Landroid/view/View;", "lineView", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEditBar extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private RelativeLayout f68865a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f68866b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f68867c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f68868d;

    /* renamed from: e  reason: collision with root package name */
    private View f68869e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileEditBar(Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final String getBtnTextValue() {
        CharSequence charSequence;
        TextView textView = this.f68867c;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        return String.valueOf(charSequence);
    }

    public final String getSetValue() {
        CharSequence charSequence;
        TextView textView = this.f68867c;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        String valueOf = String.valueOf(charSequence);
        if (TextUtils.equals(valueOf, getContext().getString(R$string.profile_empty_select))) {
            return "";
        }
        return valueOf;
    }

    public final boolean isEmpty() {
        CharSequence charSequence;
        TextView textView = this.f68867c;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        String valueOf = String.valueOf(charSequence);
        if (TextUtils.isEmpty(valueOf) || TextUtils.equals(valueOf, getContext().getString(R$string.profile_empty_select))) {
            return true;
        }
        return false;
    }

    public final void setBtnLeft(String str) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f68866b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setBtnRight(String str) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        if (!TextUtils.isEmpty(str)) {
            TextView textView = this.f68867c;
            if (textView != null) {
                textView.setText(str);
                return;
            }
            return;
        }
        TextView textView2 = this.f68867c;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R$string.profile_empty_select));
        }
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        RelativeLayout relativeLayout = this.f68865a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(onClickListener);
        }
    }

    public final void setRightIcon(int i11) {
        ImageView imageView = this.f68868d;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileEditBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileEditBar(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileEditBar(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProfileEditBar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        int resourceId;
        TextView textView;
        int resourceId2;
        TextView textView2;
        Intrinsics.h(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.view_profile_edit_info_bar, this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.profileEditView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f68865a = (RelativeLayout) inflate.findViewById(R$id.rlLayout);
        this.f68866b = (TextView) inflate.findViewById(R$id.tv_profileleft);
        this.f68867c = (TextView) inflate.findViewById(R$id.tv_profileright);
        this.f68868d = (ImageView) inflate.findViewById(R$id.iv_profile_more);
        this.f68869e = inflate.findViewById(R$id.view_line);
        if (obtainStyledAttributes.hasValue(R$styleable.profileEditView_left_text) && (resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.profileEditView_left_text, 0)) > 0 && (textView2 = this.f68866b) != null) {
            textView2.setText(resourceId2);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.profileEditView_right_text) && (resourceId = obtainStyledAttributes.getResourceId(R$styleable.profileEditView_right_text, 0)) > 0 && (textView = this.f68867c) != null) {
            textView.setText(resourceId);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.profileEditView_right_icon)) {
            int resourceId3 = obtainStyledAttributes.getResourceId(R$styleable.profileEditView_right_icon, 0);
            if (resourceId3 > 0) {
                ImageView imageView = this.f68868d;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                ImageView imageView2 = this.f68868d;
                if (imageView2 != null) {
                    imageView2.setImageResource(resourceId3);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.f68868d;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
    }
}
