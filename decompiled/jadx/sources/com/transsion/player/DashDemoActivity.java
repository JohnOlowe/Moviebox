package com.transsion.player;

import android.os.Bundle;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import ao.a;
import ao.c;
import ao.e;
import co.h;
import co.m;
import com.cloud.tmc.miniapp.prepare.steps.PrepareException;
import com.google.common.collect.r4;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.b;
import mo.d;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010+\u001a\u00020&8\u0006XD¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/player/DashDemoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lmo/c;", "tracks", "onTracksChange", "(Lmo/c;)V", "", "width", "height", "onVideoSizeChanged", "(II)V", "Landroid/view/TextureView;", "a", "Landroid/view/TextureView;", "textureView", "Lco/h;", "b", "Lco/h;", "getPalyer", "()Lco/h;", "setPalyer", "(Lco/h;)V", "palyer", "", "c", "F", "speed", "d", "I", "trackIndex", "", "e", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "LibPlayer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DashDemoActivity extends AppCompatActivity implements f {

    /* renamed from: a  reason: collision with root package name */
    private TextureView f56811a;

    /* renamed from: b  reason: collision with root package name */
    private h f56812b;

    /* renamed from: c  reason: collision with root package name */
    private float f56813c;

    /* renamed from: d  reason: collision with root package name */
    private int f56814d;

    /* renamed from: e  reason: collision with root package name */
    private final String f56815e = "DashActivity";

    /* access modifiers changed from: private */
    public static final void V(DashDemoActivity dashDemoActivity, TextView textView, View view) {
        Object obj;
        h hVar = dashDemoActivity.f56812b;
        if (hVar != null) {
            Iterator it = hVar.getCurrentTracks().a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((d) obj).e() == 2) {
                    break;
                }
            }
            d dVar = (d) obj;
            if (dVar != null) {
                int d11 = dVar.d();
                int i11 = dashDemoActivity.f56814d + 1;
                dashDemoActivity.f56814d = i11;
                int i12 = i11 % d11;
                hVar.changeTrackSelection(dVar, i12);
                b bVar = dVar.b()[i12];
                String b11 = bVar.b();
                int e11 = bVar.e();
                int f11 = bVar.f();
                int c11 = bVar.c();
                textView.setText("codecs:" + b11 + " peakBitrate:" + e11 + "  " + f11 + "*" + c11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W(DashDemoActivity dashDemoActivity, View view) {
        h hVar = dashDemoActivity.f56812b;
        if (hVar != null) {
            long currentPosition = hVar.getCurrentPosition();
            h hVar2 = dashDemoActivity.f56812b;
            if (hVar2 != null) {
                hVar2.seekTo(currentPosition + ((long) 10000));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X(DashDemoActivity dashDemoActivity, View view) {
        float f11 = dashDemoActivity.f56813c + 0.25f;
        dashDemoActivity.f56813c = f11;
        String str = dashDemoActivity.f56815e;
        Log.e(str, "speed:" + f11);
        h hVar = dashDemoActivity.f56812b;
        if (hVar != null) {
            hVar.setSpeed(dashDemoActivity.f56813c);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_dash);
        this.f56811a = (TextureView) findViewById(R$id.f56819tv);
        String str = getFilesDir().getAbsolutePath() + "/test265/1.mpd";
        h hVar = new h(this, (m) null, false, 6, (DefaultConstructorMarker) null);
        TextureView textureView = this.f56811a;
        if (textureView == null) {
            Intrinsics.z("textureView");
            textureView = null;
        }
        hVar.setTextureView(textureView);
        hVar.addPlayerListener(this);
        hVar.O(new e(PrepareException.ERROR_DOWNLOAD_PACKAGE_URL_EMPTY, str, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
        hVar.prepare();
        hVar.play();
        this.f56812b = hVar;
        TextView textView = (TextView) findViewById(R$id.tv_index);
        textView.setOnClickListener(new a(this, textView));
        findViewById(R$id.tv_seek).setOnClickListener(new ao.b(this));
        findViewById(R$id.tv_speed).setOnClickListener(new c(this));
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        f.a.q(this, playError, eVar);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        Intrinsics.h(cVar, "tracks");
        Log.e(this.f56815e, "onTracksChanged  tracks:" + cVar);
        r4 it = cVar.a().iterator();
        Intrinsics.g(it, "iterator(...)");
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int e11 = dVar.e();
            boolean a11 = dVar.a();
            for (b bVar : dVar.b()) {
                String str = this.f56815e;
                Log.e(str, "onTracksChanged  trackInGroupIsSupported:" + a11 + " \ntrackFormat:" + bVar + " \n");
            }
            Log.e(this.f56815e, "onTracksChanged  trackType:" + e11 + " \ntrackInGroupIsSupported:" + a11 + " \n");
        }
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        Log.e(this.f56815e, "onVideoSizeChanged  width:" + i11 + " height:" + i12);
        if (i11 > 0 || i12 > 0) {
            TextureView textureView = this.f56811a;
            TextureView textureView2 = null;
            if (textureView == null) {
                Intrinsics.z("textureView");
                textureView = null;
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) textureView.getLayoutParams();
            if (bVar != null) {
                bVar.width = 720;
            }
            if (bVar != null) {
                bVar.height = (i12 * 720) / i11;
            }
            TextureView textureView3 = this.f56811a;
            if (textureView3 == null) {
                Intrinsics.z("textureView");
            } else {
                textureView2 = textureView3;
            }
            textureView2.setLayoutParams(bVar);
        }
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }
}
