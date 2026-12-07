__int64 *__fastcall sub_46EF35C26820(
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
        void *a24,
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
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
        __int64 (__fastcall *a63)())
{
  __int64 *result; // rax
  __int64 v64; // rdx
  __int64 v65; // rsi
  void *v66; // [rsp+228h] [rbp+20h] BYREF

  result = a2;
  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *result;
    if ( *result != 0 )
    {
      v66 = &unk_46EF43E2E58F;
      a5 = &unk_46EF43E35C8F;
      a6 = sub_46EF3FE70770;
      a7 = &unk_46EF43E2EDEE;
      a8 = &unk_46EF43E37FEB;
      a9 = sub_46EF3FE70860;
      a10 = &unk_46EF43E2F2B4;
      a11 = &unk_46EF43E38262;
      a12 = sub_46EF3FE70950;
      a13 = &unk_46EF43E2E737;
      a14 = &unk_46EF43E33D42;
      a15 = sub_46EF3FE70A40;
      a16 = &unk_46EF43E2E717;
      a17 = &unk_46EF43E2EFA9;
      a18 = sub_46EF3FE70B40;
      a19 = &unk_46EF43E2E6CD;
      a20 = &unk_46EF43E303EE;
      a21 = sub_46EF3FE70C40;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E229;
      a24 = &unk_46EF3FE70D40;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E238;
      a27 = sub_46EF3FE70D50;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF3FE71DA0;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2E250;
      a33 = sub_46EF3FE73520;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E270;
      a36 = sub_46EF3FE73D00;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2E270;
      a39 = sub_46EF3FE74180;
      a40 = &unk_46EF43E2E2C0;
      a41 = &unk_46EF43E2E2D0;
      a42 = sub_46EF3FE74560;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E2F0;
      a45 = sub_46EF3FE76570;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E2F0;
      a48 = sub_46EF3FE76CF0;
      a49 = &unk_46EF43E2E354;
      a50 = &unk_46EF43E2E360;
      a51 = sub_46EF3FE77150;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E380;
      a54 = sub_46EF3FE7A670;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E420;
      a57 = sub_46EF3FE7C4C0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF3FE7CB70;
      a61 = &unk_46EF43E38270;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF3FE7DD50;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(
                            v65,
                            v64,
                            &v66,
                            20);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
  return result;
}
