package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import yg.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabChannelDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lfw/s;", "c", "Lfw/s;", "viewBinding", "", "d", "Ljava/lang/String;", "channelTag", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabChannelDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private s f68924c;

    /* renamed from: d  reason: collision with root package name */
    private String f68925d = "";

    public LabChannelDialog() {
        super(R$layout.dialog_lab_channel_layout);
    }

    /* access modifiers changed from: private */
    public static final void q0(LabChannelDialog labChannelDialog, View view) {
        labChannelDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(LabChannelDialog labChannelDialog, View view) {
        if (!TextUtils.isEmpty(labChannelDialog.f68925d)) {
            b.f27678a.k(labChannelDialog.f68925d);
            b.a aVar = uh.b.f35468a;
            String str = labChannelDialog.f68925d;
            aVar.e("自定义成功 -- channel = " + str);
        }
        labChannelDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LabChannelDialog labChannelDialog, RadioGroup radioGroup, int i11) {
        if (i11 == R$id.radioButtonGP) {
            uh.b.f35468a.e("gp");
            labChannelDialog.f68925d = "gp";
        } else if (i11 == R$id.radioButtonPS) {
            uh.b.f35468a.e("ps");
            labChannelDialog.f68925d = "ps";
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        RadioGroup radioGroup;
        Button button;
        Button button2;
        RadioGroup radioGroup2;
        RadioGroup radioGroup3;
        RadioGroup radioGroup4;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68924c = s.a(view);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String e11 = yg.b.f27678a.e(activity);
            if (TextUtils.equals("ps", e11)) {
                s sVar = this.f68924c;
                if (!(sVar == null || (radioGroup4 = sVar.f73517f) == null)) {
                    radioGroup4.check(R$id.radioButtonPS);
                }
            } else if (TextUtils.equals("gp", e11)) {
                s sVar2 = this.f68924c;
                if (!(sVar2 == null || (radioGroup3 = sVar2.f73517f) == null)) {
                    radioGroup3.check(R$id.radioButtonGP);
                }
            } else {
                s sVar3 = this.f68924c;
                if (!(sVar3 == null || (radioGroup2 = sVar3.f73517f) == null)) {
                    radioGroup2.clearCheck();
                }
            }
        }
        s sVar4 = this.f68924c;
        if (!(sVar4 == null || (button2 = sVar4.f73513b) == null)) {
            button2.setOnClickListener(new a(this));
        }
        s sVar5 = this.f68924c;
        if (!(sVar5 == null || (button = sVar5.f73514c) == null)) {
            button.setOnClickListener(new b(this));
        }
        s sVar6 = this.f68924c;
        if (sVar6 != null && (radioGroup = sVar6.f73517f) != null) {
            radioGroup.setOnCheckedChangeListener(new c(this));
        }
    }
}
