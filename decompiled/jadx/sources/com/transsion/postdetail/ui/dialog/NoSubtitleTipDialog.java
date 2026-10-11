package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.postdetail.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import so.h;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/transsion/postdetail/ui/dialog/NoSubtitleTipDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "mCallback", "Lso/h;", "d", "Lso/h;", "bind", "", "e", "Z", "isSelect", "f", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NoSubtitleTipDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f58313f = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private Function0 f58314c;

    /* renamed from: d  reason: collision with root package name */
    private h f58315d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f58316e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public NoSubtitleTipDialog() {
        super(R$layout.dialog_no_subtitle_tip_layout);
    }

    /* access modifiers changed from: private */
    public static final void q0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        noSubtitleTipDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        noSubtitleTipDialog.dismissAllowingStateLoss();
        Function0 function0 = noSubtitleTipDialog.f58314c;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        ImageView imageView;
        h hVar = noSubtitleTipDialog.f58315d;
        if (!(hVar == null || (imageView = hVar.f63373b) == null)) {
            imageView.setSelected(!noSubtitleTipDialog.f58316e);
        }
        noSubtitleTipDialog.f58316e = !noSubtitleTipDialog.f58316e;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
        setStyle(0, R$style.NormalDialogThemeTrans);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.f58316e) {
            b.f1681a.b().putBoolean("no_subtitle_tip_again", false);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("no_subtitle_tip_again", true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        LinearLayoutCompat linearLayoutCompat;
        TextView textView;
        TextView textView2;
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f58315d = h.a(view);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-2, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        h hVar = this.f58315d;
        if (!(hVar == null || (textView2 = hVar.f63375d) == null)) {
            textView2.setOnClickListener(new i(this));
        }
        h hVar2 = this.f58315d;
        if (!(hVar2 == null || (textView = hVar2.f63376e) == null)) {
            textView.setOnClickListener(new j(this));
        }
        h hVar3 = this.f58315d;
        if (hVar3 != null && (linearLayoutCompat = hVar3.f63374c) != null) {
            linearLayoutCompat.setOnClickListener(new k(this));
        }
    }
}
