package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import bh.a;
import com.mbridge.msdk.MBridgeConstans;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import uh.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabHttpHostDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "host", "", "u0", "(Ljava/lang/String;)V", "", "q0", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabHttpHostDialog extends BaseDialog implements View.OnClickListener {
    public LabHttpHostDialog() {
        super(R$layout.dialog_lab_http_host);
    }

    private final boolean q0(String str) {
        return new Regex("^((?=[a-zA-Z0-9-]{1,63}\\.)(xn--)?[a-zA-Z0-9]+(-[a-zA-Z0-9]+)*\\.)+[a-zA-Z]{2,6}(:\\d{1,5})?$").matches(str);
    }

    /* access modifiers changed from: private */
    public static final void r0(LabHttpHostDialog labHttpHostDialog, View view) {
        labHttpHostDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void s0(w wVar, LabHttpHostDialog labHttpHostDialog, View view) {
        Editable text = wVar.f73578d.getText();
        if (text == null || text.length() == 0) {
            b.f35468a.e("text is null~");
            return;
        }
        labHttpHostDialog.u0(text.toString());
        labHttpHostDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void t0(LabHttpHostDialog labHttpHostDialog, View view) {
        Toast.makeText(labHttpHostDialog.getContext(), "reset success", 1).show();
        labHttpHostDialog.u0("");
        labHttpHostDialog.dismiss();
    }

    private final void u0(String str) {
        if (TextUtils.isEmpty(str) || q0(str)) {
            Context context = getContext();
            Toast.makeText(context, "set \"" + str + "\" success", 1).show();
            MMKV c11 = a.f21717a.c();
            if (c11 != null) {
                c11.putString("mock_host_key", str);
                return;
            }
            return;
        }
        Context context2 = getContext();
        Toast.makeText(context2, str + "\" invalidate,please fix", 1).show();
    }

    public void onClick(View view) {
        Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
        u0(((TextView) view).getText().toString());
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        w a11 = w.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f73587m.setText(CacheIpPool.f1506a.l());
        a11.f73576b.setOnClickListener(new p(this));
        a11.f73577c.setOnClickListener(new q(a11, this));
        a11.f73579e.setOnClickListener(this);
        a11.f73580f.setOnClickListener(this);
        a11.f73581g.setOnClickListener(this);
        a11.f73582h.setOnClickListener(this);
        a11.f73583i.setOnClickListener(this);
        a11.f73584j.setOnClickListener(this);
        a11.f73585k.setOnClickListener(this);
        a11.f73586l.setOnClickListener(this);
        a11.f73588n.setOnClickListener(new r(this));
    }
}
