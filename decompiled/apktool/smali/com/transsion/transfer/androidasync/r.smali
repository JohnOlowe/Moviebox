.class public Lcom/transsion/transfer/androidasync/r;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Lbv/d;


# instance fields
.field a:Lbv/d;

.field b:I

.field c:Lcom/transsion/transfer/androidasync/ByteBufferList;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/transsion/transfer/androidasync/ByteBufferList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method private a(Lcom/transsion/transfer/androidasync/p;)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/transsion/transfer/androidasync/r;->b:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/transsion/transfer/androidasync/ByteBufferList;->C()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le v0, v1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/r;->a:Lbv/d;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Lcom/transsion/transfer/androidasync/r;->a:Lbv/d;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 19
    .line 20
    invoke-interface {v0, p1, v1}, Lbv/d;->F(Lcom/transsion/transfer/androidasync/p;Lcom/transsion/transfer/androidasync/ByteBufferList;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method


# virtual methods
.method public F(Lcom/transsion/transfer/androidasync/p;Lcom/transsion/transfer/androidasync/ByteBufferList;)V
    .locals 3

    .line 1
    :cond_0
    invoke-virtual {p2}, Lcom/transsion/transfer/androidasync/ByteBufferList;->C()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/transsion/transfer/androidasync/r;->b:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/transsion/transfer/androidasync/ByteBufferList;->C()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v1, v2

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 19
    .line 20
    invoke-virtual {p2, v1, v0}, Lcom/transsion/transfer/androidasync/ByteBufferList;->g(Lcom/transsion/transfer/androidasync/ByteBufferList;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/transsion/transfer/androidasync/ByteBufferList;->C()I

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/transsion/transfer/androidasync/r;->a(Lcom/transsion/transfer/androidasync/p;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/r;->a:Lbv/d;

    .line 33
    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p2}, Lcom/transsion/transfer/androidasync/ByteBufferList;->C()I

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public b(ILbv/d;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/transsion/transfer/androidasync/r;->b:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/transfer/androidasync/r;->a:Lbv/d;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/transsion/transfer/androidasync/r;->c:Lcom/transsion/transfer/androidasync/ByteBufferList;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/transsion/transfer/androidasync/ByteBufferList;->B()V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
