package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.adapter.b0;
import com.transsion.publish.adapter.x;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.f;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0004J)\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010?¨\u0006H"}, d2 = {"Lcom/transsion/publish/ui/SelectMusicActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/f;", "<init>", "()V", "", "C0", "initView", "B0", "z0", "showLoading", "v0", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "u0", "()Lhp/f;", "onPause", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/transsion/publish/adapter/b0;", "b", "Lcom/transsion/publish/adapter/b0;", "musicAdapter", "Ljp/a;", "c", "Ljp/a;", "selectMusicManager", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "noContentView", "e", "lockView", "Landroid/widget/ProgressBar;", "f", "Landroid/widget/ProgressBar;", "selectVideoLoading", "Lmp/d;", "g", "Lmp/d;", "mediaPlayerHelper", "", "h", "Ljava/lang/String;", "MUSIC_PERMISSIONS", "Lio/reactivex/rxjava3/disposables/c;", "i", "Lio/reactivex/rxjava3/disposables/c;", "disposable", "j", "playPath", "k", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SelectMusicActivity extends BaseActivity<f> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f59413k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f59414a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public b0 f59415b;

    /* renamed from: c  reason: collision with root package name */
    private jp.a f59416c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f59417d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f59418e;

    /* renamed from: f  reason: collision with root package name */
    private ProgressBar f59419f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public mp.d f59420g;

    /* renamed from: h  reason: collision with root package name */
    private final String f59421h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f59422i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f59423j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, SelectMusicActivity.class);
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectMusicActivity f59424a;

        b(SelectMusicActivity selectMusicActivity) {
            this.f59424a = selectMusicActivity;
        }

        /* access modifiers changed from: private */
        public static final void c(SelectMusicActivity selectMusicActivity, AudioEntity audioEntity, MediaPlayer mediaPlayer) {
            int i11;
            List h11;
            b0 l02 = selectMusicActivity.f59415b;
            if (l02 == null || (h11 = l02.h()) == null) {
                i11 = -1;
            } else {
                int i12 = 0;
                i11 = -1;
                for (Object next : h11) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    if (Intrinsics.c(audioEntity, (AudioEntity) next)) {
                        i11 = i12;
                    }
                    i12 = i13;
                }
            }
            if (i11 != -1) {
                audioEntity.setPlay(false);
                b0 l03 = selectMusicActivity.f59415b;
                if (l03 != null) {
                    l03.notifyItemChanged(i11);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x004b, code lost:
            r1 = r6.f59424a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(com.transsion.publish.api.AudioEntity r7) {
            /*
                r6 = this;
                java.lang.String r0 = "info"
                kotlin.jvm.internal.Intrinsics.h(r7, r0)
                com.transsion.publish.ui.SelectMusicActivity r0 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                mp.d r0 = r0.f59420g     // Catch:{ Exception -> 0x0018 }
                if (r0 != 0) goto L_0x001a
                com.transsion.publish.ui.SelectMusicActivity r0 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                mp.d r1 = new mp.d     // Catch:{ Exception -> 0x0018 }
                r1.<init>()     // Catch:{ Exception -> 0x0018 }
                r0.f59420g = r1     // Catch:{ Exception -> 0x0018 }
                goto L_0x001a
            L_0x0018:
                r7 = move-exception
                goto L_0x0072
            L_0x001a:
                com.transsion.publish.ui.SelectMusicActivity r0 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                java.lang.String r0 = r0.f59423j     // Catch:{ Exception -> 0x0018 }
                java.lang.String r1 = r7.getLocalPath()     // Catch:{ Exception -> 0x0018 }
                boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)     // Catch:{ Exception -> 0x0018 }
                if (r0 == 0) goto L_0x0045
                com.transsion.publish.ui.SelectMusicActivity r0 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                mp.d r0 = r0.f59420g     // Catch:{ Exception -> 0x0018 }
                if (r0 == 0) goto L_0x0045
                boolean r0 = r0.b()     // Catch:{ Exception -> 0x0018 }
                r1 = 1
                if (r0 != r1) goto L_0x0045
                com.transsion.publish.ui.SelectMusicActivity r7 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                mp.d r7 = r7.f59420g     // Catch:{ Exception -> 0x0018 }
                if (r7 == 0) goto L_0x0044
                r7.c()     // Catch:{ Exception -> 0x0018 }
            L_0x0044:
                return
            L_0x0045:
                java.lang.String r0 = r7.getLocalPath()     // Catch:{ Exception -> 0x0018 }
                if (r0 == 0) goto L_0x0068
                com.transsion.publish.ui.SelectMusicActivity r1 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                androidx.recyclerview.widget.RecyclerView r2 = r1.f59414a     // Catch:{ Exception -> 0x0018 }
                if (r2 == 0) goto L_0x0068
                android.content.Context r2 = r2.getContext()     // Catch:{ Exception -> 0x0018 }
                if (r2 == 0) goto L_0x0068
                mp.d r3 = r1.f59420g     // Catch:{ Exception -> 0x0018 }
                if (r3 == 0) goto L_0x0068
                com.transsion.publish.ui.d1 r4 = new com.transsion.publish.ui.d1     // Catch:{ Exception -> 0x0018 }
                r4.<init>(r1, r7)     // Catch:{ Exception -> 0x0018 }
                r1 = 0
                r3.d(r2, r0, r1, r4)     // Catch:{ Exception -> 0x0018 }
            L_0x0068:
                com.transsion.publish.ui.SelectMusicActivity r0 = r6.f59424a     // Catch:{ Exception -> 0x0018 }
                java.lang.String r7 = r7.getLocalPath()     // Catch:{ Exception -> 0x0018 }
                r0.f59423j = r7     // Catch:{ Exception -> 0x0018 }
                goto L_0x0082
            L_0x0072:
                java.lang.String r2 = r7.getMessage()
                if (r2 == 0) goto L_0x0082
                lg.a$a r0 = lg.a.f27369a
                r4 = 4
                r5 = 0
                java.lang.String r1 = "audioTAG"
                r3 = 0
                lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            L_0x0082:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.SelectMusicActivity.b.a(com.transsion.publish.api.AudioEntity):void");
        }
    }

    /* compiled from: source */
    public static final class c implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectMusicActivity f59425a;

        c(SelectMusicActivity selectMusicActivity) {
            this.f59425a = selectMusicActivity;
        }

        /* renamed from: a */
        public void onNext(List list) {
            Intrinsics.h(list, "t");
            if (list.isEmpty() || (list.size() == 1 && TextUtils.isEmpty(((AudioEntity) list.get(0)).getLocalPath()))) {
                LinearLayout m02 = this.f59425a.f59417d;
                if (m02 != null) {
                    m02.setVisibility(0);
                }
            } else {
                b0 l02 = this.f59425a.f59415b;
                if (l02 != null) {
                    l02.addData(list);
                }
            }
            this.f59425a.v0();
        }

        public void onComplete() {
            io.reactivex.rxjava3.disposables.c i02 = this.f59425a.f59422i;
            if (i02 != null) {
                i02.dispose();
            }
        }

        public void onError(Throwable th2) {
            Intrinsics.h(th2, "e");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SelectVideoManager", "onError e:" + th2, false, 4, (Object) null);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            this.f59425a.f59422i = cVar;
        }
    }

    /* compiled from: source */
    public static final class d implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectMusicActivity f59426a;

        d(SelectMusicActivity selectMusicActivity) {
            this.f59426a = selectMusicActivity;
        }

        public void onDenied() {
            LinearLayout j02 = this.f59426a.f59418e;
            if (j02 != null) {
                j02.setVisibility(0);
            }
        }

        public void onGranted() {
            LinearLayout j02 = this.f59426a.f59418e;
            if (j02 != null) {
                j02.setVisibility(8);
            }
            this.f59426a.z0();
        }
    }

    public SelectMusicActivity() {
        String str;
        if (Build.VERSION.SDK_INT < 33) {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            str = "android.permission.READ_MEDIA_AUDIO";
        }
        this.f59421h = str;
    }

    /* access modifiers changed from: private */
    public static final void A0(SelectMusicActivity selectMusicActivity, k kVar) {
        Intrinsics.h(kVar, "emitter");
        a.C0299a.f(lg.a.f27369a, "SelectMusicManager", "loadLocalMusic success", false, 4, (Object) null);
        jp.a aVar = selectMusicActivity.f59416c;
        if (aVar != null) {
            aVar.a(kVar);
        }
        if (!kVar.isDisposed()) {
            kVar.onComplete();
        }
    }

    private final void B0() {
        AudioEntity audioEntity;
        b0 b0Var = this.f59415b;
        if (b0Var != null) {
            audioEntity = b0Var.i();
        } else {
            audioEntity = null;
        }
        if (audioEntity == null) {
            finish();
            return;
        }
        fp.a aVar = new fp.a();
        aVar.o(2);
        aVar.n(1);
        aVar.k(audioEntity);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        finish();
    }

    private final void C0() {
        if (!PermissionUtils.s(this.f59421h)) {
            PermissionUtils.x(this.f59421h).m(new d(this)).y();
        } else {
            z0();
        }
    }

    private final void initView() {
        CustomHeader customHeader = (CustomHeader) findViewById(R$id.sv_title_bar);
        customHeader.setOnBackClick(new z0(this));
        customHeader.setOnEditClick(new a1(this));
        this.f59419f = (ProgressBar) findViewById(R$id.select_video_loading);
        this.f59417d = (LinearLayout) findViewById(R$id.sv_no_content_view);
        this.f59418e = (LinearLayout) findViewById(R$id.sv_lock_view);
        TextView textView = (TextView) findViewById(R$id.sv_tv_grant);
        if (textView != null) {
            textView.setOnClickListener(new b1());
        }
        this.f59414a = (RecyclerView) findViewById(R$id.select_video_recycler);
        this.f59415b = new b0();
        RecyclerView recyclerView = this.f59414a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        RecyclerView recyclerView2 = this.f59414a;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f59415b);
        }
        int b11 = (y.b() - (a0.a(3.0f) * 5)) / 6;
        RecyclerView recyclerView3 = this.f59414a;
        if (recyclerView3 != null) {
            recyclerView3.setPadding(0, 0, 0, b11);
        }
        b0 b0Var = this.f59415b;
        if (b0Var != null) {
            b0Var.p(new b(this));
        }
    }

    private final void showLoading() {
        ProgressBar progressBar = this.f59419f;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public final void v0() {
        ProgressBar progressBar = this.f59419f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(SelectMusicActivity selectMusicActivity, View view) {
        selectMusicActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void x0(SelectMusicActivity selectMusicActivity, View view) {
        selectMusicActivity.B0();
    }

    /* access modifiers changed from: private */
    public static final void y0(View view) {
        PermissionUtils.v();
    }

    /* access modifiers changed from: private */
    public final void z0() {
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        showLoading();
        this.f59416c = new jp.a(this);
        j.g(new c1(this)).b(12).v(io.reactivex.rxjava3.android.schedulers.b.c()).E(qz.a.c()).subscribe(new c(this));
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
        return new hj.b("select_music", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        C0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.c cVar = this.f59422i;
        if (cVar != null) {
            cVar.dispose();
        }
        mp.d dVar = this.f59420g;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        mp.d dVar = this.f59420g;
        if (dVar != null) {
            dVar.c();
        }
        b0 b0Var = this.f59415b;
        if (b0Var != null) {
            b0Var.o();
        }
    }

    /* renamed from: u0 */
    public f getViewBinding() {
        f c11 = f.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
