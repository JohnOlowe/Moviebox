package com.transsion.subroom.activity;

import ak.x;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.lifecycle.v;
import au.b;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.subroom.R$string;
import com.transsion.usercenter.laboratory.LabPwdDialog;
import com.transsion.usercenter.message.detail.CustomURLSpan;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oh.e;
import oh.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\"\u001a\u00020\u001d8\u0006XD¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/transsion/subroom/activity/NotAvailableActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lau/b;", "<init>", "()V", "", "j0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "g0", "()Lau/b;", "initView", "onBackPressed", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "Ljava/lang/String;", "htmlMessage", "b", "reason", "", "c", "I", "getCLICK_COUNT", "()I", "CLICK_COUNT", "d", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NotAvailableActivity extends BaseActivity<b> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f66751d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    public String f66752a = "";

    /* renamed from: b  reason: collision with root package name */
    public String f66753b = "";

    /* renamed from: c  reason: collision with root package name */
    private final int f66754c = 10;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(Ref.IntRef intRef, NotAvailableActivity notAvailableActivity, View view) {
        int i11 = intRef.element + 1;
        intRef.element = i11;
        if (i11 == notAvailableActivity.f66754c) {
            new LabPwdDialog().r0(new c0(notAvailableActivity)).k0(notAvailableActivity, "labPwd");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i0(NotAvailableActivity notAvailableActivity) {
        notAvailableActivity.j0();
        return Unit.f74408a;
    }

    private final void j0() {
        SharedPreferences.Editor putString;
        MMKV c11 = bh.a.f21717a.c();
        if (!(c11 == null || (putString = c11.putString("sp_code", "90101")) == null)) {
            putString.commit();
        }
        h.f33286a.l("Please restart the App");
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new NotAvailableActivity$welcomeMovieBox$1((Continuation<? super NotAvailableActivity$welcomeMovieBox$1>) null), 3, (Object) null);
    }

    /* renamed from: g0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        HashMap g11;
        HashMap g12;
        super.initView(bundle);
        if (this.f66752a.length() > 0) {
            Spanned a11 = androidx.core.text.b.a(this.f66752a, 0);
            Intrinsics.g(a11, "fromHtml(...)");
            SpannableString spannableString = new SpannableString(a11);
            Object[] spans = spannableString.getSpans(0, spannableString.length(), URLSpan.class);
            Intrinsics.g(spans, "getSpans(...)");
            for (Object obj : spans) {
                URLSpan uRLSpan = (URLSpan) obj;
                int spanStart = spannableString.getSpanStart(uRLSpan);
                int spanEnd = spannableString.getSpanEnd(uRLSpan);
                spannableString.removeSpan(uRLSpan);
                if (!(spanStart == -1 || spanEnd == -1)) {
                    String url = uRLSpan.getURL();
                    Intrinsics.g(url, "getURL(...)");
                    spannableString.setSpan(new CustomURLSpan(url), spanStart, spanEnd, 33);
                }
            }
            ((b) getMViewBinding()).f64451b.setText(spannableString);
            ((b) getMViewBinding()).f64451b.setMovementMethod(new f((e) null));
        } else {
            String string = getResources().getString(R$string.not_available);
            Intrinsics.g(string, "getString(...)");
            String string2 = getResources().getString(R$string.in_current_region);
            Intrinsics.g(string2, "getString(...)");
            SpannableString spannableString2 = new SpannableString(string + string2);
            spannableString2.setSpan(new ForegroundColorSpan(androidx.core.content.b.getColor(this, R$color.error_red)), 0, string.length(), 34);
            ((b) getMViewBinding()).f64451b.setText(spannableString2);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
            String str = (String) g12.put("reason", this.f66753b);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            String str2 = (String) g11.put("message", this.f66752a);
        }
        ((b) getMViewBinding()).f64451b.setOnClickListener(new b0(new Ref.IntRef(), this));
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("not_available", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void onBackPressed() {
    }
}
