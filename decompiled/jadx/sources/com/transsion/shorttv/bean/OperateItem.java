package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\ba\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b&\u0010'J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010q\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010w\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bHÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0011\u0010z\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000bHÆ\u0003J\u0011\u0010{\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000bHÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jª\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010\u0001J\u0007\u0010\u0001\u001a\u00020\u0006J\u0017\u0010\u0001\u001a\u00030\u00012\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010\u0001\u001a\u00030\u00012\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010)\"\u0004\b4\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010:\"\u0004\b>\u0010<R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010)\"\u0004\bL\u0010+R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010:\"\u0004\bR\u0010<R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010:\"\u0004\b\\\u0010<R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010:\"\u0004\b^\u0010<R\"\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010)\"\u0004\bf\u0010+R\u001c\u0010$\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010)\"\u0004\bh\u0010+R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010)\"\u0004\bj\u0010+¨\u0006\u0001"}, d2 = {"Lcom/transsion/shorttv/bean/OperateItem;", "Landroid/os/Parcelable;", "title", "", "type", "position", "", "deepLink", "banner", "Lcom/transsion/shorttv/bean/BannerBean;", "filters", "", "Lcom/transsion/shorttv/bean/FilterItem;", "subjects", "Lcom/transsion/shorttv/bean/AppointSubject;", "customData", "Lcom/transsion/shorttv/bean/CustomData;", "playListData", "Lcom/transsion/shorttv/bean/PlayListItem;", "feedsSubject", "Lcom/transsion/shorttv/bean/Subject;", "opId", "page", "Lcom/transsion/shorttv/bean/SingleImagePage;", "rankings", "rankingData", "Lcom/transsion/shorttv/bean/RankingData;", "rankingListData", "Lcom/transsion/shorttv/bean/RankingListData;", "liveList", "Lcom/transsion/shorttv/bean/LiveListItem;", "groups", "Lcom/transsion/shorttv/bean/Group;", "nonAdDelegate", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "pageName", "md5", "ops", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv/bean/BannerBean;Ljava/util/List;Ljava/util/List;Lcom/transsion/shorttv/bean/CustomData;Lcom/transsion/shorttv/bean/PlayListItem;Lcom/transsion/shorttv/bean/Subject;Ljava/lang/String;Lcom/transsion/shorttv/bean/SingleImagePage;Ljava/util/List;Lcom/transsion/shorttv/bean/RankingData;Lcom/transsion/shorttv/bean/RankingListData;Ljava/util/List;Ljava/util/List;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getType", "setType", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDeepLink", "setDeepLink", "getBanner", "()Lcom/transsion/shorttv/bean/BannerBean;", "setBanner", "(Lcom/transsion/shorttv/bean/BannerBean;)V", "getFilters", "()Ljava/util/List;", "setFilters", "(Ljava/util/List;)V", "getSubjects", "setSubjects", "getCustomData", "()Lcom/transsion/shorttv/bean/CustomData;", "setCustomData", "(Lcom/transsion/shorttv/bean/CustomData;)V", "getPlayListData", "()Lcom/transsion/shorttv/bean/PlayListItem;", "setPlayListData", "(Lcom/transsion/shorttv/bean/PlayListItem;)V", "getFeedsSubject", "()Lcom/transsion/shorttv/bean/Subject;", "setFeedsSubject", "(Lcom/transsion/shorttv/bean/Subject;)V", "getOpId", "setOpId", "getPage", "()Lcom/transsion/shorttv/bean/SingleImagePage;", "setPage", "(Lcom/transsion/shorttv/bean/SingleImagePage;)V", "getRankings", "setRankings", "getRankingData", "()Lcom/transsion/shorttv/bean/RankingData;", "setRankingData", "(Lcom/transsion/shorttv/bean/RankingData;)V", "getRankingListData", "()Lcom/transsion/shorttv/bean/RankingListData;", "setRankingListData", "(Lcom/transsion/shorttv/bean/RankingListData;)V", "getLiveList", "setLiveList", "getGroups", "setGroups", "getNonAdDelegate$annotations", "()V", "getNonAdDelegate", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "getPageName", "setPageName", "getMd5", "setMd5", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv/bean/BannerBean;Ljava/util/List;Ljava/util/List;Lcom/transsion/shorttv/bean/CustomData;Lcom/transsion/shorttv/bean/PlayListItem;Lcom/transsion/shorttv/bean/Subject;Ljava/lang/String;Lcom/transsion/shorttv/bean/SingleImagePage;Ljava/util/List;Lcom/transsion/shorttv/bean/RankingData;Lcom/transsion/shorttv/bean/RankingListData;Ljava/util/List;Ljava/util/List;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv/bean/OperateItem;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OperateItem implements Parcelable {
    public static final Parcelable.Creator<OperateItem> CREATOR = new a();
    private BannerBean banner;
    private CustomData customData;
    private String deepLink;
    private Subject feedsSubject;
    private List<FilterItem> filters;
    private List<Group> groups;
    private List<LiveListItem> liveList;
    private String md5;
    private transient BiddingNativeManager nonAdDelegate;
    private String opId;
    private transient String ops;
    private SingleImagePage page;
    private transient String pageName;
    private PlayListItem playListData;
    private Integer position;
    private RankingData rankingData;
    private RankingListData rankingListData;
    private List<? extends Subject> rankings;
    private List<AppointSubject> subjects;
    private String title;
    private String type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final OperateItem createFromParcel(Parcel parcel) {
            Integer num;
            BannerBean bannerBean;
            ArrayList arrayList;
            ArrayList arrayList2;
            CustomData customData;
            PlayListItem playListItem;
            SingleImagePage singleImagePage;
            ArrayList arrayList3;
            RankingData rankingData;
            RankingListData rankingListData;
            ArrayList arrayList4;
            ArrayList arrayList5;
            ArrayList arrayList6;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                bannerBean = null;
            } else {
                bannerBean = BannerBean.CREATOR.createFromParcel(parcel2);
            }
            BannerBean bannerBean2 = bannerBean;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(FilterItem.CREATOR.createFromParcel(parcel2));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() == 0) {
                customData = null;
            } else {
                customData = CustomData.CREATOR.createFromParcel(parcel2);
            }
            CustomData customData2 = customData;
            if (parcel.readInt() == 0) {
                playListItem = null;
            } else {
                playListItem = PlayListItem.CREATOR.createFromParcel(parcel2);
            }
            PlayListItem playListItem2 = playListItem;
            Subject subject = (Subject) parcel.readSerializable();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                singleImagePage = null;
            } else {
                singleImagePage = SingleImagePage.CREATOR.createFromParcel(parcel2);
            }
            SingleImagePage singleImagePage2 = singleImagePage;
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int readInt3 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(readInt3);
                int i13 = 0;
                while (i13 != readInt3) {
                    arrayList7.add(parcel.readSerializable());
                    i13++;
                    readInt3 = readInt3;
                }
                arrayList3 = arrayList7;
            }
            if (parcel.readInt() == 0) {
                rankingData = null;
            } else {
                rankingData = RankingData.CREATOR.createFromParcel(parcel2);
            }
            RankingData rankingData2 = rankingData;
            if (parcel.readInt() == 0) {
                rankingListData = null;
            } else {
                rankingListData = RankingListData.CREATOR.createFromParcel(parcel2);
            }
            RankingListData rankingListData2 = rankingListData;
            if (parcel.readInt() == 0) {
                arrayList5 = arrayList3;
                arrayList4 = null;
            } else {
                int readInt4 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(readInt4);
                arrayList5 = arrayList3;
                int i14 = 0;
                while (i14 != readInt4) {
                    arrayList8.add(LiveListItem.CREATOR.createFromParcel(parcel2));
                    i14++;
                    readInt4 = readInt4;
                }
                arrayList4 = arrayList8;
            }
            if (parcel.readInt() == 0) {
                arrayList6 = null;
            } else {
                int readInt5 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(readInt5);
                int i15 = 0;
                while (i15 != readInt5) {
                    arrayList9.add(parcel.readSerializable());
                    i15++;
                    Parcel parcel3 = parcel;
                }
                arrayList6 = arrayList9;
            }
            return new OperateItem(readString, readString2, num, readString3, bannerBean2, arrayList, arrayList2, customData2, playListItem2, subject, readString4, singleImagePage2, arrayList5, rankingData2, rankingListData2, arrayList4, arrayList6, (BiddingNativeManager) null, parcel.readString(), parcel.readString(), parcel.readString(), 131072, (DefaultConstructorMarker) null);
        }

        /* renamed from: b */
        public final OperateItem[] newArray(int i11) {
            return new OperateItem[i11];
        }
    }

    public OperateItem() {
        this((String) null, (String) null, (Integer) null, (String) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (PlayListItem) null, (Subject) null, (String) null, (SingleImagePage) null, (List) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (BiddingNativeManager) null, (String) null, (String) null, (String) null, 2097151, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ OperateItem copy$default(OperateItem operateItem, String str, String str2, Integer num, String str3, BannerBean bannerBean, List list, List list2, CustomData customData2, PlayListItem playListItem, Subject subject, String str4, SingleImagePage singleImagePage, List list3, RankingData rankingData2, RankingListData rankingListData2, List list4, List list5, BiddingNativeManager biddingNativeManager, String str5, String str6, String str7, int i11, Object obj) {
        OperateItem operateItem2 = operateItem;
        int i12 = i11;
        return operateItem.copy((i12 & 1) != 0 ? operateItem2.title : str, (i12 & 2) != 0 ? operateItem2.type : str2, (i12 & 4) != 0 ? operateItem2.position : num, (i12 & 8) != 0 ? operateItem2.deepLink : str3, (i12 & 16) != 0 ? operateItem2.banner : bannerBean, (i12 & 32) != 0 ? operateItem2.filters : list, (i12 & 64) != 0 ? operateItem2.subjects : list2, (i12 & 128) != 0 ? operateItem2.customData : customData2, (i12 & 256) != 0 ? operateItem2.playListData : playListItem, (i12 & 512) != 0 ? operateItem2.feedsSubject : subject, (i12 & 1024) != 0 ? operateItem2.opId : str4, (i12 & 2048) != 0 ? operateItem2.page : singleImagePage, (i12 & 4096) != 0 ? operateItem2.rankings : list3, (i12 & 8192) != 0 ? operateItem2.rankingData : rankingData2, (i12 & 16384) != 0 ? operateItem2.rankingListData : rankingListData2, (i12 & 32768) != 0 ? operateItem2.liveList : list4, (i12 & 65536) != 0 ? operateItem2.groups : list5, (i12 & 131072) != 0 ? operateItem2.nonAdDelegate : biddingNativeManager, (i12 & 262144) != 0 ? operateItem2.pageName : str5, (i12 & 524288) != 0 ? operateItem2.md5 : str6, (i12 & 1048576) != 0 ? operateItem2.ops : str7);
    }

    public final String component1() {
        return this.title;
    }

    public final Subject component10() {
        return this.feedsSubject;
    }

    public final String component11() {
        return this.opId;
    }

    public final SingleImagePage component12() {
        return this.page;
    }

    public final List<Subject> component13() {
        return this.rankings;
    }

    public final RankingData component14() {
        return this.rankingData;
    }

    public final RankingListData component15() {
        return this.rankingListData;
    }

    public final List<LiveListItem> component16() {
        return this.liveList;
    }

    public final List<Group> component17() {
        return this.groups;
    }

    public final BiddingNativeManager component18() {
        return this.nonAdDelegate;
    }

    public final String component19() {
        return this.pageName;
    }

    public final String component2() {
        return this.type;
    }

    public final String component20() {
        return this.md5;
    }

    public final String component21() {
        return this.ops;
    }

    public final Integer component3() {
        return this.position;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final BannerBean component5() {
        return this.banner;
    }

    public final List<FilterItem> component6() {
        return this.filters;
    }

    public final List<AppointSubject> component7() {
        return this.subjects;
    }

    public final CustomData component8() {
        return this.customData;
    }

    public final PlayListItem component9() {
        return this.playListData;
    }

    public final OperateItem copy(String str, String str2, Integer num, String str3, BannerBean bannerBean, List<FilterItem> list, List<AppointSubject> list2, CustomData customData2, PlayListItem playListItem, Subject subject, String str4, SingleImagePage singleImagePage, List<? extends Subject> list3, RankingData rankingData2, RankingListData rankingListData2, List<LiveListItem> list4, List<Group> list5, BiddingNativeManager biddingNativeManager, String str5, String str6, String str7) {
        return new OperateItem(str, str2, num, str3, bannerBean, list, list2, customData2, playListItem, subject, str4, singleImagePage, list3, rankingData2, rankingListData2, list4, list5, biddingNativeManager, str5, str6, str7);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperateItem)) {
            return false;
        }
        OperateItem operateItem = (OperateItem) obj;
        if (Intrinsics.c(this.title, operateItem.title) && Intrinsics.c(this.type, operateItem.type) && Intrinsics.c(this.position, operateItem.position) && Intrinsics.c(this.deepLink, operateItem.deepLink) && Intrinsics.c(this.banner, operateItem.banner) && Intrinsics.c(this.filters, operateItem.filters) && Intrinsics.c(this.subjects, operateItem.subjects) && Intrinsics.c(this.customData, operateItem.customData) && Intrinsics.c(this.playListData, operateItem.playListData) && Intrinsics.c(this.feedsSubject, operateItem.feedsSubject) && Intrinsics.c(this.opId, operateItem.opId) && Intrinsics.c(this.page, operateItem.page) && Intrinsics.c(this.rankings, operateItem.rankings) && Intrinsics.c(this.rankingData, operateItem.rankingData) && Intrinsics.c(this.rankingListData, operateItem.rankingListData) && Intrinsics.c(this.liveList, operateItem.liveList) && Intrinsics.c(this.groups, operateItem.groups) && Intrinsics.c(this.nonAdDelegate, operateItem.nonAdDelegate) && Intrinsics.c(this.pageName, operateItem.pageName) && Intrinsics.c(this.md5, operateItem.md5) && Intrinsics.c(this.ops, operateItem.ops)) {
            return true;
        }
        return false;
    }

    public final BannerBean getBanner() {
        return this.banner;
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Subject getFeedsSubject() {
        return this.feedsSubject;
    }

    public final List<FilterItem> getFilters() {
        return this.filters;
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final List<LiveListItem> getLiveList() {
        return this.liveList;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOpId() {
        return this.opId;
    }

    public final String getOps() {
        return this.ops;
    }

    public final SingleImagePage getPage() {
        return this.page;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final PlayListItem getPlayListData() {
        return this.playListData;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final RankingData getRankingData() {
        return this.rankingData;
    }

    public final RankingListData getRankingListData() {
        return this.rankingListData;
    }

    public final List<Subject> getRankings() {
        return this.rankings;
    }

    public final List<AppointSubject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        String str = this.title;
        int i31 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i32 = i11 * 31;
        String str2 = this.type;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i33 = (i32 + i12) * 31;
        Integer num = this.position;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i34 = (i33 + i13) * 31;
        String str3 = this.deepLink;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i35 = (i34 + i14) * 31;
        BannerBean bannerBean = this.banner;
        if (bannerBean == null) {
            i15 = 0;
        } else {
            i15 = bannerBean.hashCode();
        }
        int i36 = (i35 + i15) * 31;
        List<FilterItem> list = this.filters;
        if (list == null) {
            i16 = 0;
        } else {
            i16 = list.hashCode();
        }
        int i37 = (i36 + i16) * 31;
        List<AppointSubject> list2 = this.subjects;
        if (list2 == null) {
            i17 = 0;
        } else {
            i17 = list2.hashCode();
        }
        int i38 = (i37 + i17) * 31;
        CustomData customData2 = this.customData;
        if (customData2 == null) {
            i18 = 0;
        } else {
            i18 = customData2.hashCode();
        }
        int i39 = (i38 + i18) * 31;
        PlayListItem playListItem = this.playListData;
        if (playListItem == null) {
            i19 = 0;
        } else {
            i19 = playListItem.hashCode();
        }
        int i40 = (i39 + i19) * 31;
        Subject subject = this.feedsSubject;
        if (subject == null) {
            i20 = 0;
        } else {
            i20 = subject.hashCode();
        }
        int i41 = (i40 + i20) * 31;
        String str4 = this.opId;
        if (str4 == null) {
            i21 = 0;
        } else {
            i21 = str4.hashCode();
        }
        int i42 = (i41 + i21) * 31;
        SingleImagePage singleImagePage = this.page;
        if (singleImagePage == null) {
            i22 = 0;
        } else {
            i22 = singleImagePage.hashCode();
        }
        int i43 = (i42 + i22) * 31;
        List<? extends Subject> list3 = this.rankings;
        if (list3 == null) {
            i23 = 0;
        } else {
            i23 = list3.hashCode();
        }
        int i44 = (i43 + i23) * 31;
        RankingData rankingData2 = this.rankingData;
        if (rankingData2 == null) {
            i24 = 0;
        } else {
            i24 = rankingData2.hashCode();
        }
        int i45 = (i44 + i24) * 31;
        RankingListData rankingListData2 = this.rankingListData;
        if (rankingListData2 == null) {
            i25 = 0;
        } else {
            i25 = rankingListData2.hashCode();
        }
        int i46 = (i45 + i25) * 31;
        List<LiveListItem> list4 = this.liveList;
        if (list4 == null) {
            i26 = 0;
        } else {
            i26 = list4.hashCode();
        }
        int i47 = (i46 + i26) * 31;
        List<Group> list5 = this.groups;
        if (list5 == null) {
            i27 = 0;
        } else {
            i27 = list5.hashCode();
        }
        int i48 = (i47 + i27) * 31;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        if (biddingNativeManager == null) {
            i28 = 0;
        } else {
            i28 = biddingNativeManager.hashCode();
        }
        int i49 = (i48 + i28) * 31;
        String str5 = this.pageName;
        if (str5 == null) {
            i29 = 0;
        } else {
            i29 = str5.hashCode();
        }
        int i50 = (i49 + i29) * 31;
        String str6 = this.md5;
        if (str6 == null) {
            i30 = 0;
        } else {
            i30 = str6.hashCode();
        }
        int i51 = (i50 + i30) * 31;
        String str7 = this.ops;
        if (str7 != null) {
            i31 = str7.hashCode();
        }
        return i51 + i31;
    }

    public final void setBanner(BannerBean bannerBean) {
        this.banner = bannerBean;
    }

    public final void setCustomData(CustomData customData2) {
        this.customData = customData2;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setFeedsSubject(Subject subject) {
        this.feedsSubject = subject;
    }

    public final void setFilters(List<FilterItem> list) {
        this.filters = list;
    }

    public final void setGroups(List<Group> list) {
        this.groups = list;
    }

    public final void setLiveList(List<LiveListItem> list) {
        this.liveList = list;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOpId(String str) {
        this.opId = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPage(SingleImagePage singleImagePage) {
        this.page = singleImagePage;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setPlayListData(PlayListItem playListItem) {
        this.playListData = playListItem;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setRankingData(RankingData rankingData2) {
        this.rankingData = rankingData2;
    }

    public final void setRankingListData(RankingListData rankingListData2) {
        this.rankingListData = rankingListData2;
    }

    public final void setRankings(List<? extends Subject> list) {
        this.rankings = list;
    }

    public final void setSubjects(List<AppointSubject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.type;
        Integer num = this.position;
        String str3 = this.deepLink;
        BannerBean bannerBean = this.banner;
        List<FilterItem> list = this.filters;
        List<AppointSubject> list2 = this.subjects;
        CustomData customData2 = this.customData;
        PlayListItem playListItem = this.playListData;
        Subject subject = this.feedsSubject;
        String str4 = this.opId;
        SingleImagePage singleImagePage = this.page;
        List<? extends Subject> list3 = this.rankings;
        RankingData rankingData2 = this.rankingData;
        RankingListData rankingListData2 = this.rankingListData;
        List<LiveListItem> list4 = this.liveList;
        List<Group> list5 = this.groups;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        String str5 = this.pageName;
        String str6 = this.md5;
        String str7 = this.ops;
        return "OperateItem(title=" + str + ", type=" + str2 + ", position=" + num + ", deepLink=" + str3 + ", banner=" + bannerBean + ", filters=" + list + ", subjects=" + list2 + ", customData=" + customData2 + ", playListData=" + playListItem + ", feedsSubject=" + subject + ", opId=" + str4 + ", page=" + singleImagePage + ", rankings=" + list3 + ", rankingData=" + rankingData2 + ", rankingListData=" + rankingListData2 + ", liveList=" + list4 + ", groups=" + list5 + ", nonAdDelegate=" + biddingNativeManager + ", pageName=" + str5 + ", md5=" + str6 + ", ops=" + str7 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        parcel.writeString(this.type);
        Integer num = this.position;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.deepLink);
        BannerBean bannerBean = this.banner;
        if (bannerBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bannerBean.writeToParcel(parcel, i11);
        }
        List<FilterItem> list = this.filters;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (FilterItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        List<AppointSubject> list2 = this.subjects;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (AppointSubject writeSerializable : list2) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        CustomData customData2 = this.customData;
        if (customData2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            customData2.writeToParcel(parcel, i11);
        }
        PlayListItem playListItem = this.playListData;
        if (playListItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            playListItem.writeToParcel(parcel, i11);
        }
        parcel.writeSerializable(this.feedsSubject);
        parcel.writeString(this.opId);
        SingleImagePage singleImagePage = this.page;
        if (singleImagePage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            singleImagePage.writeToParcel(parcel, i11);
        }
        List<? extends Subject> list3 = this.rankings;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            for (Serializable writeSerializable2 : list3) {
                parcel.writeSerializable(writeSerializable2);
            }
        }
        RankingData rankingData2 = this.rankingData;
        if (rankingData2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rankingData2.writeToParcel(parcel, i11);
        }
        RankingListData rankingListData2 = this.rankingListData;
        if (rankingListData2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rankingListData2.writeToParcel(parcel, i11);
        }
        List<LiveListItem> list4 = this.liveList;
        if (list4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list4.size());
            for (LiveListItem writeToParcel2 : list4) {
                writeToParcel2.writeToParcel(parcel, i11);
            }
        }
        List<Group> list5 = this.groups;
        if (list5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list5.size());
            for (Group writeSerializable3 : list5) {
                parcel.writeSerializable(writeSerializable3);
            }
        }
        parcel.writeString(this.pageName);
        parcel.writeString(this.md5);
        parcel.writeString(this.ops);
    }

    public OperateItem(String str, String str2, Integer num, String str3, BannerBean bannerBean, List<FilterItem> list, List<AppointSubject> list2, CustomData customData2, PlayListItem playListItem, Subject subject, String str4, SingleImagePage singleImagePage, List<? extends Subject> list3, RankingData rankingData2, RankingListData rankingListData2, List<LiveListItem> list4, List<Group> list5, BiddingNativeManager biddingNativeManager, String str5, String str6, String str7) {
        this.title = str;
        this.type = str2;
        this.position = num;
        this.deepLink = str3;
        this.banner = bannerBean;
        this.filters = list;
        this.subjects = list2;
        this.customData = customData2;
        this.playListData = playListItem;
        this.feedsSubject = subject;
        this.opId = str4;
        this.page = singleImagePage;
        this.rankings = list3;
        this.rankingData = rankingData2;
        this.rankingListData = rankingListData2;
        this.liveList = list4;
        this.groups = list5;
        this.nonAdDelegate = biddingNativeManager;
        this.pageName = str5;
        this.md5 = str6;
        this.ops = str7;
    }

    public static /* synthetic */ void getNonAdDelegate$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ OperateItem(java.lang.String r23, java.lang.String r24, java.lang.Integer r25, java.lang.String r26, com.transsion.shorttv.bean.BannerBean r27, java.util.List r28, java.util.List r29, com.transsion.shorttv.bean.CustomData r30, com.transsion.shorttv.bean.PlayListItem r31, com.transsion.shorttv.bean.Subject r32, java.lang.String r33, com.transsion.shorttv.bean.SingleImagePage r34, java.util.List r35, com.transsion.shorttv.bean.RankingData r36, com.transsion.shorttv.bean.RankingListData r37, java.util.List r38, java.util.List r39, com.transsion.ad.bidding.nativead.BiddingNativeManager r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
        /*
            r22 = this;
            r0 = r44
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r23
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r2 = r24
        L_0x0013:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x001d
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x001f
        L_0x001d:
            r3 = r25
        L_0x001f:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0025
            r4 = 0
            goto L_0x0027
        L_0x0025:
            r4 = r26
        L_0x0027:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002d
            r6 = 0
            goto L_0x002f
        L_0x002d:
            r6 = r27
        L_0x002f:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0035
            r7 = 0
            goto L_0x0037
        L_0x0035:
            r7 = r28
        L_0x0037:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003d
            r8 = 0
            goto L_0x003f
        L_0x003d:
            r8 = r29
        L_0x003f:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0045
            r9 = 0
            goto L_0x0047
        L_0x0045:
            r9 = r30
        L_0x0047:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004d
            r10 = 0
            goto L_0x004f
        L_0x004d:
            r10 = r31
        L_0x004f:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0055
            r11 = 0
            goto L_0x0057
        L_0x0055:
            r11 = r32
        L_0x0057:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005d
            r12 = 0
            goto L_0x005f
        L_0x005d:
            r12 = r33
        L_0x005f:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0065
            r13 = 0
            goto L_0x0067
        L_0x0065:
            r13 = r34
        L_0x0067:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006d
            r14 = 0
            goto L_0x006f
        L_0x006d:
            r14 = r35
        L_0x006f:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0075
            r15 = 0
            goto L_0x0077
        L_0x0075:
            r15 = r36
        L_0x0077:
            r5 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L_0x007d
            r5 = 0
            goto L_0x007f
        L_0x007d:
            r5 = r37
        L_0x007f:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0089
            r16 = 0
            goto L_0x008b
        L_0x0089:
            r16 = r38
        L_0x008b:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0094
            r17 = 0
            goto L_0x0096
        L_0x0094:
            r17 = r39
        L_0x0096:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009f
            r18 = 0
            goto L_0x00a1
        L_0x009f:
            r18 = r40
        L_0x00a1:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00aa
            r19 = 0
            goto L_0x00ac
        L_0x00aa:
            r19 = r41
        L_0x00ac:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b5
            r20 = 0
            goto L_0x00b7
        L_0x00b5:
            r20 = r42
        L_0x00b7:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r21
            if (r0 == 0) goto L_0x00bf
            r0 = 0
            goto L_0x00c1
        L_0x00bf:
            r0 = r43
        L_0x00c1:
            r23 = r22
            r24 = r1
            r25 = r2
            r26 = r3
            r27 = r4
            r28 = r6
            r29 = r7
            r30 = r8
            r31 = r9
            r32 = r10
            r33 = r11
            r34 = r12
            r35 = r13
            r36 = r14
            r37 = r15
            r38 = r5
            r39 = r16
            r40 = r17
            r41 = r18
            r42 = r19
            r43 = r20
            r44 = r0
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.bean.OperateItem.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, com.transsion.shorttv.bean.BannerBean, java.util.List, java.util.List, com.transsion.shorttv.bean.CustomData, com.transsion.shorttv.bean.PlayListItem, com.transsion.shorttv.bean.Subject, java.lang.String, com.transsion.shorttv.bean.SingleImagePage, java.util.List, com.transsion.shorttv.bean.RankingData, com.transsion.shorttv.bean.RankingListData, java.util.List, java.util.List, com.transsion.ad.bidding.nativead.BiddingNativeManager, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
