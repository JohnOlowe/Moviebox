package com.transsion.commercialization.task.wheel;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.ToastUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.task.treasure.b;
import com.transsion.commercialization.task.wheel.e;
import com.transsion.wrapperad.R$drawable;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kk.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;
import ok.c;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/transsion/commercialization/task/wheel/TreasureWheelDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "A0", "z0", "w0", "", "moduleName", "v0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoEntity;", "infoBean", "D0", "(Lcom/transsion/bean/lottery/LotteryUserActivityInfoEntity;)Lcom/transsion/commercialization/task/wheel/TreasureWheelDialog;", "c", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoEntity;", "lotteryUserActivityInfoBean", "Lkk/f;", "d", "Lkk/f;", "bind", "Lcom/transsion/commercialization/task/treasure/b;", "e", "Lkotlin/Lazy;", "x0", "()Lcom/transsion/commercialization/task/treasure/b;", "iTreasureApi", "", "f", "Z", "isDisplayed", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TreasureWheelDialog extends BaseDialog {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public LotteryUserActivityInfoEntity f53159c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public f f53160d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f53161e = LazyKt.b(new h());

    /* renamed from: f  reason: collision with root package name */
    private boolean f53162f;

    /* compiled from: source */
    public static final class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TreasureWheelDialog f53163a;

        a(TreasureWheelDialog treasureWheelDialog) {
            this.f53163a = treasureWheelDialog;
        }

        public void a() {
            e.a.c(this);
        }

        public void b(LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean) {
            e.a.e(this, lotteryUserActivityInfoPriceItemsBean);
        }

        public void c(LotteryDrawResultEntity.LotteryResultBean lotteryResultBean) {
            new TreasureWheelStateDialog().u0(lotteryResultBean).k0(com.blankj.utilcode.util.a.b(), "TreasureWheelStateDialog");
            this.f53163a.dismissAllowingStateLoss();
        }

        public void d() {
            e.a.d(this);
            this.f53163a.z0();
            this.f53163a.v0("spin_now");
        }

        public void e() {
            e.a.b(this);
        }

        public void f(String str) {
            Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
            e.a.a(this, str);
        }
    }

    public TreasureWheelDialog() {
        super(R$layout.dialog_treasure_wheel_layout);
    }

    private final void A0() {
        List<LotteryUserActivityInfoPriceItemsBean> list;
        String str;
        String str2;
        String str3;
        AppCompatImageView appCompatImageView;
        TextView textView;
        TextView textView2;
        LotteryUserActivityTitleBean title;
        LotteryUserActivityHighlightTextTitleBean secondTitle;
        String highlightText;
        LotteryUserActivityTitleBean title2;
        LotteryUserActivityHighlightTextTitleBean secondTitle2;
        TextView textView3;
        LotteryUserActivityTitleBean title3;
        LotteryUserActivityHighlightTextTitleBean firstTitle;
        LotteryUserActivityTitleBean title4;
        LotteryUserActivityHighlightTextTitleBean firstTitle2;
        LuckyWheelView luckyWheelView;
        LuckyWheelView luckyWheelView2;
        LuckyWheelView luckyWheelView3;
        LuckyWheelView luckyWheelView4;
        LuckyWheelView luckyWheelView5;
        LuckyWheelView luckyWheelView6;
        c cVar = c.f62876a;
        String classTag = getClassTag();
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity = this.f53159c;
        List<LotteryUserActivityInfoPriceItemsBean> list2 = null;
        if (lotteryUserActivityInfoEntity != null) {
            list = lotteryUserActivityInfoEntity.getPriceItems();
        } else {
            list = null;
        }
        cVar.a(classTag + " --> render() --> priceItems = " + list);
        f fVar = this.f53160d;
        if (!(fVar == null || (luckyWheelView6 = fVar.f62347c) == null)) {
            LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity2 = this.f53159c;
            if (lotteryUserActivityInfoEntity2 != null) {
                list2 = lotteryUserActivityInfoEntity2.getPriceItems();
            }
            luckyWheelView6.setWheelItems(list2);
        }
        f fVar2 = this.f53160d;
        if (!(fVar2 == null || (luckyWheelView5 = fVar2.f62347c) == null)) {
            luckyWheelView5.setCenterIndicator(R$drawable.treasure_wheel_center_indicator);
        }
        f fVar3 = this.f53160d;
        if (!(fVar3 == null || (luckyWheelView4 = fVar3.f62347c) == null)) {
            luckyWheelView4.setStartAngularSpeed(20.0f);
        }
        f fVar4 = this.f53160d;
        if (!(fVar4 == null || (luckyWheelView3 = fVar4.f62347c) == null)) {
            luckyWheelView3.setImageSizeRatio(0.45f);
        }
        f fVar5 = this.f53160d;
        if (!(fVar5 == null || (luckyWheelView2 = fVar5.f62347c) == null)) {
            luckyWheelView2.setImageRadiusRatio(0.65f);
        }
        f fVar6 = this.f53160d;
        if (!(fVar6 == null || (luckyWheelView = fVar6.f62347c) == null)) {
            luckyWheelView.setOnWheelStateListener(new a(this));
        }
        ui.c cVar2 = ui.c.f63752a;
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity3 = this.f53159c;
        String str4 = "";
        if (lotteryUserActivityInfoEntity3 == null || (title4 = lotteryUserActivityInfoEntity3.getTitle()) == null || (firstTitle2 = title4.getFirstTitle()) == null || (str = firstTitle2.getText()) == null) {
            str = str4;
        }
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity4 = this.f53159c;
        if (lotteryUserActivityInfoEntity4 == null || (title3 = lotteryUserActivityInfoEntity4.getTitle()) == null || (firstTitle = title3.getFirstTitle()) == null || (str2 = firstTitle.getHighlightText()) == null) {
            str2 = str4;
        }
        SpannableString a11 = cVar2.a(str, str2, Color.parseColor("#59D440"));
        f fVar7 = this.f53160d;
        if (!(fVar7 == null || (textView3 = fVar7.f62350f) == null)) {
            textView3.setText(a11);
        }
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity5 = this.f53159c;
        if (lotteryUserActivityInfoEntity5 == null || (title2 = lotteryUserActivityInfoEntity5.getTitle()) == null || (secondTitle2 = title2.getSecondTitle()) == null || (str3 = secondTitle2.getText()) == null) {
            str3 = str4;
        }
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity6 = this.f53159c;
        if (!(lotteryUserActivityInfoEntity6 == null || (title = lotteryUserActivityInfoEntity6.getTitle()) == null || (secondTitle = title.getSecondTitle()) == null || (highlightText = secondTitle.getHighlightText()) == null)) {
            str4 = highlightText;
        }
        SpannableString b11 = cVar2.b(str3, str4, Color.parseColor("#94DA02"), Color.parseColor("#FFFFFF"));
        f fVar8 = this.f53160d;
        if (!(fVar8 == null || (textView2 = fVar8.f62351g) == null)) {
            textView2.setText(b11);
        }
        f fVar9 = this.f53160d;
        if (!(fVar9 == null || (textView = fVar9.f62349e) == null)) {
            textView.setOnClickListener(new f(this));
        }
        f fVar10 = this.f53160d;
        if (fVar10 != null && (appCompatImageView = fVar10.f62346b) != null) {
            appCompatImageView.setOnClickListener(new g(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(TreasureWheelDialog treasureWheelDialog, View view) {
        LuckyWheelView luckyWheelView;
        if (!m.f34545a.e()) {
            ToastUtils.r(R$string.no_network);
            c cVar = c.f62876a;
            String classTag = treasureWheelDialog.getClassTag();
            cVar.a(classTag + " --> lotteryDraw() --> 无网络直接拒绝操作");
            return;
        }
        f fVar = treasureWheelDialog.f53160d;
        if (fVar != null && (luckyWheelView = fVar.f62347c) != null) {
            luckyWheelView.startIndicator();
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(TreasureWheelDialog treasureWheelDialog, View view) {
        treasureWheelDialog.v0("close");
        treasureWheelDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public final void v0(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "lucky_wheel");
            hashMap.put("module_name", str);
            i iVar = i.f61672a;
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            iVar.p(simpleName, hashMap);
        }
    }

    private final void w0() {
        if (!this.f53162f) {
            this.f53162f = true;
            HashMap hashMap = new HashMap();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                hashMap.put("dialog_name", "lucky_wheel");
                i iVar = i.f61672a;
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                iVar.r(simpleName, hashMap);
            }
        }
    }

    /* access modifiers changed from: private */
    public final b x0() {
        return (b) this.f53161e.getValue();
    }

    /* access modifiers changed from: private */
    public static final b y0() {
        return (b) zg.c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public final void z0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TreasureWheelDialog$lotteryDraw$1(this, (Continuation<? super TreasureWheelDialog$lotteryDraw$1>) null), 3, (Object) null);
    }

    public final TreasureWheelDialog D0(LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity) {
        this.f53159c = lotteryUserActivityInfoEntity;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BaseDialogStyle);
    }

    public void onResume() {
        super.onResume();
        w0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        this.f53160d = f.a(view);
        A0();
    }
}
