package com.transsion.usercenter.laboratory;

import ak.g;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabContentModeDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lfw/t;", "c", "Lfw/t;", "viewBinding", "", "d", "Z", "isUGCMode", "e", "isResetMode", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabContentModeDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private t f68926c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f68927d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f68928e;

    public LabContentModeDialog() {
        super(R$layout.dialog_lab_content_mode);
    }

    /* access modifiers changed from: private */
    public static final void q0(LabContentModeDialog labContentModeDialog, View view) {
        labContentModeDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(LabContentModeDialog labContentModeDialog, View view) {
        String str;
        if (labContentModeDialog.f68928e) {
            b.f35468a.e("当前媒体播放模式已使用线上配置");
            com.transsion.baselib.report.launch.b.f1681a.b().remove("key_or_content_mode_local");
        } else {
            b.a aVar = b.f35468a;
            if (labContentModeDialog.f68927d) {
                str = "UGCVideo";
            } else {
                str = "Subject";
            }
            aVar.e("当前媒体播放模式是 playMode = " + str);
            g.f50097a.e(labContentModeDialog.f68927d);
            com.transsion.baselib.report.launch.b.f1681a.b().putInt("key_or_content_mode_local", labContentModeDialog.f68927d ? 1 : 0);
        }
        labContentModeDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LabContentModeDialog labContentModeDialog, RadioGroup radioGroup, int i11) {
        if (i11 == R$id.radioButtonSubject) {
            labContentModeDialog.f68927d = false;
            labContentModeDialog.f68928e = false;
        } else if (i11 == R$id.radioButtonUGCVideo) {
            labContentModeDialog.f68927d = true;
            labContentModeDialog.f68928e = false;
        } else if (i11 == R$id.radioButtonReset) {
            labContentModeDialog.f68927d = false;
            labContentModeDialog.f68928e = true;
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
        this.f68926c = t.a(view);
        if (com.transsion.baselib.report.launch.b.f1681a.b().getInt("key_or_content_mode_local", -1) == -1) {
            t tVar = this.f68926c;
            if (!(tVar == null || (radioGroup4 = tVar.f73528g) == null)) {
                radioGroup4.check(R$id.radioButtonReset);
            }
            this.f68928e = true;
            this.f68927d = false;
        } else if (g.f50097a.b()) {
            t tVar2 = this.f68926c;
            if (!(tVar2 == null || (radioGroup3 = tVar2.f73528g) == null)) {
                radioGroup3.check(R$id.radioButtonUGCVideo);
            }
            this.f68927d = true;
            this.f68928e = false;
        } else {
            t tVar3 = this.f68926c;
            if (!(tVar3 == null || (radioGroup2 = tVar3.f73528g) == null)) {
                radioGroup2.check(R$id.radioButtonSubject);
            }
            this.f68927d = false;
            this.f68928e = false;
        }
        t tVar4 = this.f68926c;
        if (!(tVar4 == null || (button2 = tVar4.f73523b) == null)) {
            button2.setOnClickListener(new d(this));
        }
        t tVar5 = this.f68926c;
        if (!(tVar5 == null || (button = tVar5.f73524c) == null)) {
            button.setOnClickListener(new e(this));
        }
        t tVar6 = this.f68926c;
        if (tVar6 != null && (radioGroup = tVar6.f73528g) != null) {
            radioGroup.setOnCheckedChangeListener(new f(this));
        }
    }
}
