package com.transsion.usercenter.profile.see;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import com.transsnet.downloader.viewmodel.a0;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import sg.d;
import zg.c;

/* compiled from: source */
public final class h extends androidx.lifecycle.b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69393b = LazyKt.a(LazyThreadSafetyMode.NONE, new g());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f69394c = 1;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f69395d = 10;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f69396e = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f69397f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f69398g = new b0();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f69399h = new b0();

    /* compiled from: source */
    static final class a implements lz.h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f69400a;

        a(h hVar) {
            this.f69400a = hVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00bd, code lost:
            if (r6 == null) goto L_0x00bf;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final io.reactivex.rxjava3.core.m apply(com.tn.lib.net.bean.BaseDto r12) {
            /*
                r11 = this;
                r0 = 2
                r1 = 0
                r2 = 1
                java.lang.String r3 = "it"
                kotlin.jvm.internal.Intrinsics.h(r12, r3)
                java.lang.Object r3 = r12.getData()
                com.transsion.usercenter.profile.see.bean.ProfileSeeData r3 = (com.transsion.usercenter.profile.see.bean.ProfileSeeData) r3
                r4 = 0
                if (r3 == 0) goto L_0x00bf
                com.transsion.usercenter.profile.see.h r5 = r11.f69400a
                java.util.List r3 = r3.getItems()
                if (r3 == 0) goto L_0x00bc
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r3 = r3.iterator()
            L_0x0024:
                boolean r7 = r3.hasNext()
                if (r7 == 0) goto L_0x00bd
                java.lang.Object r7 = r3.next()
                com.transsion.usercenter.profile.see.bean.ProfileSeeItem r7 = (com.transsion.usercenter.profile.see.bean.ProfileSeeItem) r7
                com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem r8 = r7.getSubject()
                com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem r7 = r7.getStaff()
                r9 = 0
                if (r8 == 0) goto L_0x0074
                java.lang.String r7 = r8.getMySeeTime()
                if (r7 == 0) goto L_0x0046
                long r9 = java.lang.Long.parseLong(r7)
            L_0x0046:
                java.lang.String r7 = r5.j(r9)
                java.util.ArrayList r9 = r5.f69396e
                boolean r9 = r9.contains(r7)
                if (r9 == 0) goto L_0x005d
                n6.a[] r7 = new n6.a[r2]
                r7[r1] = r8
                java.util.ArrayList r7 = kotlin.collections.CollectionsKt.h(r7)
                goto L_0x00b2
            L_0x005d:
                java.util.ArrayList r9 = r5.f69396e
                r9.add(r7)
                com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem r9 = new com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem
                r9.<init>(r7)
                n6.a[] r7 = new n6.a[r0]
                r7[r1] = r9
                r7[r2] = r8
                java.util.ArrayList r7 = kotlin.collections.CollectionsKt.h(r7)
                goto L_0x00b2
            L_0x0074:
                if (r7 == 0) goto L_0x00ae
                java.lang.String r8 = r7.getMySeeTime()
                if (r8 == 0) goto L_0x0080
                long r9 = java.lang.Long.parseLong(r8)
            L_0x0080:
                java.lang.String r8 = r5.j(r9)
                java.util.ArrayList r9 = r5.f69396e
                boolean r9 = r9.contains(r8)
                if (r9 == 0) goto L_0x0097
                n6.a[] r8 = new n6.a[r2]
                r8[r1] = r7
                java.util.ArrayList r7 = kotlin.collections.CollectionsKt.h(r8)
                goto L_0x00b2
            L_0x0097:
                java.util.ArrayList r9 = r5.f69396e
                r9.add(r8)
                com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem r9 = new com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem
                r9.<init>(r8)
                n6.a[] r8 = new n6.a[r0]
                r8[r1] = r9
                r8[r2] = r7
                java.util.ArrayList r7 = kotlin.collections.CollectionsKt.h(r8)
                goto L_0x00b2
            L_0x00ae:
                java.util.List r7 = java.util.Collections.emptyList()
            L_0x00b2:
                kotlin.jvm.internal.Intrinsics.e(r7)
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                kotlin.collections.CollectionsKt.B(r6, r7)
                goto L_0x0024
            L_0x00bc:
                r6 = r4
            L_0x00bd:
                if (r6 != 0) goto L_0x00c4
            L_0x00bf:
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
            L_0x00c4:
                com.tn.lib.net.bean.BaseDto r0 = new com.tn.lib.net.bean.BaseDto
                r0.<init>()
                com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData r1 = new com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData
                java.lang.Object r2 = r12.getData()
                com.transsion.usercenter.profile.see.bean.ProfileSeeData r2 = (com.transsion.usercenter.profile.see.bean.ProfileSeeData) r2
                if (r2 == 0) goto L_0x00d7
                com.transsion.moviedetailapi.bean.Pager r4 = r2.getPager()
            L_0x00d7:
                r1.<init>(r4, r6)
                r0.setData(r1)
                java.lang.String r1 = r12.getCode()
                r0.setCode(r1)
                java.lang.String r1 = r12.getMsg()
                r0.setMsg(r1)
                java.lang.String r12 = r12.getReason()
                r0.setReason(r12)
                io.reactivex.rxjava3.core.j r12 = io.reactivex.rxjava3.core.j.t(r0)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.see.h.a.apply(com.tn.lib.net.bean.BaseDto):io.reactivex.rxjava3.core.m");
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h f69401d;

        b(h hVar) {
            this.f69401d = hVar;
        }

        public void a(String str, String str2) {
            this.f69401d.f69397f.q((Object) null);
        }

        /* renamed from: e */
        public void c(ProfileSeeMultiItemData profileSeeMultiItemData) {
            Pager pager;
            int i11;
            int i12;
            super.c(profileSeeMultiItemData);
            this.f69401d.f69397f.q(profileSeeMultiItemData);
            if (profileSeeMultiItemData != null && (pager = profileSeeMultiItemData.getPager()) != null) {
                h hVar = this.f69401d;
                String nextPage = pager.getNextPage();
                if (nextPage != null) {
                    i11 = Integer.parseInt(nextPage);
                } else {
                    i11 = 1;
                }
                hVar.f69394c = i11;
                Integer perPage = pager.getPerPage();
                if (perPage != null) {
                    i12 = perPage.intValue();
                } else {
                    i12 = 10;
                }
                hVar.f69395d = i12;
                b0 e11 = hVar.f69399h;
                int totalCount = pager.getTotalCount();
                if (totalCount == null) {
                    totalCount = 0;
                }
                e11.q(totalCount);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final String j(long j11) {
        return a0.f72043a.z(j11 * ((long) 1000));
    }

    private final com.transsion.usercenter.profile.b m() {
        return (com.transsion.usercenter.profile.b) this.f69393b.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.usercenter.profile.b p() {
        return (com.transsion.usercenter.profile.b) c.f2522e.a().h(com.transsion.usercenter.profile.b.class);
    }

    public final LiveData k() {
        return this.f69399h;
    }

    public final LiveData l() {
        return this.f69398g;
    }

    public final LiveData n() {
        return this.f69397f;
    }

    public final void o(String str, int i11) {
        Intrinsics.h(str, "userId");
        b.a.i(m(), str, this.f69394c, this.f69395d, i11, (String) null, 16, (Object) null).n(new a(this)).f(d.f27513a.c()).subscribe(new b(this));
    }

    public final void q(String str, int i11) {
        Intrinsics.h(str, "userId");
        this.f69394c = 1;
        this.f69395d = 10;
        this.f69396e.clear();
        o(str, i11);
    }
}
