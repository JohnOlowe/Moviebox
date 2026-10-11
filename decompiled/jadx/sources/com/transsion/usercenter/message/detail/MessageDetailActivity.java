package com.transsion.usercenter.message.detail;

import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import androidx.appcompat.widget.AppCompatTextView;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import fw.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.e;
import oh.f;
import rw.b;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/transsion/usercenter/message/detail/MessageDetailActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/e1;", "<init>", "()V", "", "initView", "e0", "()Lfw/e1;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isStatusDark", "()Z", "isTranslucent", "", "a", "Ljava/lang/String;", "msgContent", "b", "createTime", "c", "nickName", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MessageDetailActivity extends BaseActivity<e1> {

    /* renamed from: a  reason: collision with root package name */
    public String f69171a;

    /* renamed from: b  reason: collision with root package name */
    public String f69172b;

    /* renamed from: c  reason: collision with root package name */
    public String f69173c;

    private final void initView() {
        Spanned spanned;
        TitleLayout titleLayout = ((e1) getMViewBinding()).f73246c;
        String str = this.f69173c;
        if (str == null) {
            str = "";
        }
        titleLayout.setTitleText(str);
        AppCompatTextView appCompatTextView = ((e1) getMViewBinding()).f73248e;
        b.a aVar = b.f76999a;
        String str2 = this.f69172b;
        if (str2 == null) {
            str2 = "0";
        }
        appCompatTextView.setText(aVar.a(this, str2));
        AppCompatTextView appCompatTextView2 = ((e1) getMViewBinding()).f73247d;
        String str3 = this.f69171a;
        if (str3 != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                spanned = Html.fromHtml(str3, 0);
            } else {
                spanned = Html.fromHtml(str3);
            }
            SpannableString spannableString = new SpannableString(spanned);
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
            appCompatTextView2.setText(spannableString);
            appCompatTextView2.setMovementMethod(new f((e) null));
        }
    }

    /* renamed from: e0 */
    public e1 getViewBinding() {
        e1 c11 = e1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        initView();
    }
}
