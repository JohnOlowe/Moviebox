package com.transsion.audio.adapter.dialog;

import aj.b;
import aj.c;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/transsion/audio/adapter/dialog/ClearTipsDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "p0", "(Landroid/view/View;)V", "Laj/a;", "listener", "s0", "(Laj/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "c", "Laj/a;", "", "d", "Ljava/lang/String;", "title", "e", "btnLeft", "f", "btnRight", "g", "a", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ClearTipsDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f52123g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private aj.a f52124c;

    /* renamed from: d  reason: collision with root package name */
    private String f52125d = "";

    /* renamed from: e  reason: collision with root package name */
    private String f52126e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f52127f = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClearTipsDialog a() {
            return new ClearTipsDialog();
        }

        private a() {
        }
    }

    public ClearTipsDialog() {
        super(R$layout.clear_dialog_check);
    }

    private final void p0(View view) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        View findViewById = view.findViewById(R$id.btn_left);
        if (findViewById != null) {
            findViewById.setOnClickListener(new b(this));
        }
        View findViewById2 = view.findViewById(R$id.btn_yes);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new c(this));
        }
        if (!TextUtils.isEmpty(this.f52125d) && (textView3 = (TextView) view.findViewById(R$id.tv_tips)) != null) {
            textView3.setText(this.f52125d);
        }
        if (!TextUtils.isEmpty(this.f52126e) && (textView2 = (TextView) view.findViewById(R$id.btn_yes)) != null) {
            textView2.setText(this.f52126e);
        }
        if (!TextUtils.isEmpty(this.f52127f) && (textView = (TextView) view.findViewById(R$id.btn_left)) != null) {
            textView.setText(this.f52127f);
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(ClearTipsDialog clearTipsDialog, View view) {
        aj.a aVar = clearTipsDialog.f52124c;
        if (aVar != null) {
            aVar.a();
        }
        clearTipsDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(ClearTipsDialog clearTipsDialog, View view) {
        aj.a aVar = clearTipsDialog.f52124c;
        if (aVar != null) {
            aVar.b();
        }
        clearTipsDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        p0(view);
    }

    public final void s0(aj.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f52124c = aVar;
    }
}
