package com.transsion.moviedetail.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import cn.d;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLTextView;
import com.tn.lib.view.MaxHeightNestedScrollView;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetail.R$layout;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J!\u0010\u0018\u001a\u00020\u00062\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR$\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/transsion/moviedetail/fragment/RestrictTipsDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "r0", "(Landroid/view/View;)V", "x0", "", "optType", "w0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "Lkotlin/Function1;", "", "call", "y0", "(Lkotlin/jvm/functions/Function1;)V", "Lcn/d;", "c", "Lcn/d;", "viewBinding", "d", "Ljava/lang/String;", "tips", "e", "pageFrom", "f", "subjectId", "g", "Lkotlin/jvm/functions/Function1;", "resultCallback", "h", "Z", "isSelectNotShowAgain", "i", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RestrictTipsDialog extends BaseDialog {

    /* renamed from: i  reason: collision with root package name */
    public static final a f55972i = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private d f55973c;

    /* renamed from: d  reason: collision with root package name */
    private String f55974d;

    /* renamed from: e  reason: collision with root package name */
    private String f55975e;

    /* renamed from: f  reason: collision with root package name */
    private String f55976f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f55977g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f55978h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RestrictTipsDialog a(String str, String str2, String str3) {
            Intrinsics.h(str, "tips");
            Intrinsics.h(str2, "pageFrom");
            RestrictTipsDialog restrictTipsDialog = new RestrictTipsDialog();
            restrictTipsDialog.setArguments(androidx.core.os.d.b(TuplesKt.a("tips", str), TuplesKt.a(WebConstants.PAGE_FROM, str2), TuplesKt.a("subject_id", str3)));
            return restrictTipsDialog;
        }

        private a() {
        }
    }

    public RestrictTipsDialog() {
        super(R$layout.dialog_restrict_tips);
    }

    private final void r0(View view) {
        LinearLayoutCompat linearLayoutCompat;
        BLTextView bLTextView;
        BLTextView bLTextView2;
        AppCompatTextView appCompatTextView;
        MaxHeightNestedScrollView maxHeightNestedScrollView;
        d a11 = d.a(view);
        this.f55973c = a11;
        if (!(a11 == null || (maxHeightNestedScrollView = a11.f50751d) == null)) {
            maxHeightNestedScrollView.setMaxHeight((float) a0.a(368.0f));
        }
        d dVar = this.f55973c;
        if (!(dVar == null || (appCompatTextView = dVar.f50754g) == null)) {
            appCompatTextView.setText(this.f55974d);
        }
        d dVar2 = this.f55973c;
        if (!(dVar2 == null || (bLTextView2 = dVar2.f50753f) == null)) {
            bLTextView2.setOnClickListener(new i1(this));
        }
        d dVar3 = this.f55973c;
        if (!(dVar3 == null || (bLTextView = dVar3.f50752e) == null)) {
            bLTextView.setOnClickListener(new j1(this));
        }
        d dVar4 = this.f55973c;
        if (dVar4 != null && (linearLayoutCompat = dVar4.f50750c) != null) {
            linearLayoutCompat.setOnClickListener(new k1(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(RestrictTipsDialog restrictTipsDialog, View view) {
        restrictTipsDialog.w0("confirm");
        Function1 function1 = restrictTipsDialog.f55977g;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        restrictTipsDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void t0(RestrictTipsDialog restrictTipsDialog, View view) {
        restrictTipsDialog.w0("btn_back");
        restrictTipsDialog.f55978h = false;
        Function1 function1 = restrictTipsDialog.f55977g;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        restrictTipsDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void u0(RestrictTipsDialog restrictTipsDialog, View view) {
        ImageView imageView;
        d dVar = restrictTipsDialog.f55973c;
        if (!(dVar == null || (imageView = dVar.f50749b) == null)) {
            imageView.setSelected(!restrictTipsDialog.f55978h);
        }
        restrictTipsDialog.f55978h = !restrictTipsDialog.f55978h;
    }

    /* access modifiers changed from: private */
    public static final boolean v0(RestrictTipsDialog restrictTipsDialog, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        restrictTipsDialog.w0("action_back");
        restrictTipsDialog.f55978h = false;
        Function1 function1 = restrictTipsDialog.f55977g;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        restrictTipsDialog.dismissAllowingStateLoss();
        return true;
    }

    private final void w0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", str);
        hashMap.put("not_show_select", String.valueOf(this.f55978h));
        String str2 = this.f55976f;
        String str3 = "";
        if (str2 == null) {
            str2 = str3;
        }
        hashMap.put("subject_id", str2);
        String str4 = this.f55975e;
        if (str4 != null) {
            str3 = str4;
        }
        hashMap.put(WebConstants.PAGE_FROM, str3);
        i.f61672a.p("restrict_tips_dialog", hashMap);
    }

    private final void x0() {
        HashMap hashMap = new HashMap();
        String str = this.f55975e;
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        hashMap.put(WebConstants.PAGE_FROM, str);
        String str3 = this.f55976f;
        if (str3 != null) {
            str2 = str3;
        }
        hashMap.put("subject_id", str2);
        i.f61672a.s("restrict_tips_dialog", "dialog_show", hashMap);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setStyle(0, R$style.NormalDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f55974d = arguments.getString("tips");
            this.f55975e = arguments.getString(WebConstants.PAGE_FROM);
            this.f55976f = arguments.getString("subject_id");
        }
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.f55978h) {
            b.f1681a.b().putBoolean("restrict_tips_dialog_again", false);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        int e11 = y.e() - a0.a(80.0f);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(e11, -2);
            window.setGravity(17);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new h1(this));
        }
        x0();
        r0(view);
    }

    public final void y0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.f55977g = function1;
    }
}
