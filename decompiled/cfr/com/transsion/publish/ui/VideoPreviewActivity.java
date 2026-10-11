/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.appcompat.app.a;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.h;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$string;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.bean.PreviewVideoBean;
import com.transsion.publish.ui.VideoPreviewActivity$a;
import com.transsion.publish.ui.k1;
import com.transsion.publish.ui.l1;
import com.transsion.publish.ui.m1;
import com.transsion.publish.ui.n1;
import com.transsion.publish.ui.o1;
import com.transsion.publish.ui.p1;
import com.transsion.publish.ui.q1;
import com.transsion.publish.ui.r1;
import com.transsion.publish.ui.s1;
import com.transsion.publish.view.MatchParentVideoView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import hp.g;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import uh.b$a;

public class VideoPreviewActivity
extends BaseActivity {
    public static final VideoPreviewActivity$a f;
    private VsMediaInfo a;
    private Integer b;
    private int c;
    private boolean d;
    private int e;

    static {
        VideoPreviewActivity$a videoPreviewActivity$a;
        f = videoPreviewActivity$a = new VideoPreviewActivity$a(null);
    }

    public VideoPreviewActivity() {
        Integer n8;
        this.b = n8 = Integer.valueOf(0);
        this.c = 1048576000;
        this.e = 1;
    }

    private static final boolean A0(VideoPreviewActivity callback, MediaPlayer mediaPlayer, int n8, int n9) {
        n9 = 3;
        if (n8 == n9) {
            ImageView imageView = ((g)((BaseCommonActivity)callback).getMViewBinding()).h;
            String string2 = "coverIV";
            Intrinsics.g(imageView, string2);
            jg.c.g(imageView);
        }
        mediaPlayer.start();
        n8 = 1;
        mediaPlayer.setLooping(n8 != 0);
        callback = ((g)((BaseCommonActivity)callback).getMViewBinding()).q;
        int n10 = h.a(R$color.transparent);
        ((View)callback).setBackgroundColor(n10);
        return n8 != 0;
    }

    private static final Unit B0(VideoPreviewActivity videoPreviewActivity, View object) {
        Intrinsics.h(object, "it");
        object = new PreviewMediaConfirmEvent(1);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, object, 0L);
        videoPreviewActivity.finish();
        return Unit.a;
    }

    private final void C0(VsMediaInfo object) {
        block6: {
            object = ((VsMediaInfo)object).getVideoPath();
            this.w0((String)object);
            Object object2 = this.getMViewBinding();
            object2 = (g)object2;
            object2 = ((g)object2).q;
            try {
                ((MatchParentVideoView)object2).setVideoPath((String)object);
            }
            catch (Exception exception) {
                object = exception.getMessage();
                if (object == null) break block6;
                object2 = lg.a.a;
                int n8 = 2;
                a$a.g((a$a)object2, (String)object, false, n8, null);
            }
        }
    }

    private final Bitmap D0(Bitmap bitmap2) {
        int n8;
        if (bitmap2 == null) {
            return null;
        }
        int n9 = bitmap2.getHeight();
        int n10 = bitmap2.getWidth();
        ImageView imageView = ((g)this.getMViewBinding()).h;
        String string2 = "coverIV";
        Intrinsics.g(imageView, string2);
        if (n9 > 0 && n10 > 0 && n10 <= (n8 = imageView.getWidth()) && n9 <= (n10 = imageView.getHeight())) {
            n9 = imageView.getWidth();
            n10 = imageView.getHeight();
            imageView = null;
            bitmap2 = kg.a.d(bitmap2, n9, n10, false);
        }
        return bitmap2;
    }

    private final void E0(boolean bl) {
        if (bl) {
            TextView textView = ((g)this.getMViewBinding()).o;
            String string2 = "1";
            textView.setText(string2);
            textView = ((g)this.getMViewBinding()).o;
            int n8 = R$drawable.bg_linear_r16;
            textView.setBackgroundResource(n8);
        } else {
            TextView textView = ((g)this.getMViewBinding()).o;
            int n9 = R$drawable.ic_select_number_bro;
            textView.setBackgroundResource(n9);
        }
        this.n0(bl);
    }

    private final void F0() {
        ((g)this.getMViewBinding()).q.pause();
        ImageView imageView = ((g)this.getMViewBinding()).k;
        Intrinsics.g(imageView, "playIV");
        jg.c.k(imageView);
    }

    private final void G0() {
        ((g)this.getMViewBinding()).q.start();
        ImageView imageView = ((g)this.getMViewBinding()).k;
        Intrinsics.g(imageView, "playIV");
        jg.c.g(imageView);
    }

    public static /* synthetic */ boolean e0(VideoPreviewActivity videoPreviewActivity, MediaPlayer mediaPlayer, int n8, int n9) {
        return VideoPreviewActivity.A0(videoPreviewActivity, mediaPlayer, n8, n9);
    }

    public static /* synthetic */ Unit f0(VideoPreviewActivity videoPreviewActivity, View view) {
        return VideoPreviewActivity.B0(videoPreviewActivity, view);
    }

    public static /* synthetic */ void g0(VideoPreviewActivity videoPreviewActivity, MediaPlayer mediaPlayer) {
        VideoPreviewActivity.z0(videoPreviewActivity, mediaPlayer);
    }

    public static /* synthetic */ void h0(VideoPreviewActivity videoPreviewActivity, View view) {
        VideoPreviewActivity.y0(videoPreviewActivity, view);
    }

    public static /* synthetic */ void i0(VideoPreviewActivity videoPreviewActivity, View view) {
        VideoPreviewActivity.v0(videoPreviewActivity, view);
    }

    private final void initData() {
        boolean bl;
        Object object = this.getIntent();
        boolean bl2 = 2 != 0;
        this.b = object = Integer.valueOf(((Intent)object).getIntExtra("sourceType", bl2 ? 1 : 0));
        object = this.getIntent();
        Object object2 = "data";
        boolean bl3 = ((Intent)object).hasExtra((String)object2);
        String string2 = "clipLoading";
        if (bl3) {
            object = ((g)this.getMViewBinding()).f;
            Intrinsics.g(object, string2);
            jg.c.k((View)object);
            object = this.getIntent().getSerializableExtra((String)object2);
            object2 = "null cannot be cast to non-null type com.transsion.publish.api.VsMediaInfo";
            Intrinsics.f(object, (String)object2);
            this.a = object = (VsMediaInfo)object;
            Intrinsics.e(object);
            this.C0((VsMediaInfo)object);
        }
        object = this.b;
        object2 = null;
        int n8 = 8;
        boolean bl4 = true;
        if (object != null && (bl = ((Integer)object).intValue()) == bl4) {
            ((g)this.getMViewBinding()).j.setVisibility(n8);
            ((g)this.getMViewBinding()).i.setVisibility(0);
            FrameLayout frameLayout = ((g)this.getMViewBinding()).i;
            object = "flClear";
            Intrinsics.g(frameLayout, (String)object);
            k1 k12 = new k1(this);
            int n9 = 1;
            long l8 = 0L;
            jg.c.c(frameLayout, l8, k12, n9, null);
        } else if (object != null && (bl3 = ((Integer)object).intValue()) == bl2) {
            ((g)this.getMViewBinding()).i.setVisibility(n8);
            ((g)this.getMViewBinding()).j.setVisibility(0);
            object = this.a;
            if (object != null) {
                bl3 = ((VsMediaInfo)object).getEnableSelect();
                this.E0(bl3);
            }
            object = ((g)this.getMViewBinding()).b;
            object2 = "bottomGroup";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
            LinearLayout linearLayout = ((g)this.getMViewBinding()).j;
            object = "llSelect";
            Intrinsics.g(linearLayout, (String)object);
            l1 l12 = new l1(this);
            int n10 = 1;
            long l9 = 0L;
            jg.c.c(linearLayout, l9, l12, n10, null);
        }
        object = ((g)this.getMViewBinding()).f;
        Intrinsics.g(object, string2);
        jg.c.g((View)object);
        object = ((g)this.getMViewBinding()).q;
        object2 = new m1(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((g)this.getMViewBinding()).l;
        object2 = new n1(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.getLogViewConfig();
        if (object != null) {
            ((b)object).k(bl4);
        }
    }

    private final void initView() {
        View view = ((g)this.getMViewBinding()).d;
        Object object = new p1(this);
        view.setOnClickListener((View.OnClickListener)object);
        view = ((g)this.getMViewBinding()).q;
        object = new q1(this);
        ((VideoView)view).setOnPreparedListener((MediaPlayer.OnPreparedListener)object);
        object = ((g)this.getMViewBinding()).g;
        Intrinsics.g(object, "confirmTV");
        r1 r12 = new r1(this);
        jg.c.c((View)object, 0L, r12, 1, null);
    }

    public static /* synthetic */ void j0(VideoPreviewActivity videoPreviewActivity, Bitmap bitmap2) {
        VideoPreviewActivity.x0(videoPreviewActivity, bitmap2);
    }

    public static /* synthetic */ Unit k0(VideoPreviewActivity videoPreviewActivity, View view) {
        return VideoPreviewActivity.u0(videoPreviewActivity, view);
    }

    public static /* synthetic */ Unit l0(VideoPreviewActivity videoPreviewActivity, View view) {
        return VideoPreviewActivity.t0(videoPreviewActivity, view);
    }

    public static /* synthetic */ void m0(VideoPreviewActivity videoPreviewActivity, View view) {
        VideoPreviewActivity.s0(videoPreviewActivity, view);
    }

    private final void n0(boolean n8) {
        int n9;
        int n10 = 1;
        TextView textView = ((g)this.getMViewBinding()).m;
        String string2 = "selectNumTV";
        Intrinsics.g(textView, string2);
        if (n8 > 0) {
            n9 = n10;
        } else {
            n9 = 0;
            string2 = null;
        }
        if (n9 != 0) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = 8;
        }
        textView.setVisibility(n9);
        textView = ((g)this.getMViewBinding()).m;
        n9 = R$string.video_select_num_tips;
        Object object = n8;
        Integer n11 = this.e;
        Object[] objectArray = new Object[2];
        objectArray[0] = object;
        objectArray[n10] = n11;
        object = this.getString(n9, objectArray);
        textView.setText((CharSequence)object);
    }

    private final void o0() {
        MatchParentVideoView matchParentVideoView = ((g)this.getMViewBinding()).q;
        boolean bl = matchParentVideoView.isPlaying();
        if (bl) {
            this.F0();
        } else {
            this.G0();
        }
    }

    private final void q0() {
        int n8 = 1;
        this.requestWindowFeature(n8);
        Object object = this.getWindow();
        int n9 = 1024;
        ((Window)object).setFlags(n9, n9);
        object = this.getSupportActionBar();
        if (object != null) {
            object = this.getSupportActionBar();
            Intrinsics.e(object);
            ((a)object).l();
        }
        if ((object = this.getActionBar()) != null) {
            object = this.getActionBar();
            Intrinsics.e(object);
            ((ActionBar)object).hide();
        }
    }

    private final void r0() {
        View view = this.getWindow().getDecorView();
        Intrinsics.g(view, "getDecorView(...)");
        view.setSystemUiVisibility(4102);
    }

    private static final void s0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.o0();
    }

    private static final Unit t0(VideoPreviewActivity videoPreviewActivity, View object) {
        Intrinsics.h(object, "it");
        object = new fp.a();
        Object object2 = 1;
        ((fp.a)object).o((Integer)object2);
        object2 = 2;
        ((fp.a)object).n((Integer)object2);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = fp.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object2).postEvent(string2, object, 0L);
        videoPreviewActivity.finish();
        return Unit.a;
    }

    private static final Unit u0(VideoPreviewActivity object, View object2) {
        int n8 = 1;
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        object2 = ((VideoPreviewActivity)object).a;
        if (object2 != null) {
            Object object4;
            int n9;
            long l8;
            long l9 = ((VsMediaInfo)object2).getVideoSize();
            long l10 = l9 - (l8 = (long)(n9 = ((VideoPreviewActivity)object).c));
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 > 0) {
                object = uh.b.a;
                object2 = ((Context)Utils.a()).getResources();
                l11 = R$string.add_media_max_size_tips;
                Integer n10 = 50;
                Object[] objectArray = new Object[n8];
                objectArray[0] = n10;
                object2 = ((Resources)object2).getString((int)l11, objectArray);
                ((b$a)object).e((CharSequence)object2);
                return Unit.a;
            }
            l11 = ((VsMediaInfo)object2).getEnableSelect() ^ n8;
            ((VsMediaInfo)object2).setEnableSelect((boolean)l11);
            object3 = new PreviewVideoBean();
            Object object5 = ((VideoPreviewActivity)object).b;
            ((PreviewVideoBean)object3).setFrom((Integer)object5);
            ((PreviewVideoBean)object3).setSelect((VsMediaInfo)object2);
            boolean bl = ((VsMediaInfo)object2).getEnableSelect();
            if (bl) {
                object4 = n8;
                ((PreviewVideoBean)object3).setOperator((Integer)object4);
            } else {
                n8 = 3;
                object4 = n8;
                ((PreviewVideoBean)object3).setOperator((Integer)object4);
            }
            object4 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object5 = PreviewVideoBean.class.getName();
            String string2 = "getName(...)";
            Intrinsics.g(object5, string2);
            l8 = 0L;
            ((FlowEventBus)object4).postEvent((String)object5, object3, l8);
            boolean bl2 = ((VsMediaInfo)object2).getEnableSelect();
            super.E0(bl2);
        }
        return Unit.a;
    }

    private static final void v0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.o0();
    }

    private final void w0(String object) {
        Object object2 = new MediaMetadataRetriever();
        ((MediaMetadataRetriever)object2).setDataSource((String)object);
        object = ((MediaMetadataRetriever)object2).getFrameAtTime(0L, 2);
        object2 = ((g)this.getMViewBinding()).b();
        o1 o12 = new o1(this, (Bitmap)object);
        ((View)object2).post(o12);
    }

    private static final void x0(VideoPreviewActivity object, Bitmap bitmap2) {
        ImageView imageView = ((g)((BaseCommonActivity)object).getMViewBinding()).h;
        object = ((VideoPreviewActivity)object).D0(bitmap2);
        imageView.setImageBitmap((Bitmap)object);
    }

    private static final void y0(VideoPreviewActivity videoPreviewActivity, View view) {
        videoPreviewActivity.finish();
    }

    private static final void z0(VideoPreviewActivity videoPreviewActivity, MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            s1 s12 = new s1(videoPreviewActivity);
            mediaPlayer.setOnInfoListener(s12);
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
        b b9 = new b("video_preview", false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle bundle) {
        this.q0();
        this.r0();
        super.onCreate(bundle);
        this.initView();
        this.initData();
    }

    protected void onDestroy() {
        super.onDestroy();
        ProgressBar progressBar = ((g)this.getMViewBinding()).f;
        Intrinsics.g(progressBar, "clipLoading");
        jg.c.g(progressBar);
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.d;
        if (bl) {
            bl = false;
            this.d = false;
            VsMediaInfo vsMediaInfo = this.a;
            Intrinsics.e(vsMediaInfo);
            this.C0(vsMediaInfo);
        }
    }

    protected void onStop() {
        super.onStop();
        this.d = true;
        this.F0();
    }

    public g p0() {
        g g9 = g.c(this.getLayoutInflater());
        Intrinsics.g(g9, "inflate(...)");
        return g9;
    }
}

