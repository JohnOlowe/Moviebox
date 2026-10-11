.class final LX/2037;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final button:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x3a

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/widget/TextView;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2037;->button:Landroid/widget/TextView;

    return-void
.end method

.method public static native cnco(Ljava/lang/Object;)Landroid/widget/TextView;
.end method


# virtual methods
.method public native run()V
.end method
