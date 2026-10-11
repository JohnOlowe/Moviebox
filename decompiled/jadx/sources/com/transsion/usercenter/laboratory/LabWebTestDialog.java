package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import bg.c;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.web.api.WebPageIdentity;
import fw.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabWebTestDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "c", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabWebTestDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    public static final a f68942c = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public LabWebTestDialog() {
        super(R$layout.dialog_lab_web);
    }

    /* access modifiers changed from: private */
    public static final void o0(c0 c0Var, LabWebTestDialog labWebTestDialog, View view) {
        String str;
        Editable text = c0Var.f73216c.getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            Toast.makeText(labWebTestDialog.getContext(), "url is empty", 1).show();
            return;
        }
        b.f1681a.b().putString("key_web_test_url", str);
        Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str), labWebTestDialog.getContext(), (c) null, 2, (Object) null);
        labWebTestDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        c0 a11 = c0.a(view);
        Intrinsics.g(a11, "bind(...)");
        String str = "";
        String string = b.f1681a.b().getString("key_web_test_url", str);
        if (string != null) {
            str = string;
        }
        a11.f73216c.setText(str);
        a11.f73215b.setOnClickListener(new j0(a11, this));
    }
}
