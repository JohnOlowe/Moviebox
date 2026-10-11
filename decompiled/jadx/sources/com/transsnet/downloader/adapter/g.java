package com.transsnet.downloader.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.manager.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010'JE\u00100\u001a\u00020\u001626\u0010/\u001a2\u0012\u0013\u0012\u00110*¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\r¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00160)¢\u0006\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00108R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\u001bR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JRH\u0010N\u001a4\u0012\u0013\u0012\u00110*¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110\r¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u0016\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/transsnet/downloader/adapter/g;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "season", "", "dataList", "", "page_from", "subjectId", "subjectType", "", "showPremiumIfNeed", "Lkotlin/Function0;", "hasMore", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "checkView", "item", "", "M1", "(Landroidx/appcompat/widget/AppCompatImageView;Lcom/transsion/baselib/db/download/DownloadBean;)V", "O1", "I1", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "J1", "newSubjectId", "P1", "(Ljava/lang/String;)V", "holder", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/download/DownloadBean;)V", "add", "C1", "(Lcom/transsion/baselib/db/download/DownloadBean;Z)V", "K1", "()V", "H1", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "totalSize", "isSelectAll", "listener", "N1", "(Lkotlin/jvm/functions/Function2;)V", "F", "I", "G", "Ljava/lang/String;", "H", "Ljava/lang/Integer;", "Ljava/lang/Boolean;", "J", "Lkotlin/jvm/functions/Function0;", "K", "pageFrom", "Lcom/transsnet/downloader/manager/g;", "L", "Lcom/transsnet/downloader/manager/g;", "downloadManager", "M", "Lcom/transsion/baselib/db/download/DownloadBean;", "G1", "()Lcom/transsion/baselib/db/download/DownloadBean;", "L1", "Ljava/util/concurrent/CopyOnWriteArrayList;", "N", "Ljava/util/concurrent/CopyOnWriteArrayList;", "F1", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "checkedList", "O", "Lkotlin/jvm/functions/Function2;", "itemSelectListener", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class g extends BaseQuickAdapter implements i {
    private final int F;
    private String G;
    private Integer H;
    private Boolean I;
    private final Function0<Boolean> J;
    private String K;
    private com.transsnet.downloader.manager.g L;
    private DownloadBean M;
    private final CopyOnWriteArrayList<DownloadBean> N;
    private Function2<? super Long, ? super Boolean, Unit> O;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i11, List list, String str, String str2, Integer num, Boolean bool, Function0 function0, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, str, str2, num, (i12 & 32) != 0 ? Boolean.FALSE : bool, function0);
    }

    /* access modifiers changed from: private */
    public static final void E1(g gVar, AppCompatImageView appCompatImageView, DownloadBean downloadBean, View view) {
        boolean z10;
        int i11;
        Integer num;
        if (!gVar.h0().r()) {
            if (!appCompatImageView.isSelected()) {
                Class<IPremiumApi> cls = IPremiumApi.class;
                IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
                if (iPremiumApi != null) {
                    z10 = iPremiumApi.c();
                } else {
                    z10 = false;
                }
                Integer num2 = gVar.H;
                if ((num2 != null && num2.intValue() == 5) || ((num = gVar.H) != null && num.intValue() == 6)) {
                    z10 = true;
                }
                IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
                if (iPremiumApi2 != null) {
                    i11 = iPremiumApi2.i();
                } else {
                    i11 = 3;
                }
                Iterator it = gVar.getData().iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    DownloadBean downloadBean2 = (DownloadBean) it.next();
                    if (downloadBean2.isCheck() && !downloadBean2.isUnable()) {
                        i12++;
                    }
                }
                if (z10 || i12 < i11) {
                    gVar.M1(appCompatImageView, downloadBean);
                    return;
                }
                ToastUtils.s("Select up to " + i11 + " episodes at a time", new Object[0]);
                return;
            }
            gVar.M1(appCompatImageView, downloadBean);
        }
    }

    private final void I1(DownloadBean downloadBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", downloadBean.getUrl());
        String postId = downloadBean.getPostId();
        String str = "";
        if (postId == null) {
            postId = str;
        }
        hashMap.put("post_id", postId);
        hashMap.put(WebConstants.PAGE_FROM, this.K);
        hashMap.put("sequence", String.valueOf(g0(downloadBean)));
        hashMap.put("item_type", String.valueOf(downloadBean.getType()));
        String name = downloadBean.getName();
        if (name == null) {
            name = str;
        }
        hashMap.put("item_title", name);
        String str2 = this.G;
        if (str2 != null) {
            str = str2;
        }
        hashMap.put("subject_id", str);
        hashMap.put("subject_type", String.valueOf(this.H));
    }

    private final void J1(DownloadBean downloadBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", downloadBean.getUrl());
        String postId = downloadBean.getPostId();
        String str = "";
        if (postId == null) {
            postId = str;
        }
        hashMap.put("post_id", postId);
        hashMap.put(WebConstants.PAGE_FROM, this.K);
        hashMap.put("sequence", String.valueOf(g0(downloadBean)));
        hashMap.put("item_type", String.valueOf(downloadBean.getType()));
        String name = downloadBean.getName();
        if (name == null) {
            name = str;
        }
        hashMap.put("item_title", name);
        String str2 = this.G;
        if (str2 != null) {
            str = str2;
        }
        hashMap.put("subject_id", str);
        hashMap.put("subject_type", String.valueOf(this.H));
    }

    private final void M1(AppCompatImageView appCompatImageView, DownloadBean downloadBean) {
        if (appCompatImageView.isSelected()) {
            C1(downloadBean, false);
            appCompatImageView.setSelected(false);
        } else {
            C1(downloadBean, true);
            appCompatImageView.setSelected(true);
        }
        downloadBean.setCheck(appCompatImageView.isSelected());
        O1(appCompatImageView, downloadBean);
        H1();
        J1(downloadBean);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r1 >= r7.getEp()) goto L_0x0070;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void O1(androidx.appcompat.widget.AppCompatImageView r6, com.transsion.baselib.db.download.DownloadBean r7) {
        /*
            r5 = this;
            com.transsion.baselib.db.download.VipInfo r0 = r7.getVipInfo()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0017
            java.lang.Integer r0 = r0.getRequireMemberType()
            if (r0 != 0) goto L_0x000f
            goto L_0x0017
        L_0x000f:
            int r0 = r0.intValue()
            if (r0 != r1) goto L_0x0017
            r0 = r1
            goto L_0x0018
        L_0x0017:
            r0 = r2
        L_0x0018:
            int r3 = r7.getSubjectType()
            r4 = 5
            if (r3 == r4) goto L_0x0026
            int r3 = r7.getSubjectType()
            r4 = 6
            if (r3 != r4) goto L_0x0027
        L_0x0026:
            r0 = r2
        L_0x0027:
            if (r0 == 0) goto L_0x004a
            int r1 = r7.getEp()
            if (r1 <= 0) goto L_0x0048
            com.transsion.baselib.db.download.VipInfo r1 = r7.getVipInfo()
            if (r1 == 0) goto L_0x0040
            java.lang.Integer r1 = r1.getFreeEpisodeCount()
            if (r1 == 0) goto L_0x0040
            int r1 = r1.intValue()
            goto L_0x0041
        L_0x0040:
            r1 = r2
        L_0x0041:
            int r3 = r7.getEp()
            if (r1 < r3) goto L_0x0048
            goto L_0x0070
        L_0x0048:
            r2 = r0
            goto L_0x0070
        L_0x004a:
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r0 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Object r0 = com.therouter.TheRouter.d(r0, r3)
            com.transsion.memberapi.IPremiumApi r0 = (com.transsion.memberapi.IPremiumApi) r0
            if (r0 == 0) goto L_0x005b
            int r0 = r0.t()
            goto L_0x005d
        L_0x005b:
            r0 = 720(0x2d0, float:1.009E-42)
        L_0x005d:
            com.transsnet.downloader.util.b0 r3 = com.transsnet.downloader.util.b0.f71893a
            int r4 = r7.getResolution()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r3 = r3.a(r4)
            if (r3 < r0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r1 = r2
        L_0x006f:
            r2 = r1
        L_0x0070:
            boolean r7 = r7.isCheck()
            if (r7 == 0) goto L_0x007e
            if (r2 == 0) goto L_0x007e
            int r7 = com.transsnet.downloader.R$mipmap.p_v2_ic_download_group_selected
            r6.setImageResource(r7)
            goto L_0x0083
        L_0x007e:
            int r7 = com.transsnet.downloader.R$drawable.selector_download_group_check
            r6.setImageResource(r7)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.g.O1(androidx.appcompat.widget.AppCompatImageView, com.transsion.baselib.db.download.DownloadBean):void");
    }

    public final void C1(DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
        if (!z10) {
            a.C0299a aVar = a.f27369a;
            String epName = downloadBean.getEpName();
            a.C0299a.f(aVar, "DownloadReDete ", "==remove, epName:" + epName, false, 4, (Object) null);
            this.N.remove(downloadBean);
        } else if (!this.N.contains(downloadBean)) {
            a.C0299a aVar2 = a.f27369a;
            String epName2 = downloadBean.getEpName();
            a.C0299a.f(aVar2, "DownloadReDete ", "==add, epName:" + epName2, false, 4, (Object) null);
            this.N.add(downloadBean);
        } else {
            a.C0299a aVar3 = a.f27369a;
            String epName3 = downloadBean.getEpName();
            a.C0299a.f(aVar3, "DownloadReDete ", "==add contains, epName:" + epName3, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0106  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0124  */
    /* renamed from: D1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r7, com.transsion.baselib.db.download.DownloadBean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.Integer r0 = r6.H
            com.transsion.moviedetailapi.SubjectType r1 = com.transsion.moviedetailapi.SubjectType.TV
            int r1 = r1.getValue()
            if (r0 != 0) goto L_0x0015
            goto L_0x001b
        L_0x0015:
            int r0 = r0.intValue()
            if (r0 == r1) goto L_0x0050
        L_0x001b:
            java.lang.Integer r0 = r6.H
            com.transsion.moviedetailapi.SubjectType r1 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r1 = r1.getValue()
            if (r0 != 0) goto L_0x0026
            goto L_0x002c
        L_0x0026:
            int r0 = r0.intValue()
            if (r0 == r1) goto L_0x0050
        L_0x002c:
            int r0 = com.transsnet.downloader.R$id.tv_title
            java.lang.String r1 = r8.getTitleName()
            r7.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsnet.downloader.R$id.tv_ep
            java.lang.String r1 = r8.getEpName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = " "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r7.setText((int) r0, (java.lang.CharSequence) r1)
            goto L_0x0065
        L_0x0050:
            int r0 = com.transsnet.downloader.R$id.tv_title
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r6.J
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.String r1 = r8.getEpTitleName(r1)
            r7.setText((int) r0, (java.lang.CharSequence) r1)
        L_0x0065:
            java.lang.String r0 = r8.getSizeFormat()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 1
            if (r0 == 0) goto L_0x0081
            java.lang.Long r0 = r8.getSize()
            if (r0 == 0) goto L_0x007f
            long r2 = r0.longValue()
            java.lang.String r0 = oh.b.a(r2, r1)
            goto L_0x0085
        L_0x007f:
            r0 = 0
            goto L_0x0085
        L_0x0081:
            java.lang.String r0 = r8.getSizeFormat()
        L_0x0085:
            int r2 = com.transsnet.downloader.R$id.tv_size
            r7.setText((int) r2, (java.lang.CharSequence) r0)
            boolean r0 = r8.getCanPlay()
            r2 = 0
            if (r0 == 0) goto L_0x009d
            java.lang.Long r0 = r8.getDuration()
            if (r0 == 0) goto L_0x00ab
            long r2 = r0.longValue()
            goto L_0x00ab
        L_0x009d:
            java.lang.Long r0 = r8.getDuration()
            if (r0 == 0) goto L_0x00a7
            long r2 = r0.longValue()
        L_0x00a7:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r4 = (long) r0
            long r2 = r2 * r4
        L_0x00ab:
            int r0 = com.transsnet.downloader.R$id.tv_time
            java.lang.String r2 = com.transsion.baseui.util.TimeUtilKt.n(r2)
            r7.setText((int) r0, (java.lang.CharSequence) r2)
            int r0 = com.transsnet.downloader.R$id.iv_check
            android.view.View r0 = r7.getView(r0)
            androidx.appcompat.widget.AppCompatImageView r0 = (androidx.appcompat.widget.AppCompatImageView) r0
            boolean r2 = r8.isUnable()
            r3 = 0
            if (r2 == 0) goto L_0x00d4
            int r2 = com.transsnet.downloader.R$drawable.selector_download_group_check
            r0.setImageResource(r2)
            android.view.View r2 = r7.itemView
            r2.setClickable(r3)
            r0.setSelected(r3)
            r0.setEnabled(r3)
            goto L_0x00eb
        L_0x00d4:
            r0.setEnabled(r1)
            boolean r2 = r8.isCheck()
            r0.setSelected(r2)
            r6.O1(r0, r8)
            android.view.View r2 = r7.itemView
            com.transsnet.downloader.adapter.f r4 = new com.transsnet.downloader.adapter.f
            r4.<init>(r6, r0, r8)
            r2.setOnClickListener(r4)
        L_0x00eb:
            int r0 = com.transsnet.downloader.R$id.ivPremium
            android.view.View r7 = r7.getView(r0)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            com.transsion.baselib.db.download.VipInfo r0 = r8.getVipInfo()
            if (r0 == 0) goto L_0x0124
            java.lang.Integer r0 = r0.getRequireMemberType()
            if (r0 != 0) goto L_0x0100
            goto L_0x0124
        L_0x0100:
            int r0 = r0.intValue()
            if (r0 != r1) goto L_0x0124
            int r0 = r8.getEp()
            com.transsion.baselib.db.download.VipInfo r1 = r8.getVipInfo()
            if (r1 == 0) goto L_0x011a
            java.lang.Integer r1 = r1.getFreeEpisodeCount()
            if (r1 == 0) goto L_0x011a
            int r3 = r1.intValue()
        L_0x011a:
            if (r0 <= r3) goto L_0x0120
            jg.c.k(r7)
            goto L_0x0127
        L_0x0120:
            jg.c.g(r7)
            goto L_0x0127
        L_0x0124:
            jg.c.g(r7)
        L_0x0127:
            r6.I1(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.g.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.baselib.db.download.DownloadBean):void");
    }

    public final CopyOnWriteArrayList<DownloadBean> F1() {
        return this.N;
    }

    public final DownloadBean G1() {
        return this.M;
    }

    public final void H1() {
        long j11;
        long j12 = 0;
        for (DownloadBean downloadBean : this.N) {
            if (!downloadBean.isUnable()) {
                Long size = downloadBean.getSize();
                if (size != null) {
                    j11 = size.longValue();
                } else {
                    j11 = 0;
                }
                j12 += j11;
            }
        }
        Function2<? super Long, ? super Boolean, Unit> function2 = this.O;
        if (function2 != null) {
            function2.invoke(Long.valueOf(j12), Boolean.FALSE);
        }
        a.C0299a.f(a.f27369a, "downloadAna", "onItemSelect, totalSize = " + j12 + ", checkList.size = " + this.N.size() + ", itemCount = " + getData().size(), false, 4, (Object) null);
    }

    public final void K1() {
        this.N.clear();
    }

    public final void L1(DownloadBean downloadBean) {
        this.M = downloadBean;
    }

    public final void N1(Function2<? super Long, ? super Boolean, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.O = function2;
    }

    public final void P1(String str) {
        Intrinsics.h(str, "newSubjectId");
        this.G = str;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(int i11, List<DownloadBean> list, String str, String str2, Integer num, Boolean bool, Function0<Boolean> function0) {
        super(R$layout.item_bottom_dialog_download_ana_group, list);
        Intrinsics.h(list, "dataList");
        Intrinsics.h(str, WebConstants.PAGE_FROM);
        Intrinsics.h(function0, "hasMore");
        this.F = i11;
        this.G = str2;
        this.H = num;
        this.I = bool;
        this.J = function0;
        this.K = "";
        this.N = new CopyOnWriteArrayList<>();
        this.L = p.f71502a.a(Utils.a());
        this.K = str;
    }
}
