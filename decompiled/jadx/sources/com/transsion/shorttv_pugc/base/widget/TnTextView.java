package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.noober.background.BackgroundFactory;
import ft.a;
import ft.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J!\u0010\u001a\u001a\u00020\r2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0018H\u0016¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/TnTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lft/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "resId", "setTextById", "(I)V", "setHintById", "", "srt", "setHintWithString", "(Ljava/lang/CharSequence;)V", "setTextWithString", "Lkotlin/Function0;", "action", "setTextAction", "(Lkotlin/jvm/functions/Function0;)V", "changeLocal", "()V", "listener", "setLocalChangeListener", "Lft/c;", "a", "Lft/c;", "delegate", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class TnTextView extends AppCompatTextView implements a {

    /* renamed from: a  reason: collision with root package name */
    private final c f66057a = new c(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TnTextView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    private final void b(Context context, AttributeSet attributeSet, int i11) {
        BackgroundFactory.setViewBackground(context, attributeSet, this);
        this.f66057a.a(context, attributeSet, i11);
    }

    public void changeLocal() {
        this.f66057a.changeLocal();
    }

    public void setHintById(int i11) {
        this.f66057a.b(i11);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.f66057a.c(charSequence);
    }

    public void setLocalChangeListener(Function0<Unit> function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f66057a.d(function0);
    }

    public void setTextAction(Function0<? extends CharSequence> function0) {
        this.f66057a.e(function0);
    }

    public void setTextById(int i11) {
        this.f66057a.f(i11);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.f66057a.g(charSequence);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TnTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        b(context, attributeSet, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TnTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        b(context, attributeSet, i11);
    }
}
