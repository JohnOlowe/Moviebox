package com.transsion.web.activity;

import ak.k;
import ak.x;
import android.content.Intent;
import android.os.Bundle;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.web.R$id;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ux.a;
import yj.c;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0016\u0010&\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001f\u0010/\u001a\n +*\u0004\u0018\u00010\u001a0\u001a8\u0006¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/transsion/web/activity/WebActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lux/a;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "onDestroy", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "e0", "()Lux/a;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "", "a", "Ljava/lang/String;", "url", "b", "deeplink", "c", "Z", "loadUrlOnly", "d", "pageFrom", "e", "externalBrowser", "", "f", "J", "pageStartTime", "kotlin.jvm.PlatformType", "g", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/transsion/web/fragment/WebFragmentV2;", "h", "Lcom/transsion/web/fragment/WebFragmentV2;", "webFragment", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WebActivity extends BaseActivity<a> {

    /* renamed from: a  reason: collision with root package name */
    public String f70125a;

    /* renamed from: b  reason: collision with root package name */
    public String f70126b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f70127c;

    /* renamed from: d  reason: collision with root package name */
    public String f70128d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f70129e;

    /* renamed from: f  reason: collision with root package name */
    private long f70130f;

    /* renamed from: g  reason: collision with root package name */
    private final String f70131g = WebActivity.class.getSimpleName();

    /* renamed from: h  reason: collision with root package name */
    private WebFragmentV2 f70132h;

    /* renamed from: e0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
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

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        vx.a.f77427a.a();
        TheRouter.l(this);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f70131g;
        Intrinsics.g(str, "TAG");
        boolean z10 = this.f70129e;
        String str2 = this.f70125a;
        aVar.c(str, "externalBrowser:" + z10 + " url:" + str2, true);
        if (this.f70129e) {
            String str3 = this.f70125a;
            if (str3 != null) {
                k.i(str3);
            }
            finish();
        }
        if (bundle == null) {
            this.f70132h = WebFragmentV2.A.b();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable(WebConstants.FIELD_ITEM, getIntent().getParcelableExtra(WebConstants.FIELD_ITEM));
            bundle2.putString("url", this.f70125a);
            bundle2.putString("deeplink", this.f70126b);
            bundle2.putBoolean(WebConstants.FIELD_LOAD_URL_ONLY, this.f70127c);
            bundle2.putString(WebConstants.PAGE_FROM, getIntent().getStringExtra(WebConstants.PAGE_FROM));
            WebFragmentV2 webFragmentV2 = this.f70132h;
            if (webFragmentV2 != null) {
                webFragmentV2.setArguments(bundle2);
            }
            WebFragmentV2 webFragmentV22 = this.f70132h;
            if (webFragmentV22 != null) {
                getSupportFragmentManager().p().s(R$id.container, webFragmentV22).k();
            }
        }
        initView();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        c cVar;
        super.onDestroy();
        vx.a.f77427a.b();
        if (getIntent().getBooleanExtra("fromTask", false) && (cVar = (c) yj.a.f64358a.a(c.class)) != null) {
            cVar.c(System.currentTimeMillis() - this.f70130f);
        }
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        try {
            setIntent(intent);
            TheRouter.l(this);
        } catch (Exception unused) {
        }
    }

    public void onPause() {
        super.onPause();
        vx.a.f77427a.a();
    }

    public void onResume() {
        super.onResume();
        vx.a.f77427a.a();
        this.f70130f = System.currentTimeMillis();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        vx.a.f77427a.a();
    }

    private final void initView() {
    }
}
