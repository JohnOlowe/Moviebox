package com.transsion.commercialization.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.HomePopupEntity;
import com.transsion.bean.HomePopupInfo;
import com.transsion.commercialization.R$layout;
import hj.i;
import java.util.HashMap;
import kk.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lk.f;
import lk.g;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J2\u0010\u001c\u001a\u00020\u00002#\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!R&\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/transsion/commercialization/dialog/TaskCommonDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "init", "v0", "", "isClose", "t0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isShow", "callback", "w0", "(Lkotlin/jvm/functions/Function1;)Lcom/transsion/commercialization/dialog/TaskCommonDialog;", "Lcom/transsion/bean/HomePopupEntity;", "homePopupEntity", "x0", "(Lcom/transsion/bean/HomePopupEntity;)Lcom/transsion/commercialization/dialog/TaskCommonDialog;", "c", "Lkotlin/jvm/functions/Function1;", "mCallback", "Lkk/c;", "d", "Lkk/c;", "bind", "e", "Lcom/transsion/bean/HomePopupEntity;", "mHomePopupEntity", "f", "a", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TaskCommonDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f52955f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Function1 f52956c;

    /* renamed from: d  reason: collision with root package name */
    private c f52957d;

    /* renamed from: e  reason: collision with root package name */
    private HomePopupEntity f52958e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TaskCommonDialog f52959a;

        b(TaskCommonDialog taskCommonDialog) {
            this.f52959a = taskCommonDialog;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            a.C0299a aVar = lg.a.f27369a;
            String classTag = this.f52959a.getClassTag();
            a.C0299a.f(aVar, "zxb_popup", classTag + " --> init() --> onResourceReady() --> 图片加载成功", false, 4, (Object) null);
            Function1 p02 = this.f52959a.f52956c;
            if (p02 != null) {
                Unit unit = (Unit) p02.invoke(Boolean.TRUE);
            }
            this.f52959a.v0();
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            Intrinsics.h(target, "target");
            this.f52959a.dismissAllowingStateLoss();
            return true;
        }
    }

    public TaskCommonDialog() {
        super(R$layout.dialog_common_task_layout);
    }

    private final void init() {
        c cVar;
        ShapeableImageView shapeableImageView;
        String str;
        HomePopupInfo popup;
        AppCompatImageView appCompatImageView;
        c cVar2 = this.f52957d;
        if (!(cVar2 == null || (appCompatImageView = cVar2.f62306d) == null)) {
            appCompatImageView.setOnClickListener(new f(this));
        }
        Context context = getContext();
        if (context != null && (cVar = this.f52957d) != null && (shapeableImageView = cVar.f62305c) != null) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = getClassTag();
            HomePopupEntity homePopupEntity = this.f52958e;
            a.C0299a.f(aVar, "zxb_popup", classTag + " --> init() --> mHomePopupEntity = " + homePopupEntity, false, 4, (Object) null);
            RequestManager with = Glide.with(context);
            HomePopupEntity homePopupEntity2 = this.f52958e;
            if (homePopupEntity2 == null || (popup = homePopupEntity2.getPopup()) == null) {
                str = null;
            } else {
                str = popup.getImg();
            }
            with.load(str).listener(new b(this)).into((ImageView) shapeableImageView);
            shapeableImageView.setOnClickListener(new g(this, context));
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(TaskCommonDialog taskCommonDialog, View view) {
        taskCommonDialog.t0(true);
        taskCommonDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void s0(TaskCommonDialog taskCommonDialog, Context context, View view) {
        String str;
        String str2;
        HomePopupInfo popup;
        String innerUrl;
        HomePopupInfo popup2;
        String innerUrl2;
        String str3;
        HomePopupInfo popup3;
        String innerUrl3;
        HomePopupInfo popup4;
        HomePopupInfo popup5;
        TaskCommonDialog taskCommonDialog2 = taskCommonDialog;
        com.transsion.ad.strategy.b bVar = com.transsion.ad.strategy.b.f51585a;
        HomePopupEntity homePopupEntity = taskCommonDialog2.f52958e;
        if (homePopupEntity == null || (popup5 = homePopupEntity.getPopup()) == null) {
            str = null;
        } else {
            str = popup5.getExternalUrl();
        }
        if (!bVar.g(str)) {
            HomePopupEntity homePopupEntity2 = taskCommonDialog2.f52958e;
            String str4 = "";
            if (homePopupEntity2 == null || (popup2 = homePopupEntity2.getPopup()) == null || (innerUrl2 = popup2.getInnerUrl()) == null || StringsKt.W(innerUrl2, "oneroom://com.community.oneroom?type=", false, 2, (Object) null)) {
                zj.b bVar2 = zj.b.f64392a;
                HomePopupEntity homePopupEntity3 = taskCommonDialog2.f52958e;
                if (homePopupEntity3 == null || (popup = homePopupEntity3.getPopup()) == null || (innerUrl = popup.getInnerUrl()) == null) {
                    str2 = str4;
                } else {
                    str2 = innerUrl;
                }
                zj.b.d(bVar2, context, str2, (zj.c) null, 4, (Object) null);
            } else {
                HomePopupEntity homePopupEntity4 = taskCommonDialog2.f52958e;
                if (homePopupEntity4 == null || (popup4 = homePopupEntity4.getPopup()) == null || (str3 = popup4.getExternalUrl()) == null) {
                    str3 = str4;
                }
                HomePopupEntity homePopupEntity5 = taskCommonDialog2.f52958e;
                if (!(homePopupEntity5 == null || (popup3 = homePopupEntity5.getPopup()) == null || (innerUrl3 = popup3.getInnerUrl()) == null)) {
                    str4 = innerUrl3;
                }
                com.transsion.ad.strategy.b.b(bVar, str3, str4, (AdPlans) null, 4, (Object) null);
            }
        }
        u0(taskCommonDialog, false, 1, (Object) null);
        taskCommonDialog.dismissAllowingStateLoss();
    }

    private final void t0(boolean z10) {
        Long l11;
        Integer num;
        HomePopupInfo popup;
        HomePopupInfo popup2;
        HomePopupInfo popup3;
        HashMap hashMap = new HashMap();
        HomePopupEntity homePopupEntity = this.f52958e;
        String str = null;
        if (homePopupEntity == null || (popup3 = homePopupEntity.getPopup()) == null) {
            l11 = null;
        } else {
            l11 = Long.valueOf(popup3.getId());
        }
        hashMap.put("dialog_id", String.valueOf(l11));
        HomePopupEntity homePopupEntity2 = this.f52958e;
        if (homePopupEntity2 == null || (popup2 = homePopupEntity2.getPopup()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(popup2.getType());
        }
        hashMap.put("dialog_type", String.valueOf(num));
        HomePopupEntity homePopupEntity3 = this.f52958e;
        if (!(homePopupEntity3 == null || (popup = homePopupEntity3.getPopup()) == null)) {
            str = popup.getName();
        }
        hashMap.put("dialog_name", String.valueOf(str));
        if (z10) {
            hashMap.put("dialog_close", "close");
        }
        i.f61672a.p("task_common_dialog", hashMap);
    }

    static /* synthetic */ void u0(TaskCommonDialog taskCommonDialog, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        taskCommonDialog.t0(z10);
    }

    /* access modifiers changed from: private */
    public final void v0() {
        Long l11;
        Integer num;
        HomePopupInfo popup;
        HomePopupInfo popup2;
        HomePopupInfo popup3;
        HashMap hashMap = new HashMap();
        HomePopupEntity homePopupEntity = this.f52958e;
        String str = null;
        if (homePopupEntity == null || (popup3 = homePopupEntity.getPopup()) == null) {
            l11 = null;
        } else {
            l11 = Long.valueOf(popup3.getId());
        }
        hashMap.put("dialog_id", String.valueOf(l11));
        HomePopupEntity homePopupEntity2 = this.f52958e;
        if (homePopupEntity2 == null || (popup2 = homePopupEntity2.getPopup()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(popup2.getType());
        }
        hashMap.put("dialog_type", String.valueOf(num));
        HomePopupEntity homePopupEntity3 = this.f52958e;
        if (!(homePopupEntity3 == null || (popup = homePopupEntity3.getPopup()) == null)) {
            str = popup.getName();
        }
        hashMap.put("dialog_name", String.valueOf(str));
        i.f61672a.D("task_common_dialog", hashMap);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        a.C0299a aVar = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.f(aVar, "zxb_popup", classTag + " --> onCreate() --> 观看广告弹窗", false, 4, (Object) null);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Function1 function1 = this.f52956c;
        if (function1 != null) {
            Unit unit = (Unit) function1.invoke(Boolean.FALSE);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(false);
        }
        this.f52957d = c.a(view);
        init();
    }

    public final TaskCommonDialog w0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f52956c = function1;
        return this;
    }

    public final TaskCommonDialog x0(HomePopupEntity homePopupEntity) {
        this.f52958e = homePopupEntity;
        return this;
    }
}
