package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import so.i;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/transsion/postdetail/ui/dialog/PostConfirmDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/transsion/postdetail/ui/dialog/PostConfirmDialog$a;", "c", "Lcom/transsion/postdetail/ui/dialog/PostConfirmDialog$a;", "getCallback", "()Lcom/transsion/postdetail/ui/dialog/PostConfirmDialog$a;", "r0", "(Lcom/transsion/postdetail/ui/dialog/PostConfirmDialog$a;)V", "callback", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostConfirmDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private a f58317c;

    /* compiled from: source */
    public interface a {
        void a();
    }

    public PostConfirmDialog() {
        super(R$layout.dialog_post_confirm);
    }

    /* access modifiers changed from: private */
    public static final void p0(PostConfirmDialog postConfirmDialog, View view) {
        a aVar = postConfirmDialog.f58317c;
        if (aVar != null) {
            aVar.a();
        }
        postConfirmDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void q0(PostConfirmDialog postConfirmDialog, View view) {
        postConfirmDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        c cVar = new c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(com.transsion.baseui.R$style.bottom_dialog_animations);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = -2;
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        i a11 = i.a(view);
        Intrinsics.g(a11, "bind(...)");
        a11.f63384c.setOnClickListener(new l(this));
        a11.f63383b.setOnClickListener(new m(this));
    }

    public final void r0(a aVar) {
        this.f58317c = aVar;
    }
}
