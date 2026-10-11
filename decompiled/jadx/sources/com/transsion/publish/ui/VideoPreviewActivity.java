package com.transsion.publish.ui;

import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.h;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$string;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.bean.PreviewVideoBean;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import hp.g;
import java.io.Serializable;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u0019\u0010!\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0014¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020\u0005H\u0014¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00106¨\u0006>"}, d2 = {"Lcom/transsion/publish/ui/VideoPreviewActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/g;", "<init>", "()V", "", "initView", "initData", "o0", "", "status", "E0", "(Z)V", "Lcom/transsion/publish/api/VsMediaInfo;", "vsMediaInfo", "C0", "(Lcom/transsion/publish/api/VsMediaInfo;)V", "", "path", "w0", "(Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "D0", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "F0", "G0", "select", "n0", "q0", "r0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "p0", "()Lhp/g;", "onDestroy", "onResume", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "onStop", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Lcom/transsion/publish/api/VsMediaInfo;", "", "b", "Ljava/lang/Integer;", "sourceType", "c", "I", "maxSize", "d", "Z", "isBack", "e", "maxLimit", "f", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class VideoPreviewActivity extends BaseActivity<g> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f59439f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private VsMediaInfo f59440a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f59441b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f59442c = 1048576000;

    /* renamed from: d  reason: collision with root package name */
    private boolean f59443d;

    /* renamed from: e  reason: collision with root package name */
    private int f59444e = 1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, VsMediaInfo vsMediaInfo, int i11) {
            Intrinsics.h(context, "context");
            Intrinsics.h(vsMediaInfo, "data");
            Intent intent = new Intent(context, VideoPreviewActivity.class);
            intent.setFlags(ASTNode.DEOP);
            intent.putExtra("data", vsMediaInfo);
            intent.putExtra("sourceType", i11);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final boolean A0(VideoPreviewActivity videoPreviewActivity, MediaPlayer mediaPlayer, int i11, int i12) {
        if (i11 == 3) {
            ImageView imageView = ((g) videoPreviewActivity.getMViewBinding()).f61935h;
            Intrinsics.g(imageView, "coverIV");
            c.g(imageView);
        }
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
        ((g) videoPreviewActivity.getMViewBinding()).f61944q.setBackgroundColor(h.a(R$color.transparent));
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(VideoPreviewActivity videoPreviewActivity, View view) {
        Intrinsics.h(view, "it");
        PreviewMediaConfirmEvent previewMediaConfirmEvent = new PreviewMediaConfirmEvent(1);
        String name = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, previewMediaConfirmEvent, 0);
        videoPreviewActivity.finish();
        return Unit.f74408a;
    }

    private final void C0(VsMediaInfo vsMediaInfo) {
        try {
            String videoPath = vsMediaInfo.getVideoPath();
            w0(videoPath);
            ((g) getMViewBinding()).f61944q.setVideoPath(videoPath);
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message != null) {
                a.C0299a.g(lg.a.f27369a, message, false, 2, (Object) null);
            }
        }
    }

    private final Bitmap D0(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        ImageView imageView = ((g) getMViewBinding()).f61935h;
        Intrinsics.g(imageView, "coverIV");
        if (height <= 0 || width <= 0 || width > imageView.getWidth() || height > imageView.getHeight()) {
            return bitmap;
        }
        return kg.a.d(bitmap, imageView.getWidth(), imageView.getHeight(), false);
    }

    private final void E0(boolean z10) {
        if (z10) {
            ((g) getMViewBinding()).f61942o.setText("1");
            ((g) getMViewBinding()).f61942o.setBackgroundResource(R$drawable.bg_linear_r16);
        } else {
            ((g) getMViewBinding()).f61942o.setBackgroundResource(R$drawable.ic_select_number_bro);
        }
        n0(z10);
    }

    private final void F0() {
        ((g) getMViewBinding()).f61944q.pause();
        ImageView imageView = ((g) getMViewBinding()).f61938k;
        Intrinsics.g(imageView, "playIV");
        c.k(imageView);
    }

    private final void G0() {
        ((g) getMViewBinding()).f61944q.start();
        ImageView imageView = ((g) getMViewBinding()).f61938k;
        Intrinsics.g(imageView, "playIV");
        c.g(imageView);
    }

    private final void initData() {
        this.f59441b = Integer.valueOf(getIntent().getIntExtra("sourceType", 2));
        if (getIntent().hasExtra("data")) {
            ProgressBar progressBar = ((g) getMViewBinding()).f61933f;
            Intrinsics.g(progressBar, "clipLoading");
            c.k(progressBar);
            Serializable serializableExtra = getIntent().getSerializableExtra("data");
            Intrinsics.f(serializableExtra, "null cannot be cast to non-null type com.transsion.publish.api.VsMediaInfo");
            VsMediaInfo vsMediaInfo = (VsMediaInfo) serializableExtra;
            this.f59440a = vsMediaInfo;
            Intrinsics.e(vsMediaInfo);
            C0(vsMediaInfo);
        }
        Integer num = this.f59441b;
        if (num != null && num.intValue() == 1) {
            ((g) getMViewBinding()).f61937j.setVisibility(8);
            ((g) getMViewBinding()).f61936i.setVisibility(0);
            FrameLayout frameLayout = ((g) getMViewBinding()).f61936i;
            Intrinsics.g(frameLayout, "flClear");
            c.c(frameLayout, 0, new k1(this), 1, (Object) null);
        } else if (num != null && num.intValue() == 2) {
            ((g) getMViewBinding()).f61936i.setVisibility(8);
            ((g) getMViewBinding()).f61937j.setVisibility(0);
            VsMediaInfo vsMediaInfo2 = this.f59440a;
            if (vsMediaInfo2 != null) {
                E0(vsMediaInfo2.getEnableSelect());
            }
            Group group = ((g) getMViewBinding()).f61929b;
            Intrinsics.g(group, "bottomGroup");
            c.k(group);
            LinearLayout linearLayout = ((g) getMViewBinding()).f61937j;
            Intrinsics.g(linearLayout, "llSelect");
            c.c(linearLayout, 0, new l1(this), 1, (Object) null);
        }
        ProgressBar progressBar2 = ((g) getMViewBinding()).f61933f;
        Intrinsics.g(progressBar2, "clipLoading");
        c.g(progressBar2);
        ((g) getMViewBinding()).f61944q.setOnClickListener(new m1(this));
        ((g) getMViewBinding()).f61939l.setOnClickListener(new n1(this));
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    private final void initView() {
        ((g) getMViewBinding()).f61931d.setOnClickListener(new p1(this));
        ((g) getMViewBinding()).f61944q.setOnPreparedListener(new q1(this));
        TextView textView = ((g) getMViewBinding()).f61934g;
        Intrinsics.g(textView, "confirmTV");
        c.c(textView, 0, new r1(this), 1, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n0(boolean r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            g4.a r2 = r6.getMViewBinding()
            hp.g r2 = (hp.g) r2
            android.widget.TextView r2 = r2.f61940m
            java.lang.String r3 = "selectNumTV"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            if (r7 <= 0) goto L_0x0013
            r3 = r0
            goto L_0x0014
        L_0x0013:
            r3 = r1
        L_0x0014:
            if (r3 == 0) goto L_0x0018
            r3 = r1
            goto L_0x001a
        L_0x0018:
            r3 = 8
        L_0x001a:
            r2.setVisibility(r3)
            g4.a r2 = r6.getMViewBinding()
            hp.g r2 = (hp.g) r2
            android.widget.TextView r2 = r2.f61940m
            int r3 = com.transsion.publish.R$string.video_select_num_tips
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            int r4 = r6.f59444e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r1] = r7
            r5[r0] = r4
            java.lang.String r7 = r6.getString(r3, r5)
            r2.setText(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.VideoPreviewActivity.n0(boolean):void");
    }

    private final void o0() {
        if (((g) getMViewBinding()).f61944q.isPlaying()) {
            F0();
        } else {
            G0();
        }
    }

    private final void q0() {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        if (getSupportActionBar() != null) {
            androidx.appcompat.app.a supportActionBar = getSupportActionBar();
            Intrinsics.e(supportActionBar);
            supportActionBar.l();
        }
        if (getActionBar() != null) {
            ActionBar actionBar = getActionBar();
            Intrinsics.e(actionBar);
            actionBar.hide();
        }
    }

    private final void r0() {
        View decorView = getWindow().getDecorView();
        Intrinsics.g(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(4102);
    }

    /* access modifiers changed from: private */
    public static final void s0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.o0();
    }

    /* access modifiers changed from: private */
    public static final Unit t0(VideoPreviewActivity videoPreviewActivity, View view) {
        Intrinsics.h(view, "it");
        fp.a aVar = new fp.a();
        aVar.o(1);
        aVar.n(2);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        videoPreviewActivity.finish();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u0(VideoPreviewActivity videoPreviewActivity, View view) {
        Intrinsics.h(view, "it");
        VsMediaInfo vsMediaInfo = videoPreviewActivity.f59440a;
        if (vsMediaInfo != null) {
            if (vsMediaInfo.getVideoSize() > ((long) videoPreviewActivity.f59442c)) {
                uh.b.f35468a.e(Utils.a().getResources().getString(R$string.add_media_max_size_tips, new Object[]{50}));
                return Unit.f74408a;
            }
            vsMediaInfo.setEnableSelect(!vsMediaInfo.getEnableSelect());
            PreviewVideoBean previewVideoBean = new PreviewVideoBean();
            previewVideoBean.setFrom(videoPreviewActivity.f59441b);
            previewVideoBean.setSelect(vsMediaInfo);
            if (vsMediaInfo.getEnableSelect()) {
                previewVideoBean.setOperator(1);
            } else {
                previewVideoBean.setOperator(3);
            }
            String name = PreviewVideoBean.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, previewVideoBean, 0);
            videoPreviewActivity.E0(vsMediaInfo.getEnableSelect());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void v0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.o0();
    }

    private final void w0(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        ((g) getMViewBinding()).getRoot().post(new o1(this, mediaMetadataRetriever.getFrameAtTime(0, 2)));
    }

    /* access modifiers changed from: private */
    public static final void x0(VideoPreviewActivity videoPreviewActivity, Bitmap bitmap) {
        ((g) videoPreviewActivity.getMViewBinding()).f61935h.setImageBitmap(videoPreviewActivity.D0(bitmap));
    }

    /* access modifiers changed from: private */
    public static final void y0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void z0(VideoPreviewActivity videoPreviewActivity, MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.setOnInfoListener(new s1(videoPreviewActivity));
        }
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

    public b newLogViewConfig() {
        return new b("video_preview", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        q0();
        r0();
        super.onCreate(bundle);
        initView();
        initData();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ProgressBar progressBar = ((g) getMViewBinding()).f61933f;
        Intrinsics.g(progressBar, "clipLoading");
        c.g(progressBar);
    }

    public void onResume() {
        super.onResume();
        if (this.f59443d) {
            this.f59443d = false;
            VsMediaInfo vsMediaInfo = this.f59440a;
            Intrinsics.e(vsMediaInfo);
            C0(vsMediaInfo);
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.f59443d = true;
        F0();
    }

    /* renamed from: p0 */
    public g getViewBinding() {
        g c11 = g.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
