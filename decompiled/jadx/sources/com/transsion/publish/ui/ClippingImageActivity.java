package com.transsion.publish.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.view.clip.ClipImageView;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import mp.e;
import mp.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010+R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010<\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u0002038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u00105¨\u0006D"}, d2 = {"Lcom/transsion/publish/ui/ClippingImageActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/a;", "", "<init>", "()V", "", "initView", "initData", "Lcom/transsion/publish/view/clip/ClipImageView;", "clipImageView", "Ljava/io/File;", "n0", "(Lcom/transsion/publish/view/clip/ClipImageView;)Ljava/io/File;", "u0", "(Lcom/transsion/publish/view/clip/ClipImageView;)V", "imageView", "", "uri", "r0", "(Lcom/transsion/publish/view/clip/ClipImageView;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "s0", "(Landroid/content/Context;)V", "path", "t0", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "o0", "()Lhp/a;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "CROP_CACHE", "Lio/reactivex/rxjava3/disposables/c;", "b", "Lio/reactivex/rxjava3/disposables/c;", "disposable", "c", "TAG", "", "d", "I", "width", "e", "height", "f", "cropWidth", "g", "cropHeight", "", "h", "J", "cropSize", "i", "source", "j", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ClippingImageActivity extends BaseActivity<hp.a> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f59349j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f59350a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f59351b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f59352c = "ClipHandler";

    /* renamed from: d  reason: collision with root package name */
    private int f59353d;

    /* renamed from: e  reason: collision with root package name */
    private int f59354e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f59355f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f59356g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public long f59357h;

    /* renamed from: i  reason: collision with root package name */
    private int f59358i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Activity activity, String str, int i11, androidx.activity.result.b bVar, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                bVar = null;
            }
            aVar.a(activity, str, i11, bVar);
        }

        public final void a(Activity activity, String str, int i11, androidx.activity.result.b bVar) {
            Intrinsics.h(activity, "context");
            Intrinsics.h(str, "uri");
            Intent intent = new Intent(activity, ClippingImageActivity.class);
            intent.putExtra("uri", str);
            intent.putExtra(EventConstants.KEY_SOURCE, i11);
            if (bVar != null) {
                bVar.a(intent);
            } else {
                activity.startActivityForResult(intent, 10002);
            }
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClippingImageActivity f59359a;

        b(ClippingImageActivity clippingImageActivity) {
            this.f59359a = clippingImageActivity;
        }

        /* renamed from: a */
        public void onNext(File file) {
            Intrinsics.h(file, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
            a.C0299a aVar = lg.a.f27369a;
            String l02 = this.f59359a.f59352c;
            String absolutePath = file.getAbsolutePath();
            a.C0299a.f(aVar, l02, "onNext e:" + absolutePath, false, 4, (Object) null);
            Intent intent = new Intent();
            PhotoEntity photoEntity = new PhotoEntity();
            photoEntity.setWidth(this.f59359a.f59355f);
            photoEntity.setHeight(this.f59359a.f59356g);
            photoEntity.setLocalPath(file.getAbsolutePath());
            photoEntity.setImageSize(this.f59359a.f59357h);
            intent.putExtra("clip_result", photoEntity);
            this.f59359a.setResult(10003, intent);
            this.f59359a.finish();
        }

        public void onComplete() {
            ProgressBar progressBar = ((hp.a) this.f59359a.getMViewBinding()).f61888d;
            Intrinsics.g(progressBar, "clipLoading");
            jg.c.g(progressBar);
            c k02 = this.f59359a.f59351b;
            if (k02 != null) {
                k02.dispose();
            }
        }

        public void onError(Throwable th2) {
            Intrinsics.h(th2, "e");
            ProgressBar progressBar = ((hp.a) this.f59359a.getMViewBinding()).f61888d;
            Intrinsics.g(progressBar, "clipLoading");
            jg.c.g(progressBar);
            a.C0299a aVar = lg.a.f27369a;
            String l02 = this.f59359a.f59352c;
            a.C0299a.f(aVar, l02, "onError e:" + th2, false, 4, (Object) null);
        }

        public void onSubscribe(c cVar) {
            Intrinsics.h(cVar, "d");
            this.f59359a.f59351b = cVar;
        }
    }

    private final void initData() {
        this.f59358i = getIntent().getIntExtra(EventConstants.KEY_SOURCE, 0);
        String stringExtra = getIntent().getStringExtra("uri");
        ((hp.a) getMViewBinding()).f61889e.setStart(0);
        if (stringExtra != null) {
            ClipImageView clipImageView = ((hp.a) getMViewBinding()).f61890f;
            Intrinsics.g(clipImageView, "srcPic");
            r0(clipImageView, stringExtra);
        }
        ((hp.a) getMViewBinding()).f61886b.setOnClickListener(new a(this));
        ((hp.a) getMViewBinding()).f61891g.setOnClickListener(new b(this));
        int i11 = this.f59358i;
        if (i11 == 0 || 5 == i11) {
            this.f59353d = y.b() - 2;
            this.f59354e = g.f62793a.a(this, 202.0f);
            ((hp.a) getMViewBinding()).f61889e.setSizeNeedChange(false);
            ((hp.a) getMViewBinding()).f61889e.setStartWH(this.f59353d, this.f59354e);
            ((hp.a) getMViewBinding()).f61889e.setSizeNeedChange(false);
            ((hp.a) getMViewBinding()).f61890f.setCropWH(this.f59353d, this.f59354e);
        } else {
            ((hp.a) getMViewBinding()).f61889e.setStart(1);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    private final void initView() {
        s0(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x008d A[SYNTHETIC, Splitter:B:20:0x008d] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009c A[Catch:{ IOException -> 0x0098 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a5 A[Catch:{ IOException -> 0x0098 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b1 A[Catch:{ IOException -> 0x0098 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ba A[Catch:{ IOException -> 0x0098 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e0 A[SYNTHETIC, Splitter:B:46:0x00e0] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f3 A[SYNTHETIC, Splitter:B:56:0x00f3] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.io.File n0(com.transsion.publish.view.clip.ClipImageView r11) {
        /*
            r10 = this;
            r11 = 0
            int r0 = r10.f59358i     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            if (r0 == 0) goto L_0x001d
            r1 = 5
            if (r1 != r0) goto L_0x0009
            goto L_0x001d
        L_0x0009:
            g4.a r0 = r10.getMViewBinding()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            hp.a r0 = (hp.a) r0     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            com.transsion.publish.view.clip.ClipImageView r0 = r0.f61890f     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            android.graphics.Bitmap r0 = r0.clip()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            goto L_0x003a
        L_0x0016:
            r0 = move-exception
            goto L_0x00f1
        L_0x0019:
            r0 = move-exception
            r1 = r11
            goto L_0x00db
        L_0x001d:
            g4.a r0 = r10.getMViewBinding()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            hp.a r0 = (hp.a) r0     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            com.transsion.publish.view.clip.ClipView r0 = r0.f61889e     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            android.graphics.Rect r0 = r0.rect()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r1 = "rect(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            g4.a r1 = r10.getMViewBinding()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            hp.a r1 = (hp.a) r1     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            com.transsion.publish.view.clip.ClipImageView r1 = r1.f61890f     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            android.graphics.Bitmap r0 = r1.clip(r0)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
        L_0x003a:
            java.io.File r1 = new java.io.File     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r2 = r10.f59350a     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r1.<init>(r2)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r4.<init>()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r4.append(r2)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r2 = "temp_crop.png"
            r4.append(r2)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r2 = r4.toString()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            boolean r3 = r1.exists()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            if (r3 != 0) goto L_0x0081
            boolean r3 = r1.mkdirs()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            if (r3 != 0) goto L_0x0081
            lg.a$a r4 = lg.a.f27369a     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r5 = r10.f59352c     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r3 = r1.getAbsolutePath()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r6.<init>()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r7 = "cropImage, mkdirs failed, file is "
            r6.append(r7)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r6.append(r3)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.lang.String r6 = r6.toString()     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
        L_0x0081:
            java.io.File r3 = new java.io.File     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r3.<init>(r1, r2)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            r1.<init>(r3)     // Catch:{ IOException -> 0x0019, all -> 0x0016 }
            if (r0 == 0) goto L_0x009a
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ IOException -> 0x0098 }
            r4 = 100
            r0.compress(r2, r4, r1)     // Catch:{ IOException -> 0x0098 }
            goto L_0x009a
        L_0x0095:
            r0 = move-exception
            r11 = r1
            goto L_0x00f1
        L_0x0098:
            r0 = move-exception
            goto L_0x00db
        L_0x009a:
            if (r0 == 0) goto L_0x00a5
            int r2 = r0.getWidth()     // Catch:{ IOException -> 0x0098 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ IOException -> 0x0098 }
            goto L_0x00a6
        L_0x00a5:
            r2 = r11
        L_0x00a6:
            kotlin.jvm.internal.Intrinsics.e(r2)     // Catch:{ IOException -> 0x0098 }
            int r2 = r2.intValue()     // Catch:{ IOException -> 0x0098 }
            r10.f59355f = r2     // Catch:{ IOException -> 0x0098 }
            if (r0 == 0) goto L_0x00ba
            int r0 = r0.getHeight()     // Catch:{ IOException -> 0x0098 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ IOException -> 0x0098 }
            goto L_0x00bb
        L_0x00ba:
            r0 = r11
        L_0x00bb:
            kotlin.jvm.internal.Intrinsics.e(r0)     // Catch:{ IOException -> 0x0098 }
            int r0 = r0.intValue()     // Catch:{ IOException -> 0x0098 }
            r10.f59356g = r0     // Catch:{ IOException -> 0x0098 }
            int r2 = r10.f59355f     // Catch:{ IOException -> 0x0098 }
            int r2 = r2 * r0
            long r4 = (long) r2     // Catch:{ IOException -> 0x0098 }
            r10.f59357h = r4     // Catch:{ IOException -> 0x0098 }
            r1.flush()     // Catch:{ IOException -> 0x00ce }
            goto L_0x00d2
        L_0x00ce:
            r11 = move-exception
            r11.printStackTrace()
        L_0x00d2:
            r1.close()     // Catch:{ IOException -> 0x00d6 }
            goto L_0x00da
        L_0x00d6:
            r11 = move-exception
            r11.printStackTrace()
        L_0x00da:
            return r3
        L_0x00db:
            r0.printStackTrace()     // Catch:{ all -> 0x0095 }
            if (r1 == 0) goto L_0x00f0
            r1.flush()     // Catch:{ IOException -> 0x00e4 }
            goto L_0x00e8
        L_0x00e4:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00e8:
            r1.close()     // Catch:{ IOException -> 0x00ec }
            goto L_0x00f0
        L_0x00ec:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00f0:
            return r11
        L_0x00f1:
            if (r11 == 0) goto L_0x0103
            r11.flush()     // Catch:{ IOException -> 0x00f7 }
            goto L_0x00fb
        L_0x00f7:
            r1 = move-exception
            r1.printStackTrace()
        L_0x00fb:
            r11.close()     // Catch:{ IOException -> 0x00ff }
            goto L_0x0103
        L_0x00ff:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0103:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.ClippingImageActivity.n0(com.transsion.publish.view.clip.ClipImageView):java.io.File");
    }

    /* access modifiers changed from: private */
    public static final void p0(ClippingImageActivity clippingImageActivity, View view) {
        clippingImageActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void q0(ClippingImageActivity clippingImageActivity, View view) {
        ProgressBar progressBar = ((hp.a) clippingImageActivity.getMViewBinding()).f61888d;
        Intrinsics.g(progressBar, "clipLoading");
        jg.c.k(progressBar);
        ClipImageView clipImageView = ((hp.a) clippingImageActivity.getMViewBinding()).f61890f;
        Intrinsics.g(clipImageView, "srcPic");
        clippingImageActivity.u0(clipImageView);
    }

    private final void r0(ClipImageView clipImageView, String str) {
        Glide.with((View) clipImageView).load(Uri.fromFile(new File(str))).into((ImageView) clipImageView);
    }

    private final void s0(Context context) {
        String str;
        String str2 = this.f59350a;
        if (str2 == null || (str2 != null && StringsKt.W(str2, "/data/user/", false, 2, (Object) null))) {
            File a11 = e.a(context);
            if (a11 != null) {
                str = a11.getAbsolutePath() + "/crop/";
            } else {
                str = context.getCacheDir().getAbsolutePath() + "/crop/";
            }
            this.f59350a = str;
        }
        t0(this.f59350a);
    }

    private final void t0(String str) {
        if (str != null) {
            n.b(str);
        }
    }

    private final void u0(ClipImageView clipImageView) {
        j.g(new c(this, clipImageView)).v(io.reactivex.rxjava3.android.schedulers.b.c()).E(qz.a.c()).subscribe(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void v0(ClippingImageActivity clippingImageActivity, ClipImageView clipImageView, k kVar) {
        Intrinsics.h(kVar, "emitter");
        a.C0299a.f(lg.a.f27369a, clippingImageActivity.f59352c, "start....", false, 4, (Object) null);
        File n02 = clippingImageActivity.n0(clipImageView);
        if (!kVar.isDisposed() && n02 != null) {
            kVar.onNext(n02);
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

    public hj.b newLogViewConfig() {
        return new hj.b("clipping_image", false, 2, (DefaultConstructorMarker) null);
    }

    /* renamed from: o0 */
    public hp.a getViewBinding() {
        hp.a c11 = hp.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
    }
}
