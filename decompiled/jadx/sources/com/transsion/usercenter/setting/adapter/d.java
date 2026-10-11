package com.transsion.usercenter.setting.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/transsion/usercenter/setting/adapter/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lvw/b;", "", "data", "<init>", "(Ljava/util/List;)V", "", "", "position", "N1", "(Ljava/util/List;I)I", "G", "b", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<vw.b> {
    public static final b G = new b((DefaultConstructorMarker) null);
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(vw.b bVar, vw.b bVar2) {
            Intrinsics.h(bVar, "oldItem");
            Intrinsics.h(bVar2, "newItem");
            return Intrinsics.c(bVar.b(), bVar2.b());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(vw.b bVar, vw.b bVar2) {
            Intrinsics.h(bVar, "oldItem");
            Intrinsics.h(bVar2, "newItem");
            if (bVar.i() == bVar2.i()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public d() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public int N1(List<vw.b> list, int i11) {
        Intrinsics.h(list, "data");
        return list.get(i11).k();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(List<vw.b> list) {
        super(list);
        Intrinsics.h(list, "data");
        F1(new e());
        F1(new h());
        F1(new g());
        R0(new a());
    }
}
