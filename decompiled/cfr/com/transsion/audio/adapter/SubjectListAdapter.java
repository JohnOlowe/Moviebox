/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.adapter.SubjectListAdapter$a;
import com.transsion.audio.adapter.SubjectListAdapter$refresh$1;
import com.transsion.audio.adapter.d;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.moviedetailapi.DownloadItem;
import java.util.List;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import oh.b;

public final class SubjectListAdapter
extends BaseQuickAdapter
implements r6.i {
    private SubjectListAdapter$a F;
    private final Lazy G;

    public SubjectListAdapter(List object) {
        Intrinsics.h(object, "dataList");
        int n8 = R$layout.adapter_item_audio_list;
        super(n8, (List)object);
        object = new d(this);
        this.G = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a B1(SubjectListAdapter subjectListAdapter) {
        return SubjectListAdapter.D1(subjectListAdapter);
    }

    public static final /* synthetic */ a C1(SubjectListAdapter subjectListAdapter) {
        return subjectListAdapter.G1();
    }

    private static final a D1(SubjectListAdapter object) {
        object = ((BaseQuickAdapter)object).getContext();
        return AppDatabase.p.b((Context)object).o1();
    }

    private final a G1() {
        return (a)this.G.getValue();
    }

    private final void I1(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        SubjectListAdapter$refresh$1 subjectListAdapter$refresh$1 = new SubjectListAdapter$refresh$1(downloadItem, baseViewHolder, this, null);
        i.f(null, subjectListAdapter$refresh$1, 1, null);
    }

    private final void L1(BaseViewHolder baseViewHolder, DownloadItem object) {
        String string2 = ((DownloadItem)object).getName();
        int n8 = R$id.tv_name;
        baseViewHolder.setText(n8, string2);
        int n9 = R$id.tv_size;
        object = ((DownloadItem)object).getSize();
        if (object != null) {
            long l8 = ((Number)object).longValue();
            int n10 = 1;
            object = b.a(l8, n10);
        } else {
            boolean bl = false;
            object = null;
        }
        baseViewHolder.setText(n9, (CharSequence)object);
    }

    protected void E1(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, "item");
        a$a a$a = lg.a.a;
        String string2 = SubjectListFragment.q.a();
        String string3 = downloadItem.getUrl();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("convert 22 item ");
        charSequence.append(string3);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        this.L1(baseViewHolder, downloadItem);
        this.I1(baseViewHolder, downloadItem);
    }

    protected void F1(BaseViewHolder baseViewHolder, DownloadItem downloadItem, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, "item");
        Intrinsics.h(object, "payloads");
        super.G(baseViewHolder, downloadItem, (List)object);
        a$a a$a = lg.a.a;
        String string2 = SubjectListFragment.q.a();
        object = downloadItem.getUrl();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("convert 11 item ");
        stringBuilder.append((String)object);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        this.I1(baseViewHolder, downloadItem);
    }

    public final SubjectListAdapter$a H1() {
        return this.F;
    }

    public final void J1(SubjectListAdapter$a subjectListAdapter$a) {
        Intrinsics.h(subjectListAdapter$a, "listener");
        this.F = subjectListAdapter$a;
    }

    public final void K1(SubjectListAdapter$a subjectListAdapter$a) {
        this.F = subjectListAdapter$a;
    }
}

