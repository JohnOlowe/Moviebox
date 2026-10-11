package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import so.q0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/postdetail/ui/view/AdCountDownView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "time", "", "refreshCountDown", "(I)V", "Lso/q0;", "a", "Lso/q0;", "getBind", "()Lso/q0;", "setBind", "(Lso/q0;)V", "bind", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdCountDownView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private q0 f58762a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AdCountDownView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    public final q0 getBind() {
        return this.f58762a;
    }

    public final void refreshCountDown(int i11) {
        boolean z10;
        TextView textView;
        ImageView imageView;
        TextView textView2;
        View view;
        TextView textView3;
        View view2;
        TextView textView4;
        LinearLayout linearLayout;
        TextView textView5;
        View view3;
        Class<IMemberApi> cls = IMemberApi.class;
        boolean z11 = false;
        if (i11 < 0) {
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0]);
            if (iMemberApi != null) {
                z11 = iMemberApi.B();
            }
            if (z11) {
                q0 q0Var = this.f58762a;
                if (!(q0Var == null || (view3 = q0Var.f63527f) == null)) {
                    view3.setVisibility(8);
                }
                q0 q0Var2 = this.f58762a;
                if (!(q0Var2 == null || (textView5 = q0Var2.f63526e) == null)) {
                    textView5.setText(getContext().getString(R$string.post_count_down_get_ad_free));
                }
            } else {
                q0 q0Var3 = this.f58762a;
                if (!(q0Var3 == null || (linearLayout = q0Var3.f63524c) == null)) {
                    linearLayout.setVisibility(8);
                }
            }
            q0 q0Var4 = this.f58762a;
            if (q0Var4 != null && (textView4 = q0Var4.f63525d) != null) {
                textView4.setText("");
                return;
            }
            return;
        }
        IMemberApi iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0]);
        if (iMemberApi2 != null) {
            z10 = iMemberApi2.B();
        } else {
            z10 = false;
        }
        if (z10) {
            q0 q0Var5 = this.f58762a;
            if (!(q0Var5 == null || (view2 = q0Var5.f63527f) == null)) {
                view2.setVisibility(0);
            }
            q0 q0Var6 = this.f58762a;
            if (!(q0Var6 == null || (textView3 = q0Var6.f63526e) == null)) {
                textView3.setText(getContext().getString(R$string.post_count_down_get_ad_free));
            }
        } else {
            q0 q0Var7 = this.f58762a;
            if (!(q0Var7 == null || (view = q0Var7.f63527f) == null)) {
                view.setVisibility(8);
            }
            q0 q0Var8 = this.f58762a;
            if (!(q0Var8 == null || (textView2 = q0Var8.f63526e) == null)) {
                textView2.setVisibility(8);
            }
            q0 q0Var9 = this.f58762a;
            if (!(q0Var9 == null || (imageView = q0Var9.f63523b) == null)) {
                imageView.setVisibility(8);
            }
        }
        q0 q0Var10 = this.f58762a;
        if (q0Var10 != null && (textView = q0Var10.f63525d) != null) {
            textView.setText(i11 + "s");
        }
    }

    public final void setBind(q0 q0Var) {
        this.f58762a = q0Var;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AdCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdCountDownView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f58762a = q0.a(LayoutInflater.from(getContext()).inflate(R$layout.view_ad_count_down_layout, this));
    }
}
