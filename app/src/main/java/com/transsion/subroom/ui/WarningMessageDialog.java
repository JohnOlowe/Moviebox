package com.transsion.subroom.ui;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.text.b;
import au.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.usercenter.message.detail.CustomURLSpan;
import com.transsnet.downloader.R$style;
import hj.i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.e;
import oh.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR.\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u000e8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/transsion/subroom/ui/WarningMessageDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lau/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "d", "a", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WarningMessageDialog extends BaseViewBindingDialog<c> {

    /* renamed from: d  reason: collision with root package name */
    public static final a d = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WarningMessageDialog a(String str, String str2) {
            Intrinsics.h(str, "message");
            Intrinsics.h(str2, "reason");
            WarningMessageDialog warningMessageDialog = new WarningMessageDialog();
            Bundle bundle = new Bundle();
            bundle.putString("message", str);
            bundle.putString("reason", str2);
            warningMessageDialog.setArguments(bundle);
            return warningMessageDialog;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(WarningMessageDialog warningMessageDialog, View view) {
        warningMessageDialog.dismissAllowingStateLoss();
    }

    public Function3 n0() {
        return WarningMessageDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        setStyle(0, R$style.BaseDialogStyle);
        super.onCreate(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("message");
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("reason");
        } else {
            str2 = null;
        }
        if (str2 != null) {
            str3 = str2;
        }
        Spanned a11 = androidx.core.text.b.a(str, 0);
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
        c cVar = (c) o0();
        if (!(cVar == null || (appCompatTextView2 = cVar.c) == null)) {
            appCompatTextView2.setText(spannableString);
        }
        c cVar2 = (c) o0();
        if (!(cVar2 == null || (appCompatTextView = cVar2.c) == null)) {
            appCompatTextView.setMovementMethod(new f((e) null));
        }
        c cVar3 = (c) o0();
        if (!(cVar3 == null || (appCompatImageView = cVar3.b) == null)) {
            appCompatImageView.setOnClickListener(new com.transsion.subroom.ui.a(this));
        }
        setCancelable(false);
        i.a.r("app_warning_dialog", MapsKt.l(TuplesKt.a("message", str), TuplesKt.a("reason", str3)));
    }
}
