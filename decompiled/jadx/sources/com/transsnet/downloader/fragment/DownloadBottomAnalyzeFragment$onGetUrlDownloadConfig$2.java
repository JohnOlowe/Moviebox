package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.internal.http2.Settings;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2", f = "DownloadBottomAnalyzeFragment.kt", l = {383}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadItem $item;
    final /* synthetic */ Ref.IntRef $totalEpisode;
    final /* synthetic */ DownloadUrlBean $urlBean;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2(DownloadItem downloadItem, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Ref.IntRef intRef, DownloadUrlBean downloadUrlBean, Continuation<? super DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2> continuation) {
        super(2, continuation);
        this.$item = downloadItem;
        this.this$0 = downloadBottomAnalyzeFragment;
        this.$totalEpisode = intRef;
        this.$urlBean = downloadUrlBean;
    }

    /* access modifiers changed from: private */
    public static final Unit d() {
        b.f35468a.d(R$string.already_in_downloads);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2(this.$item, this.this$0, this.$totalEpisode, this.$urlBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        String str2;
        String str3;
        String str4;
        Long l11;
        String str5;
        String str6;
        String str7;
        Long l12;
        List<SubtitleBean> subtitleList;
        List<SubtitleItem> extSubtitle;
        String str8;
        String str9;
        String str10;
        Integer num;
        String str11;
        int i11;
        Integer resolution;
        int i12;
        int i13;
        int i14;
        Integer epse;
        String str12;
        String str13;
        String str14;
        Cover cover;
        String name;
        String resourceId;
        String url;
        String str15;
        Object f11 = IntrinsicsKt.f();
        int i15 = this.label;
        String str16 = null;
        if (i15 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            DownloadItem downloadItem = this.$item;
            if (downloadItem == null || (str15 = downloadItem.getResourceId()) == null) {
                DownloadItem downloadItem2 = this.$item;
                if (downloadItem2 != null) {
                    str15 = downloadItem2.getUrl();
                } else {
                    str15 = null;
                }
                if (str15 == null) {
                    str15 = "";
                }
            }
            this.label = 1;
            obj2 = a11.p(str15, this);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i15 == 1) {
            ResultKt.b(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((DownloadBean) obj2) != null) {
            a.C0299a.f(a.f27369a, "downloadAna", "url start download, is downloading", false, 4, (Object) null);
            this.this$0.Q0(new w());
            Unit unit = Unit.f74408a;
        } else {
            DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
            DownloadItem downloadItem3 = this.$item;
            if (downloadItem3 == null || (url = downloadItem3.getUrl()) == null) {
                str = "";
            } else {
                str = url;
            }
            DownloadItem downloadItem4 = this.$item;
            if (downloadItem4 == null || (resourceId = downloadItem4.getResourceId()) == null) {
                str2 = "";
            } else {
                str2 = resourceId;
            }
            DownloadItem downloadItem5 = this.$item;
            if (downloadItem5 == null || (name = downloadItem5.getName()) == null) {
                str3 = "";
            } else {
                str3 = name;
            }
            Subject C0 = this.this$0.f70858f;
            if (C0 == null || (cover = C0.getCover()) == null) {
                str4 = null;
            } else {
                str4 = cover.getUrl();
            }
            DownloadItem downloadItem6 = this.$item;
            if (downloadItem6 != null) {
                l11 = downloadItem6.getSize();
            } else {
                l11 = null;
            }
            downloadBottomAnalyzeFragment.f70866n = new DownloadBean(str, str2, str3, str4, l11, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            DownloadBean u02 = this.this$0.f70866n;
            if (u02 != null) {
                DownloadItem downloadItem7 = this.$item;
                if (downloadItem7 == null || (str14 = downloadItem7.getUploadBy()) == null) {
                    str14 = "";
                }
                u02.setUploadBy(str14);
                Unit unit2 = Unit.f74408a;
            }
            DownloadBean u03 = this.this$0.f70866n;
            if (u03 != null) {
                DownloadItem downloadItem8 = this.$item;
                if (downloadItem8 == null || (str13 = downloadItem8.getSourceUrl()) == null) {
                    str13 = "";
                }
                u03.setSourceUrl(str13);
                Unit unit3 = Unit.f74408a;
            }
            DownloadBean u04 = this.this$0.f70866n;
            if (u04 != null) {
                DownloadItem downloadItem9 = this.$item;
                if (downloadItem9 != null) {
                    str12 = downloadItem9.getPostId();
                } else {
                    str12 = null;
                }
                u04.setPostId(str12);
                Unit unit4 = Unit.f74408a;
            }
            DownloadBean u05 = this.this$0.f70866n;
            if (u05 != null) {
                DownloadItem downloadItem10 = this.$item;
                if (downloadItem10 == null || (epse = downloadItem10.getEpse()) == null) {
                    i14 = 0;
                } else {
                    i14 = epse.intValue();
                }
                u05.setEpse(i14);
                Unit unit5 = Unit.f74408a;
            }
            DownloadBean u06 = this.this$0.f70866n;
            if (u06 != null) {
                DownloadItem downloadItem11 = this.$item;
                if (downloadItem11 != null) {
                    i13 = downloadItem11.getEp();
                } else {
                    i13 = 0;
                }
                u06.setEp(i13);
                Unit unit6 = Unit.f74408a;
            }
            DownloadBean u07 = this.this$0.f70866n;
            if (u07 != null) {
                DownloadItem downloadItem12 = this.$item;
                if (downloadItem12 != null) {
                    i12 = downloadItem12.getSe();
                } else {
                    i12 = 0;
                }
                u07.setSe(i12);
                Unit unit7 = Unit.f74408a;
            }
            DownloadBean u08 = this.this$0.f70866n;
            if (u08 != null) {
                DownloadItem downloadItem13 = this.$item;
                if (downloadItem13 == null || (resolution = downloadItem13.getResolution()) == null) {
                    i11 = 0;
                } else {
                    i11 = resolution.intValue();
                }
                u08.setResolution(i11);
                Unit unit8 = Unit.f74408a;
            }
            DownloadBean u09 = this.this$0.f70866n;
            if (u09 != null) {
                Subject C02 = this.this$0.f70858f;
                if (C02 != null) {
                    str11 = C02.getSubjectId();
                } else {
                    str11 = null;
                }
                u09.setSubjectId(str11);
                Unit unit9 = Unit.f74408a;
            }
            DownloadBean u010 = this.this$0.f70866n;
            if (u010 != null) {
                DownloadBean.a aVar = DownloadBean.Companion;
                Subject C03 = this.this$0.f70858f;
                if (C03 != null) {
                    num = C03.getSubjectType();
                } else {
                    num = null;
                }
                u010.setType(aVar.c(num));
                Unit unit10 = Unit.f74408a;
            }
            DownloadBean u011 = this.this$0.f70866n;
            if (u011 != null) {
                u011.setTotalEpisode(this.$totalEpisode.element);
                Unit unit11 = Unit.f74408a;
            }
            DownloadBean u012 = this.this$0.f70866n;
            if (u012 != null) {
                u012.setCreateAt(System.currentTimeMillis());
                Unit unit12 = Unit.f74408a;
            }
            DownloadBean u013 = this.this$0.f70866n;
            if (u013 != null) {
                u013.setUpdateTimeStamp(Boxing.e(System.currentTimeMillis()));
                Unit unit13 = Unit.f74408a;
            }
            DownloadBean u014 = this.this$0.f70866n;
            if (u014 != null) {
                Subject C04 = this.this$0.f70858f;
                if (C04 != null) {
                    str9 = C04.getTitle();
                } else {
                    str9 = null;
                }
                if (str9 == null || str9.length() == 0) {
                    str10 = this.$urlBean.getName();
                } else {
                    Subject C05 = this.this$0.f70858f;
                    if (C05 != null) {
                        str10 = C05.getTitle();
                    } else {
                        str10 = null;
                    }
                }
                u014.setSubjectName(str10);
                Unit unit14 = Unit.f74408a;
            }
            ArrayList arrayList = new ArrayList();
            DownloadItem downloadItem14 = this.$item;
            if (!(downloadItem14 == null || (extSubtitle = downloadItem14.getExtSubtitle()) == null)) {
                DownloadItem downloadItem15 = this.$item;
                for (SubtitleItem subtitleItem : extSubtitle) {
                    SubtitleItem.a aVar2 = SubtitleItem.Companion;
                    String postId = downloadItem15.getPostId();
                    if (postId == null && (postId = downloadItem15.getResourceId()) == null) {
                        str8 = "";
                    } else {
                        str8 = postId;
                    }
                    arrayList.add(SubtitleItem.a.b(aVar2, subtitleItem, str8, (String) null, 0, 0, 28, (Object) null));
                }
                Unit unit15 = Unit.f74408a;
            }
            DownloadBean u015 = this.this$0.f70866n;
            if (!(u015 == null || (subtitleList = u015.getSubtitleList()) == null)) {
                Boxing.a(subtitleList.addAll(arrayList));
            }
            DownloadBean u016 = this.this$0.f70866n;
            if (u016 != null) {
                u016.setPageFrom(this.this$0.f70856d);
                Unit unit16 = Unit.f74408a;
            }
            DownloadBean u017 = this.this$0.f70866n;
            if (u017 != null) {
                u017.setLastPageFrom(this.this$0.f70857e);
                Unit unit17 = Unit.f74408a;
            }
            DownloadBean u018 = this.this$0.f70866n;
            if (u018 != null) {
                this.this$0.U0(u018);
                Unit unit18 = Unit.f74408a;
            }
            DownloadBean u019 = this.this$0.f70866n;
            if (u019 != null) {
                u019.setOps(this.this$0.f70863k);
                Unit unit19 = Unit.f74408a;
            }
            a.C0299a aVar3 = a.f27369a;
            DownloadItem downloadItem16 = this.$item;
            if (downloadItem16 != null) {
                str5 = downloadItem16.getName();
            } else {
                str5 = null;
            }
            a.C0299a.f(aVar3, "downloadAna", "url start download, name = " + str5, false, 4, (Object) null);
            String uuid = UUID.randomUUID().toString();
            Intrinsics.g(uuid, "toString(...)");
            DownloadBean u020 = this.this$0.f70866n;
            if (u020 != null) {
                u020.setTaskId(uuid);
                Unit unit20 = Unit.f74408a;
            }
            DownloadBean u021 = this.this$0.f70866n;
            if (u021 != null) {
                Subject C06 = this.this$0.f70858f;
                if (C06 != null) {
                    l12 = Boxing.e(C06.getResourceAboutDuration());
                } else {
                    l12 = null;
                }
                u021.setDuration(l12);
                Unit unit21 = Unit.f74408a;
            }
            DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment2 = this.this$0;
            String A0 = downloadBottomAnalyzeFragment2.f70856d;
            String x02 = this.this$0.f70857e;
            Subject C07 = this.this$0.f70858f;
            if (C07 != null) {
                str6 = C07.getSubjectId();
            } else {
                str6 = null;
            }
            DownloadItem downloadItem17 = this.$item;
            if (downloadItem17 != null) {
                str7 = downloadItem17.getPostId();
            } else {
                str7 = null;
            }
            String z02 = this.this$0.f70863k;
            DownloadItem downloadItem18 = this.$item;
            if (downloadItem18 != null) {
                str16 = downloadItem18.getResourceId();
            }
            downloadBottomAnalyzeFragment2.J0(A0, x02, str6, str7, z02, str16, uuid);
            g v02 = this.this$0.K0();
            DownloadBean u022 = this.this$0.f70866n;
            Intrinsics.e(u022);
            v02.p(u022);
            DownloadBean u023 = this.this$0.f70866n;
            if (u023 != null) {
                this.this$0.L0().f(CollectionsKt.h(u023));
                Unit unit22 = Unit.f74408a;
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
