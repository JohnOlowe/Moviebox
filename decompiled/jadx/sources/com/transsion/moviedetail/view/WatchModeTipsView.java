package com.transsion.moviedetail.view;

import ak.t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.z;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetail.R$layout;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsion/moviedetail/view/WatchModeTipsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "n", "()V", "checkShow", "onDetachedFromWindow", "Lcn/z;", "a", "Lcn/z;", "mViewBinding", "", "b", "Z", "hasShow", "Ljava/lang/Runnable;", "c", "Lkotlin/Lazy;", "getDelayShow", "()Ljava/lang/Runnable;", "delayShow", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WatchModeTipsView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private z f56298a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f56299b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f56300c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WatchModeTipsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f56299b = b.f1681a.b().getBoolean("watch_mode_tips", false);
        n();
        this.f56300c = LazyKt.b(new v(this));
    }

    private final Runnable getDelayShow() {
        return (Runnable) this.f56300c.getValue();
    }

    /* access modifiers changed from: private */
    public static final Runnable l(WatchModeTipsView watchModeTipsView) {
        return new y(watchModeTipsView);
    }

    /* access modifiers changed from: private */
    public static final void m(WatchModeTipsView watchModeTipsView) {
        c.k(watchModeTipsView);
        b.f1681a.b().putBoolean("watch_mode_tips", true);
    }

    private final void n() {
        z a11 = z.a(View.inflate(getContext(), R$layout.layout_watch_mode_tips, this));
        this.f56298a = a11;
        if (a11 != null) {
            AppCompatTextView appCompatTextView = a11.f50956c;
            Intrinsics.g(appCompatTextView, "goWatchTv");
            c.c(appCompatTextView, 0, new w(this), 1, (Object) null);
            ImageView imageView = a11.f50955b;
            Intrinsics.g(imageView, "closeWatchTv");
            c.c(imageView, 0, new x(this), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o(WatchModeTipsView watchModeTipsView, View view) {
        Intrinsics.h(view, "it");
        Navigator.x(TheRouter.c("/profile/watch_option"), watchModeTipsView.getContext(), (bg.c) null, 2, (Object) null);
        c.g(watchModeTipsView);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(WatchModeTipsView watchModeTipsView, View view) {
        Intrinsics.h(view, "it");
        c.g(watchModeTipsView);
        return Unit.f74408a;
    }

    public final void checkShow() {
        if (this.f56299b || t.f50110a.b()) {
            c.g(this);
            return;
        }
        removeCallbacks(getDelayShow());
        post(getDelayShow());
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(getDelayShow());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public WatchModeTipsView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public WatchModeTipsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
