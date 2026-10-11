package com.transsion.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.ad.R$color;
import ji.f0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vi.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/ad/view/AdCountdownView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onCountdown", "()V", "i", "onRefresh", "(I)V", "Landroid/view/View$OnClickListener;", "listener", "setSkipListener", "(Landroid/view/View$OnClickListener;)V", "Lji/f0;", "a", "Lji/f0;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdCountdownView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f51717a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdCountdownView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void onCountdown() {
        this.f51717a.f62107c.setVisibility(8);
        this.f51717a.f62109e.setVisibility(8);
        AppCompatTextView appCompatTextView = this.f51717a.f62108d;
        int a11 = a0.a(7.0f);
        appCompatTextView.setPaddingRelative(a11, 0, a11, 0);
        appCompatTextView.setTextColor(b.getColor(appCompatTextView.getContext(), R$color.ad_white));
    }

    public final void onRefresh(int i11) {
        AppCompatTextView appCompatTextView = this.f51717a.f62107c;
        appCompatTextView.setText(i11 + "s");
        this.f51717a.f62109e.setVisibility(0);
    }

    public final void setSkipListener(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f51717a.f62108d.setOnClickListener(onClickListener);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdCountdownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdCountdownView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AdCountdownView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        f0 c11 = f0.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f51717a = c11;
        c11.f62106b.setOnClickListener(new a());
    }

    /* access modifiers changed from: private */
    public static final void b(View view) {
    }
}
