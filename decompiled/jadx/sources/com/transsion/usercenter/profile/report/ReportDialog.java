package com.transsion.usercenter.profile.report;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.c;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/transsion/usercenter/profile/report/ReportDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "w0", "(Landroid/view/View;)V", "", "pos", "s0", "(Ljava/lang/Integer;)V", "", "u0", "()Ljava/lang/String;", "initLiveData", "", "Lcom/transsion/usercenter/profile/report/c;", "r0", "()Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/transsion/usercenter/profile/report/ReportViewModel;", "c", "Lkotlin/Lazy;", "t0", "()Lcom/transsion/usercenter/profile/report/ReportViewModel;", "mViewModel", "Lcom/transsion/usercenter/profile/report/a;", "d", "Lcom/transsion/usercenter/profile/report/a;", "mAdapter", "e", "Ljava/lang/String;", "reportType", "f", "id", "Lcom/transsion/share/share/a;", "g", "Lcom/transsion/share/share/a;", "getShareItemCallback", "()Lcom/transsion/share/share/a;", "A0", "(Lcom/transsion/share/share/a;)V", "shareItemCallback", "h", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ReportDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f69347h = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69348c;

    /* renamed from: d  reason: collision with root package name */
    private a f69349d;

    /* renamed from: e  reason: collision with root package name */
    private String f69350e;

    /* renamed from: f  reason: collision with root package name */
    private String f69351f;

    /* renamed from: g  reason: collision with root package name */
    private com.transsion.share.share.a f69352g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReportDialog a(String str, String str2) {
            Intrinsics.h(str2, "id");
            ReportDialog reportDialog = new ReportDialog();
            reportDialog.setArguments(d.b(TuplesKt.a("report_type", str), TuplesKt.a("id", str2)));
            return reportDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69353a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69353a = function1;
        }

        public final Function a() {
            return this.f69353a;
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
            this.f69353a.invoke(obj);
        }
    }

    public ReportDialog() {
        super(R$layout.layout_report);
        ReportDialog$special$$inlined$viewModels$default$1 reportDialog$special$$inlined$viewModels$default$1 = new ReportDialog$special$$inlined$viewModels$default$1(this);
        this.f69348c = FragmentViewModelLazyKt.a(this, Reflection.b(ReportViewModel.class), new ReportDialog$special$$inlined$viewModels$default$2(reportDialog$special$$inlined$viewModels$default$1), new ReportDialog$special$$inlined$viewModels$default$3(reportDialog$special$$inlined$viewModels$default$1, this));
    }

    private final void initLiveData() {
        t0().j().j(getViewLifecycleOwner(), new b(new d(this)));
    }

    private final List r0() {
        String[] strArr = {getString(R$string.report_0), getString(R$string.report_1), getString(R$string.report_2), getString(R$string.report_3), getString(R$string.report_4), getString(R$string.report_5), getString(R$string.report_6), getString(R$string.report_7), getString(R$string.report_8)};
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 9; i11++) {
            String str = strArr[i11];
            Intrinsics.g(str, "get(...)");
            arrayList.add(new c(str, false));
        }
        return arrayList;
    }

    private final void s0(Integer num) {
        List<Object> data;
        boolean z10;
        a aVar = this.f69349d;
        if (!(aVar == null || (data = aVar.getData()) == null)) {
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                c cVar = (c) next;
                if (num != null && i11 == num.intValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                cVar.c(z10);
                i11 = i12;
            }
        }
        a aVar2 = this.f69349d;
        if (aVar2 != null) {
            aVar2.notifyDataSetChanged();
        }
    }

    private final ReportViewModel t0() {
        return (ReportViewModel) this.f69348c.getValue();
    }

    private final String u0() {
        List<Object> data;
        a aVar = this.f69349d;
        if (aVar == null || (data = aVar.getData()) == null) {
            return null;
        }
        Iterator it = data.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.b()) {
                return cVar.a();
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final Unit v0(ReportDialog reportDialog, BaseDto baseDto) {
        uh.b.f35468a.d(R$string.reported);
        reportDialog.dismissAllowingStateLoss();
        com.transsion.share.share.a aVar = reportDialog.f69352g;
        if (aVar != null) {
            aVar.b(reportDialog.f69351f);
        }
        return Unit.f74408a;
    }

    private final void w0(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.report_list);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            a aVar = new a(r0());
            aVar.w1(new e(this));
            this.f69349d = aVar;
            recyclerView.setAdapter(aVar);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R$id.iv_close);
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new f(this));
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(R$id.btn_submit);
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(ReportDialog reportDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        reportDialog.s0(Integer.valueOf(i11));
    }

    /* access modifiers changed from: private */
    public static final void y0(ReportDialog reportDialog, View view) {
        reportDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void z0(ReportDialog reportDialog, View view) {
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_tips);
        } else if (!c.f52699a.a(view.getId(), 2000)) {
            String u02 = reportDialog.u0();
            if (u02 == null) {
                uh.b.f35468a.d(R$string.tip_blank);
            } else {
                reportDialog.t0().l(reportDialog.f69350e, reportDialog.f69351f, u02);
            }
        }
    }

    public final void A0(com.transsion.share.share.a aVar) {
        this.f69352g = aVar;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismiss();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext(), R$style.BottomDialogTheme);
        cVar.k().U0(3);
        cVar.k().T0(true);
        return cVar;
    }

    public void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.getAttributes().gravity = 80;
            window.getAttributes().height = -2;
            View findViewById = window.findViewById(com.google.android.material.R$id.design_bottom_sheet);
            if (findViewById != null) {
                findViewById.setBackgroundResource(17170445);
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("report_type");
        } else {
            str = null;
        }
        this.f69350e = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        }
        this.f69351f = str2;
        w0(view);
        initLiveData();
    }
}
