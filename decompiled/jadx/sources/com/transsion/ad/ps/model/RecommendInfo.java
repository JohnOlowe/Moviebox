package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\\\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002Bû\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010)J\u0007\u0010\u0001\u001a\u00020\u0004J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\n\u0010\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0010HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\n\u0010\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0001\u001a\u00020\tHÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010§\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010eJ\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010eJ\u0011\u0010­\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010eJ\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0003\u0010¯\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0003\u0010°\u0001J\u0007\u0010±\u0001\u001a\u00020\tJ\u0016\u0010²\u0001\u001a\u00020\u001b2\n\u0010³\u0001\u001a\u0005\u0018\u00010´\u0001HÖ\u0003J\n\u0010µ\u0001\u001a\u00020\tHÖ\u0001J\n\u0010¶\u0001\u001a\u00020\u0004HÖ\u0001J\u001b\u0010·\u0001\u001a\u00030¸\u00012\b\u0010¹\u0001\u001a\u00030º\u00012\u0007\u0010»\u0001\u001a\u00020\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010+\"\u0004\b;\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010+\"\u0004\b=\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010+\"\u0004\b?\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010+\"\u0004\bA\u0010-R\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010+\"\u0004\bG\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010+\"\u0004\bI\u0010-R\u001a\u0010\u0013\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00105\"\u0004\bK\u00107R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010+\"\u0004\bM\u0010-R\u001a\u0010\u0015\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010C\"\u0004\bO\u0010ER\u001a\u0010\u0016\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u00105\"\u0004\bP\u00107R\u001a\u0010\u0017\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00105\"\u0004\bR\u00107R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010+\"\u0004\bT\u0010-R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010+\"\u0004\bV\u0010-R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010+\"\u0004\b]\u0010-R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010+\"\u0004\b_\u0010-R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010+\"\u0004\ba\u0010-R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010+\"\u0004\bc\u0010-R\u001e\u0010 \u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010h\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010+\"\u0004\bj\u0010-R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010+\"\u0004\bl\u0010-R\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010+\"\u0004\bn\u0010-R\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010+\"\u0004\bp\u0010-R\u001e\u0010%\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010h\u001a\u0004\bq\u0010e\"\u0004\br\u0010gR\u001e\u0010&\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0010\n\u0002\u0010h\u001a\u0004\bs\u0010e\"\u0004\bt\u0010gR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010+\"\u0004\bv\u0010-R\"\u0010w\u001a\u0004\u0018\u00010xX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R%\u0010\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0017\n\u0000\u0012\u0005\b\u0001\u0010z\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010-R&\u0010\u0001\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0017\n\u0000\u0012\u0005\b\u0001\u0010z\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010-R)\u0010\u0001\u001a\u0005\u0018\u00010\u0001X\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u0001\u0010z\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006¼\u0001"}, d2 = {"Lcom/transsion/ad/ps/model/RecommendInfo;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "categoryCode", "", "categoryName", "detail", "Lcom/transsion/ad/ps/model/ItemDetail;", "downloadCount", "", "iconUrl", "itemID", "offerDesc", "packageName", "simpleDescription", "size", "", "star", "verifyGoogle", "versionCode", "versionName", "id", "isOffer", "showType", "planName", "name", "exists", "", "adSource", "buttonText", "gpLink", "showContent", "adType", "deepLink", "attributionLink", "showAttributionLink", "gpAttributionLink", "showMax", "clickMax", "showHours", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/ps/model/ItemDetail;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;JIILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getCategoryCode", "()Ljava/lang/String;", "setCategoryCode", "(Ljava/lang/String;)V", "getCategoryName", "setCategoryName", "getDetail", "()Lcom/transsion/ad/ps/model/ItemDetail;", "setDetail", "(Lcom/transsion/ad/ps/model/ItemDetail;)V", "getDownloadCount", "()I", "setDownloadCount", "(I)V", "getIconUrl", "setIconUrl", "getItemID", "setItemID", "getOfferDesc", "setOfferDesc", "getPackageName", "setPackageName", "getSimpleDescription", "setSimpleDescription", "getSize", "()J", "setSize", "(J)V", "getStar", "setStar", "getVerifyGoogle", "setVerifyGoogle", "getVersionCode", "setVersionCode", "getVersionName", "setVersionName", "getId", "setId", "setOffer", "getShowType", "setShowType", "getPlanName", "setPlanName", "getName", "setName", "getExists", "()Ljava/lang/Boolean;", "setExists", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAdSource", "setAdSource", "getButtonText", "setButtonText", "getGpLink", "setGpLink", "getShowContent", "setShowContent", "getAdType", "()Ljava/lang/Integer;", "setAdType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDeepLink", "setDeepLink", "getAttributionLink", "setAttributionLink", "getShowAttributionLink", "setShowAttributionLink", "getGpAttributionLink", "setGpAttributionLink", "getShowMax", "setShowMax", "getClickMax", "setClickMax", "getShowHours", "setShowHours", "tAdNativeInfo", "Lcom/hisavana/common/bean/TAdNativeInfo;", "getTAdNativeInfo$annotations", "()V", "getTAdNativeInfo", "()Lcom/hisavana/common/bean/TAdNativeInfo;", "setTAdNativeInfo", "(Lcom/hisavana/common/bean/TAdNativeInfo;)V", "sceneId", "getSceneId$annotations", "getSceneId", "setSceneId", "placementId", "getPlacementId$annotations", "getPlacementId", "setPlacementId", "palmStoreDownLoadTaskInfo", "Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;", "getPalmStoreDownLoadTaskInfo$annotations", "getPalmStoreDownLoadTaskInfo", "()Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;", "setPalmStoreDownLoadTaskInfo", "(Lcom/transsnet/launcherlib/PalmStoreDownLoadTaskInfo;)V", "getAdTypeTxt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ad/ps/model/ItemDetail;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;JIILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/ad/ps/model/RecommendInfo;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RecommendInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecommendInfo> CREATOR = new a();
    private String adSource;
    private Integer adType;
    private String attributionLink;
    private String buttonText;
    private String categoryCode;
    private String categoryName;
    private Integer clickMax;
    private String deepLink;
    private ItemDetail detail;
    private int downloadCount;
    private Boolean exists;
    private String gpAttributionLink;
    private String gpLink;
    private String iconUrl;

    /* renamed from: id  reason: collision with root package name */
    private long f51555id;
    private int isOffer;
    private String itemID;
    private String name;
    private String offerDesc;
    private String packageName;
    private transient PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo;
    private transient String placementId;
    private String planName;
    private transient String sceneId;
    private String showAttributionLink;
    private String showContent;
    private String showHours;
    private Integer showMax;
    private int showType;
    private String simpleDescription;
    private long size;
    private String star;
    private transient TAdNativeInfo tAdNativeInfo;
    private String verifyGoogle;
    private int versionCode;
    private String versionName;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RecommendInfo createFromParcel(Parcel parcel) {
            ItemDetail itemDetail;
            Boolean bool;
            Integer num;
            Integer num2;
            Integer num3;
            boolean z10;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() == 0) {
                itemDetail = null;
            } else {
                itemDetail = ItemDetail.CREATOR.createFromParcel(parcel2);
            }
            ItemDetail itemDetail2 = itemDetail;
            int readInt = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            long readLong = parcel.readLong();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            int readInt2 = parcel.readInt();
            String readString10 = parcel.readString();
            long readLong2 = parcel.readLong();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            String readString11 = parcel.readString();
            String readString12 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            String readString13 = parcel.readString();
            String readString14 = parcel.readString();
            String readString15 = parcel.readString();
            String readString16 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString17 = parcel.readString();
            String readString18 = parcel.readString();
            String readString19 = parcel.readString();
            String readString20 = parcel.readString();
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
            return new RecommendInfo(readString, readString2, itemDetail2, readInt, readString3, readString4, readString5, readString6, readString7, readLong, readString8, readString9, readInt2, readString10, readLong2, readInt3, readInt4, readString11, readString12, bool, readString13, readString14, readString15, readString16, num, readString17, readString18, readString19, readString20, num2, num3, parcel.readString());
        }

        /* renamed from: b */
        public final RecommendInfo[] newArray(int i11) {
            return new RecommendInfo[i11];
        }
    }

    public RecommendInfo() {
        this((String) null, (String) null, (ItemDetail) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, 0, (String) null, 0, 0, 0, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (String) null, -1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RecommendInfo copy$default(RecommendInfo recommendInfo, String str, String str2, ItemDetail itemDetail, int i11, String str3, String str4, String str5, String str6, String str7, long j11, String str8, String str9, int i12, String str10, long j12, int i13, int i14, String str11, String str12, Boolean bool, String str13, String str14, String str15, String str16, Integer num, String str17, String str18, String str19, String str20, Integer num2, Integer num3, String str21, int i15, Object obj) {
        RecommendInfo recommendInfo2 = recommendInfo;
        int i16 = i15;
        return recommendInfo.copy((i16 & 1) != 0 ? recommendInfo2.categoryCode : str, (i16 & 2) != 0 ? recommendInfo2.categoryName : str2, (i16 & 4) != 0 ? recommendInfo2.detail : itemDetail, (i16 & 8) != 0 ? recommendInfo2.downloadCount : i11, (i16 & 16) != 0 ? recommendInfo2.iconUrl : str3, (i16 & 32) != 0 ? recommendInfo2.itemID : str4, (i16 & 64) != 0 ? recommendInfo2.offerDesc : str5, (i16 & 128) != 0 ? recommendInfo2.packageName : str6, (i16 & 256) != 0 ? recommendInfo2.simpleDescription : str7, (i16 & 512) != 0 ? recommendInfo2.size : j11, (i16 & 1024) != 0 ? recommendInfo2.star : str8, (i16 & 2048) != 0 ? recommendInfo2.verifyGoogle : str9, (i16 & 4096) != 0 ? recommendInfo2.versionCode : i12, (i16 & 8192) != 0 ? recommendInfo2.versionName : str10, (i16 & 16384) != 0 ? recommendInfo2.f51555id : j12, (i16 & 32768) != 0 ? recommendInfo2.isOffer : i13, (65536 & i16) != 0 ? recommendInfo2.showType : i14, (i16 & 131072) != 0 ? recommendInfo2.planName : str11, (i16 & 262144) != 0 ? recommendInfo2.name : str12, (i16 & 524288) != 0 ? recommendInfo2.exists : bool, (i16 & 1048576) != 0 ? recommendInfo2.adSource : str13, (i16 & 2097152) != 0 ? recommendInfo2.buttonText : str14, (i16 & 4194304) != 0 ? recommendInfo2.gpLink : str15, (i16 & 8388608) != 0 ? recommendInfo2.showContent : str16, (i16 & 16777216) != 0 ? recommendInfo2.adType : num, (i16 & ASTNode.PCTX_STORED) != 0 ? recommendInfo2.deepLink : str17, (i16 & 67108864) != 0 ? recommendInfo2.attributionLink : str18, (i16 & ASTNode.NOJIT) != 0 ? recommendInfo2.showAttributionLink : str19, (i16 & ASTNode.DEOP) != 0 ? recommendInfo2.gpAttributionLink : str20, (i16 & ASTNode.DISCARD) != 0 ? recommendInfo2.showMax : num2, (i16 & 1073741824) != 0 ? recommendInfo2.clickMax : num3, (i16 & Integer.MIN_VALUE) != 0 ? recommendInfo2.showHours : str21);
    }

    public final String component1() {
        return this.categoryCode;
    }

    public final long component10() {
        return this.size;
    }

    public final String component11() {
        return this.star;
    }

    public final String component12() {
        return this.verifyGoogle;
    }

    public final int component13() {
        return this.versionCode;
    }

    public final String component14() {
        return this.versionName;
    }

    public final long component15() {
        return this.f51555id;
    }

    public final int component16() {
        return this.isOffer;
    }

    public final int component17() {
        return this.showType;
    }

    public final String component18() {
        return this.planName;
    }

    public final String component19() {
        return this.name;
    }

    public final String component2() {
        return this.categoryName;
    }

    public final Boolean component20() {
        return this.exists;
    }

    public final String component21() {
        return this.adSource;
    }

    public final String component22() {
        return this.buttonText;
    }

    public final String component23() {
        return this.gpLink;
    }

    public final String component24() {
        return this.showContent;
    }

    public final Integer component25() {
        return this.adType;
    }

    public final String component26() {
        return this.deepLink;
    }

    public final String component27() {
        return this.attributionLink;
    }

    public final String component28() {
        return this.showAttributionLink;
    }

    public final String component29() {
        return this.gpAttributionLink;
    }

    public final ItemDetail component3() {
        return this.detail;
    }

    public final Integer component30() {
        return this.showMax;
    }

    public final Integer component31() {
        return this.clickMax;
    }

    public final String component32() {
        return this.showHours;
    }

    public final int component4() {
        return this.downloadCount;
    }

    public final String component5() {
        return this.iconUrl;
    }

    public final String component6() {
        return this.itemID;
    }

    public final String component7() {
        return this.offerDesc;
    }

    public final String component8() {
        return this.packageName;
    }

    public final String component9() {
        return this.simpleDescription;
    }

    public final RecommendInfo copy(String str, String str2, ItemDetail itemDetail, int i11, String str3, String str4, String str5, String str6, String str7, long j11, String str8, String str9, int i12, String str10, long j12, int i13, int i14, String str11, String str12, Boolean bool, String str13, String str14, String str15, String str16, Integer num, String str17, String str18, String str19, String str20, Integer num2, Integer num3, String str21) {
        return new RecommendInfo(str, str2, itemDetail, i11, str3, str4, str5, str6, str7, j11, str8, str9, i12, str10, j12, i13, i14, str11, str12, bool, str13, str14, str15, str16, num, str17, str18, str19, str20, num2, num3, str21);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendInfo)) {
            return false;
        }
        RecommendInfo recommendInfo = (RecommendInfo) obj;
        if (Intrinsics.c(this.categoryCode, recommendInfo.categoryCode) && Intrinsics.c(this.categoryName, recommendInfo.categoryName) && Intrinsics.c(this.detail, recommendInfo.detail) && this.downloadCount == recommendInfo.downloadCount && Intrinsics.c(this.iconUrl, recommendInfo.iconUrl) && Intrinsics.c(this.itemID, recommendInfo.itemID) && Intrinsics.c(this.offerDesc, recommendInfo.offerDesc) && Intrinsics.c(this.packageName, recommendInfo.packageName) && Intrinsics.c(this.simpleDescription, recommendInfo.simpleDescription) && this.size == recommendInfo.size && Intrinsics.c(this.star, recommendInfo.star) && Intrinsics.c(this.verifyGoogle, recommendInfo.verifyGoogle) && this.versionCode == recommendInfo.versionCode && Intrinsics.c(this.versionName, recommendInfo.versionName) && this.f51555id == recommendInfo.f51555id && this.isOffer == recommendInfo.isOffer && this.showType == recommendInfo.showType && Intrinsics.c(this.planName, recommendInfo.planName) && Intrinsics.c(this.name, recommendInfo.name) && Intrinsics.c(this.exists, recommendInfo.exists) && Intrinsics.c(this.adSource, recommendInfo.adSource) && Intrinsics.c(this.buttonText, recommendInfo.buttonText) && Intrinsics.c(this.gpLink, recommendInfo.gpLink) && Intrinsics.c(this.showContent, recommendInfo.showContent) && Intrinsics.c(this.adType, recommendInfo.adType) && Intrinsics.c(this.deepLink, recommendInfo.deepLink) && Intrinsics.c(this.attributionLink, recommendInfo.attributionLink) && Intrinsics.c(this.showAttributionLink, recommendInfo.showAttributionLink) && Intrinsics.c(this.gpAttributionLink, recommendInfo.gpAttributionLink) && Intrinsics.c(this.showMax, recommendInfo.showMax) && Intrinsics.c(this.clickMax, recommendInfo.clickMax) && Intrinsics.c(this.showHours, recommendInfo.showHours)) {
            return true;
        }
        return false;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final Integer getAdType() {
        return this.adType;
    }

    public final String getAdTypeTxt() {
        Integer num = this.adType;
        int value = PSAdTypeEnum.PS_AD_TYPE_USER_ACQUISITION_0.getValue();
        if (num != null && num.intValue() == value) {
            return "拉新";
        }
        int value2 = PSAdTypeEnum.PS_AD_TYPE_USER_RETENTION_1.getValue();
        if (num != null && num.intValue() == value2) {
            return "拉活";
        }
        return "未知类型";
    }

    public final String getAttributionLink() {
        return this.attributionLink;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Integer getClickMax() {
        return this.clickMax;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final ItemDetail getDetail() {
        return this.detail;
    }

    public final int getDownloadCount() {
        return this.downloadCount;
    }

    public final Boolean getExists() {
        return this.exists;
    }

    public final String getGpAttributionLink() {
        return this.gpAttributionLink;
    }

    public final String getGpLink() {
        return this.gpLink;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final long getId() {
        return this.f51555id;
    }

    public final String getItemID() {
        return this.itemID;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOfferDesc() {
        return this.offerDesc;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final PalmStoreDownLoadTaskInfo getPalmStoreDownLoadTaskInfo() {
        return this.palmStoreDownLoadTaskInfo;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getPlanName() {
        return this.planName;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final String getShowAttributionLink() {
        return this.showAttributionLink;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public final String getShowHours() {
        return this.showHours;
    }

    public final Integer getShowMax() {
        return this.showMax;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getStar() {
        return this.star;
    }

    public final TAdNativeInfo getTAdNativeInfo() {
        return this.tAdNativeInfo;
    }

    public final String getVerifyGoogle() {
        return this.verifyGoogle;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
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
        String str = this.categoryCode;
        int i36 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i37 = i11 * 31;
        String str2 = this.categoryName;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i38 = (i37 + i12) * 31;
        ItemDetail itemDetail = this.detail;
        if (itemDetail == null) {
            i13 = 0;
        } else {
            i13 = itemDetail.hashCode();
        }
        int i39 = (((i38 + i13) * 31) + this.downloadCount) * 31;
        String str3 = this.iconUrl;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i40 = (i39 + i14) * 31;
        String str4 = this.itemID;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i41 = (i40 + i15) * 31;
        String str5 = this.offerDesc;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i42 = (i41 + i16) * 31;
        String str6 = this.packageName;
        if (str6 == null) {
            i17 = 0;
        } else {
            i17 = str6.hashCode();
        }
        int i43 = (i42 + i17) * 31;
        String str7 = this.simpleDescription;
        if (str7 == null) {
            i18 = 0;
        } else {
            i18 = str7.hashCode();
        }
        int a11 = (((i43 + i18) * 31) + s.a(this.size)) * 31;
        String str8 = this.star;
        if (str8 == null) {
            i19 = 0;
        } else {
            i19 = str8.hashCode();
        }
        int i44 = (a11 + i19) * 31;
        String str9 = this.verifyGoogle;
        if (str9 == null) {
            i20 = 0;
        } else {
            i20 = str9.hashCode();
        }
        int i45 = (((i44 + i20) * 31) + this.versionCode) * 31;
        String str10 = this.versionName;
        if (str10 == null) {
            i21 = 0;
        } else {
            i21 = str10.hashCode();
        }
        int a12 = (((((((i45 + i21) * 31) + s.a(this.f51555id)) * 31) + this.isOffer) * 31) + this.showType) * 31;
        String str11 = this.planName;
        if (str11 == null) {
            i22 = 0;
        } else {
            i22 = str11.hashCode();
        }
        int i46 = (a12 + i22) * 31;
        String str12 = this.name;
        if (str12 == null) {
            i23 = 0;
        } else {
            i23 = str12.hashCode();
        }
        int i47 = (i46 + i23) * 31;
        Boolean bool = this.exists;
        if (bool == null) {
            i24 = 0;
        } else {
            i24 = bool.hashCode();
        }
        int i48 = (i47 + i24) * 31;
        String str13 = this.adSource;
        if (str13 == null) {
            i25 = 0;
        } else {
            i25 = str13.hashCode();
        }
        int i49 = (i48 + i25) * 31;
        String str14 = this.buttonText;
        if (str14 == null) {
            i26 = 0;
        } else {
            i26 = str14.hashCode();
        }
        int i50 = (i49 + i26) * 31;
        String str15 = this.gpLink;
        if (str15 == null) {
            i27 = 0;
        } else {
            i27 = str15.hashCode();
        }
        int i51 = (i50 + i27) * 31;
        String str16 = this.showContent;
        if (str16 == null) {
            i28 = 0;
        } else {
            i28 = str16.hashCode();
        }
        int i52 = (i51 + i28) * 31;
        Integer num = this.adType;
        if (num == null) {
            i29 = 0;
        } else {
            i29 = num.hashCode();
        }
        int i53 = (i52 + i29) * 31;
        String str17 = this.deepLink;
        if (str17 == null) {
            i30 = 0;
        } else {
            i30 = str17.hashCode();
        }
        int i54 = (i53 + i30) * 31;
        String str18 = this.attributionLink;
        if (str18 == null) {
            i31 = 0;
        } else {
            i31 = str18.hashCode();
        }
        int i55 = (i54 + i31) * 31;
        String str19 = this.showAttributionLink;
        if (str19 == null) {
            i32 = 0;
        } else {
            i32 = str19.hashCode();
        }
        int i56 = (i55 + i32) * 31;
        String str20 = this.gpAttributionLink;
        if (str20 == null) {
            i33 = 0;
        } else {
            i33 = str20.hashCode();
        }
        int i57 = (i56 + i33) * 31;
        Integer num2 = this.showMax;
        if (num2 == null) {
            i34 = 0;
        } else {
            i34 = num2.hashCode();
        }
        int i58 = (i57 + i34) * 31;
        Integer num3 = this.clickMax;
        if (num3 == null) {
            i35 = 0;
        } else {
            i35 = num3.hashCode();
        }
        int i59 = (i58 + i35) * 31;
        String str21 = this.showHours;
        if (str21 != null) {
            i36 = str21.hashCode();
        }
        return i59 + i36;
    }

    public final int isOffer() {
        return this.isOffer;
    }

    public final void setAdSource(String str) {
        this.adSource = str;
    }

    public final void setAdType(Integer num) {
        this.adType = num;
    }

    public final void setAttributionLink(String str) {
        this.attributionLink = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setCategoryCode(String str) {
        this.categoryCode = str;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setClickMax(Integer num) {
        this.clickMax = num;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setDetail(ItemDetail itemDetail) {
        this.detail = itemDetail;
    }

    public final void setDownloadCount(int i11) {
        this.downloadCount = i11;
    }

    public final void setExists(Boolean bool) {
        this.exists = bool;
    }

    public final void setGpAttributionLink(String str) {
        this.gpAttributionLink = str;
    }

    public final void setGpLink(String str) {
        this.gpLink = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(long j11) {
        this.f51555id = j11;
    }

    public final void setItemID(String str) {
        this.itemID = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOffer(int i11) {
        this.isOffer = i11;
    }

    public final void setOfferDesc(String str) {
        this.offerDesc = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPalmStoreDownLoadTaskInfo(PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo2) {
        this.palmStoreDownLoadTaskInfo = palmStoreDownLoadTaskInfo2;
    }

    public final void setPlacementId(String str) {
        this.placementId = str;
    }

    public final void setPlanName(String str) {
        this.planName = str;
    }

    public final void setSceneId(String str) {
        this.sceneId = str;
    }

    public final void setShowAttributionLink(String str) {
        this.showAttributionLink = str;
    }

    public final void setShowContent(String str) {
        this.showContent = str;
    }

    public final void setShowHours(String str) {
        this.showHours = str;
    }

    public final void setShowMax(Integer num) {
        this.showMax = num;
    }

    public final void setShowType(int i11) {
        this.showType = i11;
    }

    public final void setSimpleDescription(String str) {
        this.simpleDescription = str;
    }

    public final void setSize(long j11) {
        this.size = j11;
    }

    public final void setStar(String str) {
        this.star = str;
    }

    public final void setTAdNativeInfo(TAdNativeInfo tAdNativeInfo2) {
        this.tAdNativeInfo = tAdNativeInfo2;
    }

    public final void setVerifyGoogle(String str) {
        this.verifyGoogle = str;
    }

    public final void setVersionCode(int i11) {
        this.versionCode = i11;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }

    public String toString() {
        String str = this.categoryCode;
        String str2 = this.categoryName;
        ItemDetail itemDetail = this.detail;
        int i11 = this.downloadCount;
        String str3 = this.iconUrl;
        String str4 = this.itemID;
        String str5 = this.offerDesc;
        String str6 = this.packageName;
        String str7 = this.simpleDescription;
        long j11 = this.size;
        String str8 = this.star;
        String str9 = this.verifyGoogle;
        int i12 = this.versionCode;
        String str10 = this.versionName;
        long j12 = this.f51555id;
        int i13 = this.isOffer;
        int i14 = this.showType;
        String str11 = this.planName;
        String str12 = this.name;
        Boolean bool = this.exists;
        String str13 = this.adSource;
        String str14 = this.buttonText;
        String str15 = this.gpLink;
        String str16 = this.showContent;
        Integer num = this.adType;
        String str17 = this.deepLink;
        String str18 = this.attributionLink;
        String str19 = this.showAttributionLink;
        String str20 = this.gpAttributionLink;
        Integer num2 = this.showMax;
        Integer num3 = this.clickMax;
        String str21 = this.showHours;
        return "RecommendInfo(categoryCode=" + str + ", categoryName=" + str2 + ", detail=" + itemDetail + ", downloadCount=" + i11 + ", iconUrl=" + str3 + ", itemID=" + str4 + ", offerDesc=" + str5 + ", packageName=" + str6 + ", simpleDescription=" + str7 + ", size=" + j11 + ", star=" + str8 + ", verifyGoogle=" + str9 + ", versionCode=" + i12 + ", versionName=" + str10 + ", id=" + j12 + ", isOffer=" + i13 + ", showType=" + i14 + ", planName=" + str11 + ", name=" + str12 + ", exists=" + bool + ", adSource=" + str13 + ", buttonText=" + str14 + ", gpLink=" + str15 + ", showContent=" + str16 + ", adType=" + num + ", deepLink=" + str17 + ", attributionLink=" + str18 + ", showAttributionLink=" + str19 + ", gpAttributionLink=" + str20 + ", showMax=" + num2 + ", clickMax=" + num3 + ", showHours=" + str21 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.categoryCode);
        parcel.writeString(this.categoryName);
        ItemDetail itemDetail = this.detail;
        if (itemDetail == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            itemDetail.writeToParcel(parcel, i11);
        }
        parcel.writeInt(this.downloadCount);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.itemID);
        parcel.writeString(this.offerDesc);
        parcel.writeString(this.packageName);
        parcel.writeString(this.simpleDescription);
        parcel.writeLong(this.size);
        parcel.writeString(this.star);
        parcel.writeString(this.verifyGoogle);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.versionName);
        parcel.writeLong(this.f51555id);
        parcel.writeInt(this.isOffer);
        parcel.writeInt(this.showType);
        parcel.writeString(this.planName);
        parcel.writeString(this.name);
        Boolean bool = this.exists;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.adSource);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.gpLink);
        parcel.writeString(this.showContent);
        Integer num = this.adType;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.deepLink);
        parcel.writeString(this.attributionLink);
        parcel.writeString(this.showAttributionLink);
        parcel.writeString(this.gpAttributionLink);
        Integer num2 = this.showMax;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.clickMax;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.showHours);
    }

    public RecommendInfo(String str, String str2, ItemDetail itemDetail, int i11, String str3, String str4, String str5, String str6, String str7, long j11, String str8, String str9, int i12, String str10, long j12, int i13, int i14, String str11, String str12, Boolean bool, String str13, String str14, String str15, String str16, Integer num, String str17, String str18, String str19, String str20, Integer num2, Integer num3, String str21) {
        this.categoryCode = str;
        this.categoryName = str2;
        this.detail = itemDetail;
        this.downloadCount = i11;
        this.iconUrl = str3;
        this.itemID = str4;
        this.offerDesc = str5;
        this.packageName = str6;
        this.simpleDescription = str7;
        this.size = j11;
        this.star = str8;
        this.verifyGoogle = str9;
        this.versionCode = i12;
        this.versionName = str10;
        this.f51555id = j12;
        this.isOffer = i13;
        this.showType = i14;
        this.planName = str11;
        this.name = str12;
        this.exists = bool;
        this.adSource = str13;
        this.buttonText = str14;
        this.gpLink = str15;
        this.showContent = str16;
        this.adType = num;
        this.deepLink = str17;
        this.attributionLink = str18;
        this.showAttributionLink = str19;
        this.gpAttributionLink = str20;
        this.showMax = num2;
        this.clickMax = num3;
        this.showHours = str21;
    }

    public static /* synthetic */ void getPalmStoreDownLoadTaskInfo$annotations() {
    }

    public static /* synthetic */ void getPlacementId$annotations() {
    }

    public static /* synthetic */ void getSceneId$annotations() {
    }

    public static /* synthetic */ void getTAdNativeInfo$annotations() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RecommendInfo(java.lang.String r36, java.lang.String r37, com.transsion.ad.ps.model.ItemDetail r38, int r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, long r45, java.lang.String r47, java.lang.String r48, int r49, java.lang.String r50, long r51, int r53, int r54, java.lang.String r55, java.lang.String r56, java.lang.Boolean r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.Integer r62, java.lang.String r63, java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.Integer r67, java.lang.Integer r68, java.lang.String r69, int r70, kotlin.jvm.internal.DefaultConstructorMarker r71) {
        /*
            r35 = this;
            r0 = r70
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r36
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r37
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r38
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r39
        L_0x0022:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x0028
            r7 = 0
            goto L_0x002a
        L_0x0028:
            r7 = r40
        L_0x002a:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0030
            r8 = 0
            goto L_0x0032
        L_0x0030:
            r8 = r41
        L_0x0032:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0038
            r9 = 0
            goto L_0x003a
        L_0x0038:
            r9 = r42
        L_0x003a:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0040
            r10 = 0
            goto L_0x0042
        L_0x0040:
            r10 = r43
        L_0x0042:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0048
            r11 = 0
            goto L_0x004a
        L_0x0048:
            r11 = r44
        L_0x004a:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0051
            r15 = 0
            goto L_0x0053
        L_0x0051:
            r15 = r45
        L_0x0053:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0059
            r12 = 0
            goto L_0x005b
        L_0x0059:
            r12 = r47
        L_0x005b:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x0061
            r2 = 0
            goto L_0x0063
        L_0x0061:
            r2 = r48
        L_0x0063:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L_0x0069
            r6 = 0
            goto L_0x006b
        L_0x0069:
            r6 = r49
        L_0x006b:
            r13 = r0 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L_0x0071
            r13 = 0
            goto L_0x0073
        L_0x0071:
            r13 = r50
        L_0x0073:
            r14 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r14 == 0) goto L_0x007a
            r17 = 0
            goto L_0x007c
        L_0x007a:
            r17 = r51
        L_0x007c:
            r14 = 32768(0x8000, float:4.5918E-41)
            r14 = r14 & r0
            if (r14 == 0) goto L_0x0084
            r14 = 0
            goto L_0x0086
        L_0x0084:
            r14 = r53
        L_0x0086:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x008f
            r19 = 0
            goto L_0x0091
        L_0x008f:
            r19 = r54
        L_0x0091:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x009a
            r20 = 0
            goto L_0x009c
        L_0x009a:
            r20 = r55
        L_0x009c:
            r21 = 262144(0x40000, float:3.67342E-40)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00a5
            r21 = 0
            goto L_0x00a7
        L_0x00a5:
            r21 = r56
        L_0x00a7:
            r22 = 524288(0x80000, float:7.34684E-40)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00b0
            r22 = 0
            goto L_0x00b2
        L_0x00b0:
            r22 = r57
        L_0x00b2:
            r23 = 1048576(0x100000, float:1.469368E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00bb
            r23 = 0
            goto L_0x00bd
        L_0x00bb:
            r23 = r58
        L_0x00bd:
            r24 = 2097152(0x200000, float:2.938736E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00c6
            r24 = 0
            goto L_0x00c8
        L_0x00c6:
            r24 = r59
        L_0x00c8:
            r25 = 4194304(0x400000, float:5.877472E-39)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00d1
            r25 = 0
            goto L_0x00d3
        L_0x00d1:
            r25 = r60
        L_0x00d3:
            r26 = 8388608(0x800000, float:1.1754944E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00dc
            r26 = 0
            goto L_0x00de
        L_0x00dc:
            r26 = r61
        L_0x00de:
            r27 = 16777216(0x1000000, float:2.3509887E-38)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00e7
            r27 = 0
            goto L_0x00e9
        L_0x00e7:
            r27 = r62
        L_0x00e9:
            r28 = 33554432(0x2000000, float:9.403955E-38)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x00f2
            r28 = 0
            goto L_0x00f4
        L_0x00f2:
            r28 = r63
        L_0x00f4:
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00fd
            r29 = 0
            goto L_0x00ff
        L_0x00fd:
            r29 = r64
        L_0x00ff:
            r30 = 134217728(0x8000000, float:3.85186E-34)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x0108
            r30 = 0
            goto L_0x010a
        L_0x0108:
            r30 = r65
        L_0x010a:
            r31 = 268435456(0x10000000, float:2.524355E-29)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x0113
            r31 = 0
            goto L_0x0115
        L_0x0113:
            r31 = r66
        L_0x0115:
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x011e
            r32 = 0
            goto L_0x0120
        L_0x011e:
            r32 = r67
        L_0x0120:
            r33 = 1073741824(0x40000000, float:2.0)
            r33 = r0 & r33
            if (r33 == 0) goto L_0x0129
            r33 = 0
            goto L_0x012b
        L_0x0129:
            r33 = r68
        L_0x012b:
            r34 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r34
            if (r0 == 0) goto L_0x0133
            r0 = 0
            goto L_0x0135
        L_0x0133:
            r0 = r69
        L_0x0135:
            r36 = r35
            r37 = r1
            r38 = r3
            r39 = r4
            r40 = r5
            r41 = r7
            r42 = r8
            r43 = r9
            r44 = r10
            r45 = r11
            r46 = r15
            r48 = r12
            r49 = r2
            r50 = r6
            r51 = r13
            r52 = r17
            r54 = r14
            r55 = r19
            r56 = r20
            r57 = r21
            r58 = r22
            r59 = r23
            r60 = r24
            r61 = r25
            r62 = r26
            r63 = r27
            r64 = r28
            r65 = r29
            r66 = r30
            r67 = r31
            r68 = r32
            r69 = r33
            r70 = r0
            r36.<init>(r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r48, r49, r50, r51, r52, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.model.RecommendInfo.<init>(java.lang.String, java.lang.String, com.transsion.ad.ps.model.ItemDetail, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, int, java.lang.String, long, int, int, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
