package com.transsion.usercenter.profile.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mpush.core.config.MsgShowStatus;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.profile.report.ReportViewModel;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0019\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/transsion/usercenter/profile/dialog/BlockDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "r0", "u0", "v0", "Landroid/view/View;", "view", "x0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "", "tag", "Lkotlin/Function0;", "callback", "A0", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/jvm/functions/Function0;", "callBack", "Lcom/transsion/usercenter/profile/report/ReportViewModel;", "d", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/usercenter/profile/report/ReportViewModel;", "mViewModel", "e", "Ljava/lang/String;", "reportType", "Lcom/transsnet/loginapi/bean/UserInfo;", "f", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "", "g", "Z", "isBlock", "h", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class BlockDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f69226h = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private Function0 f69227c = new d();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69228d;

    /* renamed from: e  reason: collision with root package name */
    private String f69229e;

    /* renamed from: f  reason: collision with root package name */
    private UserInfo f69230f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f69231g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BlockDialog a(String str, boolean z10, UserInfo userInfo) {
            BlockDialog blockDialog = new BlockDialog();
            blockDialog.setArguments(d.b(TuplesKt.a("report_type", str), TuplesKt.a("userInfo", userInfo), TuplesKt.a("isBlock", Boolean.valueOf(z10))));
            return blockDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69232a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69232a = function1;
        }

        public final Function a() {
            return this.f69232a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69232a.invoke(obj);
        }
    }

    public BlockDialog() {
        super(R$layout.layout_block);
        BlockDialog$special$$inlined$viewModels$default$1 blockDialog$special$$inlined$viewModels$default$1 = new BlockDialog$special$$inlined$viewModels$default$1(this);
        this.f69228d = FragmentViewModelLazyKt.a(this, Reflection.b(ReportViewModel.class), new BlockDialog$special$$inlined$viewModels$default$2(blockDialog$special$$inlined$viewModels$default$1), new BlockDialog$special$$inlined$viewModels$default$3(blockDialog$special$$inlined$viewModels$default$1, this));
        this.f69231g = true;
    }

    private final void r0() {
        w0().i().j(this, new b(new c(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit s0(BlockDialog blockDialog, BaseDto baseDto) {
        if (baseDto != null) {
            if (Intrinsics.c(baseDto.getCode(), MsgShowStatus.STATUS_OK)) {
                blockDialog.f69227c.invoke();
            } else {
                uh.b.f35468a.e(baseDto.getMsg());
            }
        }
        blockDialog.dismiss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t0() {
        return Unit.f74408a;
    }

    private final void u0() {
        String userId;
        UserInfo userInfo = this.f69230f;
        if (userInfo != null && (userId = userInfo.getUserId()) != null) {
            w0().g(userId);
        }
    }

    private final void v0() {
        String userId;
        UserInfo userInfo = this.f69230f;
        if (userInfo != null && (userId = userInfo.getUserId()) != null) {
            w0().o(userId);
        }
    }

    private final ReportViewModel w0() {
        return (ReportViewModel) this.f69228d.getValue();
    }

    private final void x0(View view) {
        String str;
        String str2;
        String str3;
        TextView textView = (TextView) view.findViewById(R$id.tvTitle);
        TextView textView2 = (TextView) view.findViewById(R$id.tvDesc);
        TextView textView3 = (TextView) view.findViewById(R$id.tvBlock);
        UserInfo userInfo = this.f69230f;
        if (userInfo != null) {
            if (this.f69231g) {
                str2 = getString(R$string.str_unblock) + " " + userInfo.getNickname() + UrlUtils.QUESTION_MARK;
            } else {
                str2 = getString(R$string.str_block) + " " + userInfo.getNickname() + UrlUtils.QUESTION_MARK;
            }
            textView.setText(str2);
            if (this.f69231g) {
                str3 = userInfo.getNickname() + " " + getString(R$string.unblock_desc);
            } else {
                str3 = userInfo.getNickname() + " " + getString(R$string.block_desc);
            }
            textView2.setText(str3);
        }
        ((TextView) view.findViewById(R$id.tvCancel)).setOnClickListener(new a(this));
        textView3.setOnClickListener(new b(this));
        if (this.f69231g) {
            str = getString(R$string.str_unblock);
        } else {
            str = getString(R$string.str_block);
        }
        textView3.setText(str);
    }

    /* access modifiers changed from: private */
    public static final void y0(BlockDialog blockDialog, View view) {
        blockDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void z0(BlockDialog blockDialog, View view) {
        if (blockDialog.f69231g) {
            blockDialog.v0();
        } else {
            blockDialog.u0();
        }
    }

    public final void A0(Context context, String str, Function0 function0) {
        Intrinsics.h(function0, "callback");
        k0(context, str);
        this.f69227c = function0;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.report_style);
    }

    public void onResume() {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        super.onResume();
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        boolean z10;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments != null) {
            str = arguments.getString("report_type");
        } else {
            str = null;
        }
        this.f69229e = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("userInfo");
        }
        this.f69230f = (UserInfo) serializable;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("isBlock");
        } else {
            z10 = true;
        }
        this.f69231g = z10;
        x0(view);
        r0();
    }
}
