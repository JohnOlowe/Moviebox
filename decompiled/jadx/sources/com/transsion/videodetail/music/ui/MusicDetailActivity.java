package com.transsion.videodetail.music.ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import cn.a;
import com.transsion.baselib.report.l;
import com.transsion.moviedetail.R$id;
import com.transsion.videodetail.BaseDetailActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ox.c;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/transsion/videodetail/music/ui/MusicDetailActivity;", "Lcom/transsion/videodetail/BaseDetailActivity;", "Lcn/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "q0", "()Z", "J0", "()Lcn/a;", "t0", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MusicDetailActivity extends BaseDetailActivity<a> {
    /* renamed from: J0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l.f1671a.x(1, this);
        kx.a.f75619a.c("MusicDetailActivity --> onCreate() --> 音乐详情页单独处理");
        c.f76208a.a();
    }

    public boolean q0() {
        return false;
    }

    public void t0() {
        super.t0();
        if (G0() == null) {
            H0(getSupportFragmentManager().k0("MusicDetailFragment"));
            if (G0() == null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                w p11 = supportFragmentManager.p();
                Intrinsics.g(p11, "beginTransaction()");
                MusicDetailFragment a11 = MusicDetailFragment.M.a();
                Bundle bundle = new Bundle();
                bundle.putString("id", this.f69655i);
                bundle.putString("ops", this.f69656j);
                bundle.putBoolean("auto_download", this.f69657k);
                bundle.putBoolean("auto_play", this.f69658l);
                bundle.putString("auto_play_resource_id", this.f69659m);
                bundle.putString("module_name", this.f69660n);
                bundle.putInt("yy_preload_id", this.f69661o);
                bundle.putInt("season", this.f69662p);
                bundle.putInt("episode", this.f69663q);
                bundle.putBoolean("is_music_liked_fragment", this.f69664r);
                bundle.putBoolean("is_music_float_view_click", this.f69665s);
                kx.a aVar = kx.a.f75619a;
                String classTag = a11.getClassTag();
                boolean z10 = this.f69664r;
                aVar.c(classTag + " --> loadDefaultData() --> isMusicLikedFragment = " + z10);
                a11.setArguments(bundle);
                p11.t(R$id.container, a11, "MusicDetailFragment");
                H0(a11);
                p11.j();
            }
        }
    }
}
