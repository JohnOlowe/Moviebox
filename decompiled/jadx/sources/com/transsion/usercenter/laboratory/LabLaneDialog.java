package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import bh.a;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabLaneDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "lane", "", "t0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabLaneDialog extends BaseDialog implements View.OnClickListener {
    public LabLaneDialog() {
        super(R$layout.dialog_lab_lane);
    }

    /* access modifiers changed from: private */
    public static final void q0(LabLaneDialog labLaneDialog, View view) {
        labLaneDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void r0(y yVar, LabLaneDialog labLaneDialog, View view) {
        Editable text = yVar.f73612d.getText();
        if (text == null || text.length() == 0) {
            b.f35468a.e("text is null~");
            return;
        }
        labLaneDialog.t0(text.toString());
        labLaneDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LabLaneDialog labLaneDialog, View view) {
        Toast.makeText(labLaneDialog.getContext(), "reset success", 1).show();
        yg.b.f27678a.b("x-md-global-color", "");
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("x-md-global-color", "");
        }
        labLaneDialog.dismiss();
    }

    private final void t0(String str) {
        Context context = getContext();
        Toast.makeText(context, "set \"" + str + "\" success", 1).show();
        yg.b.f27678a.b("x-md-global-color", str);
        MMKV c11 = a.f21717a.c();
        if (c11 != null) {
            c11.putString("x-md-global-color", str);
        }
    }

    public void onClick(View view) {
        Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
        t0(((TextView) view).getText().toString());
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        y a11 = y.a(view);
        Intrinsics.g(a11, "bind(...)");
        MMKV c11 = a.f21717a.c();
        String str = "";
        if (!(c11 == null || (string = c11.getString("x-md-global-color", str)) == null)) {
            str = string;
        }
        a11.f73622n.setText(str);
        a11.f73610b.setOnClickListener(new u(this));
        a11.f73611c.setOnClickListener(new v(a11, this));
        a11.f73613e.setOnClickListener(this);
        a11.f73614f.setOnClickListener(this);
        a11.f73615g.setOnClickListener(this);
        a11.f73616h.setOnClickListener(this);
        a11.f73617i.setOnClickListener(this);
        a11.f73618j.setOnClickListener(this);
        a11.f73619k.setOnClickListener(this);
        a11.f73620l.setOnClickListener(this);
        a11.f73621m.setOnClickListener(this);
        a11.f73623o.setOnClickListener(new w(this));
    }
}
