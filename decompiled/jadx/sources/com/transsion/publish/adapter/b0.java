package com.transsion.publish.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$layout;
import com.transsion.publish.R$string;
import com.transsion.publish.api.AudioEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uh.b;

/* compiled from: source */
public final class b0 extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private List f59209a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout.LayoutParams f59210b;

    /* renamed from: c  reason: collision with root package name */
    private x f59211c;

    /* renamed from: d  reason: collision with root package name */
    private int f59212d = ((y.b() - (a0.a(3.0f) * 5)) / 4);

    /* renamed from: e  reason: collision with root package name */
    private AudioEntity f59213e;

    public b0() {
        int i11 = this.f59212d;
        this.f59210b = new FrameLayout.LayoutParams(i11, i11);
    }

    /* access modifiers changed from: private */
    public static final void m(b0 b0Var, AudioEntity audioEntity, View view) {
        if (b0Var.k(audioEntity.getSize())) {
            b.f35468a.e(Utils.a().getResources().getString(R$string.add_media_max_size_tips, new Object[]{50}));
        } else if (audioEntity.getEnableSelect()) {
            for (AudioEntity enableSelect : b0Var.f59209a) {
                enableSelect.setEnableSelect(false);
            }
            audioEntity.setPlay(false);
            b0Var.f59213e = null;
            b0Var.notifyDataSetChanged();
        } else {
            for (AudioEntity enableSelect2 : b0Var.f59209a) {
                enableSelect2.setEnableSelect(false);
            }
            audioEntity.setPlay(true);
            audioEntity.setEnableSelect(true);
            b0Var.f59213e = audioEntity;
            x xVar = b0Var.f59211c;
            if (xVar != null) {
                xVar.a(audioEntity);
            }
            b0Var.notifyDataSetChanged();
        }
    }

    public final void addData(List list) {
        Intrinsics.h(list, "data");
        int size = this.f59209a.size();
        this.f59209a.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    public int getItemCount() {
        return this.f59209a.size();
    }

    public final List h() {
        return this.f59209a;
    }

    public final AudioEntity i() {
        return this.f59213e;
    }

    public final String j(long j11) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(j11));
        BigDecimal bigDecimal2 = new BigDecimal("1024");
        double doubleValue = bigDecimal.divide(bigDecimal2, 1, 1).doubleValue();
        if (doubleValue < 1024.0d) {
            return doubleValue + "KB";
        }
        String bigDecimal3 = new BigDecimal(doubleValue).divide(bigDecimal2, 1, 1).toString();
        Intrinsics.g(bigDecimal3, "toString(...)");
        return bigDecimal3 + AppInstalledBean.APP_INSTALLED_BEAN_SOURCE_MB;
    }

    public final boolean k(long j11) {
        long j12 = (long) 1024;
        long j13 = j11 / j12;
        if (j13 >= 1024 && j13 / j12 >= 50) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public void onBindViewHolder(c0 c0Var, int i11) {
        long j11;
        Intrinsics.h(c0Var, "holder");
        AudioEntity audioEntity = (AudioEntity) this.f59209a.get(i11);
        c0Var.i().setText(audioEntity.getImageTitle());
        TextView g11 = c0Var.g();
        String j12 = j(audioEntity.getSize());
        Long duration = audioEntity.getDuration();
        if (duration != null) {
            j11 = duration.longValue();
        } else {
            j11 = 0;
        }
        String o11 = TimeUtilKt.o(j11 / ((long) 1000));
        g11.setText(j12 + " " + o11);
        c0Var.itemView.setOnClickListener(new a0(this, audioEntity));
        if (audioEntity.getEnableSelect()) {
            c0Var.h().setVisibility(0);
        } else {
            c0Var.h().setVisibility(8);
        }
        if (audioEntity.getPlay()) {
            c0Var.f().setImageResource(R$drawable.ic_audio_pause);
        } else {
            c0Var.f().setImageResource(R$drawable.ic_audio_play);
        }
        if (k(audioEntity.getSize())) {
            c0Var.j().getBackground().mutate().setAlpha(178);
            c0Var.j().setVisibility(0);
            return;
        }
        c0Var.j().setVisibility(8);
    }

    /* renamed from: n */
    public c0 onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_select_music, viewGroup, false);
        Intrinsics.e(inflate);
        return new c0(inflate);
    }

    public final void o() {
        List<AudioEntity> list = this.f59209a;
        if (list != null) {
            for (AudioEntity audioEntity : list) {
                if (audioEntity.getPlay()) {
                    audioEntity.setPlay(false);
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void p(x xVar) {
        Intrinsics.h(xVar, "selectItemClickListener");
        this.f59211c = xVar;
    }
}
