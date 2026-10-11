package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import fw.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabFpsDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lfw/v;", "c", "Lfw/v;", "viewBinding", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabFpsDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private v f68931c;

    public LabFpsDialog() {
        super(R$layout.dialog_lab_fps_layout);
    }

    /* access modifiers changed from: private */
    public static final void q0(LabFpsDialog labFpsDialog, View view) {
        labFpsDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(LabFpsDialog labFpsDialog, View view) {
        labFpsDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(RadioGroup radioGroup, int i11) {
        if (i11 == R$id.radioButtonFpsOpen) {
            b.f35468a.e("show fps");
            com.transsion.baselib.report.launch.b.f1681a.b().putString("debug_fps", MRAIDPresenter.OPEN);
        } else if (i11 == R$id.radioButtonFpsClose) {
            b.f35468a.e("dismiss fps");
            com.transsion.baselib.report.launch.b.f1681a.b().putString("debug_fps", "close");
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
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68931c = v.a(view);
        if (getActivity() != null) {
            if (Intrinsics.c(com.transsion.baselib.report.launch.b.f1681a.b().getString("debug_fps", ""), MRAIDPresenter.OPEN)) {
                v vVar = this.f68931c;
                if (!(vVar == null || (radioGroup3 = vVar.f73570f) == null)) {
                    radioGroup3.check(R$id.radioButtonFpsOpen);
                }
            } else {
                v vVar2 = this.f68931c;
                if (!(vVar2 == null || (radioGroup2 = vVar2.f73570f) == null)) {
                    radioGroup2.check(R$id.radioButtonFpsClose);
                }
            }
        }
        v vVar3 = this.f68931c;
        if (!(vVar3 == null || (button2 = vVar3.f73566b) == null)) {
            button2.setOnClickListener(new m(this));
        }
        v vVar4 = this.f68931c;
        if (!(vVar4 == null || (button = vVar4.f73567c) == null)) {
            button.setOnClickListener(new n(this));
        }
        v vVar5 = this.f68931c;
        if (vVar5 != null && (radioGroup = vVar5.f73570f) != null) {
            radioGroup.setOnCheckedChangeListener(new o());
        }
    }
}
