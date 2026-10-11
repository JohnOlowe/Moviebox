package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000¯\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B«\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000f\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000f\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000f\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105¢\u0006\u0004\b6\u00107J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010?J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010?J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010?J\f\u0010 \u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010¡\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0012\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0012\u0010¨\u0001\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000fHÆ\u0003J\u0012\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000fHÆ\u0003J\u0012\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000fHÆ\u0003J\u0012\u0010«\u0001\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000fHÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\u0012\u0010­\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u000fHÆ\u0003J\u0012\u0010®\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000fHÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u000105HÆ\u0003J´\u0003\u0010·\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000f2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000f2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u000f2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u000105HÆ\u0001¢\u0006\u0003\u0010¸\u0001J\u0007\u0010¹\u0001\u001a\u00020\u0006J\u0017\u0010º\u0001\u001a\u00030»\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010½\u0001HÖ\u0003J\n\u0010¾\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010¿\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010B\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00109\"\u0004\bF\u0010;R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00109\"\u0004\bH\u0010;R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010B\u001a\u0004\bI\u0010?\"\u0004\bJ\u0010AR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010B\u001a\u0004\bK\u0010?\"\u0004\bL\u0010AR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010R\"\u0004\bV\u0010TR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010R\"\u0004\bl\u0010TR\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010R\"\u0004\bn\u0010TR\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010R\"\u0004\bp\u0010TR\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010R\"\u0004\br\u0010TR\u001c\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010R\"\u0004\bx\u0010TR\"\u0010(\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010R\"\u0004\bz\u0010TR\u001c\u0010*\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u00109\"\u0004\b|\u0010;R\u001d\u0010+\u001a\u0004\u0018\u00010,X\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b}\u0010~\"\u0005\b\u0010\u0001R(\u0010-\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u001a\n\u0000\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001e\u0010/\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0001\u00109\"\u0005\b\u0001\u0010;R\u001e\u00100\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0001\u00109\"\u0005\b\u0001\u0010;R \u00101\u001a\u0004\u0018\u00010\u0000X\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R(\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u001a\n\u0000\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R \u00104\u001a\u0004\u0018\u000105X\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006Å\u0001"}, d2 = {"Lcom/transsion/home/bean/OperateItem;", "Landroid/os/Parcelable;", "title", "", "type", "position", "", "deepLink", "opId", "version", "enableDedup", "currentPage", "banner", "Lcom/transsion/home/bean/BannerBean;", "filters", "", "Lcom/transsion/home/bean/FilterItem;", "subjects", "Lcom/transsion/home/bean/AppointSubject;", "customData", "Lcom/transsion/home/bean/CustomData;", "feedsSubject", "Lcom/transsion/moviedetailapi/bean/Subject;", "page", "Lcom/transsion/home/bean/SingleImagePage;", "rankingData", "Lcom/transsion/home/bean/RankingData;", "rankingListData", "Lcom/transsion/home/bean/RankingListData;", "liveList", "Lcom/transsion/home/bean/LiveListItem;", "groups", "Lcom/transsion/moviedetailapi/bean/Group;", "rankings", "postData", "Lcom/transsion/home/bean/BffCommonOpData;", "feedsUGCVideo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "contentList", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "hashtagList", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "styleTemplate", "remindData", "Lcom/transsion/memberapi/MemberRemindData;", "nonAdDelegate", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "md5", "ops", "originalOperateItem", "homePreferencesConfig", "Lcom/transsion/home/bean/HomePreferencesConfig;", "tvChannelItem", "Lcom/transsion/home/tv/bean/TvChannelItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/transsion/home/bean/BannerBean;Ljava/util/List;Ljava/util/List;Lcom/transsion/home/bean/CustomData;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/home/bean/SingleImagePage;Lcom/transsion/home/bean/RankingData;Lcom/transsion/home/bean/RankingListData;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/transsion/memberapi/MemberRemindData;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/bean/OperateItem;Lcom/transsion/home/bean/HomePreferencesConfig;Lcom/transsion/home/tv/bean/TvChannelItem;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getType", "setType", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDeepLink", "setDeepLink", "getOpId", "setOpId", "getVersion", "setVersion", "getEnableDedup", "setEnableDedup", "getCurrentPage", "setCurrentPage", "getBanner", "()Lcom/transsion/home/bean/BannerBean;", "setBanner", "(Lcom/transsion/home/bean/BannerBean;)V", "getFilters", "()Ljava/util/List;", "setFilters", "(Ljava/util/List;)V", "getSubjects", "setSubjects", "getCustomData", "()Lcom/transsion/home/bean/CustomData;", "setCustomData", "(Lcom/transsion/home/bean/CustomData;)V", "getFeedsSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "setFeedsSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getPage", "()Lcom/transsion/home/bean/SingleImagePage;", "setPage", "(Lcom/transsion/home/bean/SingleImagePage;)V", "getRankingData", "()Lcom/transsion/home/bean/RankingData;", "setRankingData", "(Lcom/transsion/home/bean/RankingData;)V", "getRankingListData", "()Lcom/transsion/home/bean/RankingListData;", "setRankingListData", "(Lcom/transsion/home/bean/RankingListData;)V", "getLiveList", "setLiveList", "getGroups", "setGroups", "getRankings", "setRankings", "getPostData", "setPostData", "getFeedsUGCVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "setFeedsUGCVideo", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "getContentList", "setContentList", "getHashtagList", "setHashtagList", "getStyleTemplate", "setStyleTemplate", "getRemindData", "()Lcom/transsion/memberapi/MemberRemindData;", "setRemindData", "(Lcom/transsion/memberapi/MemberRemindData;)V", "getNonAdDelegate$annotations", "()V", "getNonAdDelegate", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "getMd5", "setMd5", "getOps", "setOps", "getOriginalOperateItem", "()Lcom/transsion/home/bean/OperateItem;", "setOriginalOperateItem", "(Lcom/transsion/home/bean/OperateItem;)V", "getHomePreferencesConfig$annotations", "getHomePreferencesConfig", "()Lcom/transsion/home/bean/HomePreferencesConfig;", "setHomePreferencesConfig", "(Lcom/transsion/home/bean/HomePreferencesConfig;)V", "getTvChannelItem", "()Lcom/transsion/home/tv/bean/TvChannelItem;", "setTvChannelItem", "(Lcom/transsion/home/tv/bean/TvChannelItem;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/transsion/home/bean/BannerBean;Ljava/util/List;Ljava/util/List;Lcom/transsion/home/bean/CustomData;Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/home/bean/SingleImagePage;Lcom/transsion/home/bean/RankingData;Lcom/transsion/home/bean/RankingListData;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/transsion/memberapi/MemberRemindData;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/home/bean/OperateItem;Lcom/transsion/home/bean/HomePreferencesConfig;Lcom/transsion/home/tv/bean/TvChannelItem;)Lcom/transsion/home/bean/OperateItem;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OperateItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<OperateItem> CREATOR = new a();
    private BannerBean banner;
    private List<UGCContent> contentList;
    private Integer currentPage;
    private CustomData customData;
    private String deepLink;
    private Integer enableDedup;
    private Subject feedsSubject;
    private UGCVideo feedsUGCVideo;
    private List<FilterItem> filters;
    private List<Group> groups;
    private List<UGCVideoHashTag> hashtagList;
    private transient HomePreferencesConfig homePreferencesConfig;
    private List<LiveListItem> liveList;
    private String md5;
    private transient BiddingNativeManager nonAdDelegate;
    private String opId;
    private transient String ops;
    private transient OperateItem originalOperateItem;
    private SingleImagePage page;
    private Integer position;
    private List<BffCommonOpData> postData;
    private RankingData rankingData;
    private RankingListData rankingListData;
    private List<? extends Subject> rankings;
    private MemberRemindData remindData;
    private String styleTemplate;
    private List<AppointSubject> subjects;
    private String title;
    private TvChannelItem tvChannelItem;
    private String type;
    private String version;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final OperateItem createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            BannerBean bannerBean;
            ArrayList arrayList;
            ArrayList arrayList2;
            CustomData customData;
            SingleImagePage singleImagePage;
            RankingData rankingData;
            RankingListData rankingListData;
            ArrayList arrayList3;
            Subject subject;
            ArrayList arrayList4;
            ArrayList arrayList5;
            ArrayList arrayList6;
            CustomData customData2;
            ArrayList arrayList7;
            ArrayList arrayList8;
            ArrayList arrayList9;
            OperateItem operateItem;
            TvChannelItem tvChannelItem;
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
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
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
            CustomData customData3 = customData;
            Subject subject2 = (Subject) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                singleImagePage = null;
            } else {
                singleImagePage = SingleImagePage.CREATOR.createFromParcel(parcel2);
            }
            SingleImagePage singleImagePage2 = singleImagePage;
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
                subject = subject2;
                arrayList3 = null;
            } else {
                int readInt3 = parcel.readInt();
                ArrayList arrayList10 = new ArrayList(readInt3);
                subject = subject2;
                int i13 = 0;
                while (i13 != readInt3) {
                    arrayList10.add(LiveListItem.CREATOR.createFromParcel(parcel2));
                    i13++;
                    readInt3 = readInt3;
                }
                arrayList3 = arrayList10;
            }
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int readInt4 = parcel.readInt();
                ArrayList arrayList11 = new ArrayList(readInt4);
                int i14 = 0;
                while (i14 != readInt4) {
                    arrayList11.add(parcel.readSerializable());
                    i14++;
                    readInt4 = readInt4;
                }
                arrayList4 = arrayList11;
            }
            if (parcel.readInt() == 0) {
                arrayList5 = null;
            } else {
                int readInt5 = parcel.readInt();
                ArrayList arrayList12 = new ArrayList(readInt5);
                int i15 = 0;
                while (i15 != readInt5) {
                    arrayList12.add(parcel.readSerializable());
                    i15++;
                    readInt5 = readInt5;
                }
                arrayList5 = arrayList12;
            }
            if (parcel.readInt() == 0) {
                arrayList6 = null;
            } else {
                int readInt6 = parcel.readInt();
                ArrayList arrayList13 = new ArrayList(readInt6);
                int i16 = 0;
                while (i16 != readInt6) {
                    arrayList13.add(BffCommonOpData.CREATOR.createFromParcel(parcel2));
                    i16++;
                    readInt6 = readInt6;
                }
                arrayList6 = arrayList13;
            }
            UGCVideo uGCVideo = (UGCVideo) parcel.readSerializable();
            Class<OperateItem> cls = OperateItem.class;
            if (parcel.readInt() == 0) {
                customData2 = customData3;
                arrayList7 = null;
            } else {
                int readInt7 = parcel.readInt();
                ArrayList arrayList14 = new ArrayList(readInt7);
                customData2 = customData3;
                int i17 = 0;
                while (i17 != readInt7) {
                    arrayList14.add(parcel2.readParcelable(cls.getClassLoader()));
                    i17++;
                    readInt7 = readInt7;
                }
                arrayList7 = arrayList14;
            }
            if (parcel.readInt() == 0) {
                arrayList8 = arrayList7;
                arrayList9 = null;
            } else {
                int readInt8 = parcel.readInt();
                ArrayList arrayList15 = new ArrayList(readInt8);
                arrayList8 = arrayList7;
                int i18 = 0;
                while (i18 != readInt8) {
                    arrayList15.add(parcel2.readParcelable(cls.getClassLoader()));
                    i18++;
                    readInt8 = readInt8;
                }
                arrayList9 = arrayList15;
            }
            String readString6 = parcel.readString();
            MemberRemindData memberRemindData = (MemberRemindData) parcel.readSerializable();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            if (parcel.readInt() == 0) {
                operateItem = null;
            } else {
                operateItem = OperateItem.CREATOR.createFromParcel(parcel2);
            }
            OperateItem operateItem2 = operateItem;
            if (parcel.readInt() == 0) {
                tvChannelItem = null;
            } else {
                tvChannelItem = TvChannelItem.CREATOR.createFromParcel(parcel2);
            }
            return new OperateItem(readString, readString2, num, readString3, readString4, readString5, num2, num3, bannerBean2, arrayList, arrayList2, customData2, subject, singleImagePage2, rankingData2, rankingListData2, arrayList3, arrayList4, arrayList5, arrayList6, uGCVideo, arrayList8, arrayList9, readString6, memberRemindData, (BiddingNativeManager) null, readString7, readString8, operateItem2, (HomePreferencesConfig) null, tvChannelItem, 570425344, (DefaultConstructorMarker) null);
        }

        /* renamed from: b */
        public final OperateItem[] newArray(int i11) {
            return new OperateItem[i11];
        }
    }

    public OperateItem() {
        this((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, Integer.MAX_VALUE, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ OperateItem copy$default(OperateItem operateItem, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, BannerBean bannerBean, List list, List list2, CustomData customData2, Subject subject, SingleImagePage singleImagePage, RankingData rankingData2, RankingListData rankingListData2, List list3, List list4, List list5, List list6, UGCVideo uGCVideo, List list7, List list8, String str6, MemberRemindData memberRemindData, BiddingNativeManager biddingNativeManager, String str7, String str8, OperateItem operateItem2, HomePreferencesConfig homePreferencesConfig2, TvChannelItem tvChannelItem2, int i11, Object obj) {
        OperateItem operateItem3 = operateItem;
        int i12 = i11;
        return operateItem.copy((i12 & 1) != 0 ? operateItem3.title : str, (i12 & 2) != 0 ? operateItem3.type : str2, (i12 & 4) != 0 ? operateItem3.position : num, (i12 & 8) != 0 ? operateItem3.deepLink : str3, (i12 & 16) != 0 ? operateItem3.opId : str4, (i12 & 32) != 0 ? operateItem3.version : str5, (i12 & 64) != 0 ? operateItem3.enableDedup : num2, (i12 & 128) != 0 ? operateItem3.currentPage : num3, (i12 & 256) != 0 ? operateItem3.banner : bannerBean, (i12 & 512) != 0 ? operateItem3.filters : list, (i12 & 1024) != 0 ? operateItem3.subjects : list2, (i12 & 2048) != 0 ? operateItem3.customData : customData2, (i12 & 4096) != 0 ? operateItem3.feedsSubject : subject, (i12 & 8192) != 0 ? operateItem3.page : singleImagePage, (i12 & 16384) != 0 ? operateItem3.rankingData : rankingData2, (i12 & 32768) != 0 ? operateItem3.rankingListData : rankingListData2, (i12 & 65536) != 0 ? operateItem3.liveList : list3, (i12 & 131072) != 0 ? operateItem3.groups : list4, (i12 & 262144) != 0 ? operateItem3.rankings : list5, (i12 & 524288) != 0 ? operateItem3.postData : list6, (i12 & 1048576) != 0 ? operateItem3.feedsUGCVideo : uGCVideo, (i12 & 2097152) != 0 ? operateItem3.contentList : list7, (i12 & 4194304) != 0 ? operateItem3.hashtagList : list8, (i12 & 8388608) != 0 ? operateItem3.styleTemplate : str6, (i12 & 16777216) != 0 ? operateItem3.remindData : memberRemindData, (i12 & ASTNode.PCTX_STORED) != 0 ? operateItem3.nonAdDelegate : biddingNativeManager, (i12 & 67108864) != 0 ? operateItem3.md5 : str7, (i12 & ASTNode.NOJIT) != 0 ? operateItem3.ops : str8, (i12 & ASTNode.DEOP) != 0 ? operateItem3.originalOperateItem : operateItem2, (i12 & ASTNode.DISCARD) != 0 ? operateItem3.homePreferencesConfig : homePreferencesConfig2, (i12 & 1073741824) != 0 ? operateItem3.tvChannelItem : tvChannelItem2);
    }

    public final String component1() {
        return this.title;
    }

    public final List<FilterItem> component10() {
        return this.filters;
    }

    public final List<AppointSubject> component11() {
        return this.subjects;
    }

    public final CustomData component12() {
        return this.customData;
    }

    public final Subject component13() {
        return this.feedsSubject;
    }

    public final SingleImagePage component14() {
        return this.page;
    }

    public final RankingData component15() {
        return this.rankingData;
    }

    public final RankingListData component16() {
        return this.rankingListData;
    }

    public final List<LiveListItem> component17() {
        return this.liveList;
    }

    public final List<Group> component18() {
        return this.groups;
    }

    public final List<Subject> component19() {
        return this.rankings;
    }

    public final String component2() {
        return this.type;
    }

    public final List<BffCommonOpData> component20() {
        return this.postData;
    }

    public final UGCVideo component21() {
        return this.feedsUGCVideo;
    }

    public final List<UGCContent> component22() {
        return this.contentList;
    }

    public final List<UGCVideoHashTag> component23() {
        return this.hashtagList;
    }

    public final String component24() {
        return this.styleTemplate;
    }

    public final MemberRemindData component25() {
        return this.remindData;
    }

    public final BiddingNativeManager component26() {
        return this.nonAdDelegate;
    }

    public final String component27() {
        return this.md5;
    }

    public final String component28() {
        return this.ops;
    }

    public final OperateItem component29() {
        return this.originalOperateItem;
    }

    public final Integer component3() {
        return this.position;
    }

    public final HomePreferencesConfig component30() {
        return this.homePreferencesConfig;
    }

    public final TvChannelItem component31() {
        return this.tvChannelItem;
    }

    public final String component4() {
        return this.deepLink;
    }

    public final String component5() {
        return this.opId;
    }

    public final String component6() {
        return this.version;
    }

    public final Integer component7() {
        return this.enableDedup;
    }

    public final Integer component8() {
        return this.currentPage;
    }

    public final BannerBean component9() {
        return this.banner;
    }

    public final OperateItem copy(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, BannerBean bannerBean, List<FilterItem> list, List<AppointSubject> list2, CustomData customData2, Subject subject, SingleImagePage singleImagePage, RankingData rankingData2, RankingListData rankingListData2, List<LiveListItem> list3, List<Group> list4, List<? extends Subject> list5, List<BffCommonOpData> list6, UGCVideo uGCVideo, List<UGCContent> list7, List<UGCVideoHashTag> list8, String str6, MemberRemindData memberRemindData, BiddingNativeManager biddingNativeManager, String str7, String str8, OperateItem operateItem, HomePreferencesConfig homePreferencesConfig2, TvChannelItem tvChannelItem2) {
        return new OperateItem(str, str2, num, str3, str4, str5, num2, num3, bannerBean, list, list2, customData2, subject, singleImagePage, rankingData2, rankingListData2, list3, list4, list5, list6, uGCVideo, list7, list8, str6, memberRemindData, biddingNativeManager, str7, str8, operateItem, homePreferencesConfig2, tvChannelItem2);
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
        if (Intrinsics.c(this.title, operateItem.title) && Intrinsics.c(this.type, operateItem.type) && Intrinsics.c(this.position, operateItem.position) && Intrinsics.c(this.deepLink, operateItem.deepLink) && Intrinsics.c(this.opId, operateItem.opId) && Intrinsics.c(this.version, operateItem.version) && Intrinsics.c(this.enableDedup, operateItem.enableDedup) && Intrinsics.c(this.currentPage, operateItem.currentPage) && Intrinsics.c(this.banner, operateItem.banner) && Intrinsics.c(this.filters, operateItem.filters) && Intrinsics.c(this.subjects, operateItem.subjects) && Intrinsics.c(this.customData, operateItem.customData) && Intrinsics.c(this.feedsSubject, operateItem.feedsSubject) && Intrinsics.c(this.page, operateItem.page) && Intrinsics.c(this.rankingData, operateItem.rankingData) && Intrinsics.c(this.rankingListData, operateItem.rankingListData) && Intrinsics.c(this.liveList, operateItem.liveList) && Intrinsics.c(this.groups, operateItem.groups) && Intrinsics.c(this.rankings, operateItem.rankings) && Intrinsics.c(this.postData, operateItem.postData) && Intrinsics.c(this.feedsUGCVideo, operateItem.feedsUGCVideo) && Intrinsics.c(this.contentList, operateItem.contentList) && Intrinsics.c(this.hashtagList, operateItem.hashtagList) && Intrinsics.c(this.styleTemplate, operateItem.styleTemplate) && Intrinsics.c(this.remindData, operateItem.remindData) && Intrinsics.c(this.nonAdDelegate, operateItem.nonAdDelegate) && Intrinsics.c(this.md5, operateItem.md5) && Intrinsics.c(this.ops, operateItem.ops) && Intrinsics.c(this.originalOperateItem, operateItem.originalOperateItem) && Intrinsics.c(this.homePreferencesConfig, operateItem.homePreferencesConfig) && Intrinsics.c(this.tvChannelItem, operateItem.tvChannelItem)) {
            return true;
        }
        return false;
    }

    public final BannerBean getBanner() {
        return this.banner;
    }

    public final List<UGCContent> getContentList() {
        return this.contentList;
    }

    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Integer getEnableDedup() {
        return this.enableDedup;
    }

    public final Subject getFeedsSubject() {
        return this.feedsSubject;
    }

    public final UGCVideo getFeedsUGCVideo() {
        return this.feedsUGCVideo;
    }

    public final List<FilterItem> getFilters() {
        return this.filters;
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final List<UGCVideoHashTag> getHashtagList() {
        return this.hashtagList;
    }

    public final HomePreferencesConfig getHomePreferencesConfig() {
        return this.homePreferencesConfig;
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

    public final OperateItem getOriginalOperateItem() {
        return this.originalOperateItem;
    }

    public final SingleImagePage getPage() {
        return this.page;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final List<BffCommonOpData> getPostData() {
        return this.postData;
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

    public final MemberRemindData getRemindData() {
        return this.remindData;
    }

    public final String getStyleTemplate() {
        return this.styleTemplate;
    }

    public final List<AppointSubject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TvChannelItem getTvChannelItem() {
        return this.tvChannelItem;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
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
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        String str = this.title;
        int i41 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i42 = i11 * 31;
        String str2 = this.type;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i43 = (i42 + i12) * 31;
        Integer num = this.position;
        if (num == null) {
            i13 = 0;
        } else {
            i13 = num.hashCode();
        }
        int i44 = (i43 + i13) * 31;
        String str3 = this.deepLink;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i45 = (i44 + i14) * 31;
        String str4 = this.opId;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i46 = (i45 + i15) * 31;
        String str5 = this.version;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i47 = (i46 + i16) * 31;
        Integer num2 = this.enableDedup;
        if (num2 == null) {
            i17 = 0;
        } else {
            i17 = num2.hashCode();
        }
        int i48 = (i47 + i17) * 31;
        Integer num3 = this.currentPage;
        if (num3 == null) {
            i18 = 0;
        } else {
            i18 = num3.hashCode();
        }
        int i49 = (i48 + i18) * 31;
        BannerBean bannerBean = this.banner;
        if (bannerBean == null) {
            i19 = 0;
        } else {
            i19 = bannerBean.hashCode();
        }
        int i50 = (i49 + i19) * 31;
        List<FilterItem> list = this.filters;
        if (list == null) {
            i20 = 0;
        } else {
            i20 = list.hashCode();
        }
        int i51 = (i50 + i20) * 31;
        List<AppointSubject> list2 = this.subjects;
        if (list2 == null) {
            i21 = 0;
        } else {
            i21 = list2.hashCode();
        }
        int i52 = (i51 + i21) * 31;
        CustomData customData2 = this.customData;
        if (customData2 == null) {
            i22 = 0;
        } else {
            i22 = customData2.hashCode();
        }
        int i53 = (i52 + i22) * 31;
        Subject subject = this.feedsSubject;
        if (subject == null) {
            i23 = 0;
        } else {
            i23 = subject.hashCode();
        }
        int i54 = (i53 + i23) * 31;
        SingleImagePage singleImagePage = this.page;
        if (singleImagePage == null) {
            i24 = 0;
        } else {
            i24 = singleImagePage.hashCode();
        }
        int i55 = (i54 + i24) * 31;
        RankingData rankingData2 = this.rankingData;
        if (rankingData2 == null) {
            i25 = 0;
        } else {
            i25 = rankingData2.hashCode();
        }
        int i56 = (i55 + i25) * 31;
        RankingListData rankingListData2 = this.rankingListData;
        if (rankingListData2 == null) {
            i26 = 0;
        } else {
            i26 = rankingListData2.hashCode();
        }
        int i57 = (i56 + i26) * 31;
        List<LiveListItem> list3 = this.liveList;
        if (list3 == null) {
            i27 = 0;
        } else {
            i27 = list3.hashCode();
        }
        int i58 = (i57 + i27) * 31;
        List<Group> list4 = this.groups;
        if (list4 == null) {
            i28 = 0;
        } else {
            i28 = list4.hashCode();
        }
        int i59 = (i58 + i28) * 31;
        List<? extends Subject> list5 = this.rankings;
        if (list5 == null) {
            i29 = 0;
        } else {
            i29 = list5.hashCode();
        }
        int i60 = (i59 + i29) * 31;
        List<BffCommonOpData> list6 = this.postData;
        if (list6 == null) {
            i30 = 0;
        } else {
            i30 = list6.hashCode();
        }
        int i61 = (i60 + i30) * 31;
        UGCVideo uGCVideo = this.feedsUGCVideo;
        if (uGCVideo == null) {
            i31 = 0;
        } else {
            i31 = uGCVideo.hashCode();
        }
        int i62 = (i61 + i31) * 31;
        List<UGCContent> list7 = this.contentList;
        if (list7 == null) {
            i32 = 0;
        } else {
            i32 = list7.hashCode();
        }
        int i63 = (i62 + i32) * 31;
        List<UGCVideoHashTag> list8 = this.hashtagList;
        if (list8 == null) {
            i33 = 0;
        } else {
            i33 = list8.hashCode();
        }
        int i64 = (i63 + i33) * 31;
        String str6 = this.styleTemplate;
        if (str6 == null) {
            i34 = 0;
        } else {
            i34 = str6.hashCode();
        }
        int i65 = (i64 + i34) * 31;
        MemberRemindData memberRemindData = this.remindData;
        if (memberRemindData == null) {
            i35 = 0;
        } else {
            i35 = memberRemindData.hashCode();
        }
        int i66 = (i65 + i35) * 31;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        if (biddingNativeManager == null) {
            i36 = 0;
        } else {
            i36 = biddingNativeManager.hashCode();
        }
        int i67 = (i66 + i36) * 31;
        String str7 = this.md5;
        if (str7 == null) {
            i37 = 0;
        } else {
            i37 = str7.hashCode();
        }
        int i68 = (i67 + i37) * 31;
        String str8 = this.ops;
        if (str8 == null) {
            i38 = 0;
        } else {
            i38 = str8.hashCode();
        }
        int i69 = (i68 + i38) * 31;
        OperateItem operateItem = this.originalOperateItem;
        if (operateItem == null) {
            i39 = 0;
        } else {
            i39 = operateItem.hashCode();
        }
        int i70 = (i69 + i39) * 31;
        HomePreferencesConfig homePreferencesConfig2 = this.homePreferencesConfig;
        if (homePreferencesConfig2 == null) {
            i40 = 0;
        } else {
            i40 = homePreferencesConfig2.hashCode();
        }
        int i71 = (i70 + i40) * 31;
        TvChannelItem tvChannelItem2 = this.tvChannelItem;
        if (tvChannelItem2 != null) {
            i41 = tvChannelItem2.hashCode();
        }
        return i71 + i41;
    }

    public final void setBanner(BannerBean bannerBean) {
        this.banner = bannerBean;
    }

    public final void setContentList(List<UGCContent> list) {
        this.contentList = list;
    }

    public final void setCurrentPage(Integer num) {
        this.currentPage = num;
    }

    public final void setCustomData(CustomData customData2) {
        this.customData = customData2;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setEnableDedup(Integer num) {
        this.enableDedup = num;
    }

    public final void setFeedsSubject(Subject subject) {
        this.feedsSubject = subject;
    }

    public final void setFeedsUGCVideo(UGCVideo uGCVideo) {
        this.feedsUGCVideo = uGCVideo;
    }

    public final void setFilters(List<FilterItem> list) {
        this.filters = list;
    }

    public final void setGroups(List<Group> list) {
        this.groups = list;
    }

    public final void setHashtagList(List<UGCVideoHashTag> list) {
        this.hashtagList = list;
    }

    public final void setHomePreferencesConfig(HomePreferencesConfig homePreferencesConfig2) {
        this.homePreferencesConfig = homePreferencesConfig2;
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

    public final void setOriginalOperateItem(OperateItem operateItem) {
        this.originalOperateItem = operateItem;
    }

    public final void setPage(SingleImagePage singleImagePage) {
        this.page = singleImagePage;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setPostData(List<BffCommonOpData> list) {
        this.postData = list;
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

    public final void setRemindData(MemberRemindData memberRemindData) {
        this.remindData = memberRemindData;
    }

    public final void setStyleTemplate(String str) {
        this.styleTemplate = str;
    }

    public final void setSubjects(List<AppointSubject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTvChannelItem(TvChannelItem tvChannelItem2) {
        this.tvChannelItem = tvChannelItem2;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.type;
        Integer num = this.position;
        String str3 = this.deepLink;
        String str4 = this.opId;
        String str5 = this.version;
        Integer num2 = this.enableDedup;
        Integer num3 = this.currentPage;
        BannerBean bannerBean = this.banner;
        List<FilterItem> list = this.filters;
        List<AppointSubject> list2 = this.subjects;
        CustomData customData2 = this.customData;
        Subject subject = this.feedsSubject;
        SingleImagePage singleImagePage = this.page;
        RankingData rankingData2 = this.rankingData;
        RankingListData rankingListData2 = this.rankingListData;
        List<LiveListItem> list3 = this.liveList;
        List<Group> list4 = this.groups;
        List<? extends Subject> list5 = this.rankings;
        List<BffCommonOpData> list6 = this.postData;
        UGCVideo uGCVideo = this.feedsUGCVideo;
        List<UGCContent> list7 = this.contentList;
        List<UGCVideoHashTag> list8 = this.hashtagList;
        String str6 = this.styleTemplate;
        MemberRemindData memberRemindData = this.remindData;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        String str7 = this.md5;
        String str8 = this.ops;
        OperateItem operateItem = this.originalOperateItem;
        HomePreferencesConfig homePreferencesConfig2 = this.homePreferencesConfig;
        TvChannelItem tvChannelItem2 = this.tvChannelItem;
        return "OperateItem(title=" + str + ", type=" + str2 + ", position=" + num + ", deepLink=" + str3 + ", opId=" + str4 + ", version=" + str5 + ", enableDedup=" + num2 + ", currentPage=" + num3 + ", banner=" + bannerBean + ", filters=" + list + ", subjects=" + list2 + ", customData=" + customData2 + ", feedsSubject=" + subject + ", page=" + singleImagePage + ", rankingData=" + rankingData2 + ", rankingListData=" + rankingListData2 + ", liveList=" + list3 + ", groups=" + list4 + ", rankings=" + list5 + ", postData=" + list6 + ", feedsUGCVideo=" + uGCVideo + ", contentList=" + list7 + ", hashtagList=" + list8 + ", styleTemplate=" + str6 + ", remindData=" + memberRemindData + ", nonAdDelegate=" + biddingNativeManager + ", md5=" + str7 + ", ops=" + str8 + ", originalOperateItem=" + operateItem + ", homePreferencesConfig=" + homePreferencesConfig2 + ", tvChannelItem=" + tvChannelItem2 + ")";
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
        parcel.writeString(this.opId);
        parcel.writeString(this.version);
        Integer num2 = this.enableDedup;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.currentPage;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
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
        parcel.writeSerializable(this.feedsSubject);
        SingleImagePage singleImagePage = this.page;
        if (singleImagePage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            singleImagePage.writeToParcel(parcel, i11);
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
        List<LiveListItem> list3 = this.liveList;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            for (LiveListItem writeToParcel2 : list3) {
                writeToParcel2.writeToParcel(parcel, i11);
            }
        }
        List<Group> list4 = this.groups;
        if (list4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list4.size());
            for (Group writeSerializable2 : list4) {
                parcel.writeSerializable(writeSerializable2);
            }
        }
        List<? extends Subject> list5 = this.rankings;
        if (list5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list5.size());
            for (Serializable writeSerializable3 : list5) {
                parcel.writeSerializable(writeSerializable3);
            }
        }
        List<BffCommonOpData> list6 = this.postData;
        if (list6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list6.size());
            for (BffCommonOpData writeToParcel3 : list6) {
                writeToParcel3.writeToParcel(parcel, i11);
            }
        }
        parcel.writeSerializable(this.feedsUGCVideo);
        List<UGCContent> list7 = this.contentList;
        if (list7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list7.size());
            for (UGCContent writeParcelable : list7) {
                parcel.writeParcelable(writeParcelable, i11);
            }
        }
        List<UGCVideoHashTag> list8 = this.hashtagList;
        if (list8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list8.size());
            for (UGCVideoHashTag writeParcelable2 : list8) {
                parcel.writeParcelable(writeParcelable2, i11);
            }
        }
        parcel.writeString(this.styleTemplate);
        parcel.writeSerializable(this.remindData);
        parcel.writeString(this.md5);
        parcel.writeString(this.ops);
        OperateItem operateItem = this.originalOperateItem;
        if (operateItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            operateItem.writeToParcel(parcel, i11);
        }
        TvChannelItem tvChannelItem2 = this.tvChannelItem;
        if (tvChannelItem2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        tvChannelItem2.writeToParcel(parcel, i11);
    }

    public OperateItem(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, BannerBean bannerBean, List<FilterItem> list, List<AppointSubject> list2, CustomData customData2, Subject subject, SingleImagePage singleImagePage, RankingData rankingData2, RankingListData rankingListData2, List<LiveListItem> list3, List<Group> list4, List<? extends Subject> list5, List<BffCommonOpData> list6, UGCVideo uGCVideo, List<UGCContent> list7, List<UGCVideoHashTag> list8, String str6, MemberRemindData memberRemindData, BiddingNativeManager biddingNativeManager, String str7, String str8, OperateItem operateItem, HomePreferencesConfig homePreferencesConfig2, TvChannelItem tvChannelItem2) {
        this.title = str;
        this.type = str2;
        this.position = num;
        this.deepLink = str3;
        this.opId = str4;
        this.version = str5;
        this.enableDedup = num2;
        this.currentPage = num3;
        this.banner = bannerBean;
        this.filters = list;
        this.subjects = list2;
        this.customData = customData2;
        this.feedsSubject = subject;
        this.page = singleImagePage;
        this.rankingData = rankingData2;
        this.rankingListData = rankingListData2;
        this.liveList = list3;
        this.groups = list4;
        this.rankings = list5;
        this.postData = list6;
        this.feedsUGCVideo = uGCVideo;
        this.contentList = list7;
        this.hashtagList = list8;
        this.styleTemplate = str6;
        this.remindData = memberRemindData;
        this.nonAdDelegate = biddingNativeManager;
        this.md5 = str7;
        this.ops = str8;
        this.originalOperateItem = operateItem;
        this.homePreferencesConfig = homePreferencesConfig2;
        this.tvChannelItem = tvChannelItem2;
    }

    public static /* synthetic */ void getHomePreferencesConfig$annotations() {
    }

    public static /* synthetic */ void getNonAdDelegate$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ OperateItem(java.lang.String r33, java.lang.String r34, java.lang.Integer r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.Integer r39, java.lang.Integer r40, com.transsion.home.bean.BannerBean r41, java.util.List r42, java.util.List r43, com.transsion.home.bean.CustomData r44, com.transsion.moviedetailapi.bean.Subject r45, com.transsion.home.bean.SingleImagePage r46, com.transsion.home.bean.RankingData r47, com.transsion.home.bean.RankingListData r48, java.util.List r49, java.util.List r50, java.util.List r51, java.util.List r52, com.transsion.ugcvideodetail.api.bean.UGCVideo r53, java.util.List r54, java.util.List r55, java.lang.String r56, com.transsion.memberapi.MemberRemindData r57, com.transsion.ad.bidding.nativead.BiddingNativeManager r58, java.lang.String r59, java.lang.String r60, com.transsion.home.bean.OperateItem r61, com.transsion.home.bean.HomePreferencesConfig r62, com.transsion.home.tv.bean.TvChannelItem r63, int r64, kotlin.jvm.internal.DefaultConstructorMarker r65) {
        /*
            r32 = this;
            r0 = r64
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r33
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r2 = r34
        L_0x0013:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x001d
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x001f
        L_0x001d:
            r3 = r35
        L_0x001f:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0025
            r4 = 0
            goto L_0x0027
        L_0x0025:
            r4 = r36
        L_0x0027:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002d
            r6 = 0
            goto L_0x002f
        L_0x002d:
            r6 = r37
        L_0x002f:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0035
            r7 = 0
            goto L_0x0037
        L_0x0035:
            r7 = r38
        L_0x0037:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003d
            r8 = 0
            goto L_0x003f
        L_0x003d:
            r8 = r39
        L_0x003f:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0045
            r9 = 0
            goto L_0x0047
        L_0x0045:
            r9 = r40
        L_0x0047:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004d
            r10 = 0
            goto L_0x004f
        L_0x004d:
            r10 = r41
        L_0x004f:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0055
            r11 = 0
            goto L_0x0057
        L_0x0055:
            r11 = r42
        L_0x0057:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005d
            r12 = 0
            goto L_0x005f
        L_0x005d:
            r12 = r43
        L_0x005f:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0065
            r13 = 0
            goto L_0x0067
        L_0x0065:
            r13 = r44
        L_0x0067:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006d
            r14 = 0
            goto L_0x006f
        L_0x006d:
            r14 = r45
        L_0x006f:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0075
            r15 = 0
            goto L_0x0077
        L_0x0075:
            r15 = r46
        L_0x0077:
            r5 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L_0x007d
            r5 = 0
            goto L_0x007f
        L_0x007d:
            r5 = r47
        L_0x007f:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0089
            r16 = 0
            goto L_0x008b
        L_0x0089:
            r16 = r48
        L_0x008b:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0094
            r17 = 0
            goto L_0x0096
        L_0x0094:
            r17 = r49
        L_0x0096:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009f
            r18 = 0
            goto L_0x00a1
        L_0x009f:
            r18 = r50
        L_0x00a1:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00aa
            r19 = 0
            goto L_0x00ac
        L_0x00aa:
            r19 = r51
        L_0x00ac:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b5
            r20 = 0
            goto L_0x00b7
        L_0x00b5:
            r20 = r52
        L_0x00b7:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00c0
            r21 = 0
            goto L_0x00c2
        L_0x00c0:
            r21 = r53
        L_0x00c2:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00cb
            r22 = 0
            goto L_0x00cd
        L_0x00cb:
            r22 = r54
        L_0x00cd:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d6
            r23 = 0
            goto L_0x00d8
        L_0x00d6:
            r23 = r55
        L_0x00d8:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00e1
            r24 = 0
            goto L_0x00e3
        L_0x00e1:
            r24 = r56
        L_0x00e3:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00ec
            r25 = 0
            goto L_0x00ee
        L_0x00ec:
            r25 = r57
        L_0x00ee:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f7
            r26 = 0
            goto L_0x00f9
        L_0x00f7:
            r26 = r58
        L_0x00f9:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x0102
            r27 = 0
            goto L_0x0104
        L_0x0102:
            r27 = r59
        L_0x0104:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x010d
            r28 = 0
            goto L_0x010f
        L_0x010d:
            r28 = r60
        L_0x010f:
            r29 = 268435456(0x10000000, float:2.524355E-29)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0118
            r29 = 0
            goto L_0x011a
        L_0x0118:
            r29 = r61
        L_0x011a:
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x0123
            r30 = 0
            goto L_0x0125
        L_0x0123:
            r30 = r62
        L_0x0125:
            r31 = 1073741824(0x40000000, float:2.0)
            r0 = r0 & r31
            if (r0 == 0) goto L_0x012d
            r0 = 0
            goto L_0x012f
        L_0x012d:
            r0 = r63
        L_0x012f:
            r33 = r32
            r34 = r1
            r35 = r2
            r36 = r3
            r37 = r4
            r38 = r6
            r39 = r7
            r40 = r8
            r41 = r9
            r42 = r10
            r43 = r11
            r44 = r12
            r45 = r13
            r46 = r14
            r47 = r15
            r48 = r5
            r49 = r16
            r50 = r17
            r51 = r18
            r52 = r19
            r53 = r20
            r54 = r21
            r55 = r22
            r56 = r23
            r57 = r24
            r58 = r25
            r59 = r26
            r60 = r27
            r61 = r28
            r62 = r29
            r63 = r30
            r64 = r0
            r33.<init>(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.OperateItem.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, com.transsion.home.bean.BannerBean, java.util.List, java.util.List, com.transsion.home.bean.CustomData, com.transsion.moviedetailapi.bean.Subject, com.transsion.home.bean.SingleImagePage, com.transsion.home.bean.RankingData, com.transsion.home.bean.RankingListData, java.util.List, java.util.List, java.util.List, java.util.List, com.transsion.ugcvideodetail.api.bean.UGCVideo, java.util.List, java.util.List, java.lang.String, com.transsion.memberapi.MemberRemindData, com.transsion.ad.bidding.nativead.BiddingNativeManager, java.lang.String, java.lang.String, com.transsion.home.bean.OperateItem, com.transsion.home.bean.HomePreferencesConfig, com.transsion.home.tv.bean.TvChannelItem, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
