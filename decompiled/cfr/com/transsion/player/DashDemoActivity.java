/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import ao.a;
import ao.e;
import co.h;
import com.transsion.player.R$id;
import com.transsion.player.R$layout;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import mo.b;
import mo.c;
import mo.d;

public final class DashDemoActivity
extends AppCompatActivity
implements f {
    private TextureView a;
    private h b;
    private float c;
    private int d;
    private final String e;

    public DashDemoActivity() {
        this.e = "DashActivity";
    }

    public static /* synthetic */ void R(DashDemoActivity dashDemoActivity, View view) {
        DashDemoActivity.W(dashDemoActivity, view);
    }

    public static /* synthetic */ void T(DashDemoActivity dashDemoActivity, View view) {
        DashDemoActivity.X(dashDemoActivity, view);
    }

    public static /* synthetic */ void U(DashDemoActivity dashDemoActivity, TextView textView, View view) {
        DashDemoActivity.V(dashDemoActivity, textView, view);
    }

    private static final void V(DashDemoActivity object, TextView textView, View object2) {
        object2 = ((DashDemoActivity)object).b;
        if (object2 != null) {
            int n8;
            Object object3;
            Object object4;
            int n9;
            block3: {
                Iterator iterator = ((h)object2).getCurrentTracks().a().iterator();
                while ((n9 = iterator.hasNext()) != 0) {
                    int n10;
                    object3 = object4 = iterator.next();
                    object3 = (d)object4;
                    n8 = ((d)object3).e();
                    if (n8 != (n10 = 2)) continue;
                    break block3;
                }
                n9 = 0;
                object4 = null;
            }
            object4 = (d)object4;
            if (object4 != null) {
                int n11 = ((d)object4).d();
                ((DashDemoActivity)object).d = n8 = ((DashDemoActivity)object).d + 1;
                ((h)object2).changeTrackSelection((d)object4, n8 %= n11);
                object = ((d)object4).b()[n8];
                object2 = ((b)object).b();
                n11 = ((b)object).e();
                n9 = ((b)object).f();
                int n12 = ((b)object).c();
                object3 = new StringBuilder();
                String string2 = "codecs:";
                ((StringBuilder)object3).append(string2);
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(" peakBitrate:");
                ((StringBuilder)object3).append(n11);
                ((StringBuilder)object3).append("  ");
                ((StringBuilder)object3).append(n9);
                object2 = "*";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(n12);
                object = ((StringBuilder)object3).toString();
                textView.setText((CharSequence)object);
            }
        }
    }

    private static final void W(DashDemoActivity object, View object2) {
        object2 = ((DashDemoActivity)object).b;
        if (object2 != null) {
            long l8 = ((h)object2).getCurrentPosition();
            object = ((DashDemoActivity)object).b;
            if (object != null) {
                int n8 = 10000;
                long l9 = n8;
                ((h)object).seekTo(l8 += l9);
            }
        }
    }

    private static final void X(DashDemoActivity dashDemoActivity, View object) {
        float f9 = dashDemoActivity.c;
        float f10 = 0.25f;
        dashDemoActivity.c = f9 += f10;
        String string2 = dashDemoActivity.e;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "speed:";
        stringBuilder.append(string3);
        stringBuilder.append(f9);
        object = stringBuilder.toString();
        Log.e(string2, (String)object);
        object = dashDemoActivity.b;
        if (object != null) {
            float f11 = dashDemoActivity.c;
            ((h)object).setSpeed(f11);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        f$a.e(this, e9);
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$layout.activity_dash;
        this.setContentView(n8);
        n8 = R$id.tv;
        this.a = object = (TextureView)this.findViewById(n8);
        object = ((Context)this).getFilesDir().getAbsolutePath();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("/test265/1.mpd");
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 6;
        object = new h(this, null, false, n9, null);
        object2 = this.a;
        if (object2 == null) {
            Intrinsics.z("textureView");
            object2 = null;
        }
        ((h)object).setTextureView((TextureView)object2);
        ((h)object).addPlayerListener(this);
        object2 = new e("11", string2, 0, null, null, 28, null);
        ((h)object).O((e)object2);
        ((h)object).prepare();
        ((h)object).play();
        this.b = object;
        n8 = R$id.tv_index;
        object = (TextView)this.findViewById(n8);
        object2 = new a(this, (TextView)object);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        n8 = R$id.tv_seek;
        object = this.findViewById(n8);
        object2 = new ao.b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        n8 = R$id.tv_speed;
        object = this.findViewById(n8);
        object2 = new ao.c(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c object) {
        boolean bl;
        Intrinsics.h(object, "tracks");
        Object object2 = this.e;
        CharSequence charSequence = new StringBuilder();
        String string2 = "onTracksChanged  tracks:";
        charSequence.append(string2);
        charSequence.append(object);
        charSequence = charSequence.toString();
        Log.e((String)object2, (String)charSequence);
        object = ((c)object).a().iterator();
        object2 = "iterator(...)";
        Intrinsics.g(object, (String)object2);
        while (bl = object.hasNext()) {
            String string3;
            object2 = (d)object.next();
            int n8 = object2.e();
            boolean bl2 = object2.a();
            object2 = object2.b();
            int n9 = ((b[])object2).length;
            int n10 = 0;
            String string4 = null;
            while (true) {
                string3 = " \n";
                if (n10 >= n9) break;
                b b9 = object2[n10];
                String string5 = this.e;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onTracksChanged  trackInGroupIsSupported:");
                stringBuilder.append(bl2);
                String string6 = " \ntrackFormat:";
                stringBuilder.append(string6);
                stringBuilder.append(b9);
                stringBuilder.append(string3);
                string3 = stringBuilder.toString();
                Log.e(string5, string3);
                ++n10;
            }
            object2 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            string4 = "onTracksChanged  trackType:";
            stringBuilder.append(string4);
            stringBuilder.append(n8);
            stringBuilder.append(" \ntrackInGroupIsSupported:");
            stringBuilder.append(bl2);
            stringBuilder.append(string3);
            charSequence = stringBuilder.toString();
            Log.e((String)object2, (String)charSequence);
        }
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        TextureView textureView;
        Object object = this.e;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("onVideoSizeChanged  width:");
        ((StringBuilder)object2).append(n8);
        String string2 = " height:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(n9);
        object2 = ((StringBuilder)object2).toString();
        Log.e((String)object, (String)object2);
        if (n8 <= 0 && n9 <= 0) {
            return;
        }
        object = this.a;
        object2 = null;
        string2 = "textureView";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = (ConstraintLayout$b)((View)object).getLayoutParams();
        int n10 = 720;
        if (object != null) {
            ((ViewGroup.MarginLayoutParams)object).width = n10;
        }
        if (object != null) {
            ((ViewGroup.MarginLayoutParams)object).height = n9 = n9 * n10 / n8;
        }
        if ((textureView = this.a) == null) {
            Intrinsics.z(string2);
        } else {
            object2 = textureView;
        }
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

