__int64 *__fastcall sub_46EF35C8AD70(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        void *a33,
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+2D8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E737;
      a5 = &unk_46EF43E449B2;
      a6 = sub_46EF3F052340;
      a7 = &unk_46EF43E2E58F;
      a8 = &unk_46EF43E37965;
      a9 = sub_46EF3F05A460;
      a10 = &unk_46EF43E2E6CD;
      a11 = &unk_46EF43E378FD;
      a12 = sub_46EF3F05E4D0;
      a13 = &unk_46EF43E2E719;
      a14 = &unk_46EF43E449C0;
      a15 = sub_46EF3F062050;
      a16 = &unk_46EF43E2F344;
      a17 = &unk_46EF43E378FD;
      a18 = sub_46EF3F065580;
      a19 = &unk_46EF43E2E81E;
      a20 = &unk_46EF43E449B2;
      a21 = sub_46EF3F0690E0;
      a22 = &unk_46EF43E2E85E;
      a23 = &unk_46EF43E449B2;
      a24 = sub_46EF3F06CD10;
      a25 = &unk_46EF43E2EDEE;
      a26 = &unk_46EF43E378FD;
      a27 = sub_46EF3F070350;
      a28 = &unk_46EF43E2EDFF;
      a29 = &unk_46EF43E36B10;
      a30 = sub_46EF3F07C9B0;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E229;
      a33 = &unk_46EF3F07DBE0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E591;
      a36 = sub_46EF3F07DBF0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E597;
      a39 = sub_46EF3F07FF00;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E5A0;
      a42 = sub_46EF3F080000;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E4C0;
      a45 = sub_46EF3F080C00;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E238;
      a48 = sub_46EF3F081E70;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF3F082D30;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E250;
      a54 = sub_46EF3F084440;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E270;
      a57 = sub_46EF3F084C20;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E270;
      a60 = sub_46EF3F0850A0;
      a61 = &unk_46EF43E2E2C0;
      a62 = &unk_46EF43E2E2D0;
      a63 = sub_46EF3F085480;
      a64 = &unk_46EF43E2E227;
      STACK[0x4C0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4C8] = (unsigned __int64)sub_46EF3F087460;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x4D8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4E0] = (unsigned __int64)sub_46EF3F087BE0;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x4F0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x4F8] = (unsigned __int64)sub_46EF3F088040;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x508] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x510] = (unsigned __int64)sub_46EF3F08B560;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x528] = (unsigned __int64)sub_46EF3F08D370;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x540] = (unsigned __int64)sub_46EF3F08D9F0;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E44A00;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x558] = (unsigned __int64)sub_46EF3F08EBA0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            27);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
