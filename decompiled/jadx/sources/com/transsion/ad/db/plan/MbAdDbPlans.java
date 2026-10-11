package com.transsion.ad.db.plan;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0003\b\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010+\u001a\u00020,\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010.\u001a\u00020,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b0\u00101J\n\u0010\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010AJ\u0011\u0010\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010AJ\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010AJ\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010­\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010(HÆ\u0003¢\u0006\u0002\u0010~J\u0012\u0010°\u0001\u001a\u0004\u0018\u00010*HÆ\u0003¢\u0006\u0003\u0010\u0001J\n\u0010±\u0001\u001a\u00020,HÆ\u0003J\n\u0010²\u0001\u001a\u00020,HÆ\u0003J\n\u0010³\u0001\u001a\u00020,HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0004\u0010µ\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010¶\u0001J\u0016\u0010·\u0001\u001a\u00020,2\n\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001HÖ\u0003J\n\u0010º\u0001\u001a\u00020\nHÖ\u0001J\n\u0010»\u0001\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00103\"\u0004\b=\u00105R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00103\"\u0004\b?\u00105R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00103\"\u0004\bH\u00105R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u00103\"\u0004\bJ\u00105R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00103\"\u0004\bL\u00105R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00103\"\u0004\bN\u00105R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010P\"\u0004\bT\u0010RR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010P\"\u0004\bX\u0010RR\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010P\"\u0004\bZ\u0010RR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010P\"\u0004\b\\\u0010RR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u00103\"\u0004\b^\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u00103\"\u0004\b`\u00105R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u00103\"\u0004\bb\u00105R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00103\"\u0004\bd\u00105R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\be\u0010A\"\u0004\bf\u0010CR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u00103\"\u0004\bh\u00105R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u00103\"\u0004\bj\u00105R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u00103\"\u0004\bl\u00105R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u00103\"\u0004\bn\u00105R\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u00103\"\u0004\bp\u00105R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u00103\"\u0004\br\u00105R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u00103\"\u0004\bt\u00105R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u00103\"\u0004\bv\u00105R\u001c\u0010$\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u00103\"\u0004\bx\u00105R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u00103\"\u0004\bz\u00105R\u001c\u0010&\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u00103\"\u0004\b|\u00105R \u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0012\n\u0003\u0010\u0001\u001a\u0004\b}\u0010~\"\u0005\b\u0010\u0001R#\u0010)\u001a\u0004\u0018\u00010*X\u000e¢\u0006\u0015\n\u0003\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001d\u0010+\u001a\u00020,X\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b+\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0013\u0010-\u001a\u00020,¢\u0006\n\n\u0000\u001a\u0006\b\u0001\u0010\u0001R\u0013\u0010.\u001a\u00020,¢\u0006\n\n\u0000\u001a\u0006\b\u0001\u0010\u0001R\u0014\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0001\u00103¨\u0006¼\u0001"}, d2 = {"Lcom/transsion/ad/db/plan/MbAdDbPlans;", "Ljava/io/Serializable;", "id", "", "version", "name", "startTime", "endTime", "extraConfig", "displayTimes", "", "showedTimes", "showDate", "advertiserName", "advertiserAvatar", "advertiserAvatarPath", "brand", "", "denyBrand", "model", "denyModel", "country", "scenes", "adSource", "extAdSlot", "adMaterialList", "adPlanUpdateTime", "sort", "adShowLevel", "filterClientVersion", "adPlanCreateTime", "appStarDesc", "appSizeDesc", "ctxEnableExpr", "ctxDisableExpr", "ctxAttributeConfig", "dispatchTimeStart", "dispatchTimeEnd", "extImage", "bidEcpmCent", "", "ecpmCent", "", "isValid", "", "h5LinkPreload", "h5LinkOpenByCct", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;ZZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getName", "setName", "getStartTime", "setStartTime", "getEndTime", "setEndTime", "getExtraConfig", "setExtraConfig", "getDisplayTimes", "()Ljava/lang/Integer;", "setDisplayTimes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getShowedTimes", "setShowedTimes", "getShowDate", "setShowDate", "getAdvertiserName", "setAdvertiserName", "getAdvertiserAvatar", "setAdvertiserAvatar", "getAdvertiserAvatarPath", "setAdvertiserAvatarPath", "getBrand", "()Ljava/util/List;", "setBrand", "(Ljava/util/List;)V", "getDenyBrand", "setDenyBrand", "getModel", "setModel", "getDenyModel", "setDenyModel", "getCountry", "setCountry", "getScenes", "setScenes", "getAdSource", "setAdSource", "getExtAdSlot", "setExtAdSlot", "getAdMaterialList", "setAdMaterialList", "getAdPlanUpdateTime", "setAdPlanUpdateTime", "getSort", "setSort", "getAdShowLevel", "setAdShowLevel", "getFilterClientVersion", "setFilterClientVersion", "getAdPlanCreateTime", "setAdPlanCreateTime", "getAppStarDesc", "setAppStarDesc", "getAppSizeDesc", "setAppSizeDesc", "getCtxEnableExpr", "setCtxEnableExpr", "getCtxDisableExpr", "setCtxDisableExpr", "getCtxAttributeConfig", "setCtxAttributeConfig", "getDispatchTimeStart", "setDispatchTimeStart", "getDispatchTimeEnd", "setDispatchTimeEnd", "getExtImage", "setExtImage", "getBidEcpmCent", "()Ljava/lang/Double;", "setBidEcpmCent", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getEcpmCent", "()Ljava/lang/Long;", "setEcpmCent", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "()Z", "setValid", "(Z)V", "getH5LinkPreload", "getH5LinkOpenByCct", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;ZZZLjava/lang/String;)Lcom/transsion/ad/db/plan/MbAdDbPlans;", "equals", "other", "", "hashCode", "toString", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MbAdDbPlans implements Serializable {
    private String adMaterialList;
    private String adPlanCreateTime;
    private String adPlanUpdateTime;
    private String adShowLevel;
    private String adSource;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String appSizeDesc;
    private String appStarDesc;
    private Double bidEcpmCent;
    private List<String> brand;
    private List<String> country;
    private final String countryCode;
    private String ctxAttributeConfig;
    private String ctxDisableExpr;
    private String ctxEnableExpr;
    private List<String> denyBrand;
    private List<String> denyModel;
    private String dispatchTimeEnd;
    private String dispatchTimeStart;
    private Integer displayTimes;
    private Long ecpmCent;
    private String endTime;
    private String extAdSlot;
    private String extImage;
    private String extraConfig;
    private String filterClientVersion;
    private final boolean h5LinkOpenByCct;
    private final boolean h5LinkPreload;

    /* renamed from: id  reason: collision with root package name */
    private String f51441id;
    private boolean isValid;
    private List<String> model;
    private String name;
    private List<String> scenes;
    private String showDate;
    private Integer showedTimes;
    private Integer sort;
    private String startTime;
    private String version;

    public MbAdDbPlans(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, String str11, String str12, String str13, String str14, Integer num3, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str26) {
        Intrinsics.h(str, "id");
        this.f51441id = str;
        this.version = str2;
        this.name = str3;
        this.startTime = str4;
        this.endTime = str5;
        this.extraConfig = str6;
        this.displayTimes = num;
        this.showedTimes = num2;
        this.showDate = str7;
        this.advertiserName = str8;
        this.advertiserAvatar = str9;
        this.advertiserAvatarPath = str10;
        this.brand = list;
        this.denyBrand = list2;
        this.model = list3;
        this.denyModel = list4;
        this.country = list5;
        this.scenes = list6;
        this.adSource = str11;
        this.extAdSlot = str12;
        this.adMaterialList = str13;
        this.adPlanUpdateTime = str14;
        this.sort = num3;
        this.adShowLevel = str15;
        this.filterClientVersion = str16;
        this.adPlanCreateTime = str17;
        this.appStarDesc = str18;
        this.appSizeDesc = str19;
        this.ctxEnableExpr = str20;
        this.ctxDisableExpr = str21;
        this.ctxAttributeConfig = str22;
        this.dispatchTimeStart = str23;
        this.dispatchTimeEnd = str24;
        this.extImage = str25;
        this.bidEcpmCent = d11;
        this.ecpmCent = l11;
        this.isValid = z10;
        this.h5LinkPreload = z11;
        this.h5LinkOpenByCct = z12;
        this.countryCode = str26;
    }

    public static /* synthetic */ MbAdDbPlans copy$default(MbAdDbPlans mbAdDbPlans, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, List list, List list2, List list3, List list4, List list5, List list6, String str11, String str12, String str13, String str14, Integer num3, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str26, int i11, int i12, Object obj) {
        MbAdDbPlans mbAdDbPlans2 = mbAdDbPlans;
        int i13 = i11;
        int i14 = i12;
        return mbAdDbPlans.copy((i13 & 1) != 0 ? mbAdDbPlans2.f51441id : str, (i13 & 2) != 0 ? mbAdDbPlans2.version : str2, (i13 & 4) != 0 ? mbAdDbPlans2.name : str3, (i13 & 8) != 0 ? mbAdDbPlans2.startTime : str4, (i13 & 16) != 0 ? mbAdDbPlans2.endTime : str5, (i13 & 32) != 0 ? mbAdDbPlans2.extraConfig : str6, (i13 & 64) != 0 ? mbAdDbPlans2.displayTimes : num, (i13 & 128) != 0 ? mbAdDbPlans2.showedTimes : num2, (i13 & 256) != 0 ? mbAdDbPlans2.showDate : str7, (i13 & 512) != 0 ? mbAdDbPlans2.advertiserName : str8, (i13 & 1024) != 0 ? mbAdDbPlans2.advertiserAvatar : str9, (i13 & 2048) != 0 ? mbAdDbPlans2.advertiserAvatarPath : str10, (i13 & 4096) != 0 ? mbAdDbPlans2.brand : list, (i13 & 8192) != 0 ? mbAdDbPlans2.denyBrand : list2, (i13 & 16384) != 0 ? mbAdDbPlans2.model : list3, (i13 & 32768) != 0 ? mbAdDbPlans2.denyModel : list4, (i13 & 65536) != 0 ? mbAdDbPlans2.country : list5, (i13 & 131072) != 0 ? mbAdDbPlans2.scenes : list6, (i13 & 262144) != 0 ? mbAdDbPlans2.adSource : str11, (i13 & 524288) != 0 ? mbAdDbPlans2.extAdSlot : str12, (i13 & 1048576) != 0 ? mbAdDbPlans2.adMaterialList : str13, (i13 & 2097152) != 0 ? mbAdDbPlans2.adPlanUpdateTime : str14, (i13 & 4194304) != 0 ? mbAdDbPlans2.sort : num3, (i13 & 8388608) != 0 ? mbAdDbPlans2.adShowLevel : str15, (i13 & 16777216) != 0 ? mbAdDbPlans2.filterClientVersion : str16, (i13 & ASTNode.PCTX_STORED) != 0 ? mbAdDbPlans2.adPlanCreateTime : str17, (i13 & 67108864) != 0 ? mbAdDbPlans2.appStarDesc : str18, (i13 & ASTNode.NOJIT) != 0 ? mbAdDbPlans2.appSizeDesc : str19, (i13 & ASTNode.DEOP) != 0 ? mbAdDbPlans2.ctxEnableExpr : str20, (i13 & ASTNode.DISCARD) != 0 ? mbAdDbPlans2.ctxDisableExpr : str21, (i13 & 1073741824) != 0 ? mbAdDbPlans2.ctxAttributeConfig : str22, (i13 & Integer.MIN_VALUE) != 0 ? mbAdDbPlans2.dispatchTimeStart : str23, (i14 & 1) != 0 ? mbAdDbPlans2.dispatchTimeEnd : str24, (i14 & 2) != 0 ? mbAdDbPlans2.extImage : str25, (i14 & 4) != 0 ? mbAdDbPlans2.bidEcpmCent : d11, (i14 & 8) != 0 ? mbAdDbPlans2.ecpmCent : l11, (i14 & 16) != 0 ? mbAdDbPlans2.isValid : z10, (i14 & 32) != 0 ? mbAdDbPlans2.h5LinkPreload : z11, (i14 & 64) != 0 ? mbAdDbPlans2.h5LinkOpenByCct : z12, (i14 & 128) != 0 ? mbAdDbPlans2.countryCode : str26);
    }

    public final String component1() {
        return this.f51441id;
    }

    public final String component10() {
        return this.advertiserName;
    }

    public final String component11() {
        return this.advertiserAvatar;
    }

    public final String component12() {
        return this.advertiserAvatarPath;
    }

    public final List<String> component13() {
        return this.brand;
    }

    public final List<String> component14() {
        return this.denyBrand;
    }

    public final List<String> component15() {
        return this.model;
    }

    public final List<String> component16() {
        return this.denyModel;
    }

    public final List<String> component17() {
        return this.country;
    }

    public final List<String> component18() {
        return this.scenes;
    }

    public final String component19() {
        return this.adSource;
    }

    public final String component2() {
        return this.version;
    }

    public final String component20() {
        return this.extAdSlot;
    }

    public final String component21() {
        return this.adMaterialList;
    }

    public final String component22() {
        return this.adPlanUpdateTime;
    }

    public final Integer component23() {
        return this.sort;
    }

    public final String component24() {
        return this.adShowLevel;
    }

    public final String component25() {
        return this.filterClientVersion;
    }

    public final String component26() {
        return this.adPlanCreateTime;
    }

    public final String component27() {
        return this.appStarDesc;
    }

    public final String component28() {
        return this.appSizeDesc;
    }

    public final String component29() {
        return this.ctxEnableExpr;
    }

    public final String component3() {
        return this.name;
    }

    public final String component30() {
        return this.ctxDisableExpr;
    }

    public final String component31() {
        return this.ctxAttributeConfig;
    }

    public final String component32() {
        return this.dispatchTimeStart;
    }

    public final String component33() {
        return this.dispatchTimeEnd;
    }

    public final String component34() {
        return this.extImage;
    }

    public final Double component35() {
        return this.bidEcpmCent;
    }

    public final Long component36() {
        return this.ecpmCent;
    }

    public final boolean component37() {
        return this.isValid;
    }

    public final boolean component38() {
        return this.h5LinkPreload;
    }

    public final boolean component39() {
        return this.h5LinkOpenByCct;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component40() {
        return this.countryCode;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.extraConfig;
    }

    public final Integer component7() {
        return this.displayTimes;
    }

    public final Integer component8() {
        return this.showedTimes;
    }

    public final String component9() {
        return this.showDate;
    }

    public final MbAdDbPlans copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, String str10, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, String str11, String str12, String str13, String str14, Integer num3, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Double d11, Long l11, boolean z10, boolean z11, boolean z12, String str26) {
        String str27 = str;
        String str28 = str27;
        Intrinsics.h(str27, "id");
        return new MbAdDbPlans(str27, str2, str3, str4, str5, str6, num, num2, str7, str8, str9, str10, list, list2, list3, list4, list5, list6, str11, str12, str13, str14, num3, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, d11, l11, z10, z11, z12, str26);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MbAdDbPlans)) {
            return false;
        }
        MbAdDbPlans mbAdDbPlans = (MbAdDbPlans) obj;
        if (Intrinsics.c(this.f51441id, mbAdDbPlans.f51441id) && Intrinsics.c(this.version, mbAdDbPlans.version) && Intrinsics.c(this.name, mbAdDbPlans.name) && Intrinsics.c(this.startTime, mbAdDbPlans.startTime) && Intrinsics.c(this.endTime, mbAdDbPlans.endTime) && Intrinsics.c(this.extraConfig, mbAdDbPlans.extraConfig) && Intrinsics.c(this.displayTimes, mbAdDbPlans.displayTimes) && Intrinsics.c(this.showedTimes, mbAdDbPlans.showedTimes) && Intrinsics.c(this.showDate, mbAdDbPlans.showDate) && Intrinsics.c(this.advertiserName, mbAdDbPlans.advertiserName) && Intrinsics.c(this.advertiserAvatar, mbAdDbPlans.advertiserAvatar) && Intrinsics.c(this.advertiserAvatarPath, mbAdDbPlans.advertiserAvatarPath) && Intrinsics.c(this.brand, mbAdDbPlans.brand) && Intrinsics.c(this.denyBrand, mbAdDbPlans.denyBrand) && Intrinsics.c(this.model, mbAdDbPlans.model) && Intrinsics.c(this.denyModel, mbAdDbPlans.denyModel) && Intrinsics.c(this.country, mbAdDbPlans.country) && Intrinsics.c(this.scenes, mbAdDbPlans.scenes) && Intrinsics.c(this.adSource, mbAdDbPlans.adSource) && Intrinsics.c(this.extAdSlot, mbAdDbPlans.extAdSlot) && Intrinsics.c(this.adMaterialList, mbAdDbPlans.adMaterialList) && Intrinsics.c(this.adPlanUpdateTime, mbAdDbPlans.adPlanUpdateTime) && Intrinsics.c(this.sort, mbAdDbPlans.sort) && Intrinsics.c(this.adShowLevel, mbAdDbPlans.adShowLevel) && Intrinsics.c(this.filterClientVersion, mbAdDbPlans.filterClientVersion) && Intrinsics.c(this.adPlanCreateTime, mbAdDbPlans.adPlanCreateTime) && Intrinsics.c(this.appStarDesc, mbAdDbPlans.appStarDesc) && Intrinsics.c(this.appSizeDesc, mbAdDbPlans.appSizeDesc) && Intrinsics.c(this.ctxEnableExpr, mbAdDbPlans.ctxEnableExpr) && Intrinsics.c(this.ctxDisableExpr, mbAdDbPlans.ctxDisableExpr) && Intrinsics.c(this.ctxAttributeConfig, mbAdDbPlans.ctxAttributeConfig) && Intrinsics.c(this.dispatchTimeStart, mbAdDbPlans.dispatchTimeStart) && Intrinsics.c(this.dispatchTimeEnd, mbAdDbPlans.dispatchTimeEnd) && Intrinsics.c(this.extImage, mbAdDbPlans.extImage) && Intrinsics.c(this.bidEcpmCent, mbAdDbPlans.bidEcpmCent) && Intrinsics.c(this.ecpmCent, mbAdDbPlans.ecpmCent) && this.isValid == mbAdDbPlans.isValid && this.h5LinkPreload == mbAdDbPlans.h5LinkPreload && this.h5LinkOpenByCct == mbAdDbPlans.h5LinkOpenByCct && Intrinsics.c(this.countryCode, mbAdDbPlans.countryCode)) {
            return true;
        }
        return false;
    }

    public final String getAdMaterialList() {
        return this.adMaterialList;
    }

    public final String getAdPlanCreateTime() {
        return this.adPlanCreateTime;
    }

    public final String getAdPlanUpdateTime() {
        return this.adPlanUpdateTime;
    }

    public final String getAdShowLevel() {
        return this.adShowLevel;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getAppSizeDesc() {
        return this.appSizeDesc;
    }

    public final String getAppStarDesc() {
        return this.appStarDesc;
    }

    public final Double getBidEcpmCent() {
        return this.bidEcpmCent;
    }

    public final List<String> getBrand() {
        return this.brand;
    }

    public final List<String> getCountry() {
        return this.country;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCtxAttributeConfig() {
        return this.ctxAttributeConfig;
    }

    public final String getCtxDisableExpr() {
        return this.ctxDisableExpr;
    }

    public final String getCtxEnableExpr() {
        return this.ctxEnableExpr;
    }

    public final List<String> getDenyBrand() {
        return this.denyBrand;
    }

    public final List<String> getDenyModel() {
        return this.denyModel;
    }

    public final String getDispatchTimeEnd() {
        return this.dispatchTimeEnd;
    }

    public final String getDispatchTimeStart() {
        return this.dispatchTimeStart;
    }

    public final Integer getDisplayTimes() {
        return this.displayTimes;
    }

    public final Long getEcpmCent() {
        return this.ecpmCent;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getExtAdSlot() {
        return this.extAdSlot;
    }

    public final String getExtImage() {
        return this.extImage;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFilterClientVersion() {
        return this.filterClientVersion;
    }

    public final boolean getH5LinkOpenByCct() {
        return this.h5LinkOpenByCct;
    }

    public final boolean getH5LinkPreload() {
        return this.h5LinkPreload;
    }

    public final String getId() {
        return this.f51441id;
    }

    public final List<String> getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final Integer getShowedTimes() {
        return this.showedTimes;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getStartTime() {
        return this.startTime;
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
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int hashCode = this.f51441id.hashCode() * 31;
        String str = this.version;
        int i46 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i47 = (hashCode + i11) * 31;
        String str2 = this.name;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i48 = (i47 + i12) * 31;
        String str3 = this.startTime;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i49 = (i48 + i13) * 31;
        String str4 = this.endTime;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i50 = (i49 + i14) * 31;
        String str5 = this.extraConfig;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i51 = (i50 + i15) * 31;
        Integer num = this.displayTimes;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i52 = (i51 + i16) * 31;
        Integer num2 = this.showedTimes;
        if (num2 == null) {
            i17 = 0;
        } else {
            i17 = num2.hashCode();
        }
        int i53 = (i52 + i17) * 31;
        String str6 = this.showDate;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i54 = (i53 + i18) * 31;
        String str7 = this.advertiserName;
        if (str7 == null) {
            i19 = 0;
        } else {
            i19 = str7.hashCode();
        }
        int i55 = (i54 + i19) * 31;
        String str8 = this.advertiserAvatar;
        if (str8 == null) {
            i20 = 0;
        } else {
            i20 = str8.hashCode();
        }
        int i56 = (i55 + i20) * 31;
        String str9 = this.advertiserAvatarPath;
        if (str9 == null) {
            i21 = 0;
        } else {
            i21 = str9.hashCode();
        }
        int i57 = (i56 + i21) * 31;
        List<String> list = this.brand;
        if (list == null) {
            i22 = 0;
        } else {
            i22 = list.hashCode();
        }
        int i58 = (i57 + i22) * 31;
        List<String> list2 = this.denyBrand;
        if (list2 == null) {
            i23 = 0;
        } else {
            i23 = list2.hashCode();
        }
        int i59 = (i58 + i23) * 31;
        List<String> list3 = this.model;
        if (list3 == null) {
            i24 = 0;
        } else {
            i24 = list3.hashCode();
        }
        int i60 = (i59 + i24) * 31;
        List<String> list4 = this.denyModel;
        if (list4 == null) {
            i25 = 0;
        } else {
            i25 = list4.hashCode();
        }
        int i61 = (i60 + i25) * 31;
        List<String> list5 = this.country;
        if (list5 == null) {
            i26 = 0;
        } else {
            i26 = list5.hashCode();
        }
        int i62 = (i61 + i26) * 31;
        List<String> list6 = this.scenes;
        if (list6 == null) {
            i27 = 0;
        } else {
            i27 = list6.hashCode();
        }
        int i63 = (i62 + i27) * 31;
        String str10 = this.adSource;
        if (str10 == null) {
            i28 = 0;
        } else {
            i28 = str10.hashCode();
        }
        int i64 = (i63 + i28) * 31;
        String str11 = this.extAdSlot;
        if (str11 == null) {
            i29 = 0;
        } else {
            i29 = str11.hashCode();
        }
        int i65 = (i64 + i29) * 31;
        String str12 = this.adMaterialList;
        if (str12 == null) {
            i30 = 0;
        } else {
            i30 = str12.hashCode();
        }
        int i66 = (i65 + i30) * 31;
        String str13 = this.adPlanUpdateTime;
        if (str13 == null) {
            i31 = 0;
        } else {
            i31 = str13.hashCode();
        }
        int i67 = (i66 + i31) * 31;
        Integer num3 = this.sort;
        if (num3 == null) {
            i32 = 0;
        } else {
            i32 = num3.hashCode();
        }
        int i68 = (i67 + i32) * 31;
        String str14 = this.adShowLevel;
        if (str14 == null) {
            i33 = 0;
        } else {
            i33 = str14.hashCode();
        }
        int i69 = (i68 + i33) * 31;
        String str15 = this.filterClientVersion;
        if (str15 == null) {
            i34 = 0;
        } else {
            i34 = str15.hashCode();
        }
        int i70 = (i69 + i34) * 31;
        String str16 = this.adPlanCreateTime;
        if (str16 == null) {
            i35 = 0;
        } else {
            i35 = str16.hashCode();
        }
        int i71 = (i70 + i35) * 31;
        String str17 = this.appStarDesc;
        if (str17 == null) {
            i36 = 0;
        } else {
            i36 = str17.hashCode();
        }
        int i72 = (i71 + i36) * 31;
        String str18 = this.appSizeDesc;
        if (str18 == null) {
            i37 = 0;
        } else {
            i37 = str18.hashCode();
        }
        int i73 = (i72 + i37) * 31;
        String str19 = this.ctxEnableExpr;
        if (str19 == null) {
            i38 = 0;
        } else {
            i38 = str19.hashCode();
        }
        int i74 = (i73 + i38) * 31;
        String str20 = this.ctxDisableExpr;
        if (str20 == null) {
            i39 = 0;
        } else {
            i39 = str20.hashCode();
        }
        int i75 = (i74 + i39) * 31;
        String str21 = this.ctxAttributeConfig;
        if (str21 == null) {
            i40 = 0;
        } else {
            i40 = str21.hashCode();
        }
        int i76 = (i75 + i40) * 31;
        String str22 = this.dispatchTimeStart;
        if (str22 == null) {
            i41 = 0;
        } else {
            i41 = str22.hashCode();
        }
        int i77 = (i76 + i41) * 31;
        String str23 = this.dispatchTimeEnd;
        if (str23 == null) {
            i42 = 0;
        } else {
            i42 = str23.hashCode();
        }
        int i78 = (i77 + i42) * 31;
        String str24 = this.extImage;
        if (str24 == null) {
            i43 = 0;
        } else {
            i43 = str24.hashCode();
        }
        int i79 = (i78 + i43) * 31;
        Double d11 = this.bidEcpmCent;
        if (d11 == null) {
            i44 = 0;
        } else {
            i44 = d11.hashCode();
        }
        int i80 = (i79 + i44) * 31;
        Long l11 = this.ecpmCent;
        if (l11 == null) {
            i45 = 0;
        } else {
            i45 = l11.hashCode();
        }
        int a11 = (((((((i80 + i45) * 31) + e.a(this.isValid)) * 31) + e.a(this.h5LinkPreload)) * 31) + e.a(this.h5LinkOpenByCct)) * 31;
        String str25 = this.countryCode;
        if (str25 != null) {
            i46 = str25.hashCode();
        }
        return a11 + i46;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public final void setAdMaterialList(String str) {
        this.adMaterialList = str;
    }

    public final void setAdPlanCreateTime(String str) {
        this.adPlanCreateTime = str;
    }

    public final void setAdPlanUpdateTime(String str) {
        this.adPlanUpdateTime = str;
    }

    public final void setAdShowLevel(String str) {
        this.adShowLevel = str;
    }

    public final void setAdSource(String str) {
        this.adSource = str;
    }

    public final void setAdvertiserAvatar(String str) {
        this.advertiserAvatar = str;
    }

    public final void setAdvertiserAvatarPath(String str) {
        this.advertiserAvatarPath = str;
    }

    public final void setAdvertiserName(String str) {
        this.advertiserName = str;
    }

    public final void setAppSizeDesc(String str) {
        this.appSizeDesc = str;
    }

    public final void setAppStarDesc(String str) {
        this.appStarDesc = str;
    }

    public final void setBidEcpmCent(Double d11) {
        this.bidEcpmCent = d11;
    }

    public final void setBrand(List<String> list) {
        this.brand = list;
    }

    public final void setCountry(List<String> list) {
        this.country = list;
    }

    public final void setCtxAttributeConfig(String str) {
        this.ctxAttributeConfig = str;
    }

    public final void setCtxDisableExpr(String str) {
        this.ctxDisableExpr = str;
    }

    public final void setCtxEnableExpr(String str) {
        this.ctxEnableExpr = str;
    }

    public final void setDenyBrand(List<String> list) {
        this.denyBrand = list;
    }

    public final void setDenyModel(List<String> list) {
        this.denyModel = list;
    }

    public final void setDispatchTimeEnd(String str) {
        this.dispatchTimeEnd = str;
    }

    public final void setDispatchTimeStart(String str) {
        this.dispatchTimeStart = str;
    }

    public final void setDisplayTimes(Integer num) {
        this.displayTimes = num;
    }

    public final void setEcpmCent(Long l11) {
        this.ecpmCent = l11;
    }

    public final void setEndTime(String str) {
        this.endTime = str;
    }

    public final void setExtAdSlot(String str) {
        this.extAdSlot = str;
    }

    public final void setExtImage(String str) {
        this.extImage = str;
    }

    public final void setExtraConfig(String str) {
        this.extraConfig = str;
    }

    public final void setFilterClientVersion(String str) {
        this.filterClientVersion = str;
    }

    public final void setId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f51441id = str;
    }

    public final void setModel(List<String> list) {
        this.model = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScenes(List<String> list) {
        this.scenes = list;
    }

    public final void setShowDate(String str) {
        this.showDate = str;
    }

    public final void setShowedTimes(Integer num) {
        this.showedTimes = num;
    }

    public final void setSort(Integer num) {
        this.sort = num;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setValid(boolean z10) {
        this.isValid = z10;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        String str = this.f51441id;
        String str2 = this.version;
        String str3 = this.name;
        String str4 = this.startTime;
        String str5 = this.endTime;
        String str6 = this.extraConfig;
        Integer num = this.displayTimes;
        Integer num2 = this.showedTimes;
        String str7 = this.showDate;
        String str8 = this.advertiserName;
        String str9 = this.advertiserAvatar;
        String str10 = this.advertiserAvatarPath;
        List<String> list = this.brand;
        List<String> list2 = this.denyBrand;
        List<String> list3 = this.model;
        List<String> list4 = this.denyModel;
        List<String> list5 = this.country;
        List<String> list6 = this.scenes;
        String str11 = this.adSource;
        String str12 = this.extAdSlot;
        String str13 = this.adMaterialList;
        String str14 = this.adPlanUpdateTime;
        Integer num3 = this.sort;
        String str15 = this.adShowLevel;
        String str16 = this.filterClientVersion;
        String str17 = this.adPlanCreateTime;
        String str18 = this.appStarDesc;
        String str19 = this.appSizeDesc;
        String str20 = this.ctxEnableExpr;
        String str21 = this.ctxDisableExpr;
        String str22 = this.ctxAttributeConfig;
        String str23 = this.dispatchTimeStart;
        String str24 = this.dispatchTimeEnd;
        String str25 = this.extImage;
        Double d11 = this.bidEcpmCent;
        Long l11 = this.ecpmCent;
        boolean z10 = this.isValid;
        boolean z11 = this.h5LinkPreload;
        boolean z12 = this.h5LinkOpenByCct;
        String str26 = this.countryCode;
        return "MbAdDbPlans(id=" + str + ", version=" + str2 + ", name=" + str3 + ", startTime=" + str4 + ", endTime=" + str5 + ", extraConfig=" + str6 + ", displayTimes=" + num + ", showedTimes=" + num2 + ", showDate=" + str7 + ", advertiserName=" + str8 + ", advertiserAvatar=" + str9 + ", advertiserAvatarPath=" + str10 + ", brand=" + list + ", denyBrand=" + list2 + ", model=" + list3 + ", denyModel=" + list4 + ", country=" + list5 + ", scenes=" + list6 + ", adSource=" + str11 + ", extAdSlot=" + str12 + ", adMaterialList=" + str13 + ", adPlanUpdateTime=" + str14 + ", sort=" + num3 + ", adShowLevel=" + str15 + ", filterClientVersion=" + str16 + ", adPlanCreateTime=" + str17 + ", appStarDesc=" + str18 + ", appSizeDesc=" + str19 + ", ctxEnableExpr=" + str20 + ", ctxDisableExpr=" + str21 + ", ctxAttributeConfig=" + str22 + ", dispatchTimeStart=" + str23 + ", dispatchTimeEnd=" + str24 + ", extImage=" + str25 + ", bidEcpmCent=" + d11 + ", ecpmCent=" + l11 + ", isValid=" + z10 + ", h5LinkPreload=" + z11 + ", h5LinkOpenByCct=" + z12 + ", countryCode=" + str26 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MbAdDbPlans(java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.Integer r47, java.lang.Integer r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, java.util.List r53, java.util.List r54, java.util.List r55, java.util.List r56, java.util.List r57, java.util.List r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.String r62, java.lang.Integer r63, java.lang.String r64, java.lang.String r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, java.lang.String r69, java.lang.String r70, java.lang.String r71, java.lang.String r72, java.lang.String r73, java.lang.String r74, java.lang.Double r75, java.lang.Long r76, boolean r77, boolean r78, boolean r79, java.lang.String r80, int r81, int r82, kotlin.jvm.internal.DefaultConstructorMarker r83) {
        /*
            r40 = this;
            r0 = r81
            r1 = r82
            r2 = r0 & 2
            if (r2 == 0) goto L_0x000a
            r2 = 0
            goto L_0x000c
        L_0x000a:
            r2 = r42
        L_0x000c:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0012
            r4 = 0
            goto L_0x0014
        L_0x0012:
            r4 = r43
        L_0x0014:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001a
            r5 = 0
            goto L_0x001c
        L_0x001a:
            r5 = r44
        L_0x001c:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0022
            r6 = 0
            goto L_0x0024
        L_0x0022:
            r6 = r45
        L_0x0024:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002a
            r7 = 0
            goto L_0x002c
        L_0x002a:
            r7 = r46
        L_0x002c:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0032
            r8 = 0
            goto L_0x0034
        L_0x0032:
            r8 = r47
        L_0x0034:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003a
            r9 = 0
            goto L_0x003c
        L_0x003a:
            r9 = r48
        L_0x003c:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0042
            r10 = 0
            goto L_0x0044
        L_0x0042:
            r10 = r49
        L_0x0044:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x004a
            r11 = 0
            goto L_0x004c
        L_0x004a:
            r11 = r50
        L_0x004c:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0052
            r12 = 0
            goto L_0x0054
        L_0x0052:
            r12 = r51
        L_0x0054:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x005a
            r13 = 0
            goto L_0x005c
        L_0x005a:
            r13 = r52
        L_0x005c:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0062
            r14 = 0
            goto L_0x0064
        L_0x0062:
            r14 = r53
        L_0x0064:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x006a
            r15 = 0
            goto L_0x006c
        L_0x006a:
            r15 = r54
        L_0x006c:
            r3 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L_0x0072
            r3 = 0
            goto L_0x0074
        L_0x0072:
            r3 = r55
        L_0x0074:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x007e
            r16 = 0
            goto L_0x0080
        L_0x007e:
            r16 = r56
        L_0x0080:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0089
            r17 = 0
            goto L_0x008b
        L_0x0089:
            r17 = r57
        L_0x008b:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x0094
            r18 = 0
            goto L_0x0096
        L_0x0094:
            r18 = r58
        L_0x0096:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x009f
            r19 = 0
            goto L_0x00a1
        L_0x009f:
            r19 = r59
        L_0x00a1:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00aa
            r20 = 0
            goto L_0x00ac
        L_0x00aa:
            r20 = r60
        L_0x00ac:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00b5
            r21 = 0
            goto L_0x00b7
        L_0x00b5:
            r21 = r61
        L_0x00b7:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c0
            r22 = 0
            goto L_0x00c2
        L_0x00c0:
            r22 = r62
        L_0x00c2:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d0
            r23 = 2147483647(0x7fffffff, float:NaN)
            java.lang.Integer r23 = java.lang.Integer.valueOf(r23)
            goto L_0x00d2
        L_0x00d0:
            r23 = r63
        L_0x00d2:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00db
            r24 = 0
            goto L_0x00dd
        L_0x00db:
            r24 = r64
        L_0x00dd:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e6
            r25 = 0
            goto L_0x00e8
        L_0x00e6:
            r25 = r65
        L_0x00e8:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f1
            r26 = 0
            goto L_0x00f3
        L_0x00f1:
            r26 = r66
        L_0x00f3:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00fc
            r27 = 0
            goto L_0x00fe
        L_0x00fc:
            r27 = r67
        L_0x00fe:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x0107
            r28 = 0
            goto L_0x0109
        L_0x0107:
            r28 = r68
        L_0x0109:
            r29 = 268435456(0x10000000, float:2.524355E-29)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x0112
            r29 = 0
            goto L_0x0114
        L_0x0112:
            r29 = r69
        L_0x0114:
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x011d
            r30 = 0
            goto L_0x011f
        L_0x011d:
            r30 = r70
        L_0x011f:
            r31 = 1073741824(0x40000000, float:2.0)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x0128
            r31 = 0
            goto L_0x012a
        L_0x0128:
            r31 = r71
        L_0x012a:
            r32 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r32
            if (r0 == 0) goto L_0x0132
            r0 = 0
            goto L_0x0134
        L_0x0132:
            r0 = r72
        L_0x0134:
            r32 = r1 & 1
            if (r32 == 0) goto L_0x013b
            r32 = 0
            goto L_0x013d
        L_0x013b:
            r32 = r73
        L_0x013d:
            r33 = r1 & 2
            if (r33 == 0) goto L_0x0144
            r33 = 0
            goto L_0x0146
        L_0x0144:
            r33 = r74
        L_0x0146:
            r34 = r1 & 4
            if (r34 == 0) goto L_0x014d
            r34 = 0
            goto L_0x014f
        L_0x014d:
            r34 = r75
        L_0x014f:
            r35 = r1 & 8
            if (r35 == 0) goto L_0x0156
            r35 = 0
            goto L_0x0158
        L_0x0156:
            r35 = r76
        L_0x0158:
            r36 = r1 & 16
            r37 = 0
            if (r36 == 0) goto L_0x0161
            r36 = r37
            goto L_0x0163
        L_0x0161:
            r36 = r77
        L_0x0163:
            r38 = r1 & 32
            if (r38 == 0) goto L_0x016a
            r38 = r37
            goto L_0x016c
        L_0x016a:
            r38 = r78
        L_0x016c:
            r39 = r1 & 64
            if (r39 == 0) goto L_0x0171
            goto L_0x0173
        L_0x0171:
            r37 = r79
        L_0x0173:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0179
            r1 = 0
            goto L_0x017b
        L_0x0179:
            r1 = r80
        L_0x017b:
            r42 = r40
            r43 = r41
            r44 = r2
            r45 = r4
            r46 = r5
            r47 = r6
            r48 = r7
            r49 = r8
            r50 = r9
            r51 = r10
            r52 = r11
            r53 = r12
            r54 = r13
            r55 = r14
            r56 = r15
            r57 = r3
            r58 = r16
            r59 = r17
            r60 = r18
            r61 = r19
            r62 = r20
            r63 = r21
            r64 = r22
            r65 = r23
            r66 = r24
            r67 = r25
            r68 = r26
            r69 = r27
            r70 = r28
            r71 = r29
            r72 = r30
            r73 = r31
            r74 = r0
            r75 = r32
            r76 = r33
            r77 = r34
            r78 = r35
            r79 = r36
            r80 = r38
            r81 = r37
            r82 = r1
            r42.<init>(r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.plan.MbAdDbPlans.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Double, java.lang.Long, boolean, boolean, boolean, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
