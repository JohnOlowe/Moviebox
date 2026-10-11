package com.transsion.wrapperad.view.secondfloor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.wrapperad.R$drawable;
import ey.e;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/transsion/wrapperad/view/secondfloor/SecondFloorArcCoverView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "idleTrigger", "()V", "refreshTrigger", "secondFloorTrigger", "refreshing", "Ley/e;", "a", "Ley/e;", "getBinding", "()Ley/e;", "setBinding", "(Ley/e;)V", "binding", "", "b", "Z", "isAbMode", "()Z", "setAbMode", "(Z)V", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SecondFloorArcCoverView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private e f70480a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f70481b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SecondFloorArcCoverView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void i(SecondFloorArcCoverView secondFloorArcCoverView) {
        secondFloorArcCoverView.f70480a.getRoot().performHapticFeedback(1, 2);
    }

    public final e getBinding() {
        return this.f70480a;
    }

    public final void idleTrigger() {
        String str;
        ProgressBar progressBar = this.f70480a.f73059d;
        Intrinsics.g(progressBar, "progressBar");
        c.g(progressBar);
        AppCompatTextView appCompatTextView = this.f70480a.f73060e;
        if (this.f70481b) {
            str = "";
        } else {
            str = "Pull to refresh";
        }
        appCompatTextView.setText(str);
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, R$drawable.ic_loading_white, 0, 0);
    }

    public final boolean isAbMode() {
        return this.f70481b;
    }

    public final void refreshTrigger() {
        String str;
        ProgressBar progressBar = this.f70480a.f73059d;
        Intrinsics.g(progressBar, "progressBar");
        c.g(progressBar);
        AppCompatTextView appCompatTextView = this.f70480a.f73060e;
        if (this.f70481b) {
            str = "";
        } else {
            str = "Release to refresh or keep pulling";
        }
        appCompatTextView.setText(str);
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, R$drawable.ic_loading_white, 0, 0);
    }

    public final void refreshing() {
        ProgressBar progressBar = this.f70480a.f73059d;
        Intrinsics.g(progressBar, "progressBar");
        c.k(progressBar);
        AppCompatTextView appCompatTextView = this.f70480a.f73060e;
        appCompatTextView.setText("");
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    public final void secondFloorTrigger() {
        ProgressBar progressBar = this.f70480a.f73059d;
        Intrinsics.g(progressBar, "progressBar");
        c.g(progressBar);
        AppCompatTextView appCompatTextView = this.f70480a.f73060e;
        appCompatTextView.setText("Release for surprise");
        appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, R$drawable.ic_gift_white, 0, 0);
        this.f70480a.getRoot().post(new f(this));
    }

    public final void setAbMode(boolean z10) {
        this.f70481b = z10;
    }

    public final void setBinding(e eVar) {
        Intrinsics.h(eVar, "<set-?>");
        this.f70480a = eVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SecondFloorArcCoverView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SecondFloorArcCoverView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SecondFloorArcCoverView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        e c11 = e.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f70480a = c11;
    }
}
