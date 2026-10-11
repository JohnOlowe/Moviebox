package com.transsion.usercenter.kids;

import ak.o;
import android.os.Bundle;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import pw.q;
import pw.r;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/transsion/usercenter/kids/DeleteKidsProfileDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "a", "Ljava/lang/String;", "kidsId", "b", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DeleteKidsProfileDialog extends BaseDialog {

    /* renamed from: b  reason: collision with root package name */
    public static final a f68888b = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static Function0 f68889c;

    /* renamed from: a  reason: collision with root package name */
    private String f68890a = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DeleteKidsProfileDialog a(String str, Function0 function0) {
            Intrinsics.h(str, "kidsId");
            Intrinsics.h(function0, "onDeleted");
            DeleteKidsProfileDialog.f68889c = function0;
            DeleteKidsProfileDialog deleteKidsProfileDialog = new DeleteKidsProfileDialog();
            Bundle bundle = new Bundle();
            bundle.putString("arg_kids_id", str);
            deleteKidsProfileDialog.setArguments(bundle);
            return deleteKidsProfileDialog;
        }

        private a() {
        }
    }

    public DeleteKidsProfileDialog() {
        super(R$layout.dialog_delete_kids_profile);
    }

    /* access modifiers changed from: private */
    public static final void c0(DeleteKidsProfileDialog deleteKidsProfileDialog, View view) {
        deleteKidsProfileDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void d0(DeleteKidsProfileDialog deleteKidsProfileDialog, View view) {
        a.C0299a.f(lg.a.f27369a, "DeleteKidsProfileDialog", "kids account delete success.", false, 4, (Object) null);
        KidsAccountManager kidsAccountManager = KidsAccountManager.f52538a;
        kidsAccountManager.b();
        if (o.f50104a.i()) {
            kidsAccountManager.d();
        }
        Function0 function0 = f68889c;
        f68889c = null;
        deleteKidsProfileDialog.dismissAllowingStateLoss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("arg_kids_id")) == null) {
            str = "";
        }
        this.f68890a = str;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        View findViewById = view.findViewById(R$id.tvCancel);
        if (findViewById != null) {
            findViewById.setOnClickListener(new q(this));
        }
        View findViewById2 = view.findViewById(R$id.tvDelete);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new r(this));
        }
    }
}
