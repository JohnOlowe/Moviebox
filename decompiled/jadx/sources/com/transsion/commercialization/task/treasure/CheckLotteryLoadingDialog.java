package com.transsion.commercialization.task.treasure;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/transsion/commercialization/task/treasure/CheckLotteryLoadingDialog;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "<init>", "()V", "", "v0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "activityId", "orderId", "", "showErrorToast", "x0", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/transsion/commercialization/task/treasure/CheckLotteryLoadingDialog;", "Lcom/transsion/commercialization/task/treasure/b;", "c", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/commercialization/task/treasure/b;", "iTreasureApi", "d", "Ljava/lang/String;", "e", "f", "Ljava/lang/Boolean;", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CheckLotteryLoadingDialog extends BaseMemberLoadingDialog {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f53095c = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f53096d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f53097e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Boolean f53098f = Boolean.FALSE;

    /* access modifiers changed from: private */
    public final b u0() {
        return (b) this.f53095c.getValue();
    }

    private final void v0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1(this, (Continuation<? super CheckLotteryLoadingDialog$getLotteryUserActivityInfo$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final b w0() {
        return (b) c.f2522e.a().h(b.class);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        v0();
    }

    public final CheckLotteryLoadingDialog x0(String str, String str2, boolean z10) {
        this.f53096d = str;
        this.f53097e = str2;
        this.f53098f = Boolean.valueOf(z10);
        return this;
    }
}
