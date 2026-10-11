package com.transsnet.downloader.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.R$style;
import jg.c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import py.f;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0015\u001a\u00020\u00062!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0015\u0010\u0016R3\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010'\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010 ¨\u0006*"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadConfirmDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "p0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "ok", "call", "s0", "(Lkotlin/jvm/functions/Function1;)V", "c", "Lkotlin/jvm/functions/Function1;", "callback", "Lpy/f;", "d", "Lpy/f;", "viewBinding", "", "e", "Ljava/lang/String;", "noText", "f", "yesText", "g", "title", "h", "tips", "i", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadConfirmDialog extends BaseDialog {

    /* renamed from: i  reason: collision with root package name */
    public static final a f70732i = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private Function1 f70733c;

    /* renamed from: d  reason: collision with root package name */
    private f f70734d;

    /* renamed from: e  reason: collision with root package name */
    private String f70735e;

    /* renamed from: f  reason: collision with root package name */
    private String f70736f;

    /* renamed from: g  reason: collision with root package name */
    private String f70737g;

    /* renamed from: h  reason: collision with root package name */
    private String f70738h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ DownloadConfirmDialog b(a aVar, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = null;
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 8) != 0) {
                str4 = null;
            }
            return aVar.a(str, str2, str3, str4);
        }

        public final DownloadConfirmDialog a(String str, String str2, String str3, String str4) {
            DownloadConfirmDialog downloadConfirmDialog = new DownloadConfirmDialog();
            downloadConfirmDialog.setArguments(d.b(TuplesKt.a("no_text", str), TuplesKt.a("yes_text", str2), TuplesKt.a(CampaignEx.JSON_KEY_TITLE, str3), TuplesKt.a("tips", str4)));
            return downloadConfirmDialog;
        }

        private a() {
        }
    }

    public DownloadConfirmDialog() {
        super(R$layout.dialog_download_confirm);
    }

    private final void p0(View view) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        AppCompatTextView appCompatTextView9;
        AppCompatTextView appCompatTextView10;
        f a11 = f.a(view);
        this.f70734d = a11;
        if (!(a11 == null || (appCompatTextView10 = a11.f76398b) == null)) {
            appCompatTextView10.setText(this.f70735e);
        }
        f fVar = this.f70734d;
        if (!(fVar == null || (appCompatTextView9 = fVar.f76399c) == null)) {
            appCompatTextView9.setText(this.f70736f);
        }
        f fVar2 = this.f70734d;
        if (!(fVar2 == null || (appCompatTextView8 = fVar2.f76398b) == null)) {
            appCompatTextView8.setOnClickListener(new e(this));
        }
        f fVar3 = this.f70734d;
        if (!(fVar3 == null || (appCompatTextView7 = fVar3.f76399c) == null)) {
            appCompatTextView7.setOnClickListener(new f(this));
        }
        String str = this.f70737g;
        if (str == null || str.length() == 0) {
            f fVar4 = this.f70734d;
            if (!(fVar4 == null || (appCompatTextView4 = fVar4.f76401e) == null)) {
                c.g(appCompatTextView4);
            }
        } else {
            f fVar5 = this.f70734d;
            if (!(fVar5 == null || (appCompatTextView6 = fVar5.f76401e) == null)) {
                c.k(appCompatTextView6);
            }
            f fVar6 = this.f70734d;
            if (!(fVar6 == null || (appCompatTextView5 = fVar6.f76401e) == null)) {
                appCompatTextView5.setText(this.f70737g);
            }
        }
        String str2 = this.f70738h;
        if (str2 == null || str2.length() == 0) {
            f fVar7 = this.f70734d;
            if (fVar7 != null && (appCompatTextView = fVar7.f76400d) != null) {
                c.g(appCompatTextView);
                return;
            }
            return;
        }
        f fVar8 = this.f70734d;
        if (!(fVar8 == null || (appCompatTextView3 = fVar8.f76400d) == null)) {
            c.k(appCompatTextView3);
        }
        f fVar9 = this.f70734d;
        if (fVar9 != null && (appCompatTextView2 = fVar9.f76400d) != null) {
            appCompatTextView2.setText(this.f70738h);
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(DownloadConfirmDialog downloadConfirmDialog, View view) {
        downloadConfirmDialog.dismissAllowingStateLoss();
        Function1 function1 = downloadConfirmDialog.f70733c;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(DownloadConfirmDialog downloadConfirmDialog, View view) {
        downloadConfirmDialog.dismissAllowingStateLoss();
        Function1 function1 = downloadConfirmDialog.f70733c;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70735e = arguments.getString("no_text", getString(R$string.cancel));
            this.f70736f = arguments.getString("yes_text", getString(R$string.confirm));
            this.f70737g = arguments.getString(CampaignEx.JSON_KEY_TITLE);
            this.f70738h = arguments.getString("tips");
        }
        p0(view);
    }

    public final void s0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.f70733c = function1;
    }
}
