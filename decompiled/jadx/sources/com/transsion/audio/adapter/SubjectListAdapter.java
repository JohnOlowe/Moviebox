package com.transsion.audio.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import oh.b;
import r6.f;
import r6.h;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001&B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\rJ\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0019R\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/transsion/audio/adapter/SubjectListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/DownloadItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "L1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/DownloadItem;)V", "download", "I1", "", "", "payloads", "F1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/DownloadItem;Ljava/util/List;)V", "E1", "Lcom/transsion/audio/adapter/SubjectListAdapter$a;", "listener", "J1", "(Lcom/transsion/audio/adapter/SubjectListAdapter$a;)V", "F", "Lcom/transsion/audio/adapter/SubjectListAdapter$a;", "H1", "()Lcom/transsion/audio/adapter/SubjectListAdapter$a;", "K1", "optionClickListener", "Ljj/a;", "G", "Lkotlin/Lazy;", "G1", "()Ljj/a;", "audioDao", "a", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectListAdapter extends BaseQuickAdapter implements i {
    private a F;
    private final Lazy G = LazyKt.b(new d(this));

    /* compiled from: source */
    public interface a {
        void a(DownloadItem downloadItem);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubjectListAdapter(List<DownloadItem> list) {
        super(R$layout.adapter_item_audio_list, list);
        Intrinsics.h(list, "dataList");
    }

    /* access modifiers changed from: private */
    public static final jj.a D1(SubjectListAdapter subjectListAdapter) {
        return AppDatabase.f1616p.b(subjectListAdapter.getContext()).o1();
    }

    /* access modifiers changed from: private */
    public final jj.a G1() {
        return (jj.a) this.G.getValue();
    }

    private final void I1(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        Object unused = j.b((CoroutineContext) null, new SubjectListAdapter$refresh$1(downloadItem, baseViewHolder, this, (Continuation<? super SubjectListAdapter$refresh$1>) null), 1, (Object) null);
    }

    private final void L1(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        String str;
        baseViewHolder.setText(R$id.tv_name, (CharSequence) downloadItem.getName());
        int i11 = R$id.tv_size;
        Long size = downloadItem.getSize();
        if (size != null) {
            str = b.a(size.longValue(), 1);
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str);
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public void F(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, WebConstants.FIELD_ITEM);
        a.C0299a aVar = lg.a.f27369a;
        String a11 = SubjectListFragment.f52160q.a();
        String url = downloadItem.getUrl();
        a.C0299a.f(aVar, a11, "convert 22 item " + url, false, 4, (Object) null);
        L1(baseViewHolder, downloadItem);
        I1(baseViewHolder, downloadItem);
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public void G(BaseViewHolder baseViewHolder, DownloadItem downloadItem, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, downloadItem, list);
        a.C0299a aVar = lg.a.f27369a;
        String a11 = SubjectListFragment.f52160q.a();
        String url = downloadItem.getUrl();
        a.C0299a.f(aVar, a11, "convert 11 item " + url, false, 4, (Object) null);
        I1(baseViewHolder, downloadItem);
    }

    public final a H1() {
        return this.F;
    }

    public final void J1(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.F = aVar;
    }

    public final void K1(a aVar) {
        this.F = aVar;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
