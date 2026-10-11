package com.transsnet.downloader.ugc.adapter;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class c {

    /* compiled from: source */
    public static final class a extends c {

        /* renamed from: a  reason: collision with root package name */
        private final DownloadBean f71595a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(DownloadBean downloadBean) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(downloadBean, "bean");
            this.f71595a = downloadBean;
        }

        public final DownloadBean a() {
            return this.f71595a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.c(this.f71595a, ((a) obj).f71595a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f71595a.hashCode();
        }

        public String toString() {
            DownloadBean downloadBean = this.f71595a;
            return "AllEpBtnItem(bean=" + downloadBean + ")";
        }
    }

    /* compiled from: source */
    public static final class b extends c {

        /* renamed from: a  reason: collision with root package name */
        private final DownloadBean f71596a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(DownloadBean downloadBean) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(downloadBean, "bean");
            this.f71596a = downloadBean;
        }

        public final b a(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            return new b(downloadBean);
        }

        public final DownloadBean b() {
            return this.f71596a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.c(this.f71596a, ((b) obj).f71596a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f71596a.hashCode();
        }

        public String toString() {
            DownloadBean downloadBean = this.f71596a;
            return "DownloadedItem(bean=" + downloadBean + ")";
        }
    }

    /* renamed from: com.transsnet.downloader.ugc.adapter.c$c  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0772c extends c {

        /* renamed from: a  reason: collision with root package name */
        private final DownloadBean f71597a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0772c(DownloadBean downloadBean) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(downloadBean, "bean");
            this.f71597a = downloadBean;
        }

        public final C0772c a(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            return new C0772c(downloadBean);
        }

        public final DownloadBean b() {
            return this.f71597a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0772c) && Intrinsics.c(this.f71597a, ((C0772c) obj).f71597a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f71597a.hashCode();
        }

        public String toString() {
            DownloadBean downloadBean = this.f71597a;
            return "DownloadingItem(bean=" + downloadBean + ")";
        }
    }

    /* compiled from: source */
    public static final class d extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final d f71598a = new d();

        private d() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: source */
    public static final class e extends c {

        /* renamed from: a  reason: collision with root package name */
        private final UGCVideo f71599a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(UGCVideo uGCVideo) {
            super((DefaultConstructorMarker) null);
            Intrinsics.h(uGCVideo, "video");
            this.f71599a = uGCVideo;
        }

        public final UGCVideo a() {
            return this.f71599a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.c(this.f71599a, ((e) obj).f71599a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f71599a.hashCode();
        }

        public String toString() {
            UGCVideo uGCVideo = this.f71599a;
            return "ForYouItem(video=" + uGCVideo + ")";
        }
    }

    /* compiled from: source */
    public static final class f extends c {

        /* renamed from: a  reason: collision with root package name */
        public static final f f71600a = new f();

        private f() {
            super((DefaultConstructorMarker) null);
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private c() {
    }
}
