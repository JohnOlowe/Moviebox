package com.transsion.usercenter.edit.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import oh.h;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\tJ%\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u000e¨\u00061"}, d2 = {"Lcom/transsion/usercenter/edit/dialog/EditNameDialog;", "Lcom/tn/lib/widget/dialog/TRBaseDialog;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "view", "", "k0", "(Landroid/view/View;)V", "", "Y", "()I", "onResume", "Z", "", "isCancelable", "()Z", "onPause", "onStop", "onClick", "Landroid/content/Context;", "context", "Lcom/transsion/usercenter/edit/dialog/EditNameDialog$a;", "listener", "", "text", "m0", "(Landroid/content/Context;Lcom/transsion/usercenter/edit/dialog/EditNameDialog$a;Ljava/lang/String;)V", "Landroid/widget/EditText;", "f", "Landroid/widget/EditText;", "edMsg", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "tvLeft", "h", "tvRight", "i", "Lcom/transsion/usercenter/edit/dialog/EditNameDialog$a;", "j", "Ljava/lang/String;", "k", "I", "textLimit", "l", "autoText", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class EditNameDialog extends TRBaseDialog implements View.OnClickListener {
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public EditText f68831f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f68832g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public TextView f68833h;

    /* renamed from: i  reason: collision with root package name */
    private a f68834i;

    /* renamed from: j  reason: collision with root package name */
    private String f68835j = "";
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f68836k = 50;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f68837l;

    /* compiled from: source */
    public interface a {
        void onDialogConfirm(String str);
    }

    private final void k0(View view) {
        Editable editable;
        EditText editText = this.f68831f;
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        String obj = StringsKt.n1(String.valueOf(editable)).toString();
        if (!TextUtils.isEmpty(obj)) {
            if (TextUtils.equals(this.f68835j, obj)) {
                X();
                return;
            }
            String Q = StringsKt.Q(StringsKt.Q(obj, "\\n", "", false, 4, (Object) null), "\\t", "", false, 4, (Object) null);
            this.f68835j = Q;
            a aVar = this.f68834i;
            if (aVar != null) {
                aVar.onDialogConfirm(Q);
            }
            X();
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(EditNameDialog editNameDialog) {
        editNameDialog.f68837l = true;
        EditText editText = editNameDialog.f68831f;
        if (editText != null) {
            editText.setText(editNameDialog.f68835j);
        }
        EditText editText2 = editNameDialog.f68831f;
        if (editText2 != null) {
            editText2.setSelection(editNameDialog.f68835j.length());
        }
    }

    public int Y() {
        return R$layout.dialog_edit_nickname_layout;
    }

    public void Z(View view) {
        EditText editText;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f68831f = (EditText) view.findViewById(R$id.ed_msg);
        this.f68832g = (TextView) view.findViewById(R$id.tv_left);
        this.f68833h = (TextView) view.findViewById(R$id.tv_right);
        TextView textView = this.f68832g;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.f68833h;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        EditText editText2 = this.f68831f;
        if (editText2 != null) {
            editText2.requestFocus();
        }
        EditText editText3 = this.f68831f;
        if (editText3 != null) {
            editText3.addTextChangedListener(new b(this));
        }
        if (!TextUtils.isEmpty(this.f68835j) && (editText = this.f68831f) != null) {
            editText.postDelayed(new nw.a(this), 200);
        }
        KeyboardUtils.h();
    }

    public boolean isCancelable() {
        return true;
    }

    public final void m0(Context context, a aVar, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        this.f68834i = aVar;
        this.f68835j = str;
        c0(context, "");
    }

    public void onClick(View view) {
        Integer num;
        Editable text;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i11 = R$id.tv_left;
        if (num != null && num.intValue() == i11) {
            EditText editText = this.f68831f;
            if (!(editText == null || (text = editText.getText()) == null)) {
                text.clear();
            }
            KeyboardUtils.e(view);
            X();
            return;
        }
        int i12 = R$id.tv_right;
        if (num != null && num.intValue() == i12) {
            k0(view);
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        Dialog dialog;
        Window window;
        Context context = getContext();
        if (!(context == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(h.f34729a.a(context, 280.0f), -2);
        }
        super.onResume();
    }

    public void onStop() {
        super.onStop();
        TextView textView = this.f68832g;
        Intrinsics.e(textView);
        KeyboardUtils.e(textView);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtils.d(activity);
        }
        a aVar = this.f68834i;
        if (aVar != null) {
            aVar.onDialogConfirm("");
        }
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f68838a;

        /* renamed from: b  reason: collision with root package name */
        private int f68839b;

        /* renamed from: c  reason: collision with root package name */
        private int f68840c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ EditNameDialog f68841d;

        b(EditNameDialog editNameDialog) {
            this.f68841d = editNameDialog;
        }

        public void afterTextChanged(Editable editable) {
            Integer num;
            Integer num2;
            Integer num3;
            if (TextUtils.isEmpty(editable) || (editable != null && editable.length() == 0)) {
                TextView i02 = this.f68841d.f68833h;
                if (i02 != null) {
                    i02.setBackgroundResource(R$drawable.bg_selector_edit_btn);
                }
            } else {
                TextView i03 = this.f68841d.f68833h;
                if (i03 != null) {
                    i03.setBackgroundResource(R$drawable.bg_btn_right_selector);
                }
            }
            EditText g02 = this.f68841d.f68831f;
            Integer num4 = null;
            if (g02 != null) {
                num = Integer.valueOf(g02.getSelectionStart());
            } else {
                num = null;
            }
            Intrinsics.e(num);
            this.f68839b = num.intValue();
            EditText g03 = this.f68841d.f68831f;
            if (g03 != null) {
                num2 = Integer.valueOf(g03.getSelectionEnd());
            } else {
                num2 = null;
            }
            Intrinsics.e(num2);
            this.f68840c = num2.intValue();
            CharSequence charSequence = this.f68838a;
            if (charSequence != null) {
                num3 = Integer.valueOf(charSequence.length());
            } else {
                num3 = null;
            }
            Intrinsics.e(num3);
            if (num3.intValue() < this.f68841d.f68836k) {
                this.f68841d.f68837l = false;
            } else if (this.f68841d.f68837l) {
                this.f68841d.f68837l = false;
            } else {
                uh.b.f35468a.d(R$string.profile_entre_limit);
                CharSequence charSequence2 = this.f68838a;
                if (charSequence2 != null) {
                    num4 = Integer.valueOf(charSequence2.length());
                }
                Intrinsics.e(num4);
                if (num4.intValue() > this.f68841d.f68836k) {
                    if (editable != null) {
                        editable.delete(this.f68839b - 1, this.f68840c);
                    }
                    int i11 = this.f68840c;
                    EditText g04 = this.f68841d.f68831f;
                    if (g04 != null) {
                        g04.setText(editable);
                    }
                    EditText g05 = this.f68841d.f68831f;
                    if (g05 != null) {
                        g05.setSelection(i11);
                    }
                }
            }
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f68838a = charSequence;
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
