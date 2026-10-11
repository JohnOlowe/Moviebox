package com.transsion.videofloat.dialog;

import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.permissionx.guolindev.dialog.RationaleDialog;
import com.transsion.baseui.R$style;
import com.transsion.videofloat.R$layout;
import com.transsion.videofloat.R$string;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qx.a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0019\u001a\u00020\u000b2#\u0010\u0018\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u001c\u001a\u00020\u000b2#\u0010\u0018\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R5\u0010%\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R5\u0010'\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006("}, d2 = {"Lcom/transsion/videofloat/dialog/VideoFloatPermissionDialog;", "Lcom/permissionx/guolindev/dialog/RationaleDialog;", "", "isPip", "", "", "permissions", "<init>", "(ZLjava/util/List;)V", "Landroid/view/View;", "view", "", "q0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "positiveButton", "callback", "p0", "(Lkotlin/jvm/functions/Function1;)V", "negativeButton", "o0", "n0", "()Ljava/util/List;", "c", "Z", "d", "Ljava/util/List;", "e", "Lkotlin/jvm/functions/Function1;", "positiveButtonCallback", "f", "negativeButtonCallback", "VideoFloat_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoFloatPermissionDialog extends RationaleDialog {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f70001c;

    /* renamed from: d  reason: collision with root package name */
    private final List f70002d;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f70003e;

    /* renamed from: f  reason: collision with root package name */
    private Function1 f70004f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VideoFloatPermissionDialog(boolean z10, List list) {
        super(R$layout.dialog_video_float_permission);
        Intrinsics.h(list, "permissions");
        this.f70001c = z10;
        this.f70002d = list;
    }

    private final void q0(View view) {
        int i11;
        a a11 = a.a(view);
        Intrinsics.g(a11, "bind(...)");
        AppCompatTextView appCompatTextView = a11.f76963e;
        Application a12 = Utils.a();
        if (this.f70001c) {
            i11 = R$string.video_float_tips_pip;
        } else {
            i11 = R$string.video_float_tips_v2;
        }
        appCompatTextView.setText(a12.getString(i11));
        Function1 function1 = this.f70003e;
        if (function1 != null) {
            function1.invoke(a11.f76962d);
        }
        Function1 function12 = this.f70004f;
        if (function12 != null) {
            function12.invoke(a11.f76960b);
        }
    }

    public List n0() {
        return this.f70002d;
    }

    public void o0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f70004f = function1;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.NormalDialogTheme);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        int i11;
        int i12;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            if (c.f()) {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogLeft;
            } else {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogRight;
            }
            window.setWindowAnimations(i11);
            if (c.f()) {
                i12 = GravityCompat.START;
            } else {
                i12 = GravityCompat.END;
            }
            window.setGravity(i12);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable((Drawable) null);
            window.setLayout(a0.a(360.0f), -1);
            ImmersionBar with = ImmersionBar.with((DialogFragment) this);
            with.hideBar(BarHide.FLAG_HIDE_BAR);
            with.init();
        }
        q0(view);
    }

    public void p0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f70003e = function1;
    }
}
