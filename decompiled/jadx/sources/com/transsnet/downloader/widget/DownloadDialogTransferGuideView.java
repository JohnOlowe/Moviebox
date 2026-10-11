package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.R$layout;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import py.t0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadDialogTransferGuideView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "()V", "startCountdown", "Lkotlin/Function0;", "callback", "setCloseCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lpy/t0;", "a", "Lpy/t0;", "viewBinding", "b", "Lkotlin/jvm/functions/Function0;", "closeCallback", "Companion", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadDialogTransferGuideView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final t0 f72063a;

    /* renamed from: b  reason: collision with root package name */
    private Function0 f72064b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadDialogTransferGuideView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void d() {
        this.f72063a.f76642c.setOnClickListener(new c(this));
        this.f72063a.f76643d.setMax(15);
    }

    /* access modifiers changed from: private */
    public static final void e(DownloadDialogTransferGuideView downloadDialogTransferGuideView, View view) {
        Function0 function0 = downloadDialogTransferGuideView.f72064b;
        if (function0 != null) {
            function0.invoke();
        }
        c.g(downloadDialogTransferGuideView);
    }

    /* access modifiers changed from: private */
    public static final Unit f(DownloadDialogTransferGuideView downloadDialogTransferGuideView, int i11) {
        downloadDialogTransferGuideView.f72063a.f76643d.setProgress(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g(DownloadDialogTransferGuideView downloadDialogTransferGuideView) {
        downloadDialogTransferGuideView.f72063a.f76643d.setProgress(15);
        Function0 function0 = downloadDialogTransferGuideView.f72064b;
        if (function0 != null) {
            function0.invoke();
        }
        c.g(downloadDialogTransferGuideView);
        return Unit.f74408a;
    }

    public final void setCloseCallback(Function0<Unit> function0) {
        Intrinsics.h(function0, "callback");
        this.f72064b = function0;
    }

    public final void startCountdown() {
        TimeUtilKt.b(15, o0.a(y0.c()), new a(this), new b(this));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadDialogTransferGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadDialogTransferGuideView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(context, R$layout.layout_download_dialog_transfer_guide, this);
        t0 a11 = t0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72063a = a11;
        d();
    }
}
