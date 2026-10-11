package com.transsion.publish.ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$style;
import com.transsion.publish.view.operation.OperationBean;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import op.i;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/transsion/publish/ui/OpertaionVerticalDialogFragment;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "o0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "Lcom/transsion/publish/view/operation/OperationBean;", "c", "Ljava/util/List;", "list", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Lop/i;", "e", "Lop/i;", "adapter", "Lcom/transsion/publish/adapter/a;", "f", "Lcom/transsion/publish/adapter/a;", "listener", "g", "a", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class OpertaionVerticalDialogFragment extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f59375g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private List f59376c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private RecyclerView f59377d;

    /* renamed from: e  reason: collision with root package name */
    private i f59378e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public com.transsion.publish.adapter.a f59379f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements op.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OpertaionVerticalDialogFragment f59380a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f59381b;

        b(OpertaionVerticalDialogFragment opertaionVerticalDialogFragment, View view) {
            this.f59380a = opertaionVerticalDialogFragment;
            this.f59381b = view;
        }

        public void a(OperationBean operationBean, int i11) {
            com.transsion.publish.adapter.a n02;
            Intrinsics.h(operationBean, WebConstants.FIELD_ITEM);
            int type = operationBean.getType();
            if (type == 0) {
                com.transsion.publish.adapter.a n03 = this.f59380a.f59379f;
                if (n03 != null) {
                    Context context = this.f59381b.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    n03.startPhoto(context);
                }
            } else if (type == 1) {
                com.transsion.publish.adapter.a n04 = this.f59380a.f59379f;
                if (n04 != null) {
                    Context context2 = this.f59381b.getContext();
                    Intrinsics.g(context2, "getContext(...)");
                    n04.startVideo(context2);
                }
            } else if (type == 2) {
                com.transsion.publish.adapter.a n05 = this.f59380a.f59379f;
                if (n05 != null) {
                    Context context3 = this.f59381b.getContext();
                    Intrinsics.g(context3, "getContext(...)");
                    n05.startAudio(context3);
                }
            } else if (type == 3) {
                com.transsion.publish.adapter.a n06 = this.f59380a.f59379f;
                if (n06 != null) {
                    Context context4 = this.f59381b.getContext();
                    Intrinsics.g(context4, "getContext(...)");
                    n06.startWork(context4);
                }
            } else if (type == 4 && (n02 = this.f59380a.f59379f) != null) {
                Context context5 = this.f59381b.getContext();
                Intrinsics.g(context5, "getContext(...)");
                n02.startLink(context5);
            }
        }
    }

    public OpertaionVerticalDialogFragment() {
        super(R$layout.opertaion_vertical_layout);
    }

    private final void o0(View view) {
        this.f59377d = (RecyclerView) view.findViewById(R$id.f59198rv);
        i iVar = new i();
        this.f59378e = iVar;
        iVar.setData(this.f59376c);
        RecyclerView recyclerView = this.f59377d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
            recyclerView.setAdapter(this.f59378e);
        }
        i iVar2 = this.f59378e;
        if (iVar2 != null) {
            iVar2.l(new b(this, view));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogThemes);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        c cVar = new c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.bottom_dialog_animations);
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
            attributes.flags = 32;
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        o0(view);
    }
}
