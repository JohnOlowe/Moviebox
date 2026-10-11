package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.utils.share.config.ShareConstant;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.e0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.n;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.e;
import f.g;
import f.j;
import hp.d;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.o;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.y0;
import lg.a;
import mp.g;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J/\u0010\u001f\u001a\u00020\u00052\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010(J\u0019\u0010-\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0005H\u0014¢\u0006\u0004\b1\u0010\u0004J)\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u00108\u0002XD¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u001e\u0010f\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u001e\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010eR\u0016\u0010m\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/transsion/publish/ui/SelectImageActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/d;", "<init>", "()V", "", "initData", "Q0", "", "Landroid/net/Uri;", "data", "N0", "(Ljava/util/List;)V", "O0", "initView", "M0", "", "uri", "", "source", "P0", "(Ljava/lang/String;I)V", "D0", "Landroid/content/Intent;", "A0", "(Landroid/content/Intent;)V", "K0", "", "Lcom/transsion/publish/api/PhotoEntity;", "photos", "selectList", "y0", "(Ljava/util/List;Ljava/util/List;)V", "showLoading", "C0", "size", "z0", "(I)V", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "B0", "()Lhp/d;", "onDestroy", "requestCode", "resultCode", "onActivityResult", "(IILandroid/content/Intent;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "tag", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "videoRecycler", "Lcom/transsion/publish/adapter/e0;", "c", "Lcom/transsion/publish/adapter/e0;", "videoAdapter", "Ljp/b;", "d", "Ljp/b;", "selectPhotoManager", "Landroid/widget/LinearLayout;", "e", "Landroid/widget/LinearLayout;", "noContentView", "f", "lockView", "Landroid/widget/ProgressBar;", "g", "Landroid/widget/ProgressBar;", "selectVideoLoading", "h", "Ljava/util/List;", "selectImages", "Lio/reactivex/rxjava3/disposables/c;", "i", "Lio/reactivex/rxjava3/disposables/c;", "disposable", "", "j", "J", "showDuration", "k", "I", "keyType", "l", "maxLimit", "Landroidx/activity/result/b;", "Landroidx/activity/result/e;", "m", "Landroidx/activity/result/b;", "imageSelectLauncher", "n", "singleSelectLauncher", "o", "clipLauncher", "p", "Z", "underOS33", "q", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SelectImageActivity extends BaseActivity<d> {

    /* renamed from: q  reason: collision with root package name */
    public static final a f59382q = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f59383a = "ImageSelect";

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f59384b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public e0 f59385c;

    /* renamed from: d  reason: collision with root package name */
    private jp.b f59386d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f59387e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f59388f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ProgressBar f59389g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public List f59390h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f59391i;

    /* renamed from: j  reason: collision with root package name */
    private long f59392j;

    /* renamed from: k  reason: collision with root package name */
    private int f59393k;

    /* renamed from: l  reason: collision with root package name */
    private int f59394l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.activity.result.b f59395m;

    /* renamed from: n  reason: collision with root package name */
    private androidx.activity.result.b f59396n;

    /* renamed from: o  reason: collision with root package name */
    private androidx.activity.result.b f59397o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f59398p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, int i11, int i12, List list) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, SelectImageActivity.class);
            intent.setFlags(ASTNode.DEOP);
            intent.putExtra("key_type", i11);
            if (list != null) {
                intent.putExtra("key_list", (Serializable) list);
            }
            intent.putExtra("key_limited", i12);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectImageActivity f59399a;

        b(SelectImageActivity selectImageActivity) {
            this.f59399a = selectImageActivity;
        }

        /* renamed from: a */
        public void onNext(List list) {
            List list2;
            Intrinsics.h(list, "t");
            if (list.isEmpty() || (list.size() == 1 && TextUtils.isEmpty(((PhotoEntity) list.get(0)).getLocalPath()))) {
                LinearLayout r02 = this.f59399a.f59387e;
                if (r02 != null) {
                    r02.setVisibility(0);
                }
            } else {
                SelectImageActivity selectImageActivity = this.f59399a;
                List s02 = selectImageActivity.f59390h;
                if (s02 != null) {
                    list2 = CollectionsKt.U0(s02);
                } else {
                    list2 = null;
                }
                selectImageActivity.y0(list, list2);
                e0 u02 = this.f59399a.f59385c;
                if (u02 != null) {
                    u02.addData(list);
                }
            }
            this.f59399a.C0();
        }

        public void onComplete() {
            io.reactivex.rxjava3.disposables.c p02 = this.f59399a.f59391i;
            if (p02 != null) {
                p02.dispose();
            }
        }

        public void onError(Throwable th2) {
            Intrinsics.h(th2, "e");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SelectVideoManager", "onError e:" + th2, false, 4, (Object) null);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            this.f59399a.f59391i = cVar;
        }
    }

    /* compiled from: source */
    public static final class c implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectImageActivity f59400a;

        c(SelectImageActivity selectImageActivity) {
            this.f59400a = selectImageActivity;
        }

        public void onDenied() {
            LinearLayout q02 = this.f59400a.f59388f;
            if (q02 != null) {
                q02.setVisibility(0);
            }
            ProgressBar t02 = this.f59400a.f59389g;
            if (t02 != null) {
                jg.c.g(t02);
            }
        }

        public void onGranted() {
            LinearLayout q02 = this.f59400a.f59388f;
            if (q02 != null) {
                q02.setVisibility(8);
            }
            this.f59400a.K0();
        }
    }

    public SelectImageActivity() {
        boolean z10 = true;
        this.f59394l = 1;
        this.f59398p = Build.VERSION.SDK_INT >= 33 ? false : z10;
    }

    private final void A0(Intent intent) {
        Serializable serializable;
        Bundle extras;
        Bundle extras2;
        if (intent == null || (extras2 = intent.getExtras()) == null || extras2.containsKey("clip_result")) {
            if (intent == null || (extras = intent.getExtras()) == null) {
                serializable = null;
            } else {
                serializable = extras.getSerializable("clip_result");
            }
            if (serializable == null) {
                a.C0299a.f(lg.a.f27369a, "clip_result", "null...", false, 4, (Object) null);
                finish();
                return;
            }
            if (serializable instanceof PhotoEntity) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "clip_result", "result:" + serializable, false, 4, (Object) null);
                int i11 = this.f59393k;
                if (i11 == 0 || i11 == 5) {
                    fp.a aVar2 = new fp.a();
                    aVar2.o(5);
                    aVar2.n(1);
                    aVar2.l((PhotoEntity) serializable);
                    String name = fp.a.class.getName();
                    Intrinsics.g(name, "getName(...)");
                    ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar2, 0);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("clip_result", ((PhotoEntity) serializable).getLocalPath());
                    setResult(-1, intent2);
                }
            }
            finish();
            return;
        }
        finish();
    }

    /* access modifiers changed from: private */
    public final void C0() {
        ProgressBar progressBar = this.f59389g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ProgressBar progressBar2 = this.f59389g;
        if (progressBar2 != null) {
            jg.c.g(progressBar2);
        }
    }

    private final void D0() {
        if (this.f59397o == null) {
            this.f59397o = registerForActivityResult(new j(), new n0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(SelectImageActivity selectImageActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "result");
        selectImageActivity.A0(activityResult.getData());
    }

    /* access modifiers changed from: private */
    public static final Unit F0(SelectImageActivity selectImageActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        Intrinsics.h(previewMediaConfirmEvent, "it");
        selectImageActivity.M0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G0(SelectImageActivity selectImageActivity, BigImageBean bigImageBean) {
        Intrinsics.h(bigImageBean, "it");
        Integer from = bigImageBean.getFrom();
        List list = null;
        if (from != null && from.intValue() == 3) {
            Integer operator = bigImageBean.getOperator();
            if (operator != null && operator.intValue() == 2) {
                e0 e0Var = selectImageActivity.f59385c;
                if (e0Var != null) {
                    e0Var.n();
                }
                e0 e0Var2 = selectImageActivity.f59385c;
                if (e0Var2 != null) {
                    e0Var2.x();
                }
                e0 e0Var3 = selectImageActivity.f59385c;
                if (e0Var3 != null) {
                    e0Var3.notifyDataSetChanged();
                }
                return Unit.f74408a;
            }
            e0 e0Var4 = selectImageActivity.f59385c;
            if (e0Var4 != null) {
                e0Var4.n();
            }
            e0 e0Var5 = selectImageActivity.f59385c;
            if (e0Var5 != null) {
                e0Var5.x();
            }
            e0 e0Var6 = selectImageActivity.f59385c;
            if (e0Var6 != null) {
                list = e0Var6.q();
            }
            selectImageActivity.y0(list, bigImageBean.getSelect());
            e0 e0Var7 = selectImageActivity.f59385c;
            if (e0Var7 != null) {
                e0Var7.notifyDataSetChanged();
            }
            return Unit.f74408a;
        }
        Integer from2 = bigImageBean.getFrom();
        if (from2 == null || from2.intValue() != 1) {
            return Unit.f74408a;
        }
        Integer operator2 = bigImageBean.getOperator();
        if (operator2 != null && operator2.intValue() == 1) {
            e0 e0Var8 = selectImageActivity.f59385c;
            if (e0Var8 != null) {
                e0Var8.n();
            }
            e0 e0Var9 = selectImageActivity.f59385c;
            if (e0Var9 != null) {
                e0Var9.x();
            }
            e0 e0Var10 = selectImageActivity.f59385c;
            if (e0Var10 != null) {
                list = e0Var10.q();
            }
            selectImageActivity.y0(list, bigImageBean.getSelect());
            e0 e0Var11 = selectImageActivity.f59385c;
            if (e0Var11 != null) {
                e0Var11.notifyDataSetChanged();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void H0(SelectImageActivity selectImageActivity, View view) {
        selectImageActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit I0(SelectImageActivity selectImageActivity, View view) {
        Intrinsics.h(view, "it");
        selectImageActivity.M0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void J0(View view) {
        PermissionUtils.v();
    }

    /* access modifiers changed from: private */
    public final void K0() {
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        showLoading();
        this.f59386d = new jp.b(this);
        io.reactivex.rxjava3.core.j.g(new m0(this)).b(12).v(io.reactivex.rxjava3.android.schedulers.b.c()).E(qz.a.c()).subscribe(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void L0(SelectImageActivity selectImageActivity, k kVar) {
        Intrinsics.h(kVar, "emitter");
        a.C0299a.f(lg.a.f27369a, "SelectVideoManager", "loadLocalVideo success", false, 4, (Object) null);
        jp.b bVar = selectImageActivity.f59386d;
        if (bVar != null) {
            bVar.a(kVar);
        }
        if (!kVar.isDisposed()) {
            kVar.onComplete();
        }
    }

    private final void M0() {
        List list;
        e0 e0Var = this.f59385c;
        if (e0Var != null) {
            list = e0Var.r();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            finish();
        } else if (this.f59393k == 0) {
            fp.a aVar = new fp.a();
            aVar.o(0);
            aVar.n(1);
            aVar.r(CollectionsKt.U0(collection));
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
            finish();
        } else {
            String localPath = ((PhotoEntity) list.get(0)).getLocalPath();
            if (localPath != null) {
                P0(localPath, this.f59393k);
            }
        }
    }

    private final void N0(List list) {
        fp.a aVar = new fp.a();
        aVar.o(Integer.valueOf(this.f59393k));
        aVar.n(1);
        aVar.r(new ArrayList());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            PhotoEntity photoEntity = new PhotoEntity();
            gp.a b11 = g.f62793a.b(this, uri);
            if (b11 != null) {
                photoEntity.setLocalPath(b11.c());
                photoEntity.setImageTitle(b11.e());
                photoEntity.setWidth(b11.f());
                photoEntity.setHeight(b11.b());
                photoEntity.setImageSize(b11.d());
            }
            List h11 = aVar.h();
            if (h11 != null) {
                h11.add(photoEntity);
            }
            try {
                Result.Companion companion = Result.Companion;
                getContentResolver().takePersistableUriPermission(uri, 1);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        finish();
    }

    private final void O0() {
        String str;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            str = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
        } else if (i11 >= 33) {
            str = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if (!PermissionUtils.s(str)) {
            PermissionUtils.x(str).m(new c(this)).y();
        } else {
            K0();
        }
    }

    private final void P0(String str, int i11) {
        ClippingImageActivity.f59349j.a(this, str, i11, this.f59397o);
    }

    private final void Q0() {
        int i11 = this.f59394l;
        if (i11 > 1) {
            androidx.activity.result.b registerForActivityResult = registerForActivityResult(new e(i11), new p0(this));
            this.f59395m = registerForActivityResult;
            if (registerForActivityResult != null) {
                registerForActivityResult.a(f.b(g.d.f17859a, 0, false, (g.b) null, 14, (Object) null));
                return;
            }
            return;
        }
        androidx.activity.result.b registerForActivityResult2 = registerForActivityResult(new f.b(), new q0(this));
        this.f59396n = registerForActivityResult2;
        if (registerForActivityResult2 != null) {
            registerForActivityResult2.a(ShareConstant.SHARE_TYPE_IMAGE);
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(SelectImageActivity selectImageActivity, List list) {
        Intrinsics.h(list, "data");
        a.C0299a aVar = lg.a.f27369a;
        String str = selectImageActivity.f59383a;
        int i11 = selectImageActivity.f59393k;
        a.C0299a.f(aVar, str, "imageSelect keyType:" + i11 + ", data：" + list, false, 4, (Object) null);
        selectImageActivity.N0(list);
    }

    /* access modifiers changed from: private */
    public static final void S0(SelectImageActivity selectImageActivity, Uri uri) {
        String c11;
        a.C0299a aVar = lg.a.f27369a;
        String str = selectImageActivity.f59383a;
        int i11 = selectImageActivity.f59393k;
        a.C0299a.f(aVar, str, "singleSelect keyType:" + i11 + ", uri：" + uri, false, 4, (Object) null);
        if (uri == null) {
            selectImageActivity.finish();
        } else if (selectImageActivity.f59393k == 0) {
            selectImageActivity.N0(CollectionsKt.e(uri));
        } else {
            gp.a b11 = mp.g.f62793a.b(selectImageActivity, uri);
            if (b11 != null && (c11 = b11.c()) != null) {
                selectImageActivity.P0(c11, selectImageActivity.f59393k);
            }
        }
    }

    private final void initData() {
        o0 o0Var = new o0(this);
        String name = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, o0Var);
    }

    private final void initView() {
        int i11;
        List list;
        List<PhotoEntity> list2 = this.f59390h;
        PhotoEntity photoEntity = null;
        if (list2 != null) {
            for (PhotoEntity photoEntity2 : list2) {
                if (photoEntity2.isAdd()) {
                    photoEntity = photoEntity2;
                }
            }
        }
        if (!(photoEntity == null || (list = this.f59390h) == null)) {
            list.remove(photoEntity);
        }
        ((CustomHeader) findViewById(R$id.sv_title_bar)).setOnBackClick(new i0(this));
        List list3 = this.f59390h;
        if (list3 != null) {
            i11 = list3.size();
        } else {
            i11 = 0;
        }
        z0(i11);
        TextView textView = ((d) getMViewBinding()).f61910b;
        Intrinsics.g(textView, "confirmTV");
        jg.c.c(textView, 0, new j0(this), 1, (Object) null);
        this.f59389g = (ProgressBar) findViewById(R$id.select_video_loading);
        this.f59387e = (LinearLayout) findViewById(R$id.sv_no_content_view);
        this.f59388f = (LinearLayout) findViewById(R$id.sv_lock_view);
        TextView textView2 = (TextView) findViewById(R$id.sv_tv_grant);
        if (textView2 != null) {
            textView2.setOnClickListener(new k0());
        }
        this.f59384b = (RecyclerView) findViewById(R$id.select_video_recycler);
        e0 e0Var = new e0(new SelectImageActivity$initView$5(this));
        this.f59385c = e0Var;
        e0Var.y(this.f59393k, this);
        e0 e0Var2 = this.f59385c;
        if (e0Var2 != null) {
            e0Var2.z(this.f59394l);
        }
        RecyclerView recyclerView = this.f59384b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new NpaGridLayoutManager((Context) this, 4, 1, false));
        }
        RecyclerView recyclerView2 = this.f59384b;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new mp.f(a0.a(2.0f)));
        }
        RecyclerView recyclerView3 = this.f59384b;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f59385c);
        }
        l0 l0Var = new l0(this);
        String name = BigImageBean.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, l0Var);
    }

    private final void showLoading() {
        ProgressBar progressBar = this.f59389g;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        ProgressBar progressBar2 = this.f59389g;
        if (progressBar2 != null) {
            jg.c.k(progressBar2);
        }
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x000e: MOVE  (r1v1 java.util.Collection) = (r8v0 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public final void y0(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            r0 = 1
            if (r9 == 0) goto L_0x000d
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != r0) goto L_0x000d
            goto L_0x0069
        L_0x000d:
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L_0x0069
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0019
            goto L_0x0069
        L_0x0019:
            if (r9 == 0) goto L_0x0069
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r1 = 0
        L_0x0022:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L_0x0069
            java.lang.Object r2 = r9.next()
            int r3 = r1 + 1
            if (r1 >= 0) goto L_0x0033
            kotlin.collections.CollectionsKt.u()
        L_0x0033:
            com.transsion.publish.api.PhotoEntity r2 = (com.transsion.publish.api.PhotoEntity) r2
            if (r8 == 0) goto L_0x0067
            r1 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x003e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0067
            java.lang.Object r4 = r1.next()
            com.transsion.publish.api.PhotoEntity r4 = (com.transsion.publish.api.PhotoEntity) r4
            if (r4 == 0) goto L_0x0051
            java.lang.String r5 = r4.getLocalPath()
            goto L_0x0052
        L_0x0051:
            r5 = 0
        L_0x0052:
            java.lang.String r6 = r2.getLocalPath()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r6)
            if (r5 == 0) goto L_0x003e
            r4.setEnableSelect(r0)
            com.transsion.publish.adapter.e0 r4 = r7.f59385c
            if (r4 == 0) goto L_0x003e
            r4.A(r2)
            goto L_0x003e
        L_0x0067:
            r1 = r3
            goto L_0x0022
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.SelectImageActivity.y0(java.util.List, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public final void z0(int i11) {
        boolean z10;
        int i12;
        TextView textView = ((d) getMViewBinding()).f61911c;
        Intrinsics.g(textView, "selectNumTV");
        if (i11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        textView.setVisibility(i12);
        ((d) getMViewBinding()).f61911c.setText(getString(R$string.image_select_num_tips, new Object[]{Integer.valueOf(i11), Integer.valueOf(this.f59394l)}));
    }

    /* renamed from: B0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("select_image", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        Uri uri;
        super.onActivityResult(i11, i12, intent);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f59383a;
        int i13 = this.f59393k;
        if (intent != null) {
            uri = intent.getData();
        } else {
            uri = null;
        }
        a.C0299a.f(aVar, str, "onActivityResult keyType:" + i13 + ", requestCodeP:" + i11 + ", data:" + uri, false, 4, (Object) null);
        if (i11 == 10002) {
            A0(intent);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f59392j = System.currentTimeMillis();
        this.f59394l = getIntent().getIntExtra("key_limited", 1);
        this.f59393k = getIntent().getIntExtra("key_type", 0);
        if (getIntent().hasExtra("key_list")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("key_list");
            Intrinsics.f(serializableExtra, "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.publish.api.PhotoEntity>");
            this.f59390h = TypeIntrinsics.c(serializableExtra);
        }
        if (this.f59398p) {
            initView();
            initData();
            O0();
        } else {
            Q0();
            View findViewById = findViewById(com.transsion.baseui.R$id.llRootView);
            Intrinsics.g(findViewById, "findViewById(...)");
            jg.c.h(findViewById);
        }
        D0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.c cVar = this.f59391i;
        if (cVar != null) {
            cVar.dispose();
        }
        n.f59343b.a().d();
    }
}
