package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.core.view.WindowCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import py.h;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00122\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\\\u0010 \u001a\u00020\u00062M\u0010\u001f\u001aI\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R_\u0010,\u001aK\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R(\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c02018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadMoreDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "r0", "(Landroid/view/View;)V", "initAdapter", "Landroid/view/Window;", "window", "p0", "(Landroid/view/Window;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "position", "", "content", "type", "call", "t0", "(Lkotlin/jvm/functions/Function3;)V", "Lpy/h;", "c", "Lpy/h;", "viewBinding", "Lcom/transsnet/downloader/dialog/l;", "d", "Lcom/transsnet/downloader/dialog/l;", "dialogAdapter", "e", "Lkotlin/jvm/functions/Function3;", "contentCallback", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "cancelCallback", "", "Lkotlin/Pair;", "g", "Ljava/util/List;", "contents", "h", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadMoreDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f70744h = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private h f70745c;

    /* renamed from: d  reason: collision with root package name */
    private l f70746d;

    /* renamed from: e  reason: collision with root package name */
    private Function3 f70747e;

    /* renamed from: f  reason: collision with root package name */
    private Function0 f70748f;

    /* renamed from: g  reason: collision with root package name */
    private List f70749g = new ArrayList();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadMoreDialog a(List list) {
            Intrinsics.h(list, "contents");
            DownloadMoreDialog downloadMoreDialog = new DownloadMoreDialog();
            downloadMoreDialog.setArguments(d.b(TuplesKt.a("contents", list)));
            return downloadMoreDialog;
        }

        private a() {
        }
    }

    public DownloadMoreDialog() {
        super(R$layout.dialog_download_more);
    }

    private final void initAdapter() {
        RecyclerView recyclerView;
        Iterable<Pair> iterable = this.f70749g;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (Pair first : iterable) {
            arrayList.add((String) first.getFirst());
        }
        l lVar = new l(CollectionsKt.U0(arrayList));
        lVar.w1(new j(this));
        this.f70746d = lVar;
        h hVar = this.f70745c;
        if (hVar != null && (recyclerView = hVar.f76455b) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f70746d);
        }
    }

    private final void p0(Window window) {
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(201326592);
        window.setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(DownloadMoreDialog downloadMoreDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        downloadMoreDialog.dismissAllowingStateLoss();
        Function3 function3 = downloadMoreDialog.f70747e;
        if (function3 != null) {
            Integer valueOf = Integer.valueOf(i11);
            Object item = baseQuickAdapter.getItem(i11);
            Intrinsics.f(item, "null cannot be cast to non-null type kotlin.String");
            function3.invoke(valueOf, (String) item, ((Pair) downloadMoreDialog.f70749g.get(i11)).getSecond());
        }
    }

    private final void r0(View view) {
        AppCompatTextView appCompatTextView;
        h a11 = h.a(view);
        this.f70745c = a11;
        if (a11 != null && (appCompatTextView = a11.f76456c) != null) {
            appCompatTextView.setOnClickListener(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(DownloadMoreDialog downloadMoreDialog, View view) {
        downloadMoreDialog.dismissAllowingStateLoss();
        Function0 function0 = downloadMoreDialog.f70748f;
        if (function0 != null) {
            function0.invoke();
        }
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
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            p0(window2);
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        List list = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("contents");
        } else {
            serializable = null;
        }
        if (TypeIntrinsics.l(serializable)) {
            list = (List) serializable;
        }
        if (list != null) {
            this.f70749g.clear();
            this.f70749g.addAll(list);
        }
        r0(view);
        initAdapter();
    }

    public final void t0(Function3 function3) {
        Intrinsics.h(function3, "call");
        this.f70747e = function3;
    }
}
