package com.transsion.usercenter.laboratory;

import ak.t;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import fw.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabStreamingDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lfw/b0;", "c", "Lfw/b0;", "viewBinding", "Lcom/transsion/baselib/utils/PlayMode;", "d", "Lcom/transsion/baselib/utils/PlayMode;", "playMode", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabStreamingDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private b0 f68940c;

    /* renamed from: d  reason: collision with root package name */
    private PlayMode f68941d;

    public LabStreamingDialog() {
        super(R$layout.dialog_lab_streaming_layout);
    }

    /* access modifiers changed from: private */
    public static final void q0(LabStreamingDialog labStreamingDialog, View view) {
        labStreamingDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void r0(LabStreamingDialog labStreamingDialog, View view) {
        b.a aVar = b.f35468a;
        PlayMode playMode = labStreamingDialog.f68941d;
        aVar.e("当前媒体播放模式是 playMode = " + playMode);
        PlayMode playMode2 = labStreamingDialog.f68941d;
        if (playMode2 != null) {
            t.f50110a.c(playMode2);
        }
        labStreamingDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(LabStreamingDialog labStreamingDialog, RadioGroup radioGroup, int i11) {
        if (i11 == R$id.radioButtonDownload) {
            b.f35468a.e("PlayMode.DOWNLOAD");
            labStreamingDialog.f68941d = PlayMode.DOWNLOAD;
        } else if (i11 == R$id.radioButtonStream) {
            b.f35468a.e("PlayMode.STREAM");
            labStreamingDialog.f68941d = PlayMode.STREAM;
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
        this.f68940c = b0.a(view);
        if (getActivity() != null) {
            if (t.f50110a.b()) {
                b0 b0Var = this.f68940c;
                if (!(b0Var == null || (radioGroup3 = b0Var.f73207f) == null)) {
                    radioGroup3.check(R$id.radioButtonStream);
                }
                this.f68941d = PlayMode.STREAM;
            } else {
                b0 b0Var2 = this.f68940c;
                if (!(b0Var2 == null || (radioGroup2 = b0Var2.f73207f) == null)) {
                    radioGroup2.check(R$id.radioButtonDownload);
                }
                this.f68941d = PlayMode.DOWNLOAD;
            }
        }
        b0 b0Var3 = this.f68940c;
        if (!(b0Var3 == null || (button2 = b0Var3.f73203b) == null)) {
            button2.setOnClickListener(new g0(this));
        }
        b0 b0Var4 = this.f68940c;
        if (!(b0Var4 == null || (button = b0Var4.f73204c) == null)) {
            button.setOnClickListener(new h0(this));
        }
        b0 b0Var5 = this.f68940c;
        if (b0Var5 != null && (radioGroup = b0Var5.f73207f) != null) {
            radioGroup.setOnCheckedChangeListener(new i0(this));
        }
    }
}
