package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.DubsInfo;
import com.transsion.shorttv_pugc.ui.adapter.h;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import ht.c;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import ms.t;
import xt.a;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002XD¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0005\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R.\u00101\u001a\u001c\u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00020+8VX\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/dialog/ShortTvLanguageSelectDialog;", "Lcom/transsion/shorttv_pugc/base/dialog/BaseViewBindingDialog;", "Lms/t;", "<init>", "()V", "", "initView", "m0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "c", "Ljava/lang/String;", "TAG", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "d", "Lkotlin/Lazy;", "getShortTvViewModel", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "shortTvViewModel", "Lxt/a;", "e", "getShortTvSubViewModel", "()Lxt/a;", "shortTvSubViewModel", "Lcom/transsion/shorttv_pugc/ui/adapter/h;", "f", "Lcom/transsion/shorttv_pugc/ui/adapter/h;", "selectAdapter", "Lkotlin/Function1;", "Lcom/transsion/shorttv_pugc/bean/DubsInfo;", "g", "Lkotlin/jvm/functions/Function1;", "callback", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "i0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvLanguageSelectDialog extends BaseViewBindingDialog<t> {

    /* renamed from: c  reason: collision with root package name */
    private final String f66317c = "ShortTvLanguageSelectDialog";

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f66318d = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1(this), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f66319e = FragmentViewModelLazyKt.a(this, Reflection.b(a.class), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$3(this), new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: f  reason: collision with root package name */
    private h f66320f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f66321g;

    private final void initView() {
        RecyclerView recyclerView;
        AppCompatImageView appCompatImageView;
        t tVar = (t) j0();
        if (!(tVar == null || (appCompatImageView = tVar.f75930b) == null)) {
            appCompatImageView.setOnClickListener(new e(this));
        }
        h hVar = new h();
        hVar.w1(new f(this));
        this.f66320f = hVar;
        t tVar2 = (t) j0();
        if (tVar2 != null && (recyclerView = tVar2.f75932d) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f66320f);
        }
    }

    /* access modifiers changed from: private */
    public static final void n0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void o0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DubsInfo dubsInfo;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f73788a.a(view.getId(), 1000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof DubsInfo) {
                dubsInfo = (DubsInfo) item;
            } else {
                dubsInfo = null;
            }
            if (dubsInfo == null) {
                a.C0299a.f(lg.a.f27369a, "ShortTvLan", "item为空？", false, 4, (Object) null);
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            } else if (dubsInfo.isSelected()) {
                a.C0299a.f(lg.a.f27369a, "ShortTvLan", "已选中 直接关闭弹窗", false, 4, (Object) null);
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            } else {
                a.C0299a aVar = lg.a.f27369a;
                String lanName = dubsInfo.getLanName();
                a.C0299a.f(aVar, "ShortTvLan", "选中 :" + lanName, false, 4, (Object) null);
                Function1 function1 = shortTvLanguageSelectDialog.f66321g;
                if (function1 != null) {
                    function1.invoke(dubsInfo);
                }
                shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            }
        }
    }

    public Function3 i0() {
        return ShortTvLanguageSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.ShortTvBottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.ShortTvBottomDialogAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView();
        m0();
    }

    private final void m0() {
    }
}
