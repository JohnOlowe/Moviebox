package com.transsion.postdetail.util;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"com/transsion/postdetail/util/PlayScaleModeToast$ToastTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "msg", "", "toast", "(Ljava/lang/String;)V", "onDetachedFromWindow", "()V", "", "a", "J", "getDelayTime", "()J", "setDelayTime", "(J)V", "delayTime", "Ljava/lang/Runnable;", "b", "Ljava/lang/Runnable;", "cancelRunnable", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PlayScaleModeToast$ToastTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    private long f59031a = 1000;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f59032b = new f(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PlayScaleModeToast$ToastTextView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(PlayScaleModeToast$ToastTextView playScaleModeToast$ToastTextView) {
        playScaleModeToast$ToastTextView.setVisibility(0);
        ViewParent parent = playScaleModeToast$ToastTextView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(playScaleModeToast$ToastTextView);
        }
    }

    public final long getDelayTime() {
        return this.f59031a;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f59032b);
    }

    public final void setDelayTime(long j11) {
        this.f59031a = j11;
    }

    public final void toast(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        setText(str);
        removeCallbacks(this.f59032b);
        setVisibility(0);
        postDelayed(this.f59032b, this.f59031a);
    }
}
