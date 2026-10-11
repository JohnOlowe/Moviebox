package com.transsion.subtitle.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\be\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001Bß\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0001\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003\u0012\u0006\u0010/\u001a\u00020\u0003\u0012\u0006\u00100\u001a\u00020\u0003\u0012\u0006\u00101\u001a\u00020\u0003\u0012\u0006\u00102\u001a\u00020\u0003\u0012\u0006\u00103\u001a\u00020\u0003\u0012\u0006\u00104\u001a\u00020\u0003\u0012\u0006\u00105\u001a\u00020\u0003\u0012\u0006\u00106\u001a\u00020\u0003\u0012\u0006\u00107\u001a\u00020\u0003\u0012\u0006\u00108\u001a\u00020\u0003\u0012\u0006\u00109\u001a\u00020\u0003\u0012\u0006\u0010:\u001a\u00020\u0003\u0012\u0006\u0010;\u001a\u00020\u0003\u0012\u0006\u0010<\u001a\u00020\u0003\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010?\u001a\u00020\u0003\u0012\u0006\u0010@\u001a\u00020\u0003¢\u0006\u0004\bA\u0010BJ\b\u0010\u0001\u001a\u00030\u0001J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0001HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0019HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u001cHÆ\u0003J\n\u0010\u0001\u001a\u00020\u001eHÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010 \u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¥\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¦\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010§\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010­\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010²\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010³\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¶\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010·\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¸\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¹\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010º\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010»\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u0003HÆ\u0003JØ\u0004\u0010À\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u00032\b\b\u0002\u00103\u001a\u00020\u00032\b\b\u0002\u00104\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020\u00032\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0002\u0010;\u001a\u00020\u00032\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0002\u0010=\u001a\u00020\u00032\b\b\u0002\u0010>\u001a\u00020\u00032\b\b\u0002\u0010?\u001a\u00020\u00032\b\b\u0002\u0010@\u001a\u00020\u0003HÆ\u0001J\u0016\u0010Á\u0001\u001a\u00030Â\u00012\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0019HÖ\u0001J\n\u0010Å\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010DR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010DR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010DR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010DR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010DR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010DR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010DR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010DR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010DR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010DR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010DR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010DR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010DR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010DR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010DR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010DR\u0011\u0010\u0014\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010DR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010DR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010DR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010DR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010DR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010DR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010DR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010DR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010DR\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010DR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010DR\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010DR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010DR\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010DR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010DR\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010DR\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010DR\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010DR\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010DR\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010DR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010DR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010DR\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010DR\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010DR\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010DR\u0011\u00104\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010DR\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010DR\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010DR\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010DR\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010DR\u0011\u00109\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010DR\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010DR\u0011\u0010;\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010DR\u0011\u0010<\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010DR\u0011\u0010=\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010DR\u0012\u0010>\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0001\u0010DR\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0001\u0010DR\u0012\u0010@\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0001\u0010D¨\u0006Æ\u0001"}, d2 = {"Lcom/transsion/subtitle/bean/VlSubtitleBean;", "", "IDMovie", "", "IDMovieImdb", "IDSubMovieFile", "IDSubtitle", "IDSubtitleFile", "ISO639", "InfoFormat", "InfoOther", "InfoReleaseGroup", "LanguageName", "MatchedBy", "MovieByteSize", "MovieFPS", "MovieHash", "MovieImdbRating", "MovieKind", "MovieName", "MovieNameEng", "MovieReleaseName", "MovieTimeMS", "MovieYear", "QueryCached", "", "QueryNumber", "QueryParameters", "Lcom/transsion/subtitle/bean/QueryParameters;", "Score", "", "SeriesEpisode", "SeriesIMDBParent", "SeriesSeason", "SubActualCD", "SubAddDate", "SubAuthorComment", "SubAutoTranslation", "SubBad", "SubComments", "SubDownloadLink", "SubDownloadsCnt", "SubEncoding", "SubFeatured", "SubFileName", "SubForeignPartsOnly", "SubFormat", "SubFromTrusted", "SubHD", "SubHash", "SubHearingImpaired", "SubLanguageID", "SubLastTS", "SubRating", "SubSize", "SubSumCD", "SubSumVotes", "SubTSGroup", "SubTSGroupHash", "SubTranslator", "SubtitlesLink", "UserID", "UserNickName", "UserRank", "ZipDownloadLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/transsion/subtitle/bean/QueryParameters;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIDMovie", "()Ljava/lang/String;", "getIDMovieImdb", "getIDSubMovieFile", "getIDSubtitle", "getIDSubtitleFile", "getISO639", "getInfoFormat", "getInfoOther", "getInfoReleaseGroup", "getLanguageName", "getMatchedBy", "getMovieByteSize", "getMovieFPS", "getMovieHash", "getMovieImdbRating", "getMovieKind", "getMovieName", "getMovieNameEng", "()Ljava/lang/Object;", "getMovieReleaseName", "getMovieTimeMS", "getMovieYear", "getQueryCached", "()I", "getQueryNumber", "getQueryParameters", "()Lcom/transsion/subtitle/bean/QueryParameters;", "getScore", "()D", "getSeriesEpisode", "getSeriesIMDBParent", "getSeriesSeason", "getSubActualCD", "getSubAddDate", "getSubAuthorComment", "getSubAutoTranslation", "getSubBad", "getSubComments", "getSubDownloadLink", "getSubDownloadsCnt", "getSubEncoding", "getSubFeatured", "getSubFileName", "getSubForeignPartsOnly", "getSubFormat", "getSubFromTrusted", "getSubHD", "getSubHash", "getSubHearingImpaired", "getSubLanguageID", "getSubLastTS", "getSubRating", "getSubSize", "getSubSumCD", "getSubSumVotes", "getSubTSGroup", "getSubTSGroupHash", "getSubTranslator", "getSubtitlesLink", "getUserID", "getUserNickName", "getUserRank", "getZipDownloadLink", "toSubtitleBean", "Lcom/transsion/moviedetailapi/bean/SubtitleItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "copy", "equals", "", "other", "hashCode", "toString", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VlSubtitleBean {
    private final String IDMovie;
    private final String IDMovieImdb;
    private final String IDSubMovieFile;
    private final String IDSubtitle;
    private final String IDSubtitleFile;
    private final String ISO639;
    private final String InfoFormat;
    private final String InfoOther;
    private final String InfoReleaseGroup;
    private final String LanguageName;
    private final String MatchedBy;
    private final String MovieByteSize;
    private final String MovieFPS;
    private final String MovieHash;
    private final String MovieImdbRating;
    private final String MovieKind;
    private final String MovieName;
    private final Object MovieNameEng;
    private final String MovieReleaseName;
    private final String MovieTimeMS;
    private final String MovieYear;
    private final int QueryCached;
    private final String QueryNumber;
    private final QueryParameters QueryParameters;
    private final double Score;
    private final String SeriesEpisode;
    private final String SeriesIMDBParent;
    private final String SeriesSeason;
    private final String SubActualCD;
    private final String SubAddDate;
    private final String SubAuthorComment;
    private final String SubAutoTranslation;
    private final String SubBad;
    private final String SubComments;
    private final String SubDownloadLink;
    private final String SubDownloadsCnt;
    private final String SubEncoding;
    private final String SubFeatured;
    private final String SubFileName;
    private final String SubForeignPartsOnly;
    private final String SubFormat;
    private final String SubFromTrusted;
    private final String SubHD;
    private final String SubHash;
    private final String SubHearingImpaired;
    private final String SubLanguageID;
    private final String SubLastTS;
    private final String SubRating;
    private final String SubSize;
    private final String SubSumCD;
    private final String SubSumVotes;
    private final String SubTSGroup;
    private final String SubTSGroupHash;
    private final String SubTranslator;
    private final String SubtitlesLink;
    private final String UserID;
    private final String UserNickName;
    private final String UserRank;
    private final String ZipDownloadLink;

    public VlSubtitleBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Object obj, String str18, String str19, String str20, int i11, String str21, QueryParameters queryParameters, double d11, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55) {
        String str56 = str;
        String str57 = str2;
        String str58 = str3;
        String str59 = str4;
        String str60 = str5;
        String str61 = str6;
        String str62 = str7;
        String str63 = str8;
        String str64 = str9;
        String str65 = str10;
        String str66 = str11;
        String str67 = str12;
        String str68 = str13;
        String str69 = str14;
        String str70 = str16;
        Intrinsics.h(str56, "IDMovie");
        Intrinsics.h(str57, "IDMovieImdb");
        Intrinsics.h(str58, "IDSubMovieFile");
        Intrinsics.h(str59, "IDSubtitle");
        Intrinsics.h(str60, "IDSubtitleFile");
        Intrinsics.h(str61, "ISO639");
        Intrinsics.h(str62, "InfoFormat");
        Intrinsics.h(str63, "InfoOther");
        Intrinsics.h(str64, "InfoReleaseGroup");
        Intrinsics.h(str65, "LanguageName");
        Intrinsics.h(str66, "MatchedBy");
        Intrinsics.h(str67, "MovieByteSize");
        Intrinsics.h(str68, "MovieFPS");
        Intrinsics.h(str69, "MovieHash");
        Intrinsics.h(str15, "MovieImdbRating");
        Intrinsics.h(str16, "MovieKind");
        Intrinsics.h(str17, "MovieName");
        Intrinsics.h(obj, "MovieNameEng");
        Intrinsics.h(str18, "MovieReleaseName");
        Intrinsics.h(str19, "MovieTimeMS");
        Intrinsics.h(str20, "MovieYear");
        Intrinsics.h(str21, "QueryNumber");
        Intrinsics.h(queryParameters, "QueryParameters");
        Intrinsics.h(str22, "SeriesEpisode");
        Intrinsics.h(str23, "SeriesIMDBParent");
        Intrinsics.h(str24, "SeriesSeason");
        Intrinsics.h(str25, "SubActualCD");
        Intrinsics.h(str26, "SubAddDate");
        Intrinsics.h(str27, "SubAuthorComment");
        Intrinsics.h(str28, "SubAutoTranslation");
        Intrinsics.h(str29, "SubBad");
        Intrinsics.h(str30, "SubComments");
        Intrinsics.h(str31, "SubDownloadLink");
        Intrinsics.h(str32, "SubDownloadsCnt");
        Intrinsics.h(str33, "SubEncoding");
        Intrinsics.h(str34, "SubFeatured");
        Intrinsics.h(str35, "SubFileName");
        Intrinsics.h(str36, "SubForeignPartsOnly");
        Intrinsics.h(str37, "SubFormat");
        Intrinsics.h(str38, "SubFromTrusted");
        Intrinsics.h(str39, "SubHD");
        Intrinsics.h(str40, "SubHash");
        Intrinsics.h(str41, "SubHearingImpaired");
        Intrinsics.h(str42, "SubLanguageID");
        Intrinsics.h(str43, "SubLastTS");
        Intrinsics.h(str44, "SubRating");
        Intrinsics.h(str45, "SubSize");
        Intrinsics.h(str46, "SubSumCD");
        Intrinsics.h(str47, "SubSumVotes");
        Intrinsics.h(str48, "SubTSGroup");
        Intrinsics.h(str49, "SubTSGroupHash");
        Intrinsics.h(str50, "SubTranslator");
        Intrinsics.h(str51, "SubtitlesLink");
        Intrinsics.h(str52, "UserID");
        Intrinsics.h(str53, "UserNickName");
        Intrinsics.h(str54, "UserRank");
        Intrinsics.h(str55, "ZipDownloadLink");
        this.IDMovie = str56;
        this.IDMovieImdb = str57;
        this.IDSubMovieFile = str58;
        this.IDSubtitle = str59;
        this.IDSubtitleFile = str60;
        this.ISO639 = str61;
        this.InfoFormat = str62;
        this.InfoOther = str63;
        this.InfoReleaseGroup = str64;
        this.LanguageName = str65;
        this.MatchedBy = str66;
        this.MovieByteSize = str67;
        this.MovieFPS = str68;
        this.MovieHash = str69;
        this.MovieImdbRating = str15;
        this.MovieKind = str16;
        this.MovieName = str17;
        this.MovieNameEng = obj;
        this.MovieReleaseName = str18;
        this.MovieTimeMS = str19;
        this.MovieYear = str20;
        this.QueryCached = i11;
        this.QueryNumber = str21;
        this.QueryParameters = queryParameters;
        this.Score = d11;
        this.SeriesEpisode = str22;
        this.SeriesIMDBParent = str23;
        this.SeriesSeason = str24;
        this.SubActualCD = str25;
        this.SubAddDate = str26;
        this.SubAuthorComment = str27;
        this.SubAutoTranslation = str28;
        this.SubBad = str29;
        this.SubComments = str30;
        this.SubDownloadLink = str31;
        this.SubDownloadsCnt = str32;
        this.SubEncoding = str33;
        this.SubFeatured = str34;
        this.SubFileName = str35;
        this.SubForeignPartsOnly = str36;
        this.SubFormat = str37;
        this.SubFromTrusted = str38;
        this.SubHD = str39;
        this.SubHash = str40;
        this.SubHearingImpaired = str41;
        this.SubLanguageID = str42;
        this.SubLastTS = str43;
        this.SubRating = str44;
        this.SubSize = str45;
        this.SubSumCD = str46;
        this.SubSumVotes = str47;
        this.SubTSGroup = str48;
        this.SubTSGroupHash = str49;
        this.SubTranslator = str50;
        this.SubtitlesLink = str51;
        this.UserID = str52;
        this.UserNickName = str53;
        this.UserRank = str54;
        this.ZipDownloadLink = str55;
    }

    public static /* synthetic */ VlSubtitleBean copy$default(VlSubtitleBean vlSubtitleBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Object obj, String str18, String str19, String str20, int i11, String str21, QueryParameters queryParameters, double d11, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, int i12, int i13, Object obj2) {
        VlSubtitleBean vlSubtitleBean2 = vlSubtitleBean;
        int i14 = i12;
        int i15 = i13;
        return vlSubtitleBean.copy((i14 & 1) != 0 ? vlSubtitleBean2.IDMovie : str, (i14 & 2) != 0 ? vlSubtitleBean2.IDMovieImdb : str2, (i14 & 4) != 0 ? vlSubtitleBean2.IDSubMovieFile : str3, (i14 & 8) != 0 ? vlSubtitleBean2.IDSubtitle : str4, (i14 & 16) != 0 ? vlSubtitleBean2.IDSubtitleFile : str5, (i14 & 32) != 0 ? vlSubtitleBean2.ISO639 : str6, (i14 & 64) != 0 ? vlSubtitleBean2.InfoFormat : str7, (i14 & 128) != 0 ? vlSubtitleBean2.InfoOther : str8, (i14 & 256) != 0 ? vlSubtitleBean2.InfoReleaseGroup : str9, (i14 & 512) != 0 ? vlSubtitleBean2.LanguageName : str10, (i14 & 1024) != 0 ? vlSubtitleBean2.MatchedBy : str11, (i14 & 2048) != 0 ? vlSubtitleBean2.MovieByteSize : str12, (i14 & 4096) != 0 ? vlSubtitleBean2.MovieFPS : str13, (i14 & 8192) != 0 ? vlSubtitleBean2.MovieHash : str14, (i14 & 16384) != 0 ? vlSubtitleBean2.MovieImdbRating : str15, (i14 & 32768) != 0 ? vlSubtitleBean2.MovieKind : str16, (i14 & 65536) != 0 ? vlSubtitleBean2.MovieName : str17, (i14 & 131072) != 0 ? vlSubtitleBean2.MovieNameEng : obj, (i14 & 262144) != 0 ? vlSubtitleBean2.MovieReleaseName : str18, (i14 & 524288) != 0 ? vlSubtitleBean2.MovieTimeMS : str19, (i14 & 1048576) != 0 ? vlSubtitleBean2.MovieYear : str20, (i14 & 2097152) != 0 ? vlSubtitleBean2.QueryCached : i11, (i14 & 4194304) != 0 ? vlSubtitleBean2.QueryNumber : str21, (i14 & 8388608) != 0 ? vlSubtitleBean2.QueryParameters : queryParameters, (i14 & 16777216) != 0 ? vlSubtitleBean2.Score : d11, (i14 & ASTNode.PCTX_STORED) != 0 ? vlSubtitleBean2.SeriesEpisode : str22, (67108864 & i14) != 0 ? vlSubtitleBean2.SeriesIMDBParent : str23, (i14 & ASTNode.NOJIT) != 0 ? vlSubtitleBean2.SeriesSeason : str24, (i14 & ASTNode.DEOP) != 0 ? vlSubtitleBean2.SubActualCD : str25, (i14 & ASTNode.DISCARD) != 0 ? vlSubtitleBean2.SubAddDate : str26, (i14 & 1073741824) != 0 ? vlSubtitleBean2.SubAuthorComment : str27, (i14 & Integer.MIN_VALUE) != 0 ? vlSubtitleBean2.SubAutoTranslation : str28, (i15 & 1) != 0 ? vlSubtitleBean2.SubBad : str29, (i15 & 2) != 0 ? vlSubtitleBean2.SubComments : str30, (i15 & 4) != 0 ? vlSubtitleBean2.SubDownloadLink : str31, (i15 & 8) != 0 ? vlSubtitleBean2.SubDownloadsCnt : str32, (i15 & 16) != 0 ? vlSubtitleBean2.SubEncoding : str33, (i15 & 32) != 0 ? vlSubtitleBean2.SubFeatured : str34, (i15 & 64) != 0 ? vlSubtitleBean2.SubFileName : str35, (i15 & 128) != 0 ? vlSubtitleBean2.SubForeignPartsOnly : str36, (i15 & 256) != 0 ? vlSubtitleBean2.SubFormat : str37, (i15 & 512) != 0 ? vlSubtitleBean2.SubFromTrusted : str38, (i15 & 1024) != 0 ? vlSubtitleBean2.SubHD : str39, (i15 & 2048) != 0 ? vlSubtitleBean2.SubHash : str40, (i15 & 4096) != 0 ? vlSubtitleBean2.SubHearingImpaired : str41, (i15 & 8192) != 0 ? vlSubtitleBean2.SubLanguageID : str42, (i15 & 16384) != 0 ? vlSubtitleBean2.SubLastTS : str43, (i15 & 32768) != 0 ? vlSubtitleBean2.SubRating : str44, (i15 & 65536) != 0 ? vlSubtitleBean2.SubSize : str45, (i15 & 131072) != 0 ? vlSubtitleBean2.SubSumCD : str46, (i15 & 262144) != 0 ? vlSubtitleBean2.SubSumVotes : str47, (i15 & 524288) != 0 ? vlSubtitleBean2.SubTSGroup : str48, (i15 & 1048576) != 0 ? vlSubtitleBean2.SubTSGroupHash : str49, (i15 & 2097152) != 0 ? vlSubtitleBean2.SubTranslator : str50, (i15 & 4194304) != 0 ? vlSubtitleBean2.SubtitlesLink : str51, (i15 & 8388608) != 0 ? vlSubtitleBean2.UserID : str52, (i15 & 16777216) != 0 ? vlSubtitleBean2.UserNickName : str53, (i15 & ASTNode.PCTX_STORED) != 0 ? vlSubtitleBean2.UserRank : str54, (i15 & 67108864) != 0 ? vlSubtitleBean2.ZipDownloadLink : str55);
    }

    public final String component1() {
        return this.IDMovie;
    }

    public final String component10() {
        return this.LanguageName;
    }

    public final String component11() {
        return this.MatchedBy;
    }

    public final String component12() {
        return this.MovieByteSize;
    }

    public final String component13() {
        return this.MovieFPS;
    }

    public final String component14() {
        return this.MovieHash;
    }

    public final String component15() {
        return this.MovieImdbRating;
    }

    public final String component16() {
        return this.MovieKind;
    }

    public final String component17() {
        return this.MovieName;
    }

    public final Object component18() {
        return this.MovieNameEng;
    }

    public final String component19() {
        return this.MovieReleaseName;
    }

    public final String component2() {
        return this.IDMovieImdb;
    }

    public final String component20() {
        return this.MovieTimeMS;
    }

    public final String component21() {
        return this.MovieYear;
    }

    public final int component22() {
        return this.QueryCached;
    }

    public final String component23() {
        return this.QueryNumber;
    }

    public final QueryParameters component24() {
        return this.QueryParameters;
    }

    public final double component25() {
        return this.Score;
    }

    public final String component26() {
        return this.SeriesEpisode;
    }

    public final String component27() {
        return this.SeriesIMDBParent;
    }

    public final String component28() {
        return this.SeriesSeason;
    }

    public final String component29() {
        return this.SubActualCD;
    }

    public final String component3() {
        return this.IDSubMovieFile;
    }

    public final String component30() {
        return this.SubAddDate;
    }

    public final String component31() {
        return this.SubAuthorComment;
    }

    public final String component32() {
        return this.SubAutoTranslation;
    }

    public final String component33() {
        return this.SubBad;
    }

    public final String component34() {
        return this.SubComments;
    }

    public final String component35() {
        return this.SubDownloadLink;
    }

    public final String component36() {
        return this.SubDownloadsCnt;
    }

    public final String component37() {
        return this.SubEncoding;
    }

    public final String component38() {
        return this.SubFeatured;
    }

    public final String component39() {
        return this.SubFileName;
    }

    public final String component4() {
        return this.IDSubtitle;
    }

    public final String component40() {
        return this.SubForeignPartsOnly;
    }

    public final String component41() {
        return this.SubFormat;
    }

    public final String component42() {
        return this.SubFromTrusted;
    }

    public final String component43() {
        return this.SubHD;
    }

    public final String component44() {
        return this.SubHash;
    }

    public final String component45() {
        return this.SubHearingImpaired;
    }

    public final String component46() {
        return this.SubLanguageID;
    }

    public final String component47() {
        return this.SubLastTS;
    }

    public final String component48() {
        return this.SubRating;
    }

    public final String component49() {
        return this.SubSize;
    }

    public final String component5() {
        return this.IDSubtitleFile;
    }

    public final String component50() {
        return this.SubSumCD;
    }

    public final String component51() {
        return this.SubSumVotes;
    }

    public final String component52() {
        return this.SubTSGroup;
    }

    public final String component53() {
        return this.SubTSGroupHash;
    }

    public final String component54() {
        return this.SubTranslator;
    }

    public final String component55() {
        return this.SubtitlesLink;
    }

    public final String component56() {
        return this.UserID;
    }

    public final String component57() {
        return this.UserNickName;
    }

    public final String component58() {
        return this.UserRank;
    }

    public final String component59() {
        return this.ZipDownloadLink;
    }

    public final String component6() {
        return this.ISO639;
    }

    public final String component7() {
        return this.InfoFormat;
    }

    public final String component8() {
        return this.InfoOther;
    }

    public final String component9() {
        return this.InfoReleaseGroup;
    }

    public final VlSubtitleBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Object obj, String str18, String str19, String str20, int i11, String str21, QueryParameters queryParameters, double d11, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55) {
        String str56 = str;
        Intrinsics.h(str56, "IDMovie");
        Intrinsics.h(str2, "IDMovieImdb");
        Intrinsics.h(str3, "IDSubMovieFile");
        Intrinsics.h(str4, "IDSubtitle");
        Intrinsics.h(str5, "IDSubtitleFile");
        Intrinsics.h(str6, "ISO639");
        Intrinsics.h(str7, "InfoFormat");
        Intrinsics.h(str8, "InfoOther");
        Intrinsics.h(str9, "InfoReleaseGroup");
        Intrinsics.h(str10, "LanguageName");
        Intrinsics.h(str11, "MatchedBy");
        Intrinsics.h(str12, "MovieByteSize");
        Intrinsics.h(str13, "MovieFPS");
        Intrinsics.h(str14, "MovieHash");
        Intrinsics.h(str15, "MovieImdbRating");
        Intrinsics.h(str16, "MovieKind");
        Intrinsics.h(str17, "MovieName");
        Intrinsics.h(obj, "MovieNameEng");
        Intrinsics.h(str18, "MovieReleaseName");
        Intrinsics.h(str19, "MovieTimeMS");
        Intrinsics.h(str20, "MovieYear");
        Intrinsics.h(str21, "QueryNumber");
        Intrinsics.h(queryParameters, "QueryParameters");
        Intrinsics.h(str22, "SeriesEpisode");
        Intrinsics.h(str23, "SeriesIMDBParent");
        Intrinsics.h(str24, "SeriesSeason");
        Intrinsics.h(str25, "SubActualCD");
        Intrinsics.h(str26, "SubAddDate");
        Intrinsics.h(str27, "SubAuthorComment");
        Intrinsics.h(str28, "SubAutoTranslation");
        Intrinsics.h(str29, "SubBad");
        Intrinsics.h(str30, "SubComments");
        Intrinsics.h(str31, "SubDownloadLink");
        Intrinsics.h(str32, "SubDownloadsCnt");
        Intrinsics.h(str33, "SubEncoding");
        Intrinsics.h(str34, "SubFeatured");
        Intrinsics.h(str35, "SubFileName");
        Intrinsics.h(str36, "SubForeignPartsOnly");
        Intrinsics.h(str37, "SubFormat");
        Intrinsics.h(str38, "SubFromTrusted");
        Intrinsics.h(str39, "SubHD");
        Intrinsics.h(str40, "SubHash");
        Intrinsics.h(str41, "SubHearingImpaired");
        Intrinsics.h(str42, "SubLanguageID");
        Intrinsics.h(str43, "SubLastTS");
        Intrinsics.h(str44, "SubRating");
        Intrinsics.h(str45, "SubSize");
        Intrinsics.h(str46, "SubSumCD");
        Intrinsics.h(str47, "SubSumVotes");
        Intrinsics.h(str48, "SubTSGroup");
        Intrinsics.h(str49, "SubTSGroupHash");
        Intrinsics.h(str50, "SubTranslator");
        Intrinsics.h(str51, "SubtitlesLink");
        Intrinsics.h(str52, "UserID");
        Intrinsics.h(str53, "UserNickName");
        Intrinsics.h(str54, "UserRank");
        Intrinsics.h(str55, "ZipDownloadLink");
        return new VlSubtitleBean(str56, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, obj, str18, str19, str20, i11, str21, queryParameters, d11, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VlSubtitleBean)) {
            return false;
        }
        VlSubtitleBean vlSubtitleBean = (VlSubtitleBean) obj;
        if (Intrinsics.c(this.IDMovie, vlSubtitleBean.IDMovie) && Intrinsics.c(this.IDMovieImdb, vlSubtitleBean.IDMovieImdb) && Intrinsics.c(this.IDSubMovieFile, vlSubtitleBean.IDSubMovieFile) && Intrinsics.c(this.IDSubtitle, vlSubtitleBean.IDSubtitle) && Intrinsics.c(this.IDSubtitleFile, vlSubtitleBean.IDSubtitleFile) && Intrinsics.c(this.ISO639, vlSubtitleBean.ISO639) && Intrinsics.c(this.InfoFormat, vlSubtitleBean.InfoFormat) && Intrinsics.c(this.InfoOther, vlSubtitleBean.InfoOther) && Intrinsics.c(this.InfoReleaseGroup, vlSubtitleBean.InfoReleaseGroup) && Intrinsics.c(this.LanguageName, vlSubtitleBean.LanguageName) && Intrinsics.c(this.MatchedBy, vlSubtitleBean.MatchedBy) && Intrinsics.c(this.MovieByteSize, vlSubtitleBean.MovieByteSize) && Intrinsics.c(this.MovieFPS, vlSubtitleBean.MovieFPS) && Intrinsics.c(this.MovieHash, vlSubtitleBean.MovieHash) && Intrinsics.c(this.MovieImdbRating, vlSubtitleBean.MovieImdbRating) && Intrinsics.c(this.MovieKind, vlSubtitleBean.MovieKind) && Intrinsics.c(this.MovieName, vlSubtitleBean.MovieName) && Intrinsics.c(this.MovieNameEng, vlSubtitleBean.MovieNameEng) && Intrinsics.c(this.MovieReleaseName, vlSubtitleBean.MovieReleaseName) && Intrinsics.c(this.MovieTimeMS, vlSubtitleBean.MovieTimeMS) && Intrinsics.c(this.MovieYear, vlSubtitleBean.MovieYear) && this.QueryCached == vlSubtitleBean.QueryCached && Intrinsics.c(this.QueryNumber, vlSubtitleBean.QueryNumber) && Intrinsics.c(this.QueryParameters, vlSubtitleBean.QueryParameters) && Double.compare(this.Score, vlSubtitleBean.Score) == 0 && Intrinsics.c(this.SeriesEpisode, vlSubtitleBean.SeriesEpisode) && Intrinsics.c(this.SeriesIMDBParent, vlSubtitleBean.SeriesIMDBParent) && Intrinsics.c(this.SeriesSeason, vlSubtitleBean.SeriesSeason) && Intrinsics.c(this.SubActualCD, vlSubtitleBean.SubActualCD) && Intrinsics.c(this.SubAddDate, vlSubtitleBean.SubAddDate) && Intrinsics.c(this.SubAuthorComment, vlSubtitleBean.SubAuthorComment) && Intrinsics.c(this.SubAutoTranslation, vlSubtitleBean.SubAutoTranslation) && Intrinsics.c(this.SubBad, vlSubtitleBean.SubBad) && Intrinsics.c(this.SubComments, vlSubtitleBean.SubComments) && Intrinsics.c(this.SubDownloadLink, vlSubtitleBean.SubDownloadLink) && Intrinsics.c(this.SubDownloadsCnt, vlSubtitleBean.SubDownloadsCnt) && Intrinsics.c(this.SubEncoding, vlSubtitleBean.SubEncoding) && Intrinsics.c(this.SubFeatured, vlSubtitleBean.SubFeatured) && Intrinsics.c(this.SubFileName, vlSubtitleBean.SubFileName) && Intrinsics.c(this.SubForeignPartsOnly, vlSubtitleBean.SubForeignPartsOnly) && Intrinsics.c(this.SubFormat, vlSubtitleBean.SubFormat) && Intrinsics.c(this.SubFromTrusted, vlSubtitleBean.SubFromTrusted) && Intrinsics.c(this.SubHD, vlSubtitleBean.SubHD) && Intrinsics.c(this.SubHash, vlSubtitleBean.SubHash) && Intrinsics.c(this.SubHearingImpaired, vlSubtitleBean.SubHearingImpaired) && Intrinsics.c(this.SubLanguageID, vlSubtitleBean.SubLanguageID) && Intrinsics.c(this.SubLastTS, vlSubtitleBean.SubLastTS) && Intrinsics.c(this.SubRating, vlSubtitleBean.SubRating) && Intrinsics.c(this.SubSize, vlSubtitleBean.SubSize) && Intrinsics.c(this.SubSumCD, vlSubtitleBean.SubSumCD) && Intrinsics.c(this.SubSumVotes, vlSubtitleBean.SubSumVotes) && Intrinsics.c(this.SubTSGroup, vlSubtitleBean.SubTSGroup) && Intrinsics.c(this.SubTSGroupHash, vlSubtitleBean.SubTSGroupHash) && Intrinsics.c(this.SubTranslator, vlSubtitleBean.SubTranslator) && Intrinsics.c(this.SubtitlesLink, vlSubtitleBean.SubtitlesLink) && Intrinsics.c(this.UserID, vlSubtitleBean.UserID) && Intrinsics.c(this.UserNickName, vlSubtitleBean.UserNickName) && Intrinsics.c(this.UserRank, vlSubtitleBean.UserRank) && Intrinsics.c(this.ZipDownloadLink, vlSubtitleBean.ZipDownloadLink)) {
            return true;
        }
        return false;
    }

    public final String getIDMovie() {
        return this.IDMovie;
    }

    public final String getIDMovieImdb() {
        return this.IDMovieImdb;
    }

    public final String getIDSubMovieFile() {
        return this.IDSubMovieFile;
    }

    public final String getIDSubtitle() {
        return this.IDSubtitle;
    }

    public final String getIDSubtitleFile() {
        return this.IDSubtitleFile;
    }

    public final String getISO639() {
        return this.ISO639;
    }

    public final String getInfoFormat() {
        return this.InfoFormat;
    }

    public final String getInfoOther() {
        return this.InfoOther;
    }

    public final String getInfoReleaseGroup() {
        return this.InfoReleaseGroup;
    }

    public final String getLanguageName() {
        return this.LanguageName;
    }

    public final String getMatchedBy() {
        return this.MatchedBy;
    }

    public final String getMovieByteSize() {
        return this.MovieByteSize;
    }

    public final String getMovieFPS() {
        return this.MovieFPS;
    }

    public final String getMovieHash() {
        return this.MovieHash;
    }

    public final String getMovieImdbRating() {
        return this.MovieImdbRating;
    }

    public final String getMovieKind() {
        return this.MovieKind;
    }

    public final String getMovieName() {
        return this.MovieName;
    }

    public final Object getMovieNameEng() {
        return this.MovieNameEng;
    }

    public final String getMovieReleaseName() {
        return this.MovieReleaseName;
    }

    public final String getMovieTimeMS() {
        return this.MovieTimeMS;
    }

    public final String getMovieYear() {
        return this.MovieYear;
    }

    public final int getQueryCached() {
        return this.QueryCached;
    }

    public final String getQueryNumber() {
        return this.QueryNumber;
    }

    public final QueryParameters getQueryParameters() {
        return this.QueryParameters;
    }

    public final double getScore() {
        return this.Score;
    }

    public final String getSeriesEpisode() {
        return this.SeriesEpisode;
    }

    public final String getSeriesIMDBParent() {
        return this.SeriesIMDBParent;
    }

    public final String getSeriesSeason() {
        return this.SeriesSeason;
    }

    public final String getSubActualCD() {
        return this.SubActualCD;
    }

    public final String getSubAddDate() {
        return this.SubAddDate;
    }

    public final String getSubAuthorComment() {
        return this.SubAuthorComment;
    }

    public final String getSubAutoTranslation() {
        return this.SubAutoTranslation;
    }

    public final String getSubBad() {
        return this.SubBad;
    }

    public final String getSubComments() {
        return this.SubComments;
    }

    public final String getSubDownloadLink() {
        return this.SubDownloadLink;
    }

    public final String getSubDownloadsCnt() {
        return this.SubDownloadsCnt;
    }

    public final String getSubEncoding() {
        return this.SubEncoding;
    }

    public final String getSubFeatured() {
        return this.SubFeatured;
    }

    public final String getSubFileName() {
        return this.SubFileName;
    }

    public final String getSubForeignPartsOnly() {
        return this.SubForeignPartsOnly;
    }

    public final String getSubFormat() {
        return this.SubFormat;
    }

    public final String getSubFromTrusted() {
        return this.SubFromTrusted;
    }

    public final String getSubHD() {
        return this.SubHD;
    }

    public final String getSubHash() {
        return this.SubHash;
    }

    public final String getSubHearingImpaired() {
        return this.SubHearingImpaired;
    }

    public final String getSubLanguageID() {
        return this.SubLanguageID;
    }

    public final String getSubLastTS() {
        return this.SubLastTS;
    }

    public final String getSubRating() {
        return this.SubRating;
    }

    public final String getSubSize() {
        return this.SubSize;
    }

    public final String getSubSumCD() {
        return this.SubSumCD;
    }

    public final String getSubSumVotes() {
        return this.SubSumVotes;
    }

    public final String getSubTSGroup() {
        return this.SubTSGroup;
    }

    public final String getSubTSGroupHash() {
        return this.SubTSGroupHash;
    }

    public final String getSubTranslator() {
        return this.SubTranslator;
    }

    public final String getSubtitlesLink() {
        return this.SubtitlesLink;
    }

    public final String getUserID() {
        return this.UserID;
    }

    public final String getUserNickName() {
        return this.UserNickName;
    }

    public final String getUserRank() {
        return this.UserRank;
    }

    public final String getZipDownloadLink() {
        return this.ZipDownloadLink;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.IDMovie.hashCode() * 31) + this.IDMovieImdb.hashCode()) * 31) + this.IDSubMovieFile.hashCode()) * 31) + this.IDSubtitle.hashCode()) * 31) + this.IDSubtitleFile.hashCode()) * 31) + this.ISO639.hashCode()) * 31) + this.InfoFormat.hashCode()) * 31) + this.InfoOther.hashCode()) * 31) + this.InfoReleaseGroup.hashCode()) * 31) + this.LanguageName.hashCode()) * 31) + this.MatchedBy.hashCode()) * 31) + this.MovieByteSize.hashCode()) * 31) + this.MovieFPS.hashCode()) * 31) + this.MovieHash.hashCode()) * 31) + this.MovieImdbRating.hashCode()) * 31) + this.MovieKind.hashCode()) * 31) + this.MovieName.hashCode()) * 31) + this.MovieNameEng.hashCode()) * 31) + this.MovieReleaseName.hashCode()) * 31) + this.MovieTimeMS.hashCode()) * 31) + this.MovieYear.hashCode()) * 31) + this.QueryCached) * 31) + this.QueryNumber.hashCode()) * 31) + this.QueryParameters.hashCode()) * 31) + Double.doubleToLongBits(this.Score)) * 31) + this.SeriesEpisode.hashCode()) * 31) + this.SeriesIMDBParent.hashCode()) * 31) + this.SeriesSeason.hashCode()) * 31) + this.SubActualCD.hashCode()) * 31) + this.SubAddDate.hashCode()) * 31) + this.SubAuthorComment.hashCode()) * 31) + this.SubAutoTranslation.hashCode()) * 31) + this.SubBad.hashCode()) * 31) + this.SubComments.hashCode()) * 31) + this.SubDownloadLink.hashCode()) * 31) + this.SubDownloadsCnt.hashCode()) * 31) + this.SubEncoding.hashCode()) * 31) + this.SubFeatured.hashCode()) * 31) + this.SubFileName.hashCode()) * 31) + this.SubForeignPartsOnly.hashCode()) * 31) + this.SubFormat.hashCode()) * 31) + this.SubFromTrusted.hashCode()) * 31) + this.SubHD.hashCode()) * 31) + this.SubHash.hashCode()) * 31) + this.SubHearingImpaired.hashCode()) * 31) + this.SubLanguageID.hashCode()) * 31) + this.SubLastTS.hashCode()) * 31) + this.SubRating.hashCode()) * 31) + this.SubSize.hashCode()) * 31) + this.SubSumCD.hashCode()) * 31) + this.SubSumVotes.hashCode()) * 31) + this.SubTSGroup.hashCode()) * 31) + this.SubTSGroupHash.hashCode()) * 31) + this.SubTranslator.hashCode()) * 31) + this.SubtitlesLink.hashCode()) * 31) + this.UserID.hashCode()) * 31) + this.UserNickName.hashCode()) * 31) + this.UserRank.hashCode()) * 31) + this.ZipDownloadLink.hashCode();
    }

    public String toString() {
        String str = this.IDMovie;
        String str2 = this.IDMovieImdb;
        String str3 = this.IDSubMovieFile;
        String str4 = this.IDSubtitle;
        String str5 = this.IDSubtitleFile;
        String str6 = this.ISO639;
        String str7 = this.InfoFormat;
        String str8 = this.InfoOther;
        String str9 = this.InfoReleaseGroup;
        String str10 = this.LanguageName;
        String str11 = this.MatchedBy;
        String str12 = this.MovieByteSize;
        String str13 = this.MovieFPS;
        String str14 = this.MovieHash;
        String str15 = this.MovieImdbRating;
        String str16 = this.MovieKind;
        String str17 = this.MovieName;
        Object obj = this.MovieNameEng;
        String str18 = this.MovieReleaseName;
        String str19 = this.MovieTimeMS;
        String str20 = this.MovieYear;
        int i11 = this.QueryCached;
        String str21 = this.QueryNumber;
        String str22 = str14;
        QueryParameters queryParameters = this.QueryParameters;
        double d11 = this.Score;
        String str23 = this.SeriesEpisode;
        String str24 = this.SeriesIMDBParent;
        String str25 = this.SeriesSeason;
        String str26 = this.SubActualCD;
        String str27 = this.SubAddDate;
        String str28 = this.SubAuthorComment;
        String str29 = this.SubAutoTranslation;
        String str30 = this.SubBad;
        String str31 = this.SubComments;
        String str32 = this.SubDownloadLink;
        String str33 = this.SubDownloadsCnt;
        String str34 = this.SubEncoding;
        String str35 = this.SubFeatured;
        String str36 = this.SubFileName;
        String str37 = this.SubForeignPartsOnly;
        String str38 = this.SubFormat;
        String str39 = this.SubFromTrusted;
        String str40 = this.SubHD;
        String str41 = this.SubHash;
        String str42 = this.SubHearingImpaired;
        String str43 = this.SubLanguageID;
        String str44 = this.SubLastTS;
        String str45 = this.SubRating;
        String str46 = this.SubSize;
        String str47 = this.SubSumCD;
        String str48 = this.SubSumVotes;
        String str49 = this.SubTSGroup;
        String str50 = this.SubTSGroupHash;
        String str51 = this.SubTranslator;
        String str52 = this.SubtitlesLink;
        String str53 = this.UserID;
        String str54 = this.UserNickName;
        String str55 = this.UserRank;
        String str56 = this.ZipDownloadLink;
        return "VlSubtitleBean(IDMovie=" + str + ", IDMovieImdb=" + str2 + ", IDSubMovieFile=" + str3 + ", IDSubtitle=" + str4 + ", IDSubtitleFile=" + str5 + ", ISO639=" + str6 + ", InfoFormat=" + str7 + ", InfoOther=" + str8 + ", InfoReleaseGroup=" + str9 + ", LanguageName=" + str10 + ", MatchedBy=" + str11 + ", MovieByteSize=" + str12 + ", MovieFPS=" + str13 + ", MovieHash=" + str22 + ", MovieImdbRating=" + str15 + ", MovieKind=" + str16 + ", MovieName=" + str17 + ", MovieNameEng=" + obj + ", MovieReleaseName=" + str18 + ", MovieTimeMS=" + str19 + ", MovieYear=" + str20 + ", QueryCached=" + i11 + ", QueryNumber=" + str21 + ", QueryParameters=" + queryParameters + ", Score=" + d11 + ", SeriesEpisode=" + str23 + ", SeriesIMDBParent=" + str24 + ", SeriesSeason=" + str25 + ", SubActualCD=" + str26 + ", SubAddDate=" + str27 + ", SubAuthorComment=" + str28 + ", SubAutoTranslation=" + str29 + ", SubBad=" + str30 + ", SubComments=" + str31 + ", SubDownloadLink=" + str32 + ", SubDownloadsCnt=" + str33 + ", SubEncoding=" + str34 + ", SubFeatured=" + str35 + ", SubFileName=" + str36 + ", SubForeignPartsOnly=" + str37 + ", SubFormat=" + str38 + ", SubFromTrusted=" + str39 + ", SubHD=" + str40 + ", SubHash=" + str41 + ", SubHearingImpaired=" + str42 + ", SubLanguageID=" + str43 + ", SubLastTS=" + str44 + ", SubRating=" + str45 + ", SubSize=" + str46 + ", SubSumCD=" + str47 + ", SubSumVotes=" + str48 + ", SubTSGroup=" + str49 + ", SubTSGroupHash=" + str50 + ", SubTranslator=" + str51 + ", SubtitlesLink=" + str52 + ", UserID=" + str53 + ", UserNickName=" + str54 + ", UserRank=" + str55 + ", ZipDownloadLink=" + str56 + ")";
    }

    public final SubtitleItem toSubtitleBean() {
        long j11;
        int i11;
        int i12;
        String str = this.IDSubtitle;
        String str2 = this.ISO639;
        String str3 = this.LanguageName;
        String str4 = this.SubFileName;
        String str5 = this.SubDownloadLink;
        try {
            j11 = Long.parseLong(this.SubSize);
        } catch (Exception unused) {
            j11 = 0;
        }
        Long valueOf = Long.valueOf(j11);
        try {
            i11 = Integer.parseInt(this.SeriesSeason);
        } catch (Exception unused2) {
            i11 = Integer.parseInt(this.QueryParameters.getSeason());
        }
        Integer valueOf2 = Integer.valueOf(i11);
        try {
            i12 = Integer.parseInt(this.SeriesEpisode);
        } catch (Exception unused3) {
            i12 = Integer.parseInt(this.QueryParameters.getEpisode());
        }
        return new SubtitleItem(str, str2, str3, str4, str5, valueOf, 0L, valueOf2, Integer.valueOf(i12), (Integer) null, 4);
    }
}
