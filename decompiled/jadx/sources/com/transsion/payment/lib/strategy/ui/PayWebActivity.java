package com.transsion.payment.lib.strategy.ui;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.payment.lib.R$id;
import com.transsion.web.api.WebConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/transsion/payment/lib/strategy/ui/PayWebActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lrn/a;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroy", "onBackPressed", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "g0", "()Lrn/a;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "", "a", "Ljava/lang/String;", "url", "b", "pageFrom", "Lcom/transsion/payment/lib/strategy/ui/PayWebFragment;", "c", "Lcom/transsion/payment/lib/strategy/ui/PayWebFragment;", "webFragment", "d", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PayWebActivity extends BaseActivity<rn.a> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f56721d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final String f56722e = WebConstants.PAGE_FROM;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final String f56723f = "url";

    /* renamed from: a  reason: collision with root package name */
    public String f56724a;

    /* renamed from: b  reason: collision with root package name */
    public String f56725b;

    /* renamed from: c  reason: collision with root package name */
    private PayWebFragment f56726c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return PayWebActivity.f56723f;
        }

        public final String b() {
            return PayWebActivity.f56722e;
        }

        private a() {
        }
    }

    /* renamed from: g0 */
    public rn.a getViewBinding() {
        rn.a c11 = rn.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        PayWebFragment payWebFragment = this.f56726c;
        if (payWebFragment == null || !payWebFragment.w0()) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TheRouter.l(this);
        if (bundle == null) {
            this.f56726c = PayWebFragment.f56727l.a();
            Bundle bundle2 = new Bundle();
            bundle2.putString(f56723f, this.f56724a);
            String str = f56722e;
            bundle2.putString(str, getIntent().getStringExtra(str));
            PayWebFragment payWebFragment = this.f56726c;
            if (payWebFragment != null) {
                payWebFragment.setArguments(bundle2);
            }
            PayWebFragment payWebFragment2 = this.f56726c;
            if (payWebFragment2 != null) {
                getSupportFragmentManager().p().s(R$id.container, payWebFragment2).k();
            }
        }
        initView();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        try {
            setIntent(intent);
            TheRouter.l(this);
            PayWebFragment payWebFragment = this.f56726c;
            if (payWebFragment != null) {
                payWebFragment.newIntent(intent);
            }
        } catch (Exception unused) {
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
    }

    private final void initView() {
    }
}
