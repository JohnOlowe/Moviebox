/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baselib.report.l;
import com.transsion.moviedetail.R$id;
import com.transsion.videodetail.BaseDetailActivity;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.internal.Intrinsics;
import kx.a;
import ox.c;

public final class MusicDetailActivity
extends BaseDetailActivity {
    public cn.a J0() {
        cn.a a9 = cn.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.transsion.baselib.report.l.a.x(1, this);
        a.a.c("MusicDetailActivity --> onCreate() --> \u97f3\u4e50\u8be6\u60c5\u9875\u5355\u72ec\u5904\u7406");
        c.a.a();
    }

    public boolean q0() {
        return false;
    }

    public void t0() {
        super.t0();
        Object object = this.G0();
        if (object == null) {
            object = this.getSupportFragmentManager();
            String string2 = "MusicDetailFragment";
            object = ((FragmentManager)object).k0(string2);
            this.H0((Fragment)object);
            object = this.G0();
            if (object == null) {
                object = this.getSupportFragmentManager();
                Intrinsics.g(object, "getSupportFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                MusicDetailFragment musicDetailFragment = MusicDetailFragment.M.a();
                Bundle bundle = new Bundle();
                String string3 = this.i;
                bundle.putString("id", string3);
                string3 = this.j;
                bundle.putString("ops", string3);
                boolean bl = this.k;
                bundle.putBoolean("auto_download", bl);
                boolean bl2 = this.l;
                bundle.putBoolean("auto_play", bl2);
                string3 = this.m;
                bundle.putString("auto_play_resource_id", string3);
                string3 = this.n;
                bundle.putString("module_name", string3);
                int n8 = this.o;
                bundle.putInt("yy_preload_id", n8);
                int n9 = this.p;
                bundle.putInt("season", n9);
                int n10 = this.q;
                bundle.putInt("episode", n10);
                boolean bl3 = this.r;
                bundle.putBoolean("is_music_liked_fragment", bl3);
                boolean bl4 = this.s;
                bundle.putBoolean("is_music_float_view_click", bl4);
                a a9 = a.a;
                string3 = musicDetailFragment.getClassTag();
                boolean bl5 = this.r;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" --> loadDefaultData() --> isMusicLikedFragment = ");
                stringBuilder.append(bl5);
                string3 = stringBuilder.toString();
                a9.c(string3);
                musicDetailFragment.setArguments(bundle);
                int n11 = R$id.container;
                ((w)object).t(n11, musicDetailFragment, string2);
                this.H0(musicDetailFragment);
                ((w)object).j();
            }
        }
    }
}

